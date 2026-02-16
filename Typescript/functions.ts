
//Named functions
function display() {
    console.log("this is named function");
 }
 display();
 
 //function with parameters and return type
 function add(x:number, y:number) : number {
     return x+y;
 }
 console.log(add(5,10));
 
 //Anonymous function
 
 let hello = function(){
     console.log("this is anonymous function");
 }
 hello();
 
 let test = function(a:number,b:string) : string {
     return "hi "+a+" is number and "+b+" is string ";
 }
 console.log(test(5,"abc"));
 //Optional parameters
 
 let opn = function(x:string,y?:string) : string {
     return x+" "+y;
 }
 console.log(opn("one","two"));
 console.log(opn("three"));
 
 //Fat arrow functions similar to lambda
 let total = (x:number, y:number):number => {
     return x+y;
 }
 console.log("fat arrow function = "+(total(10,20)));
 
 //function overloading
 function overload(a:number,b:number) : number;
 function overload(a:string,b:string) : string;
 function overload(a:any,b:any) : any{
     return a+b;
 }
 console.log(overload(5,5));
 console.log(overload("aa","bb"));
 
 //Rest parameters in function
 function greetings(greet:string, ...names:string[]) {
     return greet+" "+names.join(", ");
 }
 console.log(greetings("Hello","mlk","abcd"));
 