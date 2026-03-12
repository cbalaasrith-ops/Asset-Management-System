package asset_management_system;

public class disp extends database implements Runnable {

	
	double val = 0;
	int ret;
	
	disp(){
		
		name = null;
	}
	
	disp(int i){
		
		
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
	
	public int runn(double k) {
		
		for (int i = 0 ; i < 4 ; ) {
			
			if (values[i] == k) {
				ret = 10;
			}else if ((values[i] - k) == (k+ 0.1 * k)) {
				ret = 5;
			}else {
				ret = 0;
			}
		}
		return ret;
	}
	
	public void search(double r) {
		
		
	}

	@Override
	public void run() {
		
		
		
		
		
	}

	

}
