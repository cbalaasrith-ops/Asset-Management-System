
package asset_management_system;
import java.util.*;

public class database implements data
{
  public Scanner sc = new Scanner (System.in);
  public String name;
  String password;
  public int acc_no;
  public int no_of_assets;
  public double wallet_balance;
  public String assets[] = new String[100];
  public double values[] = new double[100];

  public database ()
  {
    name = null;
  }

  public database (int i)
  {

    int k = i;

    if (k == 0)
      {

	name = "CHURNIKA";
	password = "churi134";
	acc_no = 1;
	wallet_balance = 1289;
	no_of_assets = 5;
	assets[0] = "House";
	values[0] = 7654000;
	assets[1] = "plot";
	values[1] = 1200000;
	assets[2] = "farm";
	values[2] = 3278000;
	assets[3] = "school";
	values[3] = 3445100;
	assets[4] = "collage";
	values[4] = 82000000;
      }
    if (k == 1)
      {

	name = "HARSHA";
	password = "harsh113";
	acc_no = 2;
	wallet_balance = 112750300;
	no_of_assets = 5;
	assets[0] = "land";
	values[0] = 9753000;
	assets[1] = "villa";
	values[1] = 1395000;
	assets[2] = "complex";
	values[2] = 1998000;
	assets[3] = "building";
	values[3] = 5643000;
	assets[4] = "House";
	values[4] = 23000000;
      }
    if (k == 2)
      {

	name = "MINAKSHI";
	password = "minu135";
	acc_no = 3;
	wallet_balance = 128790000;
	no_of_assets = 5;
	assets[0] = "plot";
	values[0] = 17000000;
	assets[1] = "farm house";
	values[1] = 2885000;
	assets[2] = "convention";
	values[2] = 33000000;
	assets[3] = "Hotel";
	values[3] = 53000000;
	assets[4] = "bar";
	values[4] = 24000;
      }
    if (k == 3)
      {

	name = "ASRITH";
	password = "asr109";
	acc_no = 4;
	wallet_balance = 0;
	no_of_assets = 2;
	assets[0] = "House";
	values[0] = 1400000;
	assets[1] = "hostel";
	values[1] = 2300075;
	
      }
  }

  public void display ()
  {
    int j = assets.length;
    System.out.println(" -------------- ");
    System.out.println ("Name :" + name + " - acc_no : " + acc_no);
    System.out.println("  ");
    
    for (int i = 0; i < j; i++)
      {
	if (assets[i] != null && values[i] != 0)
	  {
	    System.out.println ("ASSET : " + assets[i] + " - VALUE : " +
				values[i] + " - asset no. : " + i);
	    System.out.println("  ");

	  }
      }
   
  }
  public int confirm (int a)
  {
    System.out.println (name + ", would you like to sell your asset - ' " +
			assets[a] + "'  (press 1 if yes)");
    int p = sc.nextInt ();
    if (p == 1)
      {
	System.out.println ("enter your password to confirm");
	do{String h = sc.next ();
	p = check_p (h);}while(p != 1);
      }
    return p;
  }

  public void sold (int choice)
  {
    assets[choice] = null;
    values[choice] = 0;
  }

  public int check_p (String pasword)
  {

    if (password.equals (pasword))
      {

	return 1;
      }
    else
      {
	return 0;
      }

  }
  int ask (String prop)
  {

    System.out.println (name + ", would you like to buy the asset : " + prop + " (enter 1 if yes");
    int h = sc.nextInt ();
    if (h == 1)
      {
	return 1;
      }
    else
      {
	return 0;
      }
  }

}
