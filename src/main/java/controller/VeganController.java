package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import domain.Vegan;
import service.VeganService;

@WebServlet("/Vegan")
public class VeganController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		VeganService veganService = new VeganService();
		List<Vegan> veganList = veganService.GetVeganListService();
		request.setAttribute("veganList", veganList);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/vegan.jsp");
		dispatcher.forward(request, response);

	}

}
