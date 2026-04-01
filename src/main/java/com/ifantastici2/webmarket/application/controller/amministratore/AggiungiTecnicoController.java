package com.ifantastici2.webmarket.application.controller.amministratore;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.Tecnico;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.result.TemplateManagerException;
import com.ifantastici2.webmarket.framework.result.TemplateResult;
import com.ifantastici2.webmarket.framework.security.SecurityHelpers;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;

public class AggiungiTecnicoController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Amministratore");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        TemplateResult result = new TemplateResult(getServletContext());
        result.activate("aggiungi_tecnico.ftl", request, response);
    }

    private void action_aggiungi_tecnico(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            Tecnico tecnico = dl.getTecnicoDAO().createTecnico();
            tecnico.setEmail(email);
            tecnico.setUsername(username);
            tecnico.setPassword(SecurityHelpers.getPasswordHashPBKDF2(password));
            dl.getTecnicoDAO().storeTecnico(tecnico);

            response.sendRedirect("gestione_tecnici");
        } catch (NoSuchAlgorithmException | InvalidKeySpecException | DataException e) {
            handleError(e, request, response);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("action") != null) {
                action_aggiungi_tecnico(request, response);
            } else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException e) {
            handleError(e, request, response);
        }
    }
}