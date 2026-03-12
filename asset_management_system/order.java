package asset_management_system;

public class order extends database implements Runnable {

	@Override
	public void run() {
		;
		for (int i = 0; i < values.length; i++) {
		      for (int j = 0; j < values.length - 1; j++) {
		        if (values[j] > values[j + 1]) {
		          double temp = values[j];
		          values[j] = values[j + 1];
		          values[j + 1] = temp;
		        }
		      }
		    } 		
	}

}
