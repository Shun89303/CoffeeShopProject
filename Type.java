package coffeeShop;

public enum Type 
	{
		Espresso(2000), 
		Latte(2500), 
		Cappuccino(3000), 
		Americano(2200),
	
		Strawberry(5000),
		Chocolate(6500);
		
		int price;
		
		Type(int price) 
			{
				this.price = price;
			}// Type constructor
	
	}