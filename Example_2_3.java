/**
 * 数组复制示例程序
 * 演示System.arraycopy()方法的使用
 */
public class Example_2_3 {
    public static void main(String[] args) {
        // 1. 创建并初始化源数组array_a
        // 包含数字1到7，共7个元素
        int array_a[] = new int[] {1,2,3,4,5,6,7};

        // 2. 创建目标数组array_b
        // 注意：int[]表示整数数组类型，new int[5]创建长度为5的数组
        // 数组初始值都为0：[0, 0, 0, 0, 0]
        int[] array_b = new int[5];  // 修正：添加方括号表示数组类型

        // 3. 使用System.arraycopy()方法复制数组
        // 参数说明：
        // - array_a: 源数组（从哪里复制）
        // - 0:       从源数组的索引0位置开始复制（第一个元素）
        // - array_b: 目标数组（复制到哪里）
        // - 2:       复制到目标数组的索引2位置（第三个位置）
        // - 3:       复制3个元素
        // 效果：将array_a的前3个元素(1,2,3)复制到array_b的第3、4、5个位置
        System.arraycopy(array_a, 0, array_b, 2, 3);

        // 4. 打印源数组array_a的内容
        System.out.print("源数组array_a: ");
        for (int x : array_a) {
            System.out.print(x + " ");
        }

        // 5. 打印目标数组array_b的内容（查看复制结果）
        System.out.print("\n目标数组array_b: ");
        for (int x : array_b) {
            System.out.print(x + " ");
        }

        // 6. 添加说明文字，帮助理解复制结果
        System.out.println("\n\n=== 复制结果说明 ===");
        System.out.println("array_b复制前: [0, 0, 0, 0, 0]");
        System.out.println("array_b复制后: 将array_a的前3个元素(1,2,3)复制到了第3、4、5个位置");
        System.out.println("所以结果是: [0, 0, 1, 2, 3]");
    }
}