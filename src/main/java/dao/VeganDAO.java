package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.VeganDTO;

public class VeganDAO {
	//DB接続
	private static final String JDBL_URL = "jdbc:postgresql://localhost:5432/postgres";
	private static final String DB_USER = "postgres";
	private static final String DB_PASS = "YOURPASSWORD";

	//全取得メソッド
	public List<VeganDTO> findAll() {
		//インスタンス管理用のveganDTOList
		List<VeganDTO> veganDTOList = new ArrayList<>();
		//DB接続時の例外処理
		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {

			//SQL作成
			String sql = "SELECT * FROM MENU WHERE DEPARTMENT = 'vegan' ORDER BY PRICE";
			PreparedStatement ps = conn.prepareStatement(sql);

			//SQL実行
			ResultSet rs = ps.executeQuery();

			//実行結果を格納
			//作成したインスタンスListに追加していく。
			while (rs.next()) {
				String menuName = rs.getString("NAME");
				double price = rs.getDouble("PRICE");
				String dep = rs.getString("DEPARTMENT");
				String meat = rs.getString("MEAT");
				String cheese = rs.getString("CHEESE");
				String cc = rs.getString("CC");
				boolean tomato = rs.getBoolean("TOMATO");
				boolean egg = rs.getBoolean("EGG");
				boolean redOni = rs.getBoolean("REDONION");
				boolean spinatch = rs.getBoolean("SPINATCH");
				boolean lettuce = rs.getBoolean("LETTUCE");
				boolean greenpp = rs.getBoolean("GREENPEPPER");
				boolean pickles = rs.getBoolean("PICKLES");
				boolean cuc = rs.getBoolean("CUCUMBER");
				boolean beets = rs.getBoolean("BEETS");
				boolean carrots = rs.getBoolean("CARROTS");
				
				
				VeganDTO veganDTO = new VeganDTO(menuName, price, dep, meat, cheese, cc, tomato, egg, redOni, spinatch,
						lettuce, greenpp, pickles, cuc, beets, carrots);

				//mutterListにMutterインスタンスを追加？？？
				veganDTOList.add(veganDTO);
			}
			System.out.println("VEGAN DB接続成功");

		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return veganDTOList;
		
	}
	public boolean create(VeganDTO veganDTO) {
		//データベースに接続。例外処理。
		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {
			//SQLの準備
			String sql = "INSERT INTO MENU(NAME, PRICE, DEP, MEAT, CHEESE, CC, TOMATO, EGG, REDONION, SPINATCH, LETTUCE, GREENPEPPER, PICKLES, CUCMBER, BEETS, CARROTS)VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql);
		
			//SQLの「？」に値を格納
			ps.setString(1, veganDTO.getMenuName());
			ps.setDouble(2, veganDTO.getPrice());
			ps.setString(3, veganDTO.getDep());
			ps.setString(4, veganDTO.getMeat());
			ps.setString(5, veganDTO.getCheese());
			ps.setString(6, veganDTO.getCc());
			ps.setBoolean(7, veganDTO.getTomato());
			ps.setBoolean(8, veganDTO.getEgg());
			ps.setBoolean(9, veganDTO.getRedOni());
			ps.setBoolean(10, veganDTO.getSpinatch());
			ps.setBoolean(11, veganDTO.getLettuce());
			ps.setBoolean(12, veganDTO.getGreenpp());
			ps.setBoolean(13, veganDTO.getPickles());
			ps.setBoolean(14, veganDTO.getCuc());
			ps.setBoolean(15, veganDTO.getBeets());
			ps.setBoolean(16, veganDTO.getCarrots());
			
			//SQL実行
			int result = ps.executeUpdate();
			
			//resultに１以外の値が格納されていた場合は、情報の格納失敗
			if (result != 1) {
				return false;
			}

		}catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}
}
