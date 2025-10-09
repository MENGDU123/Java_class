//这是一个与方法重构有关的示例
class Person
{
	String name;
	int age;
	public Person()
	{ //无参数的构造方法
        this.name="name";
        this.age=18;
    }
    Person(String name,int age)
    { //有参数的构造方法
        this.name=name;
        this.age=age;
    }
    public void getinfo(){ //定义了一个方法
        System.out.println("name:"+this.name);
        System.out.println("age:"+this.age);
    }
}

public class Example_4_1 {
    public static void main(String[] args) { //这是一个默认的无参数构造方法
        Person p1 = new Person();
        p1.getinfo();
        Person p2 = new Person("mengdu",20);
        p2.getinfo();
        Person p3 = new Person("fengtang",19);
        p3.getinfo();
    }}