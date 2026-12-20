package domain;

import java.io.Serializable;

public class Menu implements Serializable {
	private String menuName;
	private double price;
////	private String dep;
////	private String meat;
////	private String cheese;
////	private String cc;
////	private boolean tomato;
////	private String stringTomato;
////	private boolean egg;
////	private String stringEgg;
////	private boolean redOni;
////	private String stringRedOni;
////	private boolean spinatch;
////	private String stringSpinatch;
////	private boolean lettuce;
////	private String stringLettuce;
////	private boolean greenpp;
////	private String stringGreenPp;
////	private boolean pickles;
////	private String stringPickles;
////	private boolean cuc;
////	private String stringCuc;
////	private boolean beets;
////	private String stringBeets;
////	private boolean carrots;
//	private String stringCarrots;

	
	//引数・戻り値なしのコンストラクタ
	public Menu() {};
	
	//全ての値を一括で入力するコンストラクタ
	public Menu(String menuName, double price) {
		this.menuName = menuName;
		this.price = price;
//		this.dep = dep;
//		this.meat = meat;
//		this.cheese = cheese;
//		this.cc = cc;
//		this.tomato = tomato;
//        if (tomato) {
//            this.stringTomato= "Tomato";
//        }
//		this.egg = egg;
//        if (egg) {
//            this.stringEgg= "Egg";
//        }
//		this.redOni = redOni;
//		if (redOni) {
//            this.stringRedOni= "Red Onion";
//        }
//		this.spinatch = spinatch;
//		if (spinatch) {
//            this.stringSpinatch= "Spinatch";
//        }
//		this.lettuce = lettuce;
//		if (lettuce) {
//            this.stringLettuce= "Lettuce";
//        }
//		this.greenpp = greenpp;
//		if (greenpp) {
//            this.stringGreenPp= "Green Pepper";
//        }
//		this.pickles = pickles;
//		if (pickles) {
//            this.stringPickles= "Pickles";
//        }
//		this.cuc = cuc;
//		if (cuc) {
//            this.stringCuc= "Cucumber";
//        }
//		this.beets = beets;
//		if (beets) {
//            this.stringBeets= "Beets";
//        }
//		this.carrots = carrots;
//		if (carrots) {
//            this.stringCarrots= "Carrots";
//        }
	}
	
	//getter, setter

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	

}
