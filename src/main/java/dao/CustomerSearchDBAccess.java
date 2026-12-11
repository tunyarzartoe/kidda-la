/**
 * クラス名：	CustomerSearchDBAccess
 * 概要　　：	顧客情報検索DAO
 * 作成者名：トウン、ミン
 * 作成日　：12/11
 * 修正者名：
 * 修正日　：
 */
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

	// 電話番号（完全一致）で検索する
	public ArrayList<Customer> searchCustomerByTel(String tel) throws Exception {
		ArrayList<Customer> list = new ArrayList<Customer>();
		Connection con = createConnection();
		if (con == null) {
			throw new Exception("データベースに接続できませんでした。");
		}
		try {
			String sql = "SELECT CUSTID, CUSTNAME, KANA, TEL, ADDRESS FROM CUSTOMER WHERE TEL = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, tel);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				Customer c = new Customer();
				c.setCustId(rs.getInt("CUSTID"));
				c.setCustName(rs.getString("CUSTNAME"));
				c.setKana(rs.getString("KANA"));
				c.setTel(rs.getString("TEL"));
				c.setAddress(rs.getString("ADDRESS"));
				list.add(c);
			}
			rs.close();
			st.close();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new Exception("データベース処理中にエラーが発生しました。", e);
		} finally {
			closeConnection(con);
		}
		return list;
	}

	// カナ（部分一致）で検索する
	public ArrayList<Customer> searchCustomerByKana(String kana) throws Exception {
		ArrayList<Customer> list = new ArrayList<Customer>();
		Connection con = createConnection();
		if (con == null) {
			throw new Exception("データベースに接続できませんでした。");
		}
		try {
			String sql = "SELECT CUSTID, CUSTNAME, KANA, TEL, ADDRESS FROM CUSTOMER WHERE KANA LIKE ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, "%" + kana + "%");
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				Customer c = new Customer();
				c.setCustId(rs.getInt("CUSTID"));
				c.setCustName(rs.getString("CUSTNAME"));
				c.setKana(rs.getString("KANA"));
				c.setTel(rs.getString("TEL"));
				c.setAddress(rs.getString("ADDRESS"));
				list.add(c);
			}
			rs.close();
			st.close();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new Exception("データベース処理中にエラーが発生しました。", e);
		} finally {
			closeConnection(con);
		}
		return list;
	}

	// 電話番号（完全一致）かつカナ（部分一致）で検索する
	public ArrayList<Customer> searchCustomer(String tel, String kana) throws Exception {
		ArrayList<Customer> list = new ArrayList<Customer>();
		Connection con = createConnection();
		if (con == null) {
			throw new Exception("データベースに接続できませんでした。");
		}
		try {
			String sql = "SELECT CUSTID, CUSTNAME, KANA, TEL, ADDRESS FROM CUSTOMER WHERE TEL = ? AND KANA LIKE ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, tel);
			st.setString(2, "%" + kana + "%");
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				Customer c = new Customer();
				c.setCustId(rs.getInt("CUSTID"));
				c.setCustName(rs.getString("CUSTNAME"));
				c.setKana(rs.getString("KANA"));
				c.setTel(rs.getString("TEL"));
				c.setAddress(rs.getString("ADDRESS"));
				list.add(c);
			}
			rs.close();
			st.close();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new Exception("データベース処理中にエラーが発生しました。", e);
		} finally {
			closeConnection(con);
		}
		return list;
	}
}