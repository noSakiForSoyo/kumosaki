package com.nosakiforsoyo.server.model.util;

// MarkdownUtils.java
public class MarkdownUtils {

    // 去掉所有 Markdown 标记，返回纯文本
    public static String extractPlainText(String markdown) {
        if (markdown == null || markdown.isEmpty()) {
            return "";
        }

        return markdown
                // 去掉代码块
                .replaceAll("```[\\s\\S]*?```", "")
                // 去掉行内代码
                .replaceAll("`([^`]+)`", "$1")
                // 去掉标题 #
                .replaceAll("#+\\s*", "")
                // 去掉粗体/斜体
                .replaceAll("\\*\\*?|__?", "")
                // 去掉链接 [text](url) 保留 text
                .replaceAll("\\[([^\\]]+)\\]\\([^)]+\\)", "$1")
                // 去掉图片 ![alt](url)
                .replaceAll("!\\[[^\\]]*\\]\\([^)]+\\)", "")
                // 去掉引用 >
                .replaceAll("^>\\s*", "")
                // 去掉列表符号 - * +
                .replaceAll("^[\\-\\*\\+]\\s+", "")
                // 去掉 HTML 标签（如果有）
                .replaceAll("<[^>]+>", "")
                // 去掉多余换行
                .replaceAll("\\n+", " ")
                .trim();
    }

    // 截取指定长度并加省略号
    public static String truncate(String text, int maxLength) {
        if (text == null || text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength) + "...";
    }
}