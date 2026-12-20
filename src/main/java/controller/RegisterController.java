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

@WebServlet("/Register")
public class RegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/registerForm.jsp");
		dispatcher.forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		//リクエストパラメータの取得
		String userName = request.getParameter("userName");
		String pass = request.getParameter("pass");
		String mail = request.getParameter("mail");

		if (!(userName.isEmpty()) && !(pass.isEmpty()) && !(mail.isEmpty())) {
			//受け取ったリクエストパラメータをドメインに格納する
			User user = new User(userName, pass, mail);

			//登録処理
			UserService userService = new UserService();
			boolean result = userService.register(user);

			HttpSession session = request.getSession();
			session.setAttribute("user", user);
			if (result) {
				System.out.println("DBに登録成功");
				RequestDispatcher dispatcher = request.getRequestDispatcher("/registerDone.jsp");
				dispatcher.forward(request, response);
			} else {
				System.out.println("DB登録失敗。");
				request.setAttribute("errorMessage", "もう一度入力し直してください。");
				RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/registerForm.jsp");
				dispatcher.forward(request, response);
			}
		}else {
			System.out.println("未入力の項目があります");
			request.setAttribute("errorMessage", "全ての項目を入力してください。");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/registerForm.jsp");
			dispatcher.forward(request, response);
		}
	}
}
