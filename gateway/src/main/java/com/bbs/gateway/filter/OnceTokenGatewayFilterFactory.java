package com.bbs.gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractNameValueGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;
/**
 *
 */
/**
 * 一次性令牌网关过滤器工厂类
 * 用于在响应中添加一次性令牌头信息，支持UUID和JWT两种令牌类型
 */
@Component
public class OnceTokenGatewayFilterFactory extends AbstractNameValueGatewayFilterFactory {


    /**
     * 应用过滤器配置，创建网关过滤器实例
     * @param config 名称值配置对象，包含令牌类型配置信息
     * @return 网关过滤器实例，用于在响应中添加令牌头信息
     */
    @Override
    public GatewayFilter apply(NameValueConfig config) {
        return new GatewayFilter() {
            @Override
            public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
                // 在请求处理完成后，向响应头中添加一次性令牌
                return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                    ServerHttpResponse response = exchange.getResponse();
                    HttpHeaders headers = response.getHeaders();
                    String value = config.getValue() ;

                    // 根据配置值生成对应的UUID令牌
                    if ("uuid".equalsIgnoreCase(value)){
                        value = UUID.randomUUID().toString();
                    }

                    // 根据配置值生成对应的JWT令牌
                    if ("jwt".equalsIgnoreCase(value)){
                        //模拟生成jwt
                        value ="eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJtb2NrLXVzZXItaWQiLCJ1c2VybmFtZSI6InRlc3RVc2VyIiwicm9sZSI6IlVTRVIiLCJpYXQiOjE3MDM2NzQ4NTksImV4cCI6MTcwMzc2MTI1OX0.mock-signature-for-testing\n";
                    }
                    headers.add(config.getName(),value);
                }));
            }
        };
    }
}

