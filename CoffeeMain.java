package coffeeShop;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CoffeeMain 
	{
	
		public static void main(String[] args) 
			{
				Scanner input = new Scanner(System.in);
				CoffeeShop cshop = new CoffeeShop("Sweet Moment");
				CoffeeShop.Front front = cshop.new Front();
				CoffeeShop.Back back = cshop.new Back();
				
				String again;
				do
					{
						front.welcome(cshop);
						
						int orderChoice = 0;
						while (orderChoice<1 || orderChoice>6) 
							{
								front.showMenu();
									try 
										{
											int choice = input.nextInt();
											input.nextLine();
											orderChoice = choice;
										}// try catching mismatch input
									catch(InputMismatchException e) 
										{
											back.inputMM();
											input.nextLine();
										}// catch exception
									if (orderChoice<1 || orderChoice>6) 
										{
											back.wrongChoice();
										}// if less than 1 or bigger than 4
									else {}
							}// while incorrect coffee type, loop
						int qty = 0;
						while (qty<1) 
							{
								front.askAmount(orderChoice);
								try 
									{
										qty = input.nextInt();
										input.nextLine();
									}// try catching mismatch input
								catch(InputMismatchException e) 
									{
										back.inputMM();
										input.nextLine();
									}// catch exception
								if (qty<1) 
									{
										back.zeroCup(orderChoice);
									}// if less than 1
								else {}
							}// while quantity less than 0, loop
						
						back.createOrder(orderChoice, qty);
						front.showOrder();
						front.followUp();
						again = input.nextLine();
					}// do loop to ask for a follower up order
				
				while(again.equalsIgnoreCase("yes"));
					int totalPrice = back.calculatePrice();
					front.showCost(totalPrice);
					front.bye();
					
					input.close();
			}// main method 
	}// main class