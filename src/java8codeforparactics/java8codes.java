package java8codeforparactics;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class java8codes {
	
	public static void main(String[] args) {
		//2.	Remove duplicates from a list 
		List<String>name=Arrays.asList("ashok","mahesh","ashok","mahesh");
		List<String>removeduplicates=name.stream()
				.distinct()
				.collect(Collectors.toList());
		System.out.println(removeduplicates);
				
		java8codes.occuranceofcharates();
		java8codes.longestword();
		java8codes.revesestring();
		java8codes.findEvenNumbers();
		java8codes.OddNumber();
		java8codes.maximum_number_from_List();
		java8codes.minimum_number_from_list();
		java8codes.second_largest_numbers();
		java8codes.second_largest_String();
		java8codes.removeDuplicatesFrom_String();
	}
	
	//1.	Find occurrence of characters in a string 
	public static void occuranceofcharates()
	{
		String input="amit sir i good teacher in pune";
		Map<Character, Long> occurance=input.chars()
				.mapToObj(n ->  (char) n)
				.collect(Collectors.groupingBy( 
						Function.identity(),
						Collectors.counting()
						
						));
		System.out.println(occurance);
		
	}
	
	
	
	public static void longestword()
	{
		String input="this is amititpune";
		String longwords=Arrays.stream(input.split(" "))
				.max(Comparator.comparing(String::length))
				.get();
		System.out.println(longwords);
	}
	
	
public static void revesestring()
{
	String name="ashok";
	String revese=new StringBuilder(name)
			.reverse()
			.toString();
	System.out.println(revese);
}
	
// find  out the even numbers  using the java 8
public static void findEvenNumbers()
{
	List<Integer> numbers=Arrays.asList(1,3,4,56,7,9,10,34,56);
	List<Integer>evenNumbers=numbers.stream()
			.filter(n -> n%2==0 )
			.collect(Collectors.toList());
	System.out.println(evenNumbers);
}

// find out the odd numbers using the java 8

public static void OddNumber()
{
	List<Integer> numbers=Arrays.asList(23,45,67,2,1,5,7,9,11,45);
	List<Integer>oddnumbers=numbers.stream()
			.filter(n -> n%2!=0)
			.collect(Collectors.toList());
	System.out.println(oddnumbers);
}
// find out the max numbers from the list 

public static void maximum_number_from_List()
{
	List<Integer> numbers=Arrays.asList(23,45,67,2,1,5,7,9,11,45);
	int maxnumber=numbers.stream()
			.max(Integer::compare)
			.get();
	System.out.println(maxnumber);
	
}


// find out smallest numbers from the list

public static void minimum_number_from_list()
{
	List<Integer> numbers=Arrays.asList(23,45,67,2,1,5,7,9,11,45);
    int minnumber=numbers.stream()
    		.min(Integer::compare)
    		.get();
    System.out.println(minnumber);
}


// find second largest numbers using stream 

public static void second_largest_numbers()
{
	List<Integer> numbers=Arrays.asList(12,34,3,5,62,34,56,78,23,23,67,63);
	int secondlargest=numbers.stream()
			.distinct()
			.sorted(Comparator.reverseOrder())
			.skip(1)
			.findFirst()
			.get();
	System.out.println("this is secound largest number::"+secondlargest);
}


// find out second largest String using the java8 
public static void second_largest_String()
{
 List<String> name=Arrays.asList("Ashok", "Mahesh", "Amit", "Rahul", "Sanket");
            String secondLargestString=name.stream()
            		.sorted(Comparator.comparing(String::length).reversed())
            		.skip(1)
            		.findFirst()
            		.get();
            System.out.println("second largest syring ::"+secondLargestString);
}


public static void  removeDuplicatesFrom_String()
{
	String input="programming";
	input.chars()
	.distinct()
	.mapToObj(n -> (char) n)
	.forEach(System.out::println);
	
	
			
}
}
