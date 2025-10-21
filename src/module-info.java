/**
 * 
 */
/**
 * 
 */
module ruanjian1 {
	// 导出核心包（供测试访问，若测试在同一模块内可省略）
    exports com.math.generator;
    exports com.math.generator.enums;
    exports com.math.generator.utils;

    // 允许测试模块访问本模块的内部类（可选，若测试在同一模块）
    opens com.math.generator to org.junit.jupiter.api;
    opens com.math.generator.test to org.junit.jupiter.api;

    // 依赖JUnit 5的模块（必须声明，否则测试类找不到JUnit注解）
    requires org.junit.jupiter.api;
    requires org.junit.jupiter.engine;
}