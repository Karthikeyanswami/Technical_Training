//number
//export {}
let first : number = 25;
let second : number = 35.5;
console.log(first);
console.log(second);
console.log(first+second);
console.log(first+" "+second);

//strings

let ename : string = "sk";
let job : string = "employee";
console.log(ename+" "+job);

let result: string = `${ename} works as ${job}`;
console.log(result);

let one: number = 101;
let two: string = 'two';

let three:number = 111;
let four: string = 'four';
console.log(one+""+two+""+three+""+four);

//undefined type
let rno : undefined = undefined;
//rno = 100;
console.log("rno = "+rno);

// null
let empname : null = null;

console.log("name = "+empname);

//any type
let val : any = "hello";
console.log(val);
val = 455;
console.log(val);
val = true;
console.log(val);

//Arrays
let list:number[] = [3,4,5];
console.log(list);
var list2: Array<number> = [5,6,7];
var list3 : string[] = ["one","two","three"];
console.log(list2+" "+list3);
var empl : [string,number] = ["arjun",50000];
console.log(empl);

enum Month {Jan=1,Feb,Mar,Apr,May}
let mon = Month.Apr;
console.log('month = '+mon);

// any vs unknown

//let myVar : any = 20;
//let myVar : unknown = 'abcd';
let myVar : any = 'abcd';

console.log(myVar.name);

console.log((myVar as string).toUpperCase());


