package com.bbs.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
/**
 * 全局过滤器
 * 输出请求路径，开始时间，结束，耗时的日志
 */
@Component
@Slf4j
public class RtGlobalFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        ServerHttpResponse response = exchange.getResponse();

        String uri = request.getURI().toString() ;
        long start = System.currentTimeMillis();
        log.info("请求路径：{},开始时间：{}", uri, start);

        //=============================以上是前置逻辑==============================
        Mono<Void> filter = chain.filter(exchange)
                .doFinally(signalType -> {
                    //===========================以下是后置逻辑==============================
                    long end = System.currentTimeMillis();
                    log.info("请求结束：{},结束时间：{}，耗时：{}ms", uri,end, end-start);
                }); // 返回结果

        return filter;

    }

    @Override
    public int getOrder() {
        return 0;
    }
}
