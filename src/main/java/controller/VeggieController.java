package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import domain.Veggie;
import service.VeggieService;

@WebServlet("/Veggie")
public class VeggieController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		VeggieService veggieService = new VeggieService();
		List<Veggie> veggieList = veggieService.GetVeggieListService();
		request.setAttribute("veggieList", veggieList);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/veggie.jsp");
		dispatcher.forward(request, response);

	}


//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		doGet(request, response);
//		//jspで選択された注文を受け取る
//		//オーダー確認画面にフォワード
//		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/orderConfirm.jsp");
//		dispatcher.forward(request, response);
//	}
}
