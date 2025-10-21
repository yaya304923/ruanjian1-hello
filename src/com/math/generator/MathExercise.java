package com.math.generator;
//黄翔瑞
//核心类，生成符合规则的题目




import com.math.generator.enums.NumberCount;
import com.math.generator.enums.OperatorType;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MathExercise {
    private final ExerciseConfig config;
    private final Random random = new Random();
    // 数字范围：1-99（满足>0且<100）
    private static final int MIN_NUM = 1;
    private static final int MAX_NUM = 99;
    // 结果范围：1-99（满足>0且<100）
    private static final int MIN_RESULT = 1;
    private static final int MAX_RESULT = 99;

    public MathExercise(ExerciseConfig config) {
        this.config = config;
    }

    // 生成题目列表（带结果，严格符合规则）
    public List<String> generateExercises() {
        List<String> exercises = new ArrayList<>();
        for (int i = 0; i < config.getQuantity(); i++) {
            // 最多尝试100次，避免极端情况死循环
            String exercise = null;
            int attempts = 0;
            while (exercise == null && attempts < 100) {
                exercise = generateValidExercise();
                attempts++;
            }
            if (exercise == null) {
                throw new RuntimeException("生成题目失败，超过最大尝试次数");
            }
            exercises.add(exercise);
        }
        return exercises;
    }

    // 生成一道符合所有规则的题目
    private String generateValidExercise() {
        int numCount = config.getNumCount().getCount(); // 2或3个数
        OperatorType type = config.getType();

        // 1. 生成符合范围的数字（1-99）
        List<Integer> numbers = generateValidNumbers(numCount);

        // 2. 根据运算类型选择运算符
        List<Character> operators = getAvailableOperators(type);
        if (operators.isEmpty()) {
            return null;
        }

        // 3. 生成运算符列表（数量=数字数-1）
        List<Character> selectedOps = new ArrayList<>();
        for (int i = 0; i < numCount - 1; i++) {
            selectedOps.add(operators.get(random.nextInt(operators.size())));
        }

        // 4. 计算结果并校验范围（1-99）
        Integer result = calculateValidResult(numbers, selectedOps);
        if (result == null) {
            return null; // 结果无效，重新生成
        }

        // 5. 拼接题目（带结果）
        return buildExerciseString(numbers, selectedOps, result);
    }

    // 生成1-99的数字
    private List<Integer> generateValidNumbers(int count) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            numbers.add(random.nextInt(MAX_NUM - MIN_NUM + 1) + MIN_NUM);
        }
        return numbers;
    }

    // 根据运算类型获取允许的运算符（仅处理加减相关类型）
    private List<Character> getAvailableOperators(OperatorType type) {
        List<Character> operators = new ArrayList<>();
        switch (type) {
            case ADD:
                operators.add('+');
                break;
            case SUBTRACT:
                operators.add('-');
                break;
            case ADD_SUB:
                operators.add('+');
                operators.add('-');
                break;
            // 若需要其他运算类型，可在此扩展
            default:
                // 仅处理加减相关类型，其他类型返回空（避免不符合需求的运算）
                return operators;
        }
        return operators;
    }

    // 计算结果并校验（确保中间过程和最终结果都合法）
    private Integer calculateValidResult(List<Integer> numbers, List<Character> operators) {
        int result = numbers.get(0);

        for (int i = 0; i < operators.size(); i++) {
            char op = operators.get(i);
            int nextNum = numbers.get(i + 1);

            switch (op) {
                case '+':
                    result += nextNum;
                    // 加法中间结果若超过99，直接无效
                    if (result > MAX_RESULT) {
                        return null;
                    }
                    break;
                case '-':
                    // 减法必须保证被减数 > 减数（结果为正）
                    if (result <= nextNum) {
                        return null;
                    }
                    result -= nextNum;
                    // 减法结果若小于1，无效
                    if (result < MIN_RESULT) {
                        return null;
                    }
                    break;
                default:
                    return null; // 只处理加减
            }
        }

        // 最终结果必须在1-99之间
        return (result >= MIN_RESULT && result <= MAX_RESULT) ? result : null;
    }

    // 拼接题目字符串（如 "3 + 5 - 2 = 6"）
    private String buildExerciseString(List<Integer> numbers, List<Character> operators, int result) {
        StringBuilder sb = new StringBuilder();
        sb.append(numbers.get(0));
        for (int i = 0; i < operators.size(); i++) {
            sb.append(" ").append(operators.get(i)).append(" ").append(numbers.get(i + 1));
        }
        sb.append(" = ").append(result);
        return sb.toString();
    }
}