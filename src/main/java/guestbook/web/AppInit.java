package guestbook.web;


import guestbook.db.CommentDao;
import jakarta.servlet.*;

public class AppInit implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            new CommentDao().init();
        } catch (Exception e) {
            throw new RuntimeException("DB init failed", e);
        }
    }
}
