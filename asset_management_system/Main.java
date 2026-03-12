package asset_management_system;
import java.util.*;
import login_management.loginn;

public class Main
{

  public static void main (String args[])
  {
    Scanner sc = new Scanner (System.in);
    int b,next;
    int j, yon = 0;
    int crct;

    double price = 0;
    
    database[]d = new database[5];

    for (int i = 0; i < 4; i++)
      {
	d[i] = new database (i);
      }
    
    
   

    do
      {
	System.out.println ("signup(1)      or      login(2)");
	b = sc.nextInt ();
      }
    while (b >= 3 || b <= 0); // checking positive

   

    if (b == 1)
      {

	signup s = new signup_sell ();

	s.sign ();

  
do {	System.out.println
	  ("enter your choice - buy(1) ---- sell(2) ---- view_assets(3)");
	int a;
	do { a = sc.nextInt ();} while(a >=4);

	if (a == 1)
	  {
	    for (int i = 0; i < 4; i++)
	      {

		d[i].display ();
	      }
	    System.out.
	      println
	      ("whose asset would you like to buy (enter the acc_no)");

	    int owner;
		do{ owner = sc.nextInt ();}while (owner >= 5);



	    System.out.
	      println
	      ("which asset would you like to buy (enter the asset no.)");

	    int choice;
	    do
	      {
		choice = sc.nextInt ();
	      }
	    while (choice >= 5);



	    j = d[owner - 1].confirm (choice);


	    if (j == 1)
	      {

		price = d[owner - 1].values[choice];

	      }

	    if (price != 0)
	      {

		yon = s.check (price);
	      }
	    else
	      {
		System.out.println ("seller is not intrested");
	      }

	    if (yon == 1)
	      {
		System.out.println ("----- TRANSACTION SUCESSFULL -----");
		s.asset[s.count + 1] = d[owner - 1].assets[choice];
		s.value[s.count + 1] = d[owner - 1].values[choice];
		d[owner - 1].sold (choice);
		System.out.println ("my assets : ");
		s.display ();
		System.out.println ("wallet balance : " + s.wallet_amount);
	      }
	    
	 
	  }			// buying ends

	if (a == 2)
	  {			//selling start

	    loginn p = new loginn ();


	    s.display ();

	    System.out.
	      println
	      ("which asset would you like to sell (enter the asset no.)");

	    int choice;
		do{ choice = sc.nextInt ();}while (choice >= s.count-2);
	    int i = 0, k = 0;
	    while (i < 4 || k == 1)
	      {
		k = d[i].ask (s.asset[choice]);

		if (k == 1)
		  {
		    break;
		  }
		i++;
	      }
	    if (k == 1)
	      {

		System.out.
		  println ("enter your password to continue transaction");
		do{String pw = sc.next ();
		crct = d[i].check_p (pw);}while(crct !=1);

	      }
	    else
	      {

		System.out.println
		  ("sorry , no user is intrested to buy the selected asset at the moment");
		crct = 0;
	      }

	    if (crct == 1)
	      {

		price = s.value[choice];

		int n = p.check (price, d[i].wallet_balance);

		if (n == 1)
		  {
		    System.out.println ("----- TRANSACTION SUCESSFULL -----");
		    ((signup_sell) s).add (price);
		    d[i].assets[d[i].no_of_assets] = s.asset[choice];
		    d[i].values[d[i].no_of_assets] = s.value[choice];
		    s.asset[choice] = null;
		    s.value[choice] = 0;
		    System.out.println ("wallet balance " + s.wallet_amount);
		    s.display ();
		  }

	      }
	  

	  }			// selling ends 


	if (a == 3)
	  {

	    s.display ();
	    
	  }
	System.out.println("  ");
	System.out.println("press 1 for further transactions");
    next = sc.nextInt();


      }while(next == 1);	}		// signup ends



    if (b == 2)			// login starts
      {

	int h = 0, g = 0;
	System.out.println ("enter the name");
	String na = sc.next ();
	System.out.println ("enter the password");
	String pa = sc.next ();
	loginn l = new loginn (na, pa);

	for (int i = 0; i < 4; i++)
	  {

	    if (d[i].name.equals (na))
	      {

		h = d[i].check_p (pa);
		g = i;

	      }
	  }
	if (h != 1)
	  {
	    do
	      {
		System.out.
		  println ("enter a valid name and password to login");
		na = sc.next ();
		pa = sc.next ();
		for (int i = 0; i < 4; i++)
		  {

		    if (d[i].name.equals (na))
		      {

			h = d[i].check_p (pa);
			g = i;

		      }
		  }
	      }
	    while (h != 1);
	  }


	do{l.check_h (h);

	if (h == 1)
	  {

	    int k = sc.nextInt ();

	    if (k == 1)
	      {			// buy start

		for (int i = 0; i < 4; i++)
		  {
		    if (i != g)
		      {
			d[i].display ();
		      }
		  }
		System.out.
		  println
		  ("whose asset would you like to buy (enter the acc_no)");

		int owner;
		do{ owner = sc.nextInt ();}while(owner >= 5 );   ////// checking

		System.out.
		  println
		  ("which asset would you like to buy (enter the asset no.)");
        int choice;
		do { choice = sc.nextInt ();}while(choice >= d[owner-1].no_of_assets);

		j = d[owner - 1].confirm (choice);


		if (j == 1)
		  {

		    price = d[owner - 1].values[choice];

		  }

		if (price != 0)
		  {

		    yon = l.check (price, d[g].wallet_balance);
		  }
		else
		  {
		    System.out.println ("seller is not intrested");
		  }

		if (yon == 1)
		  {
		    System.out.println ("----- TRANSACTION SUCESSFULL -----");
		    d[g].assets[d[g].no_of_assets] =
		      d[owner - 1].assets[choice];
		    d[g].values[d[g].no_of_assets] =
		      d[owner - 1].values[choice];
		    System.out.println ("wallet balance : " + l.wallet);
		    d[owner - 1].assets[choice] = null;
		    d[owner - 1].values[choice] = 0;
		    System.out.println ("my assets :");
		    d[owner-1].no_of_assets += 1;
		    for (int i = 0; i < 4; i++)
		      {
			if (i == g)
			  {
			    d[i].display ();
			  }
		      }
		  }
	      }
	    // buying ends

	    if (k == 2)
	      {

		for (int i = 0; i < 4; i++)
		  {
		    if (i == g)
		      {
			d[i].display ();
		      }
		  }

		System.out.
		  println
		  ("which asset whould you like to sell (enter the asset no.)");
           
		int choice;
		do{ choice = sc.nextInt ();}while(choice >= d[g].no_of_assets+1);


		int i = 0, v = 0;
		while (i < 4 || v == 1)
		  {
		    if (i != g)
		      {
			v = d[i].ask (d[g].assets[choice]);
		      }

		    if (v == 1)
		      {
			break;
		      }
		    i++;
		  }
		if (v == 1)
		  {

		    System.out.
		      println ("enter your password to continue transaction");
		   do { String pw = sc.next ();
		    crct = d[i].check_p (pw);}while(crct != 1);

		  }
		else
		  {

		    System.out.println
		      ("sorry , no user is intrested to buy the selected asset at the moment");
		    crct = 0;
		  }
		if (crct == 1)
		  {

		    price = d[g].values[choice];

		    loginn p = new loginn ();

		    int n = p.check (price, d[i].wallet_balance);

		    if (n == 1)
		      {
			System.out.
			  println ("----- TRANSACTION SUCESSFULL -----");
			d[i].assets[d[i].no_of_assets] = d[g].assets[choice];
			d[i].values[d[i].no_of_assets] = d[g].values[choice];
			d[g].assets[choice] = null;
			d[g].values[choice] = 0;
			System.out.println ("wallet balance" + p.wallet);
			d[i].display ();
		      }
		  }

	      }

	    if (k == 3)
	      {
		for (int i = 0; i < 4; i++)
		  {
		    if (i == g)
		      {
			d[i].display ();
		      }
		  }
	      }
	  }
	System.out.println("  ");
	System.out.println("press 1 for further transactions");
    next = sc.nextInt();
    
	}while(next == 1);

      }				// login ends   
    
    System.out.println("THANK YOU");

    sc.close ();
    
  
    
  }

}
