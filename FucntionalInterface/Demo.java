package FucntionalInterface;
import java.util.function.*;

public class Demo {

	public static void main(String args[]) {
		
		//Anonymnous classes
		FuncInterface interfaceRef = new FuncInterface() {
			
			@Override
			public void fuctionalInterface() {
				System.out.println("Inside Funcitonal Interface");	
			}
		};
		
		interfaceRef.fuctionalInterface();
		
		// Lambda
		FuncInterface lambdaRef = () -> System.out.println("Hellooooo");
		lambdaRef.fuctionalInterface();
		
		//Consumer
		Consumer<Integer> func = (Integer a) -> {
			System.out.println(a);
		};
		
		func.accept(5);
		
		//Supplier
		Supplier<String> supplier = () -> {
			System.out.println("Hello");
			return "Hello";
		};
		
		System.out.println(supplier.get());
		
		//Predicate 
		Predicate<Integer> predicateResult = (Integer a ) -> {
			
			if(a>10) {
				return true;
			}
			else {
				return false;
			}
		};
		
		System.out.println(predicateResult.test(30));
		
		//Producer
		Function<Integer,Integer> producerResult = (Integer a) -> {
			
			if(a>10) {
				return 10;
			}
			else {
				return 20;
			}
		};
		System.out.println(producerResult.apply(30));
		System.out.println(predicateResult.test(30));
		
		
		
		
	
	
}}



