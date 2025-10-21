package com.math.generator.utils;
//黄翔瑞
//处理 CSV 文件写入
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileUtils {

    /**
     * 将题目列表写入CSV文件
     * @param exercises 题目列表（如["1 + 2 = ", "3 - 1 = "]）
     * @param path CSV文件路径（如"exercises.csv"）
     * @param perLine 每行显示的题目数量
     * @throws IOException 当文件写入失败时抛出
     */
    public static void writeToCSV(List<String> exercises, String path, int perLine) throws IOException {
        // 校验输入参数
        if (exercises == null || exercises.isEmpty()) {
            throw new IllegalArgumentException("题目列表不能为空");
        }
        if (path == null || path.trim().isEmpty()) {
            throw new IllegalArgumentException("文件路径不能为空");
        }
        if (perLine < 1) {
            throw new IllegalArgumentException("每行题目数量必须大于0");
        }

        // 使用BufferedWriter写入，指定UTF-8编码避免中文乱码
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(path), StandardCharsets.UTF_8))) {

            StringBuilder lineBuilder = new StringBuilder();
            int count = 0;

            for (String exercise : exercises) {
                // 清除题目中可能存在的逗号（避免破坏CSV格式）
                String cleanedExercise = exercise.replace(",", "，");
                lineBuilder.append(cleanedExercise);
                count++;

                // 每满perLine个题目，写入一行并重置缓冲区
                if (count % perLine == 0) {
                    writer.write(lineBuilder.toString());
                    writer.newLine(); // 换行
                    lineBuilder.setLength(0); // 清空缓冲区
                } else if (count != exercises.size()) {
                    // 不是最后一个题目且未满一行时，添加逗号分隔
                    lineBuilder.append(",");
                }
            }

            // 处理最后一行未满perLine的情况
            if (lineBuilder.length() > 0) {
                writer.write(lineBuilder.toString());
            }
        }
    }
}