package com.ifantastici2.webmarket.application;

import com.ifantastici2.webmarket.framework.controller.AbstractBaseController;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

public abstract class ApplicationBaseController extends AbstractBaseController {
    protected List<String> ruoliAutorizzati;

    @Override
    protected DataLayer createDataLayer(DataSource ds) throws ServletException {
        try {
            return new ApplicationDataLayer(ds);
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    @Override
    protected void processBaseRequest(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        if(ruoliAutorizzati != null && session != null && session.getAttribute("role") != null) {
            String ruolo = (String) session.getAttribute("role");
            if (!this.ruoliAutorizzati.contains(ruolo)) {
                handleError("Utente non autorizzato!", request, response);
                return;
            }
        }
        super.processBaseRequest(request, response);
    }
}