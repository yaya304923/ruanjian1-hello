package com.math.generator;
//黄翔瑞
//存储生成题目的配置参数
import com.math.generator.enums.NumberCount;
import com.math.generator.enums.OperatorType;

public class ExerciseConfig {
    private int quantity;          // 题目数量（如50、80）
    private OperatorType type;     // 运算类型
    private NumberCount numCount;  // 数字数量（2或3）
    private int perLine;           // 每行显示数量（如5）
    private String csvPath;        // CSV保存路径
    private int digitCount; // 2=两位数，3=三位数

    // 无参构造器（便于实例化后通过setter设置参数）
    public ExerciseConfig() {
    }

    // 全参构造器（便于一次性设置所有参数）
    public ExerciseConfig(int quantity, OperatorType type, NumberCount numCount, int perLine, String csvPath) {
        this.quantity = quantity;
        this.type = type;
        this.numCount = numCount;
        this.perLine = perLine;
        this.csvPath = csvPath;
    }

    // Getter和Setter方法
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        // 校验题目数量为正整数（题目数量不能小于1）
        if (quantity < 1) {
            throw new IllegalArgumentException("题目数量必须大于0");
        }
        this.quantity = quantity;
    }

    public OperatorType getType() {
        return type;
    }

    public void setType(OperatorType type) {
        // 校验运算类型不为null
        if (type == null) {
            throw new IllegalArgumentException("运算类型不能为空");
        }
        this.type = type;
    }

    public NumberCount getNumCount() {
        return numCount;
    }

    public void setNumCount(NumberCount numCount) {
        // 校验数字数量不为null
        if (numCount == null) {
            throw new IllegalArgumentException("数字数量类型不能为空");
        }
        this.numCount = numCount;
    }

    public int getPerLine() {
        return perLine;
    }

    public void setPerLine(int perLine) {
        // 校验每行显示数量为正整数（至少1列）
        if (perLine < 1) {
            throw new IllegalArgumentException("每行显示数量必须大于0");
        }
        this.perLine = perLine;
    }

    public String getCsvPath() {
        return csvPath;
    }
    
    public int getDigitCount() 
    
    { return digitCount; }

    public void setDigitCount(int digitCount) {
        if (digitCount != 2 && digitCount != 3) {
            throw new IllegalArgumentException("请选择2或3位数");
        }
        this.digitCount = digitCount;
    }

    public void setCsvPath(String csvPath) {
        // 简单校验路径不为空（实际场景可根据需求加强，如检查文件后缀等）
        if (csvPath == null || csvPath.trim().isEmpty()) {
            throw new IllegalArgumentException("CSV文件路径不能为空");
        }
        this.csvPath = csvPath;
    }
}