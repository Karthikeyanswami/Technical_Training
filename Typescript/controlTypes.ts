
let X:number=-50;

if(X<0){

   console.log("X is negative");

}

else if(X==0) {

   console.log("X is zero");

}

else  {

   console.log("X is positive ");

}
 
//ternarY operator

let a:number = 10, Y=20;

X>Y?console.log("X is greater") : console.log("Y is greater");

//using switch

let day:string = "mon";

switch(day){

	case "mon" : console.log("Monday");break;

	case "tue" : console.log("Tuesday");break;

	case "wed" : console.log("Wednesday");break;

}
 
//simple for

for(let i=1;i<=5;i++)

   console.log(i);
 
//for..of loop

console.log("using for of");

let arr = [10,20,30,40,50];

for(var v of arr)

  console.log(v);
 
//for ..in loop

console.log("use for in");

for(var i in arr)

	console.log(i);
 