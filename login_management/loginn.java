package login_management;

public class loginn extends login
{

  public double wallet;
  public loginn (String name, String password)
  {
    super (name, password);
  }
  public loginn ()
  {
 
  }
  public int check_h (int h)
  {
    if (h == 1)
      {

	System.out.println ("logged in !!");


      }
    else
      {

	System.out.println ("try again later ");
	h = 0;

      }

    if (h == 1)
      {

	System.out.println
	  ("enter your choice - buy(1) ---- sell(2) ---- view_assets(3)");

      }
    return h;
  }

  public int check (double a, double wallet_balance)
  {
    wallet = wallet_balance;
    if (wallet < a)
      {
	double x = a - wallet;
	int y = insufficiant (x);
	if (y == 1)
	  {
		wallet -= a;
	    return 1;
	  }
	else
	  {
	    return 0;
	  }
      }
    else
      {
    wallet -= a;
	return 1;
      }
  }
  public int insufficiant (double r)
  {
    System.out.println
      ("insufficiant wallet balance ,press 1 to continue transaction");
    double f;
    int k = sc.nextInt ();
    if (k == 1)
      {
	do
	  {
	    System.out.println ("enter the deposit amount , minimum of :" +
				r + " to proceed");
	    f = sc.nextDouble ();
	  }
	while (f < r);

	wallet += f;
	return 1;
      }
    else
      {
	System.out.println ("transaction canclled");
	return 0;
      }
  }

}
