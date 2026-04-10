package java8codeforparactics;



import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo {

    public static void main(String[] args) {

        countCharacters();
        removeDuplicatesFromList();
        removeDuplicateCharactersFromString();
        findLongestWord();
        findSecondLongestString();
        findMaxNumber();
        findMinNumber();
        reverseString();
        findEvenNumbers();
        findOddNumbers();
        convertToUpperCase();
        convertToUpperCaseStartingWithC();
        mergeListAndRemoveDuplicates();
        countLettersDigitsSpecialCharacters();
        findHighestElementFromArray();
        findMinimumElementFromArray();
        addTwoLists();
    }

    // 1. Count occurrence of characters in a string
    public static void countCharacters() {
        String name = "akshay was good person";

        Map<Character, Long> occurrence = name.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println("Character Occurrence: " + occurrence);
    }

    // 2. Remove duplicates from list
    public static void removeDuplicatesFromList() {
        List<String> list = Arrays.asList("ashok", "ashok", "mahesh", "asp");

        List<String> newList = list.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Unique List: " + newList);
    }

    // 3. Remove duplicate characters from string
    public static void removeDuplicateCharactersFromString() {
        String name = "programming";

        Arrays.stream(name.split(""))
                .distinct()
                .forEach(System.out::print);

        System.out.println();
    }

    // 4. Find longest word from list
    public static void findLongestWord() {
        List<String> list = Arrays.asList("krishan", "balaram", "jagannath");

        String longest = list.stream()
                .max(Comparator.comparing(String::length))
                .get();

        System.out.println("Longest Word: " + longest);
    }

    // 5. Find second longest string
    public static void findSecondLongestString() {
        List<String> list = Arrays.asList("krishana", "baldev", "subhadra", "sudarshan");

        String secondLongest = list.stream()
                .sorted(Comparator.comparing(String::length).reversed())
                .skip(1)
                .findFirst()
                .get();

        System.out.println("Second Longest String: " + secondLongest);
    }

    // 6. Find maximum number from list
    public static void findMaxNumber() {
        List<Integer> numbers = Arrays.asList(12, 44, 6, 66, 77, 777);

        int max = numbers.stream()
                .max(Integer::compareTo)
                .get();

        System.out.println("Max Number: " + max);
    }

    // 7. Find minimum number from list
    public static void findMinNumber() {
        List<Integer> numbers = Arrays.asList(12, 45, 78, 34, 67);

        int min = numbers.stream()
                .min(Integer::compareTo)
                .get();

        System.out.println("Min Number: " + min);
    }

    // 8. Reverse a string
    public static void reverseString() {
        String name = "ashok";

        String reversed = new StringBuilder(name)
                .reverse()
                .toString();

        System.out.println("Reversed String: " + reversed);
    }

    // 9. Find even numbers from list
    public static void findEvenNumbers() {
        List<Integer> numbers = Arrays.asList(1, 4, 5, 78, 8, 2, 4);

        List<Integer> even = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Even Numbers: " + even);
    }

    // 10. Find odd numbers from list
    public static void findOddNumbers() {
        List<Integer> numbers = Arrays.asList(23, 4, 5, 7, 8, 9, 11, 12, 34);

        List<Integer> odd = numbers.stream()
                .filter(n -> n % 2 == 1)
                .collect(Collectors.toList());

        System.out.println("Odd Numbers: " + odd);
    }

    // 11. Convert list to uppercase
    public static void convertToUpperCase() {
        List<String> list = Arrays.asList("Apple", "Banana", "Cherry", "Date", "Mango", "Carrot");

        List<String> upper = list.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Uppercase List: " + upper);
    }

    // 12. Convert to uppercase only strings starting with 'C'
    public static void convertToUpperCaseStartingWithC() {
        List<String> list = Arrays.asList("Apple", "Banana", "Cherry", "Date", "Mango", "Carrot");

        List<String> result = list.stream()
                .filter(s -> s.startsWith("C"))
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Uppercase (Start with C): " + result);
    }

    // 13. Merge two lists and remove duplicates
    public static void mergeListAndRemoveDuplicates() {
        List<String> list1 = Arrays.asList("Apple", "Banana", "Cherry", "demo");
        List<String> list2 = Arrays.asList("Date", "Mango", "demo", "Carrot");

        List<String> merged = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Merged List (Unique): " + merged);
    }

    // 14. Count letters, digits, and special characters
    public static void countLettersDigitsSpecialCharacters() {
        String name = "akshy@#%^&1234";

        long letters = name.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .count();

        long digits = name.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isDigit)
                .count();

        long special = name.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> !Character.isLetterOrDigit(c))
                .count();

        System.out.println("Letters: " + letters);
        System.out.println("Digits: " + digits);
        System.out.println("Special Characters: " + special);
    }

    // 15. Find highest element from array
    public static void findHighestElementFromArray() {
        int[] arr = {23, 45, 77, 89, 35, 78};

        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Highest Element: " + max);
    }

    // 16. Find minimum element from array
    public static void findMinimumElementFromArray() {
        int[] arr = {23, 45, 77, 89, 35, 78};

        int min = arr[0];
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }

        System.out.println("Minimum Element: " + min);
    }
 // 17. Add two lists element-wise without using Java 8
    public static void addTwoLists() {

        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(4, 5, 6);
        
        List<Integer> result=new ArrayList<>();
        for (int i = 0; i < list1.size(); i++) {
        	result.add(list1.get(i)+list2.get(i));
			
		}
                		
        System.out.println("Addition of two lists: " + result);
    }

    
    
    
}