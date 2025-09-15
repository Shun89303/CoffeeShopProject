package coffeeShop;

public class CoffeeShop 
	{
		String name;
		Coffee orderCof[] = new Coffee[10];
		Cake orderCake[] = new Cake[10];
		int totalOrderCof = 0;
		int totalOrderCake = 0;
		
		CoffeeShop(String name) 
			{
				this.name = name;
			}//Constructor
		
		public class Front 
			{
				void welcome(CoffeeShop cs) 
					{
						System.out.println("=====Welcome To "+cs.name+"=====");
						System.out.println("\n-----\n");
					}//welcome to coffee shop
				
				void showMenu() 
					{
						System.out.println("Available Coffees are as follows: \n");
						System.out.println("1. Espresso (2,000 MMK)\n2. Latte (2,500 MMK)\n3. Cappuccino (3,000 MMK)\n4. Americano (2,200 MMK)");
						System.out.println("\n-----\n");
						
						System.out.println("Available Cakes are as follows: \n");
						System.out.println("5. Strawberry (5,000 MMK)\n6. Chocolate (6,500 MMK)");
						System.out.println("\n-----\n");
						
						System.out.println("Choose an option you want: (1/2/3/4/5/6)");
						System.out.println("\n-----\n");
					}//show menu
				
				void askAmount(int choice) 
					{
						if (choice==1 || choice==2 || choice==3 || choice==4) 
							{
								System.out.println("How Many Cups Would You Like To Order?");
								System.out.println("\n-----\n");
							}// if choice is coffee
						
						else if (choice==5 || choice==6) 
							{
								System.out.println("How Many Cakes Would You Like To Order?");
								System.out.println("\n-----\n");
							}//if choice is cake
						
						else {}
						
					}// ask order amount
				
				void showOrder() 
					{
						if (totalOrderCof>0 && totalOrderCake<1) 
							{
								System.out.println("Total Order: "+totalOrderCof+"\n");
								System.out.println("===Order List===\n");
									for (int i=0; i<totalOrderCof; i++) 
										{
											System.out.println("->"+(i+1)+". "+orderCof[i].type+"("+orderCof[i].price+")"+" QTY: "+orderCof[i].qty+"\n");
										}// for loop to print out coffees from order array
								System.out.println("\n-----\n");
							}// if order is coffee
						
						else if (totalOrderCake>0 && totalOrderCof<1) 
							{
								System.out.println("Total Order: "+totalOrderCake+"\n");
								System.out.println("===Order List===\n");
									for (int i=0; i<totalOrderCake; i++) 
										{
											System.out.println("->"+(i+1)+". "+orderCake[i].type+"("+orderCake[i].price+")"+" QTY: "+orderCake[i].qty+"\n");
										}// for loop to print out cakes from order array
								System.out.println("\n-----\n");
							}// if order is cake
						
						else if (totalOrderCof>0 && totalOrderCake>0) 
							{
								System.out.println("Total Coffee Order: "+totalOrderCof+"\n");
								System.out.println("===Order List===\n");
									for (int i=0; i<totalOrderCof; i++) 
										{
											System.out.println("->"+(i+1)+". "+orderCof[i].type+"("+orderCof[i].price+")"+" QTY: "+orderCof[i].qty+"\n");
										}// for loop to print out coffees from order array
								System.out.println("\n-----\n");
								
								System.out.println("Total Cake Order: "+totalOrderCake+"\n");
								System.out.println("===Order List===\n");
									for (int i=0; i<totalOrderCake; i++) 
										{
											System.out.println("->"+(i+1)+". "+orderCake[i].type+"("+orderCake[i].price+")"+" QTY: "+orderCake[i].qty+"\n");
										}// for loop to print out cakes from order array
								System.out.println("\n-----\n");
								
							}// if order is coffee + cake
						
						else {}
						
					}//show order receipt
				
				void followUp() 
					{
						System.out.println("Would You Like To Order Anything else?\n(yes/no)");
						System.out.println("\n-----\n");
					}// ask again
				
				void showCost(int totalPrice) 
					{
						System.out.println("Total Cost: "+totalPrice+" MMK");
						System.out.println("\n-----\n");
					}//show total cost
				
				void bye() 
					{
						System.out.println("Thank You For Buying At Sweet Moment.");
						System.out.println("Feel Free To Visit Again.");
						System.out.println("\n-----\n");
					}//the end message
			}// front end inner class
		
		public class Back 
			{
			
				void createOrder(int cc, int qty) 
					{
						switch (cc) 
							{
								case 1: orderCof[totalOrderCof++] = new Coffee(Type.Espresso, Type.Espresso.price, qty); break;
								case 2: orderCof[totalOrderCof++] = new Coffee(Type.Latte, Type.Latte.price, qty); break;
								case 3: orderCof[totalOrderCof++] = new Coffee(Type.Cappuccino, Type.Cappuccino.price, qty); break;
								case 4: orderCof[totalOrderCof++] = new Coffee(Type.Americano, Type.Americano.price, qty); break;
								case 5: orderCake[totalOrderCake++] = new Cake(Type.Strawberry, Type.Strawberry.price, qty); break;
								case 6: orderCake[totalOrderCake++] = new Cake(Type.Chocolate, Type.Chocolate.price, qty); break;
								default: 
							}// switch to check order type
					}// create order
			
				int calculatePrice() 
					{	
						int totalPrice = 0;
						if (totalOrderCof>0 && totalOrderCake<1) 
							{
								for (int i=0; i<totalOrderCof; i++) 
									{
										int price = orderCof[i].price * orderCof[i].qty;
										totalPrice += price;
									}// for loop to print out coffees from order array
							}// if order is coffee
						
						else if (totalOrderCake>0 && totalOrderCof<1) 
							{
								for (int i=0; i<totalOrderCake; i++) 
									{
										int price = orderCake[i].price * orderCake[i].qty;
										totalPrice += price;
									}// for loop to print out coffees from order array
							}// if order is cake
						
						else if (totalOrderCof>0 && totalOrderCake>0) 
							{
								for (int i=0; i<totalOrderCof; i++) 
									{
										int price = orderCof[i].price * orderCof[i].qty;
										totalPrice += price;
									}// for loop to print out coffees from order array
								
								for (int i=0; i<totalOrderCake; i++) 
									{
										int price = orderCake[i].price * orderCake[i].qty;
										totalPrice += price;
									}// for loop to print out coffees from order array
							}// if order is coffee + cake
						
						else {}
						
						return totalPrice;
					}//calculate total price
				
				void wrongChoice() 
					{
						System.out.println("Invalid Option. Enter (1/2/3/4/5/6)\nTry Again.");
						System.out.println("\n-----\n");
					}// wrong order choice
				
				void inputMM() 
					{
						System.out.println("Unacceptable Input. Enter a number.");
						System.out.println("\n-----\n");
					}// input mismatch explain
				
				void zeroCup(int choice) 
					{
					 	if (choice==1 || choice==2 || choice==3 || choice==4) 
						 	{
						 		System.out.println("Enter at least 1 cup.");
								System.out.println("\n-----\n");
						 	}// if 0 coffee
					 	
					 	else if (choice==5 || choice==6) 
						 	{
						 		System.out.println("Enter at least 1 cake.");
								System.out.println("\n-----\n");
						 	}// if 0 cake
					 	
					 	else {}
						
					}// if order amount less than 1
			}// back end inner class
	}