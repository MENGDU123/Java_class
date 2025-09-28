/**
 * 引入外部类的演示，就像Python导入库一样。
 */

import java.util.Scanner; //导入键盘类
public class Example_3_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //提示用户输入成绩数量
        int n = sc.nextInt();
        //初始化成绩数组
        int[] grades = new int[n];
        for (int i = 0; i < n; i++) {
            grades[i] = sc.nextInt();
        }
    }
}

