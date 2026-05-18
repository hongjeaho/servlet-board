package kr.or.kapanet.filter;

import javax.servlet.*;

import java.io.IOException;
import javax.servlet.annotation.WebFilter;

/**
 * 한글 인코딩 필터
 * <br>
 * Spring Boot 에서는 기본적으로 UTF-8 인코딩이 자동 설정됩니다.
 * 순수 Servlet 에서는 이 필터를 직접 만들어야 합니다.
 */
@WebFilter("/*")
public class EncodingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {
        // 필터 초기화 시 호출 (필요 없으면 비워둠)
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // 필터 소멸 시 호출 (필요 없으면 비워둠)
    }
}