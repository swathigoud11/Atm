package com.project;

import java.util.Scanner;

public class ATM {
	
	static String name="swathi";
	static int Accountnumber=12345;
	static double balance=20000;
	static double minbalance=1000;
	static String originaluserid="swathi";
	static int originalpin=1234;
	   public static void main(String[]args) {
		    Scanner sc=new Scanner(System.in);
		     System.out.println("welcome to  SBI ATM");
            System.out.println("enter userid");
               String  id= sc.next();
           //id
           //pin
           if(originaluserid.equals(id))	{
        	   System.out.println("enter yourpin:");
        	   int pin=sc.nextInt();
        	   if(pin==originalpin) {
        System.out.println("welcome"+name);
            System.out.println("you have choosen default(english) language");
    boolean status=true;
       while(status) {
      System.out.println("choose any option below");
       System.out.println("1.deposit");
        System.out.println("2.withdraw");
       System.out.println("3.balance enquiry");
        System.out.println("4.change pin");
        int choice=sc.nextInt();
        		    		  
        		     switch(choice) {
        		      case 1:
        		    	  System.out.println("you have choosen deposit");
        		    	  System.out.println("enterr amount to deposit");
        		    	  double deposit=sc.nextDouble();
                            balance+=deposit;
        		    	  	System.out.println("current balance:"+balance);
        		    	  break;
        		      case 2:
        		    	  System.out.println("you have choosen withdraw");
        		    	  System.out.println("enterr amount to be withdraw");
        		    	  	double withdraw=sc.nextDouble();
        		    	  	if(balance-withdraw>minbalance) {
        		    	  		balance-=withdraw;
        		    	  		System.out.println(withdraw+"amount has been withdrawn");
        		    	  		System.out.println("current balance:"+balance);
        		    	  	}
        		    	  	else {
        		    	  		System.out.println("please maintain minimum balance");
        		    	  	}
        		    	  break;
        		      case 3:
        		    	  System.out.println("you have choosen balance enquiry");
        		    	  System.out.println("current balance:"+balance);
        		    	  break;
        		      case 4:
        		    	  System.out.println("you have choosen change  pin");
        		    	  System.out.println("enter new pin");
        		    	  int newPin=sc.nextInt();
        		    	  originalpin=newPin;
        		    	  System.out.println("pin successfully changed");
        		    	  System.out.println("your new pin has been updated");
        		    	  break;
        		      default:
        		    	  System.out.println("choose valid option");
        		    	  break;
        		   }
        		      System.out.println("do you want to continue");
        		      char ch=sc.next().charAt(0);
        		        if(ch=='y') {
        		    	  status=true;
        		    	  
        		   }else {
        			   status=false;
        		   }
        		   }      		   
        	   } else {
        		   System.out.println(" you have entered wrong user Id");
        		   System.out.println("Try again");
             	  System.out.println("Thank you");
        	   }
          }else {
        	  System.out.println("you have enterd incorrect pin");
        	  System.out.println("Try again");
        	  System.out.println("Thank you");
          }
		
		System.out.println("thank you");
	     
	    	 
	    	 
	     
	     
	    	 
	     
	     
	     
		
		
		
	
}
}
