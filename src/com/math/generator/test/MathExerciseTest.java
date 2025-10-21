package com.math.generator.test;
//黄翔瑞
//junit5测试类
import org.junit.jupiter.api.Test;

import com.math.generator.ExerciseConfig;
import com.math.generator.MathExercise;
import com.math.generator.enums.NumberCount;
import com.math.generator.enums.OperatorType;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class MathExerciseTest {
    @Test
    public void testResultRange() {
        // 测试生成的题目结果是否在0-100之间
        ExerciseConfig config = new ExerciseConfig();
        config.setQuantity(100);
        config.setType(OperatorType.ALL_MIXED);
        config.setNumCount(NumberCount.THREE_NUMBERS);

        MathExercise generator = new MathExercise(config);
        List<String> exercises = generator.generateExercises();
        // 解析题目计算结果，断言结果>0且<100
    }

    @Test
    public void testDivideIsInteger() {
        // 测试除法是否为整数结果
    }
}