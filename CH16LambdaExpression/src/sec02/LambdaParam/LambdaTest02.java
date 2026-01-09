package sec02.LambdaParam;

interface MyFunction {
	abstract void myMethod();
}

class Lambda {
	void run(MyFunction f) {
		f.myMethod();
	}
}

public class LambdaTest02 {

	public static void main(String[] args) {
		MyFunction f = () -> System.out.println("lambda function example");
		
		Lambda lambda = new Lambda();
		lambda.run(f);
	}

}
