package controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Main")
public class MainController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//		HttpSession session = request.getSession();
		//		User user = (User)session.getAttribute("user");
		//		if(user != null) {
		//			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/main.jsp");
		//			dispatcher.forward(request, response);
		//		}else {
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/main.jsp");
		dispatcher.forward(request, response);

	}

//	protected void doPost(HttpServletRequest request, HttpServletResponse response)
//			throws ServletException, IOException {
//		request.setCharacterEncoding("UTF-8");
////	リクエストパラメータの取得(menu)
//		String menuName = request.getParameter("menuName");
//		double price = Double.parseDouble(request.getParameter("price"));
//		String dep = request.getParameter("dep");
//		String meat = request.getParameter("meat");
//		String cheese = request.getParameter("cheese");
//		String cc = request.getParameter("cc");
//		boolean tomato = Boolean.parseBoolean(request.getParameter("tomato"));
//		boolean egg = Boolean.parseBoolean(request.getParameter("egg"));
//		boolean redOni = Boolean.parseBoolean(request.getParameter("redOni"));
//		boolean spinatch = Boolean.parseBoolean(request.getParameter("spinatch"));
//		boolean lettuce = Boolean.parseBoolean(request.getParameter("lettuce"));
//		boolean greenpp = Boolean.parseBoolean(request.getParameter("greenpp"));
//		boolean pickles = Boolean.parseBoolean(request.getParameter("pickles"));
//		boolean cuc = Boolean.parseBoolean(request.getParameter("cc"));
//		boolean beets = Boolean.parseBoolean(request.getParameter("beets"));
//		boolean carrots = Boolean.parseBoolean(request.getParameter("carrots"));
//	}
}
//		
//セッションスコープからuserからuserNameを取り出す
//	HttpSession session = request.getSession();
//	User user = (User)session.getAttribute("user");
//	String userName =user.getUserName();

//Mutterクラスのオブジェクトを作成
//userNameとmutter(+投稿日時)をMutterオブジェクトに格納
//　→　Mutterオブジェクトの完成

//MutterオブジェクトをDBに保存

//保存に成功/失敗　→　MainControllerにフォワード

//入力値の確認
//	if(text != null && text.length() != 0) {

//投稿された内容をMutterに格納して投稿リストに追加
//		Menu menu = new Menu();
//		menu.setMenuName(menuName);
//		menu.setPrice(price);
//		menu.setDep(dep);
//		menu.setMeat(meat);
//		menu.setCheese(cheese);
//		menu.setCc(cc);
//		menu.setTomato(tomato);
//		menu.setEgg(egg);
//		menu.setRedOni(redOni);
//		menu.setSpinatch(spinatch);
//		menu.setLettuce(lettuce);
//		menu.setGreenpp(greenpp);
//		menu.setPickles(pickles);
//		menu.setCuc(cuc);
//		menu.setBeets(beets);
//		menu.setCarrots(carrots);
//		
//Mutterインスタンスをデータベースに保存
//		MenuService menuService = new MenuService();
//		menuService.PostMenuService(menu);

//	}else {
//		HttpSession session1 = request.getSession();
//		session1.setAttribute("error", "どれか必ず選択してください");
//	}
//	BoardControllerにリダイレクト
//	response.sendRedirect("/loginApp/Main");
//}
//	
//}
