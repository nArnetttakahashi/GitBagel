package service;

import java.util.ArrayList;
import java.util.List;

import dao.VeggieDAO;
import domain.Veggie;
import dto.VeggieDTO;

public class VeggieService {
	//DAOの投稿メソッドを実行するためのメソッド
	public boolean PostVeggieMenuService(Veggie veggie) {
		//domainからDTOに値を格納
		VeggieDTO veggieDTO = new VeggieDTO();
		veggieDTO.setMenuName(veggie.getMenuName());
		veggieDTO.setPrice(veggie.getPrice());
		veggieDTO.setDep(veggie.getDep());
		veggieDTO.setMeat(veggie.getMeat());
		veggieDTO.setCheese(veggie.getCheese());
		veggieDTO.setCc(veggie.getCc());
		veggieDTO.setTomato(veggie.getTomato());
		veggieDTO.setEgg(veggie.getEgg());
		veggieDTO.setRedOni(veggie.getRedOni());
		veggieDTO.setSpinatch(veggie.getSpinatch());
		veggieDTO.setLettuce(veggie.getLettuce());
		veggieDTO.setGreenpp(veggie.getGreenpp());
		veggieDTO.setPickles(veggie.getPickles());
		veggieDTO.setCuc(veggie.getCuc());
		veggieDTO.setBeets(veggie.getBeets());
		veggieDTO.setCarrots(veggie.getCarrots());

		//DBに登録
		VeggieDAO veggieDAO = new VeggieDAO();
		
		boolean result = veggieDAO.create(veggieDTO);
		return result;
	}

	//全件取得メソッドを実行するためのメソッド
	public List<Veggie> GetVeggieListService() {
		VeggieDAO veggieDAO = new VeggieDAO();
		List<VeggieDTO> veggieDTOList = veggieDAO.findAll();

		//メニュー内容をDTOからDomainに格納、ArrayListに格納
		List<Veggie> veggieList = new ArrayList<>();
		for (VeggieDTO veggieDTO : veggieDTOList) {
		
			Veggie veggie = new Veggie(
					veggieDTO.getMenuName(),
					veggieDTO.getPrice(),
					veggieDTO.getDep(),
					veggieDTO.getMeat(),
					veggieDTO.getCheese(),
					veggieDTO.getCc(),
					veggieDTO.getTomato(),
					veggieDTO.getEgg(),
					veggieDTO.getRedOni(),
					veggieDTO.getSpinatch(),
					veggieDTO.getLettuce(),
					veggieDTO.getGreenpp(),
					veggieDTO.getPickles(),
					veggieDTO.getCuc(),
					veggieDTO.getBeets(),
					veggieDTO.getCarrots());
			veggieList.add(veggie);
		}
		return veggieList;
	}


}
