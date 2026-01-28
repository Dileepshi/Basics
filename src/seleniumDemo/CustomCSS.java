package seleniumDemo;

public class CustomCSS {
	
	//1) id --  #id
	//2)class-- .classname  , .c1.c2.c3 , htmltag.c1.c2.c3..cn
	//3)parent>child
	//4) css with one attribute 
	//   //a[id='tell']
	//  css with multiple attribute
	//  //a[id='username'][class='type']
	//5) contains in CSS
    //  input[id*='name'] -- > (input[id*='name123'])
    //6) starts with 
	//  input[id^='name']	
	//7) ends with
	// input[id$='name']
	//8)comma in css
	//div.name,input#password
	//9) parent child
	// xpath - //ul[@id='categories']/li
	// css  -  ul#categories>li
	
	//10)first of type in css
     //  ul#categories>li:first-of-type    -- > this wil select first element in the li list
	//   ul#categories>li:last-of-type     -- > this wil select last element in the li list
	
	// 11) nth of type>li:nth-of-type(1)
	 //    nth of type>li:nth-of-type(5)
	
	//12 ) sibling --  used to select an element that immediately follows another specified element and shares the same parent.
	// div.username+div.password     
	
	//13) to exclude one element if 2 elements of same attribute
	//   input.userdetails:not(.password)
	

}
