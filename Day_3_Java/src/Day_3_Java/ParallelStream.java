package Day_3_Java;

import java.util.Arrays;
import java.util.List;

public class ParallelStream {

	public static void main(String[] args) {
		
		String str = """
				Hello "Karthikeyan"
				
				""";
		System.out.println(str);
		
		List<Integer> list =Arrays.asList(1,2,3,4,5);
		
		//list.stream().map(n->n).forEach(n-> System.out.println(n+" "+Thread.currentThread().getName()));
		
		list.parallelStream().map(n->n).forEach(n-> System.out.println(n+" "+Thread.currentThread().getName()));

	}

}
