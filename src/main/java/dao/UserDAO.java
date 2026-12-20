package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dto.UserDTO;

public class UserDAO {
	private static final String JDBL_URL = "jdbc:postgresql://localhost:5432/postgres";
	private static final String DB_USER = "postgres";
	private static final String DB_PASS = "YOURPASSWORD";

	public UserDTO checkByLogin(String userName, String pass) {
		UserDTO userDTO = null;
		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込みませんでした");
		}
		//try-with-resource
		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)) {
			//SQL準備
			String sql = "SELECT USER_NAME, PASS, MAIL FROM USERS WHERE USER_NAME = ? AND PASS = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, userName);
			ps.setString(2, pass);

			//SQL実行して結果を取得
			ResultSet rs = ps.executeQuery();

			//実行結果があれば各種をUserDTOインスタンスのフィールドに格納
			if (rs.next()) {
				String mail = rs.getString("MAIL");
				userDTO = new UserDTO(userName, pass, mail);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return userDTO;
	}
	public boolean register (UserDTO userDTO) {
		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込みませんでした");
		}
		try (Connection conn = DriverManager.getConnection(JDBL_URL, DB_USER, DB_PASS)){
			//SQL準備
			String sql = "INSERT INTO USERS(USER_NAME, PASS, MAIL) VALUES(?, ?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, userDTO.getUserName());
			ps.setString(2, userDTO.getPass());
			ps.setString(3, userDTO.getMail());
			
			int result = ps.executeUpdate();
			if(result != 1) {
				return false;
			}
			return true;
			
		}catch (SQLException e) {
				e.printStackTrace();
				return false;
		}

	}

}
