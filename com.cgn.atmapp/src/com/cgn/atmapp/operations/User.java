package com.cgn.atmapp.operations;

import java.util.*;

public class User
{
	Scanner sc=new Scanner (System.in);
	
	Account ac;
	
	public boolean userLogin(Account arr[],String acno,String pin) 
	{
		for(int i=0;i<Admin.count;i++) 
		{
			if(arr[i].getAccountNumber().equals(acno)&&arr[i].getPin().equals(pin)) 
			{
				ac=arr[i];
				return true;
			}
		}
		return false;
	}
	
	public void withDraw() throws Invalid
	{
		System.out.print("\n"+"Enter the amount to withdraw: ");
		double n=sc.nextDouble();
		
		if(n<ac.getBalance() && n%100==0)
		{
			double bal=ac.getBalance()-n;
			ac.setBalance(bal);
			System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"-------------*** Transaction successful! ***-------------"+"\n"+"\n" + ConsoleColors.RESET);
		}
		else
		{
			throw new Invalid("Insufficient Balance (or) Enter amount that multiples of hundred");
		}
	  	
	}
	
	public void Deposit() throws Invalid
	{
		System.out.print("\n"+"Enter the amount to deposit: ");
		double n1=sc.nextDouble();
		if(n1>=100)
		{
		double dep=ac.getBalance()+n1;
		ac.setBalance(dep);
		}
		else
		{
			throw new Invalid("Enter amount greater than 100");
		}
			
	}
	
	
	
	public void checkBalance()
	{
        System.out.print(ConsoleColors.BLUE +"\n"+"\n"+ "Available Balance: "+"\n" + ConsoleColors.RESET+ac.getBalance());
	}
	
	
	
	
	public void userOperations()
	{
		System.out.print("\n"+"Enter Account number: ");
		String acno=sc.next();
		System.out.print("\n"+"Enter Pin: ");
		String pin=sc.next();
		System.out.println();
		
		boolean found=userLogin(Admin.acc,acno,pin);
		if(found)
		{
        	System.out.println(ConsoleColors.BLUE +"\n"+"-----------*** User Login Successfull! ***-----------"+"\n"+ ConsoleColors.RESET);
			boolean value=true;
			while(value)
			{
				System.out.println();
				System.out.println("1) Withdraw Money    [1]"+"\n2) Deposit Money     [2]"+"\n3) Check Balance     [3]"+"\n4) Exit              [4]");
				System.out.println();
				System.out.print("Choose the above Options and select a number to process operations: ");
				int n=sc.nextInt();
				
				switch(n)
				{
					case 1:
						try 
						{
						withDraw();
						}
						catch(Throwable e)
						{
							e.printStackTrace();
						}
						break;
					case 2:
						try 
						{
						Deposit();	
						}
						catch(Invalid e)
						{
							e.printStackTrace();
						}
						break;
					case 3:
						checkBalance();
						break;
					case 4:
						value=false;
						System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Exited From User! ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
						break;
					default:
				        System.out.println(ConsoleColors.YELLOW + "\n"+"---------------*** Warning: Invalid input! ***-----------------" + ConsoleColors.RESET);
						break;
				}
		}
		}
	}
	
	
	
	
	
	
	

}
