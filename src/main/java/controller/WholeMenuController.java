package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import domain.Menu;
import service.MenuService;

/**
 * Servlet implementation class WholeMenuController
 */
@WebServlet("/WholeMenu")
public class WholeMenuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		MenuService menuService = new MenuService();
		List<Menu> menuList = menuService.GetMenuListService();
		request.setAttribute("menuList", menuList);
		
		//フォワード
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/wholeMenu.jsp");
		dispatcher.forward(request, response);

	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		//jspで選択された注文を受け取る
		//オーダー完了画面にフォワード
		request.setCharacterEncoding("UTF-8");
	    String[] selectedMenu = request.getParameterValues("menu");
	    String[] selectedPrice = request.getParameterValues("price");


        // リクエスト属性に値を保存
        request.setAttribute("selectedMenu", selectedMenu);
        request.setAttribute("selectedPrice", selectedPrice);


		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/orderConfirm.jsp");
		dispatcher.forward(request, response);
	}

}
