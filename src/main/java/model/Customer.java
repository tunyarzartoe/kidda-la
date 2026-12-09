/**
 * クラス名：	Customer
 * 概要　　：	顧客情報
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package model;

public class Customer {

	private int custId;
	private String custName;
	private String kana;
	private String tel;
	private String address;

	public Customer(int custId, String custName, String kana, String tel, String address) {
		this.custId = custId;
		this.custName = custName;
		this.kana = kana;
		this.tel = tel;
		this.address = address;
	}

	public int getCustId() {
		return custId;
	}

	public String getCustName() {
		return custName;
	}

	public String getKana() {
		return kana;
	}

	public String getTel() {
		return tel;
	}

	public String getAddress() {
		return address;
	}

}