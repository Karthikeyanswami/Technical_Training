var X = -50;
if (X < 0) {
    console.log("X is negative");
}
else if (X == 0) {
    console.log("X is zero");
}
else {
    console.log("X is positive ");
}
//ternarY operator
var a = 10, Y = 20;
X > Y ? console.log("X is greater") : console.log("Y is greater");
//using switch
var day = "mon";
switch (day) {
    case "mon":
        console.log("Monday");
        break;
    case "tue":
        console.log("Tuesday");
        break;
    case "wed":
        console.log("Wednesday");
        break;
}
//simple for
for (var i_1 = 1; i_1 <= 5; i_1++)
    console.log(i_1);
//for..of loop
console.log("using for of");
var arr = [10, 20, 30, 40, 50];
for (var _i = 0, arr_1 = arr; _i < arr_1.length; _i++) {
    var v = arr_1[_i];
    console.log(v);
}
//for ..in loop
console.log("use for in");
for (var i in arr)
    console.log(i);
