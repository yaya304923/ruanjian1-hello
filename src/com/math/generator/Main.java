package com.math.generator;

//黄翔瑞
//main



import com.math.generator.enums.NumberCount;
import com.math.generator.enums.OperatorType;
import com.math.generator.utils.FileUtils;
import com.math.generator.utils.FormatUtils;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExerciseConfig config = new ExerciseConfig();

        // 1. 让用户选择参与运算的数字数量（2个数/3个数）
        System.out.println("请选择参与运算的数字数量：");
        System.out.println("1. 2个数运算（如：a + b）");
        System.out.println("2. 3个数运算（如：a + b - c）");
        int numCountChoice = scanner.nextInt();
        // 根据用户选择设置数字数量（2或3）
        config.setNumCount(numCountChoice == 1 ? NumberCount.TWO_NUMBERS : NumberCount.THREE_NUMBERS);

        // 2. 让用户选择运算类型
        System.out.println("\n请选择运算类型：");
        System.out.println("1. 纯加法");
        System.out.println("2. 纯减法");
        System.out.println("3. 纯乘法");
        System.out.println("4. 纯除法");
        System.out.println("5. 加减混合");
        System.out.println("6. 乘除混合");
        System.out.println("7. 加减乘除混合");
        int opChoice = scanner.nextInt();
        config.setType(getOperatorTypeByChoice(opChoice));

        // 3. 让用户输入题目数量
        System.out.println("\n请输入题目数量（如50）：");
        int quantity = scanner.nextInt();
        config.setQuantity(quantity);

        // 4. 让用户选择每行显示数量
        System.out.println("\n请输入每行显示的题目数量（如5）：");
        int perLine = scanner.nextInt();
        config.setPerLine(perLine);

        // 5. 让用户输入CSV保存路径
        scanner.nextLine(); // 清空缓冲区
        System.out.println("\n请输入CSV文件保存路径：");
        String csvPath = scanner.nextLine();
        config.setCsvPath(csvPath);
//lalal
        // 生成题目
        MathExercise generator = new MathExercise(config);
        List<String> exercises = generator.generateExercises();

      // 打印和保存
        System.out.println("\n生成的题目：");
        FormatUtils.printExercises(exercises, config.getPerLine());
        try {
            FileUtils.writeToCSV(exercises, config.getCsvPath(), config.getPerLine());
            System.out.println("\n题目已保存至：" + csvPath);
        } catch (Exception e) {
            System.err.println("保存失败：" + e.getMessage());
        }

        scanner.close();
}

    // 辅助方法：将用户选择转换为运算类型枚举
    private static OperatorType getOperatorTypeByChoice(int choice) {
        switch (choice) {
            case 1: return OperatorType.ADD;
            case 2: return OperatorType.SUBTRACT;
            case 3: return OperatorType.MULTIPLY;
            case 4: return OperatorType.DIVIDE;
            case 5: return OperatorType.ADD_SUB;
            case 6: return OperatorType.MUL_DIV;
            case 7: return OperatorType.ALL_MIXED;
            default: throw new IllegalArgumentException("无效的运算类型选择");
        }
    }
}