package service;

import java.util.ArrayList;
import java.util.List;

import dao.MeatDAO;
import domain.Meat;
import dto.MeatDTO;

public class MeatService {
	//DAOの投稿メソッドを実行するためのメソッド
	public boolean PostMeatMenuService(Meat meat) {
		//domainからDTOに値を格納
		MeatDTO meatDTO = new MeatDTO();
		meatDTO.setMenuName(meat.getMenuName());
		meatDTO.setPrice(meat.getPrice());
		meatDTO.setDep(meat.getDep());
		meatDTO.setMeat(meat.getMeat());
		meatDTO.setCheese(meat.getCheese());
		meatDTO.setCc(meat.getCc());
		meatDTO.setTomato(meat.getTomato());
		meatDTO.setEgg(meat.getEgg());
		meatDTO.setRedOni(meat.getRedOni());
		meatDTO.setSpinatch(meat.getSpinatch());
		meatDTO.setLettuce(meat.getLettuce());
		meatDTO.setGreenpp(meat.getGreenpp());
		meatDTO.setPickles(meat.getPickles());
		meatDTO.setCuc(meat.getCuc());
		meatDTO.setBeets(meat.getBeets());
		meatDTO.setCarrots(meat.getCarrots());
		
		//DBに登録
		MeatDAO meatDAO = new MeatDAO();
		
		boolean result = meatDAO.create(meatDTO);
		return result;
	}

	//全件取得メソッドを実行するためのメソッド
	public List<Meat> GetMeatListService() {
		MeatDAO meatDAO = new MeatDAO();
		List<MeatDTO> meatDTOList = meatDAO.findAll();

		//メニュー内容をDTOからDomainに格納、ArrayListに格納
		List<Meat> meatList = new ArrayList<>();
		for (MeatDTO meatDTO : meatDTOList) {
		
			Meat meat = new Meat(
					meatDTO.getMenuName(),
					meatDTO.getPrice(),
					meatDTO.getDep(),
					meatDTO.getMeat(),
					meatDTO.getCheese(),
					meatDTO.getCc(),
					meatDTO.getTomato(),
					meatDTO.getEgg(),
					meatDTO.getRedOni(),
					meatDTO.getSpinatch(),
					meatDTO.getLettuce(),
					meatDTO.getGreenpp(),
					meatDTO.getPickles(),
					meatDTO.getCuc(),
					meatDTO.getBeets(),
					meatDTO.getCarrots());
			meatList.add(meat);
		}
		return meatList;
	}
}
