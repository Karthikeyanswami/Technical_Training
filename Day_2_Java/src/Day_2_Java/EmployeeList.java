package Day_2_Java;
import java.util.*;
import java.util.stream.Collectors;


public class EmployeeList {
	public static void main(String[] args) {
		ArrayList<Employee> emp = new ArrayList<>();
		emp.add(new Employee(1,"swetha",12,List.of("s1","s2","s3")));
		emp.add(new Employee(2,"jaggu",12,List.of("s1","s2")));
		emp.add(new Employee(304,"sk",50,List.of("s1","s2","s3","s4")));
		emp.add(new Employee(4,"jk",10,List.of("s1","s2","s3","s4","s5")));
		
		/*
		Collections.sort(emp,(emp1,emp2)->{
			return emp1.getEmpcode() - emp2.getEmpcode();
			
		});
		
		
		
		Iterator<Employee> itr= emp.iterator();
		while(itr.hasNext()) {
			Employee e = itr.next();
			System.out.println( e.getEmpcode());
			System.out.println(e.getEmpname());
			System.out.println(e.getSalary());
		}
		
		//Extract employees with salary > 10
		List <Employee> gt10 = emp.stream().filter(e -> e.getSalary()>10)
				//.map(emp_var -> emp_var)
				.collect(Collectors.toList());
		
		gt10.forEach((e)->System.out.println(e.getEmpcode()+" "+e.getEmpname()+" "+e.getSalary()) );
		
		//Extract only salary field and store separately 
		List <Integer> sal = emp.stream().map(emp_var -> emp_var.getSalary()).toList();
		System.out.print("Extract only salary field and store separately :  ");
		sal.forEach((e)->System.out.print(e+" "));
		
	
		//Search for employee whose empcode is 304
		System.out.print("\nSearch for employee whose empcode is 304 : ");
		Optional<Employee> emp_304 = emp.stream().filter(e->e.getEmpcode()==304).findFirst();
 		if (!emp_304.isEmpty())
		{Employee e1 = emp_304.get();
 		System.out.print(e1.getEmpcode()+" "+e1.getEmpname()+" "+e1.getSalary());}
 		else {
 			System.out.print("No object found");
 		}
 		*/
		
		//get employee skills alone
		
		List<List<String>> skills = emp.stream().map(ee->ee.getSkills()).toList();
		System.out.println(skills);

		//aliter
		emp.stream().flatMap(e->e.getSkills().stream()).collect(Collectors.toList())
		.forEach(System.out::print);
		
		//Grouping 
		List<String> names = List.of("hi","if","omg");
		Map<Integer,List<String>> names_length = names.stream().collect(Collectors.groupingBy(String::length));
		System.out.println("\n"+names_length);
		
		//Partitioning 
		List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		Map<Boolean,List<Integer>> ans = nums.stream().collect(Collectors.partitioningBy(n->n%2==0));
		System.out.println("Odd : "+ans.get(false)+"  Even :"+ans.get(true));
 		
 		
		
	}
}
