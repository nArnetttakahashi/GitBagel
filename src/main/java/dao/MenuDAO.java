package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.MenuDTO;

public class MenuDAO {
	//DB接続
	private static final String JDBL_URL = "jdbc:postgresql://localhost:5432/postgres";
	private static final String DB_USER = "postgres";
	private static final String DB_PASS = "YOURPASSWORD";

	//全取得メソッド
	public List<MenuDTO> findAll() {
		//インスタンス管理用のMenuList
		List<MenuDTO> menuDTOList = new ArrayList<>();
		//DB接続時の例外処理
		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {

			//SQL作成
			String sql = "SELECT * FROM MENU ORDER BY PRICE";
			PreparedStatement ps = conn.prepareStatement(sql);

			//SQL実行
			ResultSet rs = ps.executeQuery();

			//実行結果を格納
			//作成したMutterインスタンスをmutterListに追加していく。？？？
			while (rs.next()) {
				String menuName = rs.getString("NAME");
				double price = rs.getDouble("PRICE");
//				String dep = rs.getString("DEPARTMENT");
//				String meat = rs.getString("MEAT");
//				String cheese = rs.getString("CHEESE");
//				String cc = rs.getString("CC");
//				boolean tomato = rs.getBoolean("TOMATO");
//				boolean egg = rs.getBoolean("EGG");
//				boolean redOni = rs.getBoolean("REDONION");
//				boolean spinatch = rs.getBoolean("SPINATCH");
//				boolean lettuce = rs.getBoolean("LETTUCE");
//				boolean greenpp = rs.getBoolean("GREENPEPPER");
//				boolean pickles = rs.getBoolean("PICKLES");
//				boolean cuc = rs.getBoolean("CUCUMBER");
//				boolean beets = rs.getBoolean("BEETS");
//				boolean carrots = rs.getBoolean("CARROTS");

				MenuDTO menuDTO = new MenuDTO(menuName, price);

				//menuListにMenuインスタンスを追加
				menuDTOList.add(menuDTO);
			}
			//			System.out.println("DB接続成功");

		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return menuDTOList;

	}

	public boolean create(MenuDTO menuDTO) {
		//データベースに接続。例外処理。
		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {
			//SQLの準備
			String sql = """
					INSERT INTO MENU(NAME, PRICE)""";
			PreparedStatement ps = conn.prepareStatement(sql);

			//SQLの「？」に値を格納
			ps.setString(1, menuDTO.getMenuName());
			ps.setDouble(2, menuDTO.getPrice());

			//SQL実行
			int result = ps.executeUpdate();

			//resultに１以外の値が格納されていた場合は、情報の格納失敗
			if (result != 1) {
				return false;
			}

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

//	public MenuDTO checkMenu(String meat, String cheese, String cc,
//			boolean tomato, boolean egg, boolean redOni, boolean spinatch,
//			boolean lettuce, boolean greenpp, boolean pickles, boolean cuc,
//			boolean beets, boolean carrots) {
//		MenuDTO checkedMenuDTO = null;
//		//try-with-resource
//		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {
//			//SQL準備
//			String sql = """
//					SELECT * FROM MENU
//					WHERE (MEAT = ? OR MEAT IS NULL) 
//					AND (CHEESE = ? OR CHEESE IS NULL)
//					AND (CC = ? OR CC IS NULL)
//					AND TOMATO = ?
//					AND EGG = ?
//					AND REDONION = ?
//					AND SPINATCH = ?
//					AND LETTUCE = ?
//					AND GREENPEPPER = ?
//					AND PICKLES = ?
//					AND CUCUMBER = ?
//					AND BEETS = ?
//					AND CARROTS = ?;""";
//			PreparedStatement ps = conn.prepareStatement(sql);
//			ps.setString(1, meat);
//			ps.setString(2, cheese);
//			ps.setString(3, cc);
//			ps.setBoolean(4, tomato);
//			ps.setBoolean(5, egg);
//			ps.setBoolean(6, redOni);
//			ps.setBoolean(7, spinatch);
//			ps.setBoolean(8, lettuce);
//			ps.setBoolean(9, greenpp);
//			ps.setBoolean(10, pickles);
//			ps.setBoolean(11, cuc);
//			ps.setBoolean(12, beets);
//			ps.setBoolean(13, carrots);
//			
//			//SQL文のチェック
//			System.out.println(ps.toString());

			//SQL実行
//			ResultSet rs = ps.executeQuery();

			//実行結果があれば各種をMenuDTOインスタンスのフィールドに格納
//			if (rs.next()) {
//				String checkedMenuName = rs.getString("NAME");
//				double checkedPrice = rs.getDouble("PRICE");
//				String checkedDep = rs.getString("DEPARTMENT");
//				String checkedMeat = rs.getString("MEAT");
//				String checkedCheese = rs.getString("CHEESE");
//				String checkedCc = rs.getString("CC");
//				boolean checkedTomato = rs.getBoolean("TOMATO");
//				boolean checkedEgg = rs.getBoolean("EGG");
//				boolean checkedRedOni = rs.getBoolean("REDONION");
//				boolean checkedSpinatch = rs.getBoolean("SPINATCH");
//				boolean checkedLettuce = rs.getBoolean("LETTUCE");
//				boolean checkedGreenpp = rs.getBoolean("GREENPEPPER");
//				boolean checkedPickles = rs.getBoolean("PICKLES");
//				boolean checkedCuc = rs.getBoolean("CUCUMBER");
//				boolean checkedBeets = rs.getBoolean("BEETS");
//				boolean checkedCarrots = rs.getBoolean("CARROTS");
//
//				checkedMenuDTO = new MenuDTO(checkedMenuName, checkedPrice, checkedDep, checkedMeat, checkedCheese, checkedCc, checkedTomato, checkedEgg, checkedRedOni, checkedSpinatch,
//						checkedLettuce, checkedGreenpp, checkedPickles, checkedCuc, checkedBeets, checkedCarrots);
//
//			}
//
//		} catch (SQLException e) {
//			e.printStackTrace();
//			return null;
//		}
//
////		System.out.println("MenuDAOの中身のcheckedMenuDTO: "+ checkedMenuDTO);
//		return checkedMenuDTO;
//	}

}
