//number
//export {}
var first = 25;
var second = 35.5;
console.log(first);
console.log(second);
console.log(first + second);
console.log(first + " " + second);
//strings
var ename = "sk";
var job = "employee";
console.log(ename + " " + job);
var result = "".concat(ename, " works as ").concat(job);
console.log(result);
var one = 101;
var two = 'two';
var three = 111;
var four = 'four';
console.log(one + "" + two + "" + three + "" + four);
//undefined type
var rno = undefined;
//rno = 100;
console.log("rno = " + rno);
// null
var empname = null;
console.log("name = " + empname);
//any type
var val = "hello";
console.log(val);
val = 455;
console.log(val);
val = true;
console.log(val);
//Arrays
var list = [3, 4, 5];
console.log(list);
var list2 = [5, 6, 7];
var list3 = ["one", "two", "three"];
console.log(list2 + " " + list3);
var empl = ["arjun", 50000];
console.log(empl);
var Month;
(function (Month) {
    Month[Month["Jan"] = 1] = "Jan";
    Month[Month["Feb"] = 2] = "Feb";
    Month[Month["Mar"] = 3] = "Mar";
    Month[Month["Apr"] = 4] = "Apr";
    Month[Month["May"] = 5] = "May";
})(Month || (Month = {}));
var mon = Month.Apr;
console.log('month = ' + mon);
// any vs unknown
//let myVar : any = 20;
var myVar = 'abcd';
console.log(myVar.name);
console.log(myVar.toUpperCase());
