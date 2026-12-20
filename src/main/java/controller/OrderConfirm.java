package controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/OrderConfirm")
public class OrderConfirm extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		String selectedMenu = request.getParameter("selectedMenu");
		request.setAttribute("selectedMenu", selectedMenu);
		String selectedPrice = request.getParameter("selectedPrice");
		request.setAttribute("selectedPrice", selectedPrice);

		//BYO.jspで選択された注文を受け取る
		//オーダー完了画面にフォワード		
		String[] selectedVeggies = request.getParameterValues("veggie");
		String[] selectedMeats = request.getParameterValues("meat");
		String[] selectedCheeses = request.getParameterValues("cheese");
		String[] selectedOthers = request.getParameterValues("others");

		//項目未選択の場合のエラー表示の実装

		if (selectedVeggies == null && selectedMeats == null && selectedCheeses == null && selectedOthers == null && selectedMenu == null) {
			System.out.println("エラーメッセージ発動！");
			request.setAttribute("errorMessage", "項目を選択してください");
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/main.jsp");
			dispatcher.forward(request, response);
			return;
		}

		if (selectedVeggies == null) {
			selectedVeggies = new String[0];
		}
		if (selectedMeats == null) {
			selectedMeats = new String[0];
		}
		if (selectedCheeses == null) {
			selectedCheeses = new String[0];
		}
		if (selectedOthers == null) {
			selectedOthers = new String[0];
		}

		// nullチェックと長さ取得
		//カスタムオーダーの値段を決めるためだけのコード
		int veggieCount = (selectedVeggies != null) ? selectedVeggies.length : 0;
		int meatCount = (selectedMeats != null) ? selectedMeats.length : 0;
		int cheeseCount = (selectedCheeses != null) ? selectedCheeses.length : 0;
		int othersCount = (selectedOthers != null) ? selectedOthers.length : 0;
		int price = 0;
		if (veggieCount == 0 || veggieCount == 1) {
			price = 8;
		} else if (veggieCount == 2 || veggieCount == 3) {
			price = 10;
		} else if (veggieCount == 4 || veggieCount == 5) {
			price = 13;
		} else if (veggieCount >= 6) {
			price = 15;
		}

		if (meatCount > 0 || cheeseCount > 0) {
			price += ((meatCount * 2) + (cheeseCount * 2) + (othersCount * 2));
		}
		System.out.println("BYO price is CA$" + price);
		request.setAttribute("BYOprice", price);

		//おわり

		String ingredients = "";
		if (selectedVeggies != null) {
			for (String veggie : selectedVeggies) {
				ingredients += veggie + ", ";
			}
		}

		if (selectedMeats != null) {
			for (String meat : selectedMeats) {
				ingredients += meat += ", ";
			}
		}

		if (selectedCheeses != null) {
			for (String cheese : selectedCheeses) {
				ingredients += cheese += ", ";
			}
		}
		if (selectedOthers != null) {
			for (String other : selectedOthers) {
				ingredients += other += ", ";
			}
		}

		System.out.println(ingredients);

		// リクエスト属性に値を保存
		request.setAttribute("selectedVeggies", selectedVeggies);
		request.setAttribute("selectedMeats", selectedMeats);
		request.setAttribute("selectedCheeses", selectedCheeses);

		request.setAttribute("ingredients", ingredients);

		//各種オーダーへの確認処理完了

		//DBの情報と照合するために入れ替え作業。メニューの一致を確認するコードを作りたいよ
//		boolean tomato = false;
//		boolean egg = false;
//		boolean redOni = false;
//		boolean spinatch = false;
//		boolean lettuce = false;
//		boolean greenpp = false;
//		boolean pickles = false;
//		boolean cuc = false;
//		boolean beets = false;
//		boolean carrots = false;

		// 拡張for文で配列をループ
//		for (String veggie : selectedVeggies) {
//			if (veggie.equals("Tomato")) {
//				tomato = true;
//			}
//			if (veggie.equals("Red Onion")) {
//				redOni = true;
//			}
//			if (veggie.equals("Spinatch")) {
//				spinatch = true;
//			}
//			if (veggie.equals("Lettuce")) {
//				lettuce = true;
//			}
//			if (veggie.equals("Green Pepper")) {
//				greenpp = true;
//			}
//			if (veggie.equals("Pickles")) {
//				pickles = true;
//			}
//			if (veggie.equals("Cucumber")) {
//				cuc = true;
//			}
//			if (veggie.equals("Beets")) {
//				beets = true;
//			}
//			if (veggie.equals("Carrots")) {
//				carrots = true;
//			}
//		}
//		for (String other : selectedOthers) {
//			if (other.equals("Egg")) {
//				egg = true;
//			}
//		}
//
//		String meat = "";
//		if (selectedMeats != null) {
//			for (String meat2 : selectedMeats) {
//				meat += meat2;
//			}
//		}
//
//		String cheese = "";
//		if (selectedCheeses != null) {
//			for (String cheese2 : selectedCheeses) {
//				cheese += cheese2;
//			}
//		}
//		String cc = "";
//		if (selectedOthers != null) {
//			for (String cc2 : selectedOthers) {
//				if (cc2.equals("Plain Cream Cheese")) {
//					cc += cc2;
//				}
//				if (cc2.equals("Garlic Cream Cheese")) {
//					cc += cc2;
//				}
//				if (cc2.equals("Spinatch Redpepper CC")) {
//					cc += cc2;
//				}
//				if (cc2.equals("Hummus")) {
//					cc += cc2;
//				}
//				if (cc2.equals("Butter")) {
//					cc += cc2;
//				}
//			}
//		}


		//メニューCheck
//		MenuService checkService = new MenuService();
//		Menu menu = checkService.execute(meat, cheese, cc, tomato, egg, redOni, spinatch, lettuce, greenpp, pickles,
//				cuc, beets, carrots);
//		System.out.println("OrderControlleのmenu：" + menu);

		//変数menuをセッションスコープに格納
//		HttpSession session = request.getSession();
//		if (menu != null) {
//			session.setAttribute("menu", menu);
//		} else {
//			session.setAttribute("create", "新しいメニューのようです！新規登録してください！");
//		}
//
//		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/orderConfirm.jsp");
//		dispatcher.forward(request, response);
	}

}
