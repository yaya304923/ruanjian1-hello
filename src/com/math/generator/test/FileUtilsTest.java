package com.math.generator.test;
//黄翔瑞
//测试FileUtils类的 CSV 文件写入功能
import org.junit.jupiter.api.Test;

import com.math.generator.utils.FileUtils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileUtilsTest {

    @Test
    public void testWriteToCSV() throws Exception {
        // 准备测试数据：3道题，每行2列
        List<String> exercises = new ArrayList<>();
        exercises.add("1 + 2 = ");
        exercises.add("5 - 3 = ");
        exercises.add("4 * 2 = ");
        String testPath = "test_exercises.csv";

        // 执行写入操作
        FileUtils.writeToCSV(exercises, testPath, 2);

        // 验证文件是否存在
        File csvFile = new File(testPath);
        assertTrue(csvFile.exists(), "CSV文件未生成");

        // 验证文件内容（每行2列，最后一行可能不足）
        List<String> lines = Files.readAllLines(Paths.get(testPath));
        assertEquals(2, lines.size(), "行数不符合预期"); // 3道题每行2列 → 2行
        assertEquals("1 + 2 = ,5 - 3 = ", lines.get(0), "第一行内容错误");
        assertEquals("4 * 2 = ", lines.get(1), "第二行内容错误");

        // 清理测试文件
        csvFile.delete();
    }
}