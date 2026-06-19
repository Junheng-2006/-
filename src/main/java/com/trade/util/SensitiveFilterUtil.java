package com.trade.util;

import java.util.Arrays;
import java.util.List;

/**
 * 敏感词过滤工具，屏蔽手机号、微信、QQ等私下交易词汇
 */
public class SensitiveFilterUtil {
    // 预设敏感词库
    private static final List<String> SENSITIVE_WORDS = Arrays.asList(
            "微信", "wx", "手机号", "电话", "qq", "QQ", "加我", "私我", "线下转账", "支付宝"
    );

    /**
     * 过滤文本中的敏感词，替换为*
     * @param content 原始文本
     * @return 过滤后文本
     */
    public static String filter(String content) {
        if (content == null || content.length() == 0) {
            return content;
        }
        String result = content;
        for (String word : SENSITIVE_WORDS) {
            if (result.contains(word)) {
                // 匹配到敏感词替换为同等数量*
                StringBuilder star = new StringBuilder();
                for (int i = 0; i < word.length(); i++) {
                    star.append("*");
                }
                result = result.replace(word, star);
            }
        }
        return result;
    }

}