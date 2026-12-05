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