package com.math.generator.enums;
//黄翔瑞
//定义参与运算的数字数量
public enum NumberCount {
    TWO_NUMBERS(2),  // 2个数运算
    THREE_NUMBERS(3); // 3个数运算

    private final int count;
    NumberCount(int count) { this.count = count; }
    public int getCount() { return count; }
}