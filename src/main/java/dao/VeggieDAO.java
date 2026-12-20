package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.VeggieDTO;

public class VeggieDAO {
	//DB接続
	private static final String JDBL_URL = "jdbc:postgresql://localhost:5432/postgres";
	private static final String DB_USER = "postgres";
	private static final String DB_PASS = "YOURPASSWORD";

	//全取得メソッド
	public List<VeggieDTO> findAll() {
		//インスタンス管理用のveggieDTOList
		List<VeggieDTO> veggieDTOList = new ArrayList<>();
		//DB接続時の例外処理
		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {

			//SQL作成
			String sql = "SELECT * FROM MENU WHERE DEPARTMENT = 'veg' ORDER BY PRICE";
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
				
				
				VeggieDTO veggieDTO = new VeggieDTO(menuName, price, dep, meat, cheese, cc, tomato, egg, redOni, spinatch,
						lettuce, greenpp, pickles, cuc, beets, carrots);

				//mutterListにMutterインスタンスを追加？？？
				veggieDTOList.add(veggieDTO);
			}
			System.out.println("VEGGIE DB接続成功");

		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return veggieDTOList;
		
	}
	public boolean create(VeggieDTO veggieDTO) {
		//データベースに接続。例外処理。
		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {
			//SQLの準備
			String sql = "INSERT INTO MENU(NAME, PRICE, DEP, MEAT, CHEESE, CC, TOMATO, EGG, REDONION, SPINATCH, LETTUCE, GREENPEPPER, PICKLES, CUCMBER, BEETS, CARROTS)VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql);
		
			//SQLの「？」に値を格納
			ps.setString(1, veggieDTO.getMenuName());
			ps.setDouble(2, veggieDTO.getPrice());
			ps.setString(3, veggieDTO.getDep());
			ps.setString(4, veggieDTO.getMeat());
			ps.setString(5, veggieDTO.getCheese());
			ps.setString(6, veggieDTO.getCc());
			ps.setBoolean(7, veggieDTO.getTomato());
			ps.setBoolean(8, veggieDTO.getEgg());
			ps.setBoolean(9, veggieDTO.getRedOni());
			ps.setBoolean(10, veggieDTO.getSpinatch());
			ps.setBoolean(11, veggieDTO.getLettuce());
			ps.setBoolean(12, veggieDTO.getGreenpp());
			ps.setBoolean(13, veggieDTO.getPickles());
			ps.setBoolean(14, veggieDTO.getCuc());
			ps.setBoolean(15, veggieDTO.getBeets());
			ps.setBoolean(16, veggieDTO.getCarrots());
			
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
