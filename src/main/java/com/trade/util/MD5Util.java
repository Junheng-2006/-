package com.trade.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * MD5密码加密工具类
 */
public class MD5Util {
    /**
     * 对字符串进行MD5加密，返回32位小写加密字符串
     * @param source 原始明文密码
     * @return MD5加密后的字符串
     */
    public static String getMD5(String source) {
        if (source == null || source.length() == 0) {
            return null;
        }
        try {
            // 获取MD5加密算法实例
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            // 将字符串转为字节数组加密
            byte[] bytes = md5.digest(source.getBytes());
            StringBuilder sb = new StringBuilder();
            // 遍历字节数组转16进制字符串
            for (byte b : bytes) {
                int num = b & 0xff;
                String hex = Integer.toHexString(num);
                if (hex.length() == 1) {
                    sb.append("0");
                }
                sb.append(hex);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

}