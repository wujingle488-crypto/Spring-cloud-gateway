package edu.biwu.springcloudgateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractNameValueGatewayFilterFactory;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

// /order/101?date=17232323 ==网关==> 过滤器==>order/101?date= yyyy-MM-dd HH:mm:ss =>路由到目标服务
@Component
public class DateConvertGatewayFilterFactory extends AbstractNameValueGatewayFilterFactory {
    @Override
    public GatewayFilter apply(NameValueConfig config) {
        //1.返回一个GatewayFilter的匿名内部类对象(Lambda表达式写法)
        return (exchange, chain) -> {
            //2.获取请求路径中的参数 date=xxx
            ServerHttpRequest request = exchange.getRequest();
            MultiValueMap<String, String> queryParams = request.getQueryParams();
            String dateValue = queryParams.getFirst("date");

            //3.如果dateValue不为空在处理
            if (StringUtils.hasText(dateValue)) {
                //4.将dateValue中的毫秒值转换成指定的日期格式
                //将毫秒值转换成LocalDateTime的对象
                LocalDateTime dateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(dateValue)),
                        ZoneId.systemDefault());
                //5.将LocalDateTime中封装的日期转换成配置文件中指定的pattern的格式
                String formatDate = dateTime.format(DateTimeFormatter.ofPattern(config.getValue()));

                //6.设置新的请求参数
                LinkedMultiValueMap<String, String> updateParams = new LinkedMultiValueMap<>();
                updateParams.set("date", formatDate);

                //7.使用新的查询参数,构建一个新的请求路径: 请求路径?date=xxx
                URI updateUri = UriComponentsBuilder.fromUri(request.getURI())
                        .replaceQueryParams(updateParams)
                        .build().toUri();

                //8.使用新的请求路径构建一个完整请求: http://localhost:xxx/请求路径?date=xxx
                //例如 http://localhost:8080/order?date=2027-10-11 20:00:00
                ServerHttpRequest updateRequest = request.mutate().uri(updateUri).build();

                //9.放行访问服务
                return chain.filter(exchange.mutate().request(updateRequest).build());
            }
            //10.如果dateValue值为空则直接放行
            return chain.filter(exchange);
        };
    }
}
