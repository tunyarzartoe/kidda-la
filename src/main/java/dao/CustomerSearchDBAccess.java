package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Customer;

public class CustomerSearchDBAccess {

	// DBとの接続を作成する
	private Connection createConnection() {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/KIDDA_LA",
					"user1",
					"pass1");
		} catch (ClassNotFoundException e) {
			System.out.println("JDBCドライバが見つかりません。");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("DB接続時にエラーが発生しました。");
			e.printStackTrace();
		}
		return con;
	}

	// DBとの接続を閉じる
	private void closeConnection(Connection con) {
		try {
			if (con != null) {
				con.close();
			}
		} catch (SQLException e) {
			System.out.println("DB切断時にエラーが発生しました。");
			e.printStackTrace();
		}
	}

	// ===== 2. 検索処理 =====

	private static final String SELECT =
		"SELECT cust_id, cust_name, kana, tel, address FROM customer";

	// 電話番号のみで検索する
	public ArrayList<Customer> searchCustomerByTel(String tel) throws Exception {
		return search(SELECT + " WHERE tel LIKE ? ORDER BY cust_id",
				"%" + tel + "%");
	}

	// カナのみで検索する
	public ArrayList<Customer> searchCustomerByKana(String kana) throws Exception {
		return search(SELECT + " WHERE kana LIKE ? ORDER BY cust_id",
				"%" + kana + "%");
	}

	// 電話番号とカナの両方で検索する
	public ArrayList<Customer> searchCustomer(String tel, String kana) throws Exception {
		return search(SELECT + " WHERE tel LIKE ? AND kana LIKE ? ORDER BY cust_id",
				"%" + tel + "%", "%" + kana + "%");
	}

	// 共通の検索処理
	private ArrayList<Customer> search(String sql, String... params) throws Exception {
		ArrayList<Customer> list = new ArrayList<Customer>();
		Connection con = createConnection();
		if (con == null) {
			throw new Exception("データベースに接続できませんでした。");
		}
		try (PreparedStatement st = con.prepareStatement(sql)) {
			for (int i = 0; i < params.length; i++) {
				st.setString(i + 1, params[i]);
			}
			try (ResultSet rs = st.executeQuery()) {
				while (rs.next()) {
					list.add(new Customer(
						rs.getInt("cust_id"),
						rs.getString("cust_name"),
						rs.getString("kana"),
						rs.getString("tel"),
						rs.getString("address")));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new Exception("データベース処理中にエラーが発生しました。", e);
		} finally {
			closeConnection(con);
		}
		return list;
	}
}