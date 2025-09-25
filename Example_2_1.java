//这是一个简单数组的示例。
//通过for循环，分别正向、逆向读取数组。
public class Example_2_1 {
    public static void main(String[] args) { //新建一个主类
        int i; //新建整型的变量
        int[] a = new int[5]; //定义了一个数组
        for (i = 0; i < 5; i++) { //这是for循环，相应一眼就能够看懂
            a[i] = i;
            System.out.print(a[i] + " ");
        }
        System.out.println();
        for (i = a.length - 1; i >= 0; i--) { //a.length输出数组a的长度
            System.out.print(a[i] + " ");
        }
    }
}