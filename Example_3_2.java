/**
/ 该示例代码直观地帮你了解 什么是类、什么是对象
**/
public class Example_3_2 { //这是一个类
    private String name; //私有成员变量
    private int age;
    public Example_3_2(String name, int age) { //Setter方法，设定name和age值
        this.name = name;
        this.age = age;
    }
    public String getName() { //Getter方式，获取name
        return name;
    }
    public int getAge() { //Getter方式，获取age
        return age;
    }
}