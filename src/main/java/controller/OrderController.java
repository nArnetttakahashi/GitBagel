package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import domain.Order;
import service.OrderService;


@WebServlet("/Order")
public class OrderController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		OrderService orderService = new OrderService();
		List<Order> orderList = orderService.GetOrderListService();
		request.setAttribute("orderList", orderList);

		
	RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/orderList.jsp");
	dispatcher.forward(request, response);

}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String userName = request.getParameter("userName");
	    String menuName = request.getParameter("selectedMenu");
	    String byoPrice = request.getParameter("BYOprice");
	    String ingredients = request.getParameter("ingredients");
	    String selectedPrice =request.getParameter("selectedPrice");
	    
	    //オーダーをOrderに格納してオーダーリストに追加
	    Order order = new Order();
	    order.setUserName(userName);
	    order.setMenuName(menuName);
	    order.setIngredients(ingredients);
	    if ( byoPrice != null) {
	    order.setPrice(byoPrice);
	    }else if (selectedPrice != null){
	    order.setPrice(selectedPrice);
	    }
	    order.setDateTime();
	    
	    
	    //Orderインスタンスをデータベースに保存
	    OrderService orderService = new OrderService();
	    orderService.PostOrderService(order);
	    
	    
	//forward	
	RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/orderComp.jsp");
	dispatcher.forward(request, response);
	}
}