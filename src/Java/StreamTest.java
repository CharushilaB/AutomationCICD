package Java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class StreamTest {
	// count the number of names starting with "A" in list
	@Test
	public void regular() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Don");
		names.add("Alekhya");
		names.add("Adam");
		names.add("Ram");
		int count = 0;
		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i);
			if (actual.startsWith("A")) {
				count++;
			}
		}
		System.out.println(count);
	}

	// Above test using Stream methods
	@Test
	public void streamFilter() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Don");
		names.add("Alekhya");
		names.add("Adam");
		names.add("Ram");
		Long c = names.stream().filter(s -> s.startsWith("A")).count();// lambda expression
		System.out.println(c);
		long d = Stream.of("Abhijeet", "Don", "Alekhya", "Adam", "Ram").filter(s ->
		// can be written like this also
		{
			s.startsWith("A");
			return false;
		}).count();
		System.out.println(d);
		// print all the names of array list having length > 4
		// names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		// provide only 1 from above
		names.stream().filter(s -> s.length() > 4).limit(1).forEach(s -> System.out.println(s));
	}

	@Test
	public void streamMap() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Man");
		names.add("Don");
		names.add("Women");

		// print names which have last letter as "a" with Uppercase
		Stream.of("Abhijeet", "Don", "Alekhya", "Adam", "Rama").filter(s -> s.endsWith("a")).map(s -> s.toUpperCase())
				.forEach(s -> System.out.println(s));

		// print names which have first letter as "a" with Uppercase and sorted
		List<String> names1 = Arrays.asList("Azbhijeet", "Don", "Alekhya", "Adam", "Rama");
		names1.stream().filter(s -> s.startsWith("A")).sorted().map(s -> s.toUpperCase())
				.forEach(s -> System.out.println(s));

		// merge two diff lists and sort
		Stream<String> newStream = Stream.concat(names.stream(), names1.stream());
		// newStream.sorted().forEach(s -> System.out.println(s));
		// Check if given element is present in stream
		boolean flag = newStream.anyMatch(s -> s.equalsIgnoreCase("Adam"));
		System.out.println(flag);
		Assert.assertTrue(flag);
	}
	@Test
	public void streamCollect() {		
		List<String> ls = Stream.of("Abhijeet", "Don", "Alekhya", "Adam", "Rama").filter(s -> s.endsWith("a")).map(s -> s.toUpperCase())
		.collect(Collectors.toList());
		System.out.println(ls.get(0));
		//print unique numbers from array & sort the array & give 3rd index (1,2,3,5,7,9)
		List<Integer> values = Arrays.asList(3,2,2,7,5,1,9,7);
		//values.stream().distinct().forEach(s->System.out.println(s));
		List<Integer> li = values.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(li.get(2));
	}
	
	
}
