/**
/ 该示例代码直观地帮你了解 什么是类、什么是对象
**/
public class Example_3_2 { //这是一个类
    private String name; //私有成员变量
    private int age;

    //无参数构造方法
    public Example_3_2() {
    }

    //有参数够找方法，设定name和age值
    public Example_3_2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    //Setter方法，设置name
    public void setName(String name) {
        this.name = name;
    }
    //Setter方式，设置age
    public void setAge(int age) {
        this.age = age;
    }
    //Getter方式，获取name
    public String getName() {
        return name;
    }
    //Getter方式，获取age
    public int getAge() {
        return age;
    }
}

class Demo {
    public static void main(String[] args) {
        Example_3_2 zhang = new Example_3_2();//创建对象，无参数构造方法
        //使用setter方式设置属性值。
        zhang.setName("zhang");
        zhang.setAge(20);
        //使用getter方式获得属性值
        System.out.println("name:" + zhang.getName());
        System.out.println("age:" + zhang.getAge());

        //这是另外一种创建对象的方式：有参数构造的方式
        Example_3_2 li = new Example_3_2("li",25);
        System.out.println("name:" + li.getName());
        System.out.println("age:" + li.getAge());
    }
}