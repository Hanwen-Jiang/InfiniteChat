package com.lou.authenticationservice.utils;

/**
 * @ClassName SendMailUtil
 * @Description TODO
 * @Author Lou
 * @Date 2025/5/30 18:04
 */



import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.SimpleEmail;

public class SendMailUtil {


    public static void sendEmailCode(String targetEmail, String authCode) {
        try {
            String host = env("MAIL_HOST", "smtp.qq.com");
            String username = requiredEnv("MAIL_USERNAME");
            String password = requiredEnv("MAIL_PASSWORD");
            String fromName = env("MAIL_FROM_NAME", "Lou");
            int port = Integer.parseInt(env("MAIL_SSL_PORT", "465"));

            // 设置TLS协议
            System.setProperty("mail.smtp.ssl.protocols", "TLSv1.2");
            // 创建邮箱对象
            SimpleEmail mail = new SimpleEmail();
            // 设置发送邮件的服务器
            mail.setHostName(host);
            mail.setAuthentication(username, password);
            mail.setFrom(username, fromName);
            // 使用安全链接
            mail.setSSLOnConnect(true);
            // 接收用户的邮箱
            mail.addTo(targetEmail);
            // 邮件的主题(标题)
            mail.setSubject("注册验证码");
            // 邮件的内容
            mail.setMsg("您的验证码为:" + authCode+"(一分钟内有效)");
            mail.setSmtpPort(port);
            // 发送
            mail.send();
        } catch (EmailException e) {
            e.printStackTrace();
        }
    }

    private static String requiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException(name + " 未配置");
        }
        return value;
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }
}
