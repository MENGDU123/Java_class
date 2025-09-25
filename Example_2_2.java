// 这是有关二维数组（复合数组）的演示
public class Example_2_2{
    public static void main(String[] args) {
        // 静态初始化二维数组 - 修正语法错误（缺少逗号）
        int[][] a = {{1, 2}, {3, 4}, {5, 6}}; // 3行2列的二维数组

        // 动态初始化二维数组
        int rows = 3;    // 定义行数
        int cols = 2;    // 定义列数
        int[][] b = new int[rows][cols]; // 创建3行2列的二维数组

        // 填充动态数组：将数组a的数据复制到数组b中
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                b[i][j] = a[i][j]; // 将a数组的元素赋值给b数组对应位置
            }
        }
        //打印数组内容进行验证
        System.out.println("数组a的内容：");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println(); // 换行
        }

        System.out.println("数组b的内容：");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
    }
}
