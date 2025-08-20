package com.cgn.atmapp.operations;

import java.util.*;

public class Admin 
{
	static int admin_pin=1234;
	static Account[] acc=new Account[100];
	String accno="SBI100";
	static int count=0;
	Scanner sc=new Scanner(System.in);
	
	public void AccountCreation()
	{
		System.out.println(" ");
		System.out.print("Enter Username: ");
		String username =sc.next();
		System.out.print("Enter location: ");
		String location=sc.next();
		System.out.print("Create pin: ");
		String pin =sc.next();
		System.out.print("Enter Amount to Deposit: ");
		double balance=sc.nextDouble();
		
		accno=accno+(count+1);
		Account acc1 = new Account(username,location,accno,pin,balance);
		acc[count++]=acc1;
	
	}
	
	public void viewAllAccount()
	{
		System.out.println(" ");
		if(count!=0)
		{
			for(int i=0; i<count; i++)
			{
				System.out.println(acc[i]);
				System.out.println("\n"+"\n");				
			}
			System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Displayed All Accounts! ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
		}
		else
		{
	        System.out.println(ConsoleColors.YELLOW + "\n"+"---------------*** No Accounts Found! ***-----------------"+"\n"+ ConsoleColors.RESET);
		}
	}
	
	
	public void deleteAccount() throws Invalid
	{
		if(count!=0)
		{
			System.out.print("\n"+"Enter a account number: ");
			String str=sc.next();
			boolean found=true;
			for(int i=0; i<count; i++)
			{
				if(acc[i].getAccountNumber().equals(str))
				{
					acc[i]=acc[count-1];
					acc[count-1]=null;
					count--;
					found=false;
				}
			}
			if(found) 
			{
				System.out.println("\n"+"account not found"+"\n");
			}
			else
			{
		        System.out.println(ConsoleColors.RED + "\n"+"-------------*** Accounts Successfully Deleted! ***-------------" +"\n" + ConsoleColors.RESET);
			}
		}
		else
		{
			System.out.println();
	        throw new Invalid(ConsoleColors.YELLOW +"No Accounts Found!"+ ConsoleColors.RESET);
		}
		
	}
	
	
	public void Admin_operations()
	{
		
                int j=3;
                while(j>0) 
                {
	                System.out.print("\n"+"Enter admin pin: ");
	  				int a=sc.nextInt();
					boolean value=true;
					System.out.println();
					
				if(admin_pin==a)
				{   j=0;
		        	System.out.println(ConsoleColors.BLUE +"\n"+"-----------*** Admin Login Successfull! ***-----------"+"\n"+ ConsoleColors.RESET);
					System.out.println( );
					while(value)
					{
						System.out.println("1) Create Account   [1]");
						System.out.println("2) View Account     [2]");
						System.out.println("3) Delete Account   [3]");
						System.out.println("4) Exit             [4]");
						System.out.print("\n"+"Choose the above Options and select a number to process operations: ");
						int b=sc.nextInt();
						switch(b)
						{
						case 1:
							System.out.println();
							System.out.print("Enter the number of accounts to be created: ");
							int rep=sc.nextInt();
							for(int i=0; i<rep; i++)
							{
							AccountCreation();
							System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Account Created Successfully! ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
							}
							break;
						case 2:
							viewAllAccount();
							break;
						case 3:
							try
							{
							deleteAccount();
							}
							catch(Invalid e)
							{
								e.printStackTrace();
							}
							finally
							{
								
							}
							
							break;
						case 4:
							value=false;
							System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Exited From Admin! ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
							break;
						default:
					        System.out.println(ConsoleColors.YELLOW + "\n"+"---------------*** Warning: Invalid input! ***-----------------" + ConsoleColors.RESET);
							break;
						}
					}
					
				}
				else if(j>1)
				{
					System.out.println("\n"+"Incorrect pin you have only"+" "+(j-1)+" "+"chances"+"\n");
					j--;
				}
				else 
				{
			        System.out.println(ConsoleColors.YELLOW + "\n"+"---------------*** Please try again after some time! ***-----------------"+ ConsoleColors.RESET);
					j=0;
				}
				
		}
				
		
	}
}
