package com.zh.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class TestFilter implements GlobalFilter , Ordered {


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //先获取ServerHttpRequest对象，注意不是HttpServletRequest
        ServerHttpRequest request = exchange.getRequest();

        System.out.println(request.getHeaders().get("Test"));

        List<String> value=request.getQueryParams().get("test");

        //判断是否包含test的参数，而且参数数值为1
        if(value!=null&&value.contains("1")){
            // 将ServerWebExchange向过滤的下一级传递（跟JavaWeb中的过滤器差不多）
            return chain.filter(exchange);
        }else{
            // 直接在这里响应，不再传递，然后返回响应值
            return exchange.getResponse().setComplete();
        }

    }

    @Override
    public int getOrder() {
        return 2;  // 0的位置最高
    }
}
