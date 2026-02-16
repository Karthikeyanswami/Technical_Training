var Employee = /** @class */ (function () {
    function Employee(empcode, empname) {
        this.empcode = empcode;
        this.empname = empname;
    }
    Employee.prototype.display = function () {
        console.log("code= " + this.empcode + " name= " + this.empname);
    };
    return Employee;
}());
var emp = new Employee(101, "sk");
emp.display();
