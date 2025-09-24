import java.util.Scanner;
class swiggy_platform
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[]args) throws Exception
	{
		System.out.println("welcome to SWIGGY:");
		System.out.println("**************************");
		System.out.println("HOTELS/RESTAURENTS");
		System.out.println("1.JUNIOR KUPPANAA\n2.KONAAR MESS\n3.ANNAPOORNA");
		System.out.println("-------------------------------------------------");
		System.out.println("Select your Favourite Hotel:");
		int hotel_selection=sc.nextInt();
		System.out.println("processing.....");
		Thread.sleep(3000);
		switch (hotel_selection)
		{
		case 1->{
			System.out.println("Welcome to JUNIOR KUPPPANAA");
			System.out.println("********************************");
			System.out.println("MENU");
			System.out.println("--------------------------------");
			System.out.println("1.Mutton briyani\n2.Chicken briyani\n3.Prawn briyani");
			System.out.println("select food from the Menu:");
			int food=sc.nextInt();
			System.out.println("processing.........");
			Thread.sleep(3000);
			switch(food)
				{
					case 1->{
						System.out.println("You selected MUTTON BRIYANI");
						System.out.println("----------------------------");
						int price=380;
						System.out.println("Mutton Briyani price is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
				
		case 2->{
						System.out.println("You select CHICKEN BRIYANI");
						System.out.println("----------------------------");
						int price=280;
						System.out.println("Chicken Briyani price is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
		
		case 3->{
						System.out.println("You selected PRAWN BRIYANI");
						System.out.println("----------------------------");
						int price=480;
						System.out.println("Prawn Briyani price is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
		default->{
			System.out.println("there is no food on the CART");
		}
				}
		}
		case 2->{
			System.out.println("Welcome to KONAR MESS");
			System.out.println("********************************");
			System.out.println("MENU");
			System.out.println("--------------------------------");
			System.out.println("1.Fish Briyani\n2.Nalli thokku\n3.Kothu parotta");
			System.out.println("select food from the Menu:");
			int food=sc.nextInt();
			System.out.println("processing.........");
			Thread.sleep(3000);
			switch(food)
				{
					case 1->{
						System.out.println("You selected FISH BRIYANI");
						System.out.println("----------------------------");
						int price=345;
						System.out.println("Fish Briyani price is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
				
		case 2->{
						System.out.println("You select Nalli thokku");
						System.out.println("----------------------------");
						int price=250;
						System.out.println("Nalli thokku price is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
		
		case 3->{
						System.out.println("You selected Kothu parotta");
						System.out.println("----------------------------");
						int price=480;
						System.out.println("kothu parottaprice is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
		default->{
			System.out.println("there is no food on the CART");
		}
				}
		}
		case 3->{
			System.out.println("Welcome to ANNAPOORNA");
			System.out.println("********************************");
			System.out.println("MENU");
			System.out.println("--------------------------------");
			System.out.println("1.Veg meals\n2.Chappathi+gravy\n3.Mushroom Briyani");
			System.out.println("select food from the Menu:");
			int food=sc.nextInt();
			System.out.println("processing.........");
			Thread.sleep(3000);
			switch(food)
				{
					case 1->{
						System.out.println("You selected VEG MEALS");
						System.out.println("----------------------------");
						int price=190;
						System.out.println("Veg meals price is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
				
		case 2->{
						System.out.println("You select CHAPPATHI+GRAVY");
						System.out.println("----------------------------");
						int price=210;
						System.out.println("Chappathi+gravy price is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
		
		case 3->{
						System.out.println("You selected MUSHROOM BRIYANI");
						System.out.println("----------------------------");
						int price=280;
						System.out.println("Mushroom Briyani price is "+price);
						System.out.println("Enter the QUANTITY:");
						int qty=sc.nextInt();
						int bill=price*qty;
						System.out.println("Your total amount is"+bill);
						System.out.println("----------------------------------");
						System.out.println("1.pick my Order\n2.cancel my order");
						System.out.println("Select your opinion:");
						int order=sc.nextInt();
						System.out.println("processing.........");
						Thread.sleep(2000);
						if(order==1)
						{
							System.out.println("1.Gpay\n2.phonepe");
							System.out.println("select your Payment Method:");
							int payment=sc.nextInt();
							System.out.println("processing...........");
							Thread.sleep(3000);
							if(payment==1)
							{
								System.out.println("Gpay");
								System.out.println("-------------------");
								System.out.println("Enter your amount:");
								int user_amount=sc.nextInt();
								if(user_amount==bill)
								{
									int sys_otp=(int)(Math.random()*90000+90000);
									System.out.println("processing.............");
									Thread.sleep(2000);
									System.out.println("Generated OTP:"+sys_otp);
									System.out.println("--------------------------");
									System.out.print("Enter OTP:");
									int otp=sc.nextInt();
									if(otp==sys_otp)
									{
										System.out.println("YOUR ORDER IS PLACED");
									}
									else{
										System.out.println("OTP is wrong");
										System.out.println("***********************");
										System.out.println("Order CANCELLED");
									}
								}
								else if(user_amount!=bill)
								{
									System.out.println("Amount is INVALID");
									System.out.println("Order is CANCELLED");
								}
							}
							else{
								System.out.println("INVALID");
							}
						}
						else if (order==2)
						{
							System.out.println("I cancel my Order");
						}
						else{
								System.out.println("Invalid Selection");
						}
					}
		default->{
			System.out.println("there is no food on the CART");24-09-2025
		}
				}
		}
		}
	}
}