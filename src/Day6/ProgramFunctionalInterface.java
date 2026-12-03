package Day6;

@FunctionalInterface
interface ITest
{
	void hello(String name);
}
public class ProgramFunctionalInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ITest obj = (n)->
		{
			System.out.println("hello!" +n);
		};
		
		obj.hello("vamshi");

	}

}
