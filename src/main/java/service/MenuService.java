package service;

import java.util.ArrayList;
import java.util.List;

import dao.MenuDAO;
import domain.Menu;
import dto.MenuDTO;

public class MenuService {
	//DAOの投稿メソッドを実行するためのメソッド
	public boolean PostMenuService(Menu menu) {
		//domainからDTOに値を格納
		MenuDTO menuDTO = new MenuDTO();
		menuDTO.setMenuName(menu.getMenuName());
		menuDTO.setPrice(menu.getPrice());
//		menuDTO.setDep(menu.getDep());
//		menuDTO.setMeat(menu.getMeat());
//		menuDTO.setCheese(menu.getCheese());
//		menuDTO.setCc(menu.getCc());
//		menuDTO.setTomato(menu.getTomato());
//		menuDTO.setEgg(menu.getEgg());
//		menuDTO.setRedOni(menu.getRedOni());
//		menuDTO.setSpinatch(menu.getSpinatch());
//		menuDTO.setLettuce(menu.getLettuce());
//		menuDTO.setGreenpp(menu.getGreenpp());
//		menuDTO.setPickles(menu.getPickles());
//		menuDTO.setCuc(menu.getCuc());
//		menuDTO.setBeets(menu.getBeets());
//		menuDTO.setCarrots(menu.getCarrots());

		//DBに登録
		MenuDAO dao = new MenuDAO();
		
		boolean result = dao.create(menuDTO);
		return result;
	}

	//全件取得メソッドを実行するためのメソッド
	public List<Menu> GetMenuListService() {
		MenuDAO dao = new MenuDAO();
		List<MenuDTO> menuDTOList = dao.findAll();

		//メニュー内容をDTOからDomainに格納、ArrayListに格納
		List<Menu> menuList = new ArrayList<>();
		for (MenuDTO menuDTO : menuDTOList) {
		
			Menu menu = new Menu(
					menuDTO.getMenuName(),
					menuDTO.getPrice());
//					menuDTO.getDep(),
//					menuDTO.getMeat(),
//					menuDTO.getCheese(),
//					menuDTO.getCc(),
//					menuDTO.getTomato(),
//					menuDTO.getEgg(),
//					menuDTO.getRedOni(),
//					menuDTO.getSpinatch(),
//					menuDTO.getLettuce(),
//					menuDTO.getGreenpp(),
//					menuDTO.getPickles(),
//					menuDTO.getCuc(),
//					menuDTO.getBeets(),
//					menuDTO.getCarrots());
			menuList.add(menu);
		}
		return menuList;
	}
	
	//引数をもとにuserDTOインスタンスを返す
	//一致するメニューを探して、テーブルになければNULLを返す
//	public Menu execute(String meat, String cheese, String cc, 
//			boolean tomato,boolean egg,	boolean redOni, boolean spinatch,
//			boolean lettuce, boolean greenpp, boolean pickles, boolean cuc,
//			boolean beets, boolean carrots) {
////		MenuDAO dao = new MenuDAO();
//		
//		
//		Menu menu = null;
//
//		return menu;
//	}

}
