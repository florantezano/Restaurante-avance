package config;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import utils.Constantes;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String path = req.getServletPath();
        String ctx = req.getContextPath();

        if (esRutaPublica(path)) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute(Constantes.SESSION_USUARIO) == null) {
            res.sendRedirect(ctx + "/login.jsp");
            return;
        }
        chain.doFilter(request, response);
    }

    private boolean esRutaPublica(String path) {
        return path.equals("/login.jsp")
                || path.equals("/index.jsp")
                || path.equals("/index.html")
                || path.equals("/LoginServlet")
                || path.startsWith("/css/");
    }
}
