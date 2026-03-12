package login_management;

import asset_management_system.database;

public abstract class login extends database
{
 
  String namee;
  String pasword;

    login ()
  {

  }

  login (String name, String password)
  {

    namee = name;
    pasword = password;
  }

  int check ()
  {

    if (namee == name)
      {

	int c = super.check_p (pasword);

	if (c == 1)
	  {

	    return 1;
	  }
	else
	  return 0;
      }
    else
      return 0;
  }


}
