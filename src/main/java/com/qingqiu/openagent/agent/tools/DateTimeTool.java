package com.qingqiu.openagent.agent.tools;

import cn.hutool.core.date.DateTime;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

/**
 * @author: qingqiugeek
 * @date: 2026/5/11 18:34
 * @description: DateTime agent tool
 */

@Component
public class DateTimeTool implements ITool {

    public static final String TOOL_NAME = "获取当前时间工具";

    @Override
    public String getName() {
        return TOOL_NAME;
    }

    @Override
    public String getDescription() {
        return "获取当前日期时间";
    }

    @Override
    public ToolType getType() {
        return ToolType.FIXED;
    }

    // @Tool(name = TOOL_NAME, value = "Get current dateTime")
    public String dateTimeTool() {
        return DateTime.now().toString();
    }
}
