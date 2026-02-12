package Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Filter
		List<Integer> salaryList = new ArrayList<>();
		salaryList.add(12);
		salaryList.add(23);
		salaryList.add(25);
		salaryList.add(24);
		List<Integer> salary = salaryList.stream().filter(i -> i%2==0).collect(Collectors.toList());
		
		// Primitive Filter / toArray
		System.out.println(salary);
		
		int[] n = new int[] {1,2,3,4};
		int[] n1 = Arrays.stream(n).filter(i -> i%2==0).toArray();
		System.out.println(n1);
		
	
		
		//Map
		List<Integer> mapper = salaryList.stream().map(i -> i*2).collect(Collectors.toList());
		System.out.println(mapper);
		
		//FlatMap
		
		List<Integer> salaryList2 = new ArrayList<>();
		salaryList2.add(12);
		salaryList2.add(23);
		
		List<Integer> salaryList3 = new ArrayList<>();
		salaryList3.add(12);
		salaryList3.add(23);
		
		List<List<Integer>> salartArrayList = new ArrayList<List<Integer>>();
		salartArrayList.add(salaryList);
		salartArrayList.add(salaryList2);
		salartArrayList.add(salaryList3);
		
		List<Integer> flatmaps = salartArrayList.stream().flatMap(i-> i.stream()).collect(Collectors.toList());
		System.out.println(flatmaps);
		
		//Distinct
		Stream<Integer> stream = salaryList.stream().distinct();
		System.out.println(stream.toList());
		
		//Sorted in reverse order
		List<Integer> sortedList =  salaryList.stream().sorted((Integer a,Integer b) -> b-a).collect(Collectors.toList());
		System.out.println(sortedList);
		
		//Peek
		List<Integer> salary12 = salaryList.stream().filter(i -> i%2==0).peek(i->System.out.println(i)).collect(Collectors.toList());
		System.out.println(salary12);
		
		//Limit
		List<Integer> salary123 = salaryList.stream().filter(i -> i%2==0).limit(0).collect(Collectors.toList());
		System.out.println(salary123);
		
		//skip
		List<Integer> salary1234 = salaryList.stream().skip(1).collect(Collectors.toList());
		System.out.println(salary1234);
		
		//MapToInt
		List<String> strings = new ArrayList<>();
		strings.add("1");
		strings.add("2");
		int[] integersNew = strings.stream().mapToInt(Integer::parseInt).toArray();
		System.out.println(integersNew);
		int sum = 0;
		for(int i: integersNew) {
			sum = sum + i;

		}
		System.out.println(sum);
		
		
		//ForEach
		salaryList.stream().forEach(i->System.out.println("hello"+i));
		
		//Reduce
		Optional<Integer> sum12 = salaryList.stream().reduce((Integer a, Integer b) -> a + b);
		System.out.println(sum12.get());
		
		//Min and Max
		
		Integer min_number = salaryList.stream().min((Integer a,Integer b) -> a-b).get();
		System.out.println(min_number);
		
		
		Integer max_number = salaryList.stream().min((Integer a,Integer b) -> b-a).get();
		System.out.println(max_number);
		
		//Count
		long count = salaryList.stream().count();
		System.out.println(count);
		
		//anyMatch , NoneMatch , allMatch
		
		boolean anyMatch = salaryList.stream().anyMatch(i -> i>12);
		System.out.println(anyMatch);
		
		boolean noneMatch = salaryList.stream().noneMatch(i -> i<12);
		System.out.println(noneMatch);
		
		boolean allMatch = salaryList.stream().allMatch(i -> i>=12);
		System.out.println(allMatch);
		

	}

}
