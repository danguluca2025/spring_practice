package jp.co.sss.practice.p11.q01.filter;

import java.io.IOException;

import org.springframework.stereotype.Component;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class URLCheckFilter extends HttpFilter{
	@Override
	protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		// TODO 自動生成されたメソッド・スタブ
		String requestURL = request.getRequestURI();
		if(requestURL.contains("filter")) {
			
			//リクエストURLのすべてを出力したい場合
//			String url = ((HttpServletRequest)request).getRequestURL().toString();
//			System.out.println("" + url);
			
			//URIだけ出力したい（local:[port]を無きにする）場合
			String myURIString = ((HttpServletRequest)request).getRequestURI();
			
			System.out.println("###URLCheckFilter requestURL:" + myURIString);
			if(requestURL.endsWith("/abc")) {
				response.sendRedirect("/practice/filter/xyz");
				return;
			}else {
				chain.doFilter(request, response);
				
			}
		}
	}
}
