package com.hmall.user.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.Resource;

import java.time.Duration;

/**
 * JWT配置属性类
 * 用于读取application.yml或application.properties中以"hm.jwt"为前缀的配置项
 * 并将其自动映射到该类的字段中
 */
@Data
@ConfigurationProperties(prefix = "hm.jwt")
public class JwtProperties {
    /**
     * JWT密钥库文件位置
     * 对应配置项: hm.jwt.location
     * 例如: classpath:jwt.jks 或 file:/path/to/jwt.jks
     */
    private Resource location;
    
    /**
     * JWT密钥库密码
     * 对应配置项: hm.jwt.password
     */
    private String password;
    
    /**
     * JWT密钥别名
     * 对应配置项: hm.jwt.alias
     */
    private String alias;
    
    /**
     * JWT令牌有效期
     * 对应配置项: hm.jwt.token-ttl
     * 默认值为10分钟
     */
    private Duration tokenTTL = Duration.ofMinutes(10);
}
