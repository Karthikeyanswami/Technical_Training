class Employee {
	empcode : number;
	empname : string;
	constructor(empcode: number, empname:string) {
		this.empcode = empcode;
		this.empname = empname;
	}
	display() {
	  console.log("code= "+this.empcode+" name= "+this.empname);
	}
}
let emp = new Employee(101,"sk");
emp.display();
