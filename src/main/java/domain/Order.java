package domain;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order implements Serializable {
	private int orderNo;
	private String userName;
	private String menuName;
	private String ingredients;
	private String price;
	private String dateTime;

	//コンストラクタ
	public Order() {
	};

	public Order(int orderNo, String userName, String menuName, String ingredients, String price, String dateTime) {
		this.orderNo = orderNo;
		this.userName = userName;
		this.menuName = menuName;
		this.ingredients = ingredients;
		this.price = price;
		this.dateTime = dateTime;
	}

	public void setIngredients(String ingredients) {
		// 渡されたリストをフィールドにセット
		this.ingredients = ingredients;
	}

	// ゲッターメソッド (必要に応じて)
	public String getIngredients() {
		return ingredients;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public int getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(int orderNo) {
		this.orderNo = orderNo;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public String getDateTime() {
		return dateTime;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}

	public void setDateTime() {
		LocalDateTime localDateTime = LocalDateTime.now();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
		this.dateTime = localDateTime.format(dtf);
	}
}
