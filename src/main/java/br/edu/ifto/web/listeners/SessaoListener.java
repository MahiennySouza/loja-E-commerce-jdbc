package br.edu.ifto.web.listeners;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class SessaoListener implements HttpSessionListener {

    @Override
    public void sessionCreated(HttpSessionEvent evento) {

        ServletContext contexto = evento.getSession().getServletContext();

        AtomicInteger contador = (AtomicInteger) contexto.getAttribute("sessoesAtivas");

        if (contador != null) {
            contador.incrementAndGet();
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent evento) {

        ServletContext contexto = evento.getSession().getServletContext();
        AtomicInteger contador = (AtomicInteger) contexto.getAttribute("sessoesAtivas");

        if (contador != null) {
            contador.updateAndGet(valor -> Math.max(0, valor - 1));
        }
    }
}