package bs.exception;

import bbs.common.Result;
import com.alibaba.csp.sentinel.adapter.spring.webmvc_v6x.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;
/**
 * 自定义限流异常处理
 */
@Component
public class MyBlockException implements BlockExceptionHandler {
    // Jackson
    private ObjectMapper objectMapper = new ObjectMapper();

    // 处理限流异常
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       String resourceName, BlockException e) throws Exception {
        response.setStatus(429);  // 429 Too Many Requests
        response.setContentType("application/json;charset=utf-8");
        PrintWriter writer = response.getWriter();

        Result<Object> error = Result.error("500", resourceName + "被限流了" + e.getClass());
        String s = objectMapper.writeValueAsString(error);
        writer.write(s);
        writer.flush();
        writer.close();
    }
}
