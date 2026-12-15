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

  // エラーメッセージ表 コード010
  private static final String MSG_DB_CONNECT =
      "【エラー】DB接続処理に失敗しました！管理者に連絡してください。";
  // エラーメッセージ表 コード013
  private static final String MSG_DB_SEARCH =
      "【エラー】顧客情報検索処理に失敗しました！管理者に連絡してください。";

  private static final String SELECT_SQL =
      "SELECT CUSTID, CUSTNAME, KANA, TEL, ADDRESS FROM CUSTOMER ";

  // DBとの接続を作成する（失敗時は010のメッセージで例外を投げる）
  private Connection createConnection() throws Exception {
    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
      return DriverManager.getConnection(
          "jdbc:mysql://localhost:3306/KIDDA_LA",
          "user1",
          "pass1");
    } catch (ClassNotFoundException | SQLException e) {
      e.printStackTrace();
      throw new Exception(MSG_DB_CONNECT, e);
    }
  }

  // DBとの接続を閉じる（失敗時は010のメッセージで例外を投げる）
  private void closeConnection(Connection con) throws Exception {
    try {
      if (con != null) {
        con.close();
      }
    } catch (SQLException e) {
      e.printStackTrace();
      throw new Exception(MSG_DB_CONNECT, e);
    }
  }

  // 共通の検索処理（where句とパラメータを受け取る）
  private ArrayList<Customer> search(String where, String... params) throws Exception {
    ArrayList<Customer> list = new ArrayList<Customer>();
    Connection con = createConnection();
    try (PreparedStatement st = con.prepareStatement(SELECT_SQL + where)) {
      for (int i = 0; i < params.length; i++) {
        st.setString(i + 1, params[i]);
      }
      try (ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
          Customer c = new Customer();
          c.setCustId(rs.getInt("CUSTID"));
          c.setCustName(rs.getString("CUSTNAME"));
          c.setKana(rs.getString("KANA"));
          c.setTel(rs.getString("TEL"));
          c.setAddress(rs.getString("ADDRESS"));
          list.add(c);
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
      throw new Exception(MSG_DB_SEARCH, e);
    } finally {
      closeConnection(con);
    }
    return list;
  }

  // 電話番号（完全一致）で検索する
  public ArrayList<Customer> searchCustomerByTel(String tel) throws Exception {
    return search("WHERE TEL = ?", tel);
  }

  // カナ（部分一致）で検索する
  public ArrayList<Customer> searchCustomerByKana(String kana) throws Exception {
    return search("WHERE KANA LIKE ?", "%" + kana + "%");
  }

  // 電話番号（完全一致）かつカナ（部分一致）で検索する
  public ArrayList<Customer> searchCustomer(String tel, String kana) throws Exception {
    return search("WHERE TEL = ? AND KANA LIKE ?", tel, "%" + kana + "%");
  }
}