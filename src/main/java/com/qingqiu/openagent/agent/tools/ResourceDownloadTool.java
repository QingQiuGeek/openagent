package com.qingqiu.openagent.agent.tools;

import static com.qingqiu.openagent.constant.Common.FILE_SAVE_DIR;

import cn.hutool.core.io.FileUtil;
import cn.hutool.http.HttpUtil;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import java.io.File;
import org.springframework.stereotype.Component;

/**
 * @author: qingqiugeek
 * @date: 2026/5/6 17:46
 * @description: ResourceDownload agent tool
 */
@Component
public class ResourceDownloadTool implements ITool {

    public static final String TOOL_NAME = "资源下载工具";

    @Override
    public String getDescription() {
        return "从网络下载资源到本地";
    }

    @Override
    public String getName() {
        return TOOL_NAME;
    }

    @Override
    public ToolType getType() {
        return ToolType.OPTIONAL;
    }

//    @Tool(name = TOOL_NAME, value = "Download a remote resource (image / pdf / file) by URL and save it locally, returns the saved file path")
    public String resourceDownloadTool(
            @P(value = "Full URL of the remote resource to download, including http/https scheme")
            String url,
            @P(value = "Local filename to save the downloaded resource as, e.g. image.png")
            String fileName) {
        String fileDir = FILE_SAVE_DIR + "/download";
        String filePath = fileDir + "/" + fileName;
        try {
            // 创建目录
            FileUtil.mkdir(fileDir);
            // 使用 Hutool 的 downloadFile 方法下载资源
            HttpUtil.downloadFile(url, new File(filePath));
            return "Resource downloaded successfully to: " + filePath;
        } catch (Exception e) {
            return "Error downloading resource: " + e.getMessage();
        }
    }
}
