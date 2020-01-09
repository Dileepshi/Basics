package seleniumDemo;

public class DifferentXpaths2 {
	
	//  Below is the difference between single slash and double slash
	
	// //div[@id='abc']//ui/a  --  this will get all the ui under div tag. so using  //double slash we can jump to required child element from parent
	// //div[@id='abc']/ui/a   --  this will get first child ui of div tag

	 // Example 1:
	// this is the path //table/body/tr/td/a[text()='abc']
	// to come to other td here and find an other element , use the xpath as folowing
	// a[text()='abc']//parent::td//preceding-sibling::td[1] -- so come to parent of anchor tag and then find the preceding sibling 
}
