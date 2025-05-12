package seleniumbasics3;

import org.testng.annotations.Test;

public class AbstractExample2 extends AbstractExample{
	
	//An abstract class is a class that is declared with abstract keyword.
	//An abstract method is a method that is declared without an implementation.
	//An abstract class may or may not have all abstract methods. Some of them can be concrete methods
	//A method defined abstract must always be redefined in the subclass,thus making overriding compulsory OR either make subclass itself abstract.
	//Any class that contains one or more abstract methods must also be declared with abstract keyword.
	//There can be no object of an abstract class.That is, an abstract class can not be directly instantiated with the new operator.
	//An abstract class can have parametrized constructors and default constructor is always present in an abstract class.

	@Test
	public void add() {

		System.out.println("normal class");

	}

	@Test
	@Override// this method is inherited from abstract class. So ,abstract methods can be written in abstract classes and
	// those methods will not have any body. so it can inheriated by an other class and write its own body
	void sub() {
     System.out.println("abstract class");		
	}

	
	
	

}
