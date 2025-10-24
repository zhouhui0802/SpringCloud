package com.zh.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.config.annotation.configurers.ClientDetailsServiceConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configuration.AuthorizationServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableAuthorizationServer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerEndpointsConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerSecurityConfigurer;

import javax.annotation.Resource;

@Configuration
@EnableAuthorizationServer
public class OAuth2Configuration extends AuthorizationServerConfigurerAdapter {

    @Resource
    private AuthenticationManager authenticationManager;

    private final BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder();

    /*
    这个方法是对客户端进行配置，一个验证服务器可以设置多个客户端
    这些指定的客户端可以按照下面的方式进行验证
    @param clients 客户端配置工具
     */

    @Override
    public void configure(ClientDetailsServiceConfigurer clients) throws Exception {
        clients.inMemory()// 直接硬编码
                .withClient("web")  //客户端名称
                .secret(bCryptPasswordEncoder.encode("654321")) // 与客户端分享secret
                .autoApprove(false)  //自动审批
                .scopes("book","user","borrow") //授权范围
                .authorizedGrantTypes("client_credentials","password","implicit","authorization_code", "refresh_token");
        /*
        授权模式  一共支持五种
         */
    }

    @Override
    public void configure(AuthorizationServerSecurityConfigurer security) throws Exception {
        security.passwordEncoder(bCryptPasswordEncoder) //编码设置为bCryptPasswordEncoder
                .allowFormAuthenticationForClients()  //允许用户使用表单验证
                .checkTokenAccess("permitAll()"); //允许所有的Token携带请求
    }

    @Override
    public void configure(AuthorizationServerEndpointsConfigurer endpoints) throws Exception {
        endpoints.authenticationManager(authenticationManager);
    }
}
