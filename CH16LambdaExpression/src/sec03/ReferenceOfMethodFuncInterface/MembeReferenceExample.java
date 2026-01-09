package sec03.ReferenceOfMethodFuncInterface;

import java.util.function.BiFunction;
import java.util.function.Function;

public class MembeReferenceExample {

	public static void main(String[] args) {
		/* Interface Function<T, R>
		* - T: type of input
		* - R: return type
		* - apply(T): 객체 T를 객체 R로 변환(매핑)
		*/
		Function<Integer, Member> function1 = Member::new;
		Member member1 = function1.apply(202601);
		
		/* Interface BiFunction<T, U, R>
		* - T: the type of the first argument to the function
		* - U: the type of the second argument to the function
		* - R: the type of the result of the function
		* - apply(T, U): 객체 T와 U를 객체 R로 변환(매핑)
		*/
		BiFunction<Integer, String, Member> function2 = Member::new;
		Member member2 = function2.apply(202601, "Alice");
		
		System.out.println(member1);
		System.out.println(member2);
		
	}

}
