package com.trade.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

/**
 * 图片上传工具类
 */
public class UploadUtil {
    // 允许上传的图片后缀
    private static final String[] IMAGE_SUFFIX = {"jpg", "jpeg", "png", "gif"};
    // 上传文件夹相对路径
    public static final String UPLOAD_FOLDER = "upload";

    /**
     * 处理文件上传
     * @param request 请求对象
     * @param partName 前端文件上传input的name属性名
     * @return 上传成功后的图片相对路径
     * @throws IOException 文件读写异常
     * @throws javax.servlet.ServletException 文件获取异常
     */
    public static String uploadImage(HttpServletRequest request, String partName) throws IOException, javax.servlet.ServletException {
        // 1. 获取上传文件对象
        Part part = request.getPart(partName);
        // 2. 获取原始文件名
        String originFileName = part.getSubmittedFileName();
        if (originFileName == null || originFileName.length() == 0) {
            return null;
        }
        // 3. 获取文件后缀
        String suffix = originFileName.substring(originFileName.lastIndexOf(".") + 1).toLowerCase();
        // 4. 校验文件格式是否为图片
        boolean isImage = false;
        for (String s : IMAGE_SUFFIX) {
            if (s.equals(suffix)) {
                isImage = true;
                break;
            }
        }
        if (!isImage) {
            throw new IOException("仅支持jpg/png/gif图片格式");
        }
        // 5. 生成唯一文件名，UUID防止重名覆盖
        String uniqueName = UUID.randomUUID().toString().replace("-", "") + "." + suffix;
        // 6. 获取服务器真实上传目录
        String realPath = request.getServletContext().getRealPath("/" + UPLOAD_FOLDER);
        File uploadDir = new File(realPath);
        // 文件夹不存在则创建
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        // 7. 写入文件
        part.write(realPath + File.separator + uniqueName);
        // 返回可访问的图片相对路径
        return UPLOAD_FOLDER + "/" + uniqueName;
    }
}