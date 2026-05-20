package util;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            sce.getServletContext().log("Driver MySQL cargado correctamente.");
        } catch (ClassNotFoundException e) {
            sce.getServletContext().log(
                    "ERROR: Falta mysql-connector-j en WEB-INF/lib. Reinicie Tomcat tras Clean and Build.",
                    e);
        }
    }
}
