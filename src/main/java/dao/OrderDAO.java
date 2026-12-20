package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.OrderDTO;

public class OrderDAO {
	 //データベースに接続するための情報
	private static final String JDBL_URL = "jdbc:postgresql://localhost:5432/postgres";
	  private static final String DB_USER = "postgres";
	  private static final String DB_PASS = "YOURPASSWORD";
	  
	  //Orderテーブルに入ってる情報を全件取得するメソッド
	  public List<OrderDTO> findAll() {

		  //オーダー内容を格納するリスト
		  List<OrderDTO> orderDTOList = new ArrayList<>();

		  //DB接続
		  try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {
			  
			  String sql = "SELECT * FROM ORDERS ORDER BY ORDER_NO DESC";
			  PreparedStatement ps = conn.prepareStatement(sql);
			  
			  //SQL実行
			  ResultSet rs = ps.executeQuery();
			  
			  while(rs.next()) {
				  int orderNo = rs.getInt("ORDER_NO");
				  String userName = rs.getString("USER_NAME");
				  String menuName = rs.getString("MENU_NAME");
				  String ingredients = rs.getString("INGREDIENTS");
				  String price = rs.getString("PRICE");
				  String dateTime = rs.getString("DATE_TIME");
				  
				  OrderDTO orderDTO = new OrderDTO(
						  orderNo, userName, menuName, ingredients, price, dateTime);
				  
				  //orderListに追加
				  orderDTOList.add(orderDTO);
				  
			  }	
			  System.out.println("DBから取り出し完了");
		  }catch(SQLException e) {
			  e.printStackTrace();
			  return null;
		  }
		  return orderDTOList;
	  }
	  
	  public boolean create(OrderDTO orderDTO) {
		  //DB接続
		//データベースに接続。SQLExceptionが発生した際の例外処理を行う
		  try (Connection conn = DriverManager.
		          getConnection(JDBL_URL, DB_USER, DB_PASS)) {
		        //SQLの準備（orderNoは自動採番なので入力はしなくてOK)
		        String sql = "INSERT INTO ORDERS(USER_NAME, MENU_NAME, INGREDIENTS, PRICE, DATE_TIME) VALUES (?, ?, ?, ?, ?)";
		        PreparedStatement ps = conn.prepareStatement(sql);
		        
		        ps.setString(1, orderDTO.getUserName());
		        ps.setString(2, orderDTO.getMenuName());
		        ps.setString(3, orderDTO.getIngredients());
		        ps.setString(4, orderDTO.getPrice());
		        ps.setString(5, orderDTO.getDateTime());
		        //実行
		        int result = ps.executeUpdate();
		        
		        System.out.println("DB ORDERS 登録");
		        
		        //resultに1以外の値が格納されていた場合は格納失敗
		        if(result != 1) {
		        	return false;
		        }
	  }catch (SQLException e) {
		  e.printStackTrace();
		  return false;
	  }
		  return true;
	  }
}
