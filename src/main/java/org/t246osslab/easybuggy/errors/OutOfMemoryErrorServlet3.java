package org.t246osslab.easybuggy.errors;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.t246osslab.easybuggy.core.servlets.AbstractServlet;

@SuppressWarnings("serial")
@WebServlet(urlPatterns = { "/oome3" })
public class OutOfMemoryErrorServlet3 extends AbstractServlet {

    // Limit the number of threads that can be created to prevent resource exhaustion
    private static final int MAX_THREADS = 10;
    private static int currentThreads = 0;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        synchronized (OutOfMemoryErrorServlet3.class) {
            if (currentThreads >= MAX_THREADS) {
                res.getWriter().write("Thread limit reached. Try again later.\n");
                return;
            }
            currentThreads++;
        }
        Thread t = new Thread() {
            @Override
            public void run() {
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    log.error("Exception occurs: ", e);
                } finally {
                    synchronized (OutOfMemoryErrorServlet3.class) {
                        currentThreads--;
                    }
                }
            }
        };
        t.start();
        res.getWriter().write("Thread started. Current threads: " + currentThreads + "\n");
    }
}
