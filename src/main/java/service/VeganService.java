package service;

import java.util.ArrayList;
import java.util.List;

import dao.VeganDAO;
import domain.Vegan;
import dto.VeganDTO;

public class VeganService {
	//DAOの投稿メソッドを実行するためのメソッド
	public boolean PostVeganMenuService(Vegan vegan) {
		//domainからDTOに値を格納
		VeganDTO veganDTO = new VeganDTO();
		veganDTO.setMenuName(vegan.getMenuName());
		veganDTO.setPrice(vegan.getPrice());
		veganDTO.setDep(vegan.getDep());
		veganDTO.setMeat(vegan.getMeat());
		veganDTO.setCheese(vegan.getCheese());
		veganDTO.setCc(vegan.getCc());
		veganDTO.setTomato(vegan.getTomato());
		veganDTO.setEgg(vegan.getEgg());
		veganDTO.setRedOni(vegan.getRedOni());
		veganDTO.setSpinatch(vegan.getSpinatch());
		veganDTO.setLettuce(vegan.getLettuce());
		veganDTO.setGreenpp(vegan.getGreenpp());
		veganDTO.setPickles(vegan.getPickles());
		veganDTO.setCuc(vegan.getCuc());
		veganDTO.setBeets(vegan.getBeets());
		veganDTO.setCarrots(vegan.getCarrots());

		//DBに登録
		VeganDAO veganDAO = new VeganDAO();
		
		boolean result = veganDAO.create(veganDTO);
		return result;
	}

	//全件取得メソッドを実行するためのメソッド
	public List<Vegan> GetVeganListService() {
		VeganDAO veganDAO = new VeganDAO();
		List<VeganDTO> veganDTOList = veganDAO.findAll();

		//メニュー内容をDTOからDomainに格納、ArrayListに格納
		List<Vegan> veganList = new ArrayList<>();
		for (VeganDTO veganDTO : veganDTOList) {
		
			Vegan vegan = new Vegan(
					veganDTO.getMenuName(),
					veganDTO.getPrice(),
					veganDTO.getDep(),
					veganDTO.getMeat(),
					veganDTO.getCheese(),
					veganDTO.getCc(),
					veganDTO.getTomato(),
					veganDTO.getEgg(),
					veganDTO.getRedOni(),
					veganDTO.getSpinatch(),
					veganDTO.getLettuce(),
					veganDTO.getGreenpp(),
					veganDTO.getPickles(),
					veganDTO.getCuc(),
					veganDTO.getBeets(),
					veganDTO.getCarrots());
			veganList.add(vegan);
		}
		return veganList;
	}
}
