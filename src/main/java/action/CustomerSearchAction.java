package action;

import java.util.ArrayList;

import dao.CustomerSearchDBAccess;
import model.Customer;
import model.OrderControlUtility;

public class CustomerSearchAction {

	/**
	 * @param data data[0]=電話番号, data[1]=カナ
	 * @return 顧客情報の二次元配列。該当なし・条件なしの場合はnull
	 */
	public String[][] execute(String[] data) throws Exception {

		String tel = (data != null && data.length > 0 && data[0] != null)
				? data[0] : "";
 
		String kana = (data != null && data.length > 1 && data[1] != null)
				? data[1] : "";
		
		tel = tel.replaceAll("[ ]", "");
		kana = kana.replaceAll("[ ]", "");
		// 半角スペースと全角スペースを取り除く
//		String tel = removeSpaces(data[0]);
//		String kana = removeSpaces(data[1]);

		CustomerSearchDBAccess dao = new CustomerSearchDBAccess();
		ArrayList<Customer> list = null;
		
		if (!tel.equals("") && kana.equals("")) {
			list = dao.searchCustomerByTel(tel);
		} else if (tel.equals("") && !kana.equals("")) {
			list = dao.searchCustomerByKana(kana);
		} else if (!tel.equals("") && !kana.equals("")) {
			list = dao.searchCustomer(tel, kana);
		}

		String[][] customerData = null;
		if (list != null && list.size() != 0) {
			customerData = OrderControlUtility.customerToArray(list);
		}
//		System.out.println("Customer Data ==>"+customerData);
		return customerData;
	}

	private String removeSpaces(String s) {
		if (s == null) {
			return "";
		}
		return s.replace(" ", "").replace("　", "");
	}
}