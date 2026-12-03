package Day14;

public class Program10_Finalize {
	
	protected void finalize() {
		System.out.println("Finalize is called");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Program10_Finalize obj2=  new Program10_Finalize();
		
		String obj= new String();
		
		obj2=  null;
		
		System.gc();

	}

}
