package asset_management_system;
import java.util.*;

public class signup
{
  Scanner sc = new Scanner (System.in);
  public int count = 0;
  String namee;
  String password;
  double value[] = new double[100];
  String asset[] = new String[100];
  double wallet_amount;

  public signup ()
  {
    System.out.println ("enter your name");
    namee = sc.next ();
    System.out.println ("create your password");
    password = sc.next ();
    System.out.println ("add amount to your wallet");
    wallet_amount = sc.nextDouble ();

  }

  public void sign ()
  {
    int i = 1;
    System.out.println ("enter the name of the asset - " + (1) + " (enter 'null' if none)");
    asset[i - 1] = sc.next ();
    System.out.println ("enter the value of the asset - (enter 0 if none)" );
    value[i - 1] = sc.nextInt ();
    while (value[i - 1] != 0)
      {
	System.out.println ("enter the name of the asset - " + (i + 1)+ " (enter 'null' if none)");
	asset[i] = sc.next ();
	System.out.println ("enter the value of the asset - (enter 0 if none)");
	value[i] = sc.nextInt ();
	i++;

      }
  for (double element:value)
      {
	if (element != 0)
	  {
	    count++;
	  }
      }
  }
  public void display ()
  {


  for (double element:value)
      {
	if (element != 0)
	  {
	    count++;
	  }
      }
    for (int j = 0; j < count; j++)
      {
	if (asset[j] != null && value[j] != 0) {
		System.out.println("  ");
	  System.out.println ("ASSET : " + asset[j] + " - VALUE : " +
			      value[j] + " - asset_no : " + j);
	
      }
	}
  }

  public int check (double a)
  {

    if (wallet_amount <= a)
      {
	double x = a - wallet_amount;
	int y = insufficiant (x);
	if (y == 1)
	  {
	    wallet_amount -= a;
	    return 1;
	  }
	else
	  {
	    return 0;
	  }
      }
    else
      {
	wallet_amount -= a;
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
	while (f <= r);
	wallet_amount += f;
	return 1;
      }
    else
      {
	System.out.println ("transaction canclled");
	return 0;
      }
  }

}
