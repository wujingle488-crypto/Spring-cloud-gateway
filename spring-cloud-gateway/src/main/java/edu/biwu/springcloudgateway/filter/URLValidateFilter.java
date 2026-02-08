package edu.biwu.springcloudgateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * 全局URL校验过滤器
 * 实现一个需求:
 * 访问当前系统的任意模块的URL都需要是合法的URL。这里所谓合法的URL指的是请求中携带了 token 请求参数。
 * 由于是对所有请求的 URL 都要进行验证，所以这里就需要定义一个 Global Filter，可以应用到所有路由中。
 */
@Order(value = Ordered.HIGHEST_PRECEDENCE)//最高优先级
@Component
public class URLValidateFilter implements GlobalFilter {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //1.获取请求路径中的token
        String token = exchange.getRequest().getQueryParams().getFirst("token");

        //2.如果token不为空则证明携带正常放行
        if (StringUtils.hasText(token)) {
            return chain.filter(exchange);
        }

        //3.如果token为空,响应给客户端状体码401(未授权)
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();//直接完成这个请求和响应(不正常放行)
    }
}
