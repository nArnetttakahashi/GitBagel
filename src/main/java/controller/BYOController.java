package controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/BYO")
public class BYOController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/BYO.jsp");
	dispatcher.forward(request, response);

}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		//jspで選択された注文を受け取る
		//オーダー完了画面にフォワード
		request.setCharacterEncoding("UTF-8");
	    String[] selectedVeggies = request.getParameterValues("veggie");
	    String[] selectedMeats = request.getParameterValues("meat");
	    String[] selectedCheese = request.getParameterValues("cheese");


        // リクエスト属性に値を保存
        request.setAttribute("selectedVeggies", selectedVeggies);
        request.setAttribute("selectedMeat", selectedMeats);
        request.setAttribute("selectedCheese", selectedCheese);

		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/orderConfirm.jsp");
		dispatcher.forward(request, response);
	}
}
