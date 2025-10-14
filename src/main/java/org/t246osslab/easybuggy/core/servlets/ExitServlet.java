package org.t246osslab.easybuggy.core.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet(urlPatterns = { "/exit" })
public class ExitServlet extends AbstractServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        // Only allow shutdown if the user is authenticated and has admin privileges
        if (req.getSession(false) != null && req.isUserInRole("admin")) {
            log.info("EasyBuggy is successfully shut down by a /exit request.");
            System.exit(0);
        } else {
            log.warn("Unauthorized shutdown attempt to /exit endpoint.");
            res.sendError(HttpServletResponse.SC_FORBIDDEN, "You are not authorized to perform this action.");
        }
    }
}
