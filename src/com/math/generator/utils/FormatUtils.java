package com.math.generator.utils;

import java.util.List;

//黄翔瑞
//格式化输出（如控制台打印）



public class FormatUtils {
    /**
     * 打印题目，每行按指定数量显示，且自动对齐
     * @param exercises 题目列表
     * @param perLine 每行显示的题目数量
     */
    public static void printExercises(List<String> exercises, int perLine) {
        // 遍历所有题目
        for (int i = 0; i < exercises.size(); i++) {
            String exercise = exercises.get(i);
            // 格式化：占25个字符宽度，左对齐（确保不同长度的题目能对齐）
            System.out.printf("%-25s", exercise); 
            
            // 每满perLine个题目，换行
            if ((i + 1) % perLine == 0) {
                System.out.println(); // 换行
            }
        }
    }
}