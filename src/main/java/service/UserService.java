package service;

import dao.UserDAO;
import domain.User;
import dto.UserDTO;

//コントローラーとUserDAOを仲介するクラス
public class UserService {
	//受け取ったuserNameとpassをuserDTOインスタンスを返す
	//一致するログイン情報がテーブルになければnullを返却する。
	public User execute(String userName, String pass) {
		//DAOをインスタンス化してcheckByLoginメソッドを実行
		UserDAO dao = new UserDAO();
		UserDTO userDTO = dao.checkByLogin(userName, pass);
		
		//nullで初期化しておく
		User user = null;
		
		//userDTOの値をUserに移し替える
		if(userDTO != null) {
			user= new User();
			user.setUserName(userDTO.getUserName());
			user.setPass(userDTO.getPass());
			user.setMail(userDTO.getMail());
		}
		//ログイン可能であればuserインスタンスが、不可能であればnullが返る
		return user;
	}
	public boolean register(User user) {
		UserDAO dao = new UserDAO();
		
		//domainからDTOに値を移し替える
		UserDTO dto = new UserDTO();
		dto.setUserName(user.getUserName());
		dto.setPass(user.getPass());
		dto.setMail(user.getMail());

		//daoのregisterメソッドを実行(dto)
		//boolean型で登録結果を返す
		boolean result = dao.register(dto);
		
		return result;
	}

}
