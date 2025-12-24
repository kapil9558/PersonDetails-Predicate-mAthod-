package com.nit.java8;
import java.util.function.Predicate;

class Person1
{
	String name;
	int age;
	String city;
	
	Person1(String name, int age, String city)
	{
		this.name = name;
		this.age = age;
		this.city = city;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
}
public class MainClass5
{
	public static void main(String []args)
	{
		Person1 p1 = new Person1("kapil", 25, "ambajogai");
		Predicate<Person1> k = per1 -> per1.getAge() >= 18;
		if(k.test(p1))
		{
			System.out.println("Person is Eligible for voting");
			System.out.println(p1);
		}
		else
		{
			System.out.println("Person is not Eligible for voting");
		}	
	}
}