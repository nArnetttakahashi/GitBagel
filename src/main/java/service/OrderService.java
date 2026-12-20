package service;

import java.util.ArrayList;
import java.util.List;

import dao.OrderDAO;
import domain.Order;
import dto.OrderDTO;

public class OrderService {
	//DAOの投稿メソッドを実行するためのメソッド
	public boolean PostOrderService(Order order) {
		//domainからDTOに値を格納し直す
		//orderNoはDBで自動採番のためDTOには格納しない
		OrderDTO orderDTO = new OrderDTO();
		orderDTO.setMenuName(order.getMenuName());
		orderDTO.setUserName(order.getUserName());
		orderDTO.setIngredients(order.getIngredients());
		orderDTO.setPrice(order.getPrice());
		orderDTO.setDateTime(order.getDateTime());
		
		//DBにオーダー内容を登録する
		OrderDAO dao = new OrderDAO();
		boolean result = dao.create(orderDTO);
		return result;
	}

	//全件取得メソッドを実行するためのメソッド
	public List<Order> GetOrderListService(){
		OrderDAO dao = new OrderDAO();
		List<OrderDTO> orderDTOList = dao.findAll();
		
		//オーダー内容をDTOからDomainに格納し、OrderクラスのArrayListに格納する
		List<Order> orderList = new ArrayList<>();
		for(OrderDTO orderDTO:orderDTOList) {
			Order order = new Order(
					orderDTO.getOrderNo(),
					orderDTO.getUserName(),
					orderDTO.getMenuName(),
					orderDTO.getIngredients(),
					orderDTO.getPrice(),
					orderDTO.getDateTime()
					);
			orderList.add(order);
		}
		return orderList;
	}
}
