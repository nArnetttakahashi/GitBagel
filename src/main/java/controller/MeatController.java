package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import domain.Meat;
import service.MeatService;

@WebServlet("/Meat")
public class MeatController  extends HttpServlet{
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		MeatService meatService = new MeatService();
		List<Meat> meatList = meatService.GetMeatListService();
		request.setAttribute("meatList", meatList);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/meat.jsp");
		dispatcher.forward(request, response);

	}


//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		doGet(request, response);
//		//jspで選択された注文を受け取る
//		//オーダー確認画面にフォワード
//
//		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/orderConfirm.jsp");
//		dispatcher.forward(request, response);
//	}

}
