package dto;

public class MenuDTO {
	private String menuName;
	private double price;
//	private String dep;
//	private String meat;
//	private String cheese;
//	private String cc;
//	private boolean tomato;
//	private String stringTomato;
//	private boolean egg;
//	private String stringEgg;
//	private boolean redOni;
//	private String stringRedOni;
//	private boolean spinatch;
//	private String stringSpinatch;
//	private boolean lettuce;
//	private String stringLettuce;
//	private boolean greenpp;
//	private String stringGreenPp;
//	private boolean pickles;
//	private String stringPickles;
//	private boolean cuc;
//	private String stringCuc;
//	private boolean beets;
//	private String stringBeets;
//	private boolean carrots;
//	private String stringCarrots;
	
	//引数・戻り値なしのコンストラクタ
	public MenuDTO() {};
	
	//全ての値を一括で入力するコンストラクタ
	public MenuDTO(String menuName, double price) {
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

//	public String getStringEgg() {
//		return stringEgg;
//	}
//
//	public void setStringEgg(String stringEgg) {
//		this.stringEgg = stringEgg;
//	}
//
//	public String getStringRedOni() {
//		return stringRedOni;
//	}
//
//	public void setStringRedOni(String stringRedOni) {
//		this.stringRedOni = stringRedOni;
//	}
//
//	public String getStringSpinatch() {
//		return stringSpinatch;
//	}
//
//	public void setStringSpinatch(String stringSpinatch) {
//		this.stringSpinatch = stringSpinatch;
//	}
//
//	public String getStringLettuce() {
//		return stringLettuce;
//	}
//
//	public void setStringLettuce(String stringLettuce) {
//		this.stringLettuce = stringLettuce;
//	}
//
//	public String getStringGreenPp() {
//		return stringGreenPp;
//	}
//
//	public void setStringGreenPp(String stringGreenPp) {
//		this.stringGreenPp = stringGreenPp;
//	}
//
//	public String getStringPickles() {
//		return stringPickles;
//	}
//
//	public void setStringPickles(String stringPickles) {
//		this.stringPickles = stringPickles;
//	}
//
//	public String getStringCuc() {
//		return stringCuc;
//	}
//
//	public void setStringCuc(String stringCuc) {
//		this.stringCuc = stringCuc;
//	}
//
//	public String getStringBeets() {
//		return stringBeets;
//	}
//
//	public void setStringBeets(String stringBeets) {
//		this.stringBeets = stringBeets;
//	}
//
//	public String getStringCarrots() {
//		return stringCarrots;
//	}
//
//	public void setStringCarrots(String stringCarrots) {
//		this.stringCarrots = stringCarrots;
//	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

//	public String getDep() {
//		return dep;
//	}
//
//	public void setDep(String dep) {
//		this.dep = dep;
//	}
//
//	public String getMeat() {
//		return meat;
//	}
//
//	public void setMeat(String meat) {
//		this.meat = meat;
//	}
//
//	public String getCheese() {
//		return cheese;
//	}
//
//	public void setCheese(String cheese) {
//		this.cheese = cheese;
//	}
//
//	public String getCc() {
//		return cc;
//	}
//
//	public void setCc(String cc) {
//		this.cc = cc;
//	}
//
//	public boolean getTomato() {
//		return tomato;
//	}
//
//	public void setTomato(boolean tomato) {
//		this.tomato = tomato;
//	}
//
//	public String getStringTomato() {
//		return stringTomato;
//	}
//
//	public void setStringTomato(String stringTomato) {
//		this.stringTomato = stringTomato;
//	}
//
//	public boolean getEgg() {
//		return egg;
//	}
//
//	public void setEgg(boolean egg) {
//		this.egg = egg;
//	}
//
//	public boolean getRedOni() {
//		return redOni;
//	}
//
//	public void setRedOni(boolean redOni) {
//		this.redOni = redOni;
//	}
//
//	public boolean getSpinatch() {
//		return spinatch;
//	}
//
//	public void setSpinatch(boolean spinatch) {
//		this.spinatch = spinatch;
//	}
//
//	public boolean getLettuce() {
//		return lettuce;
//	}
//
//	public void setLettuce(boolean lettuce) {
//		this.lettuce = lettuce;
//	}
//
//	public boolean getGreenpp() {
//		return greenpp;
//	}
//
//	public void setGreenpp(boolean greenpp) {
//		this.greenpp = greenpp;
//	}
//
//	public boolean getPickles() {
//		return pickles;
//	}
//
//	public void setPickles(boolean pickles) {
//		this.pickles = pickles;
//	}
//
//	public boolean getCuc() {
//		return cuc;
//	}
//
//	public void setCuc(boolean cuc) {
//		this.cuc = cuc;
//	}
//
//	public boolean getBeets() {
//		return beets;
//	}
//
//	public void setBeets(boolean beets) {
//		this.beets = beets;
//	}
//
//	public boolean getCarrots() {
//		return carrots;
//	}
//
//	public void setCarrots(boolean carrots) {
//		this.carrots = carrots;
//	}
	

}
