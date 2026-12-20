package controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import domain.User;
import service.UserService;

@WebServlet("/Login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//リクエストパラメータの取得
		//ログイン時はユーザーIDとパスワードの一致を認証条件とする
		request.setCharacterEncoding("UTF-8");
		String userName = request.getParameter("userName");
		String pass = request.getParameter("pass");

		//ログイン処理
		UserService loginService = new UserService();
		User user = loginService.execute(userName, pass);
		//変数userをセッションスコープに格納
		HttpSession session = request.getSession();
		session.setAttribute("user", user);

		if (user != null) {
			//ログインページにフォワード
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/loginOK.jsp");
			dispatcher.forward(request, response);
		} else {
			//エラーメッセージをセッションスコープに格納
			session.setAttribute("error", true);
			//ログイン画面にリダイレクト
			response.sendRedirect("index.jsp");

		}
	}

}
