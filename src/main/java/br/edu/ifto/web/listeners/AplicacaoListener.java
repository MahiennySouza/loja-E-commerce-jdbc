package br.edu.ifto.web.listeners;

import br.edu.ifto.web.dao.ConnectionFactory;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AplicacaoListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext c = event.getServletContext();

        c.setAttribute("inicioAplicacao", new Date());
        c.setAttribute("sessoesAtivas", new AtomicInteger(0));


        try (Connection co = ConnectionFactory.getConnection()) {
            c.log( co.getMetaData().getURL());
        } catch (Exception e) {
            c.log("Falha", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        event.getServletContext().log("Aplicação encerrada.");
    }
}
