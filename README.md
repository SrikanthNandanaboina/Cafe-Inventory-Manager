# Cafe-Inventory-Manager

Expected:
7 5.0 -126
Two
Three

My View:
//typecasting the 7.9 to int will remove decimal places, there is no need to explicitly typecast int to double as int fills in double and byte stores -128 to 127 so counting past 127 results in -126 
7 5.0 -126   
// As there is no break statement after the case is matched it prints all the below cases
Two
Three

What is the difference between the static variable totalProducts and the instance variable name?
totalProducts is static, so it belongs to Product class and it is the only copy which is shared by every product.
name is instance variable and every product object get its own copy.

What does the copy constructor do, and why does changing p2.name not change p1.name?
the copy constructor makes a new, separate Product and fills it with the same values as an existing one.
Changing p2.name doesn't change p1.name because p1 and p2 are two separate objects in memory, each with its own name field. p2.name = "Coffee" only points p2's field at a new string, while p1.name still points to "Tea".

Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?
Java makes us write (int) because turning a double into an int is a narrowing conversion that can lose information.
The decimal part is simply truncated, not rounded.