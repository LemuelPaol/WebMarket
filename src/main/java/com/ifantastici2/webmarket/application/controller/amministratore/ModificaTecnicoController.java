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

public class ModificaTecnicoController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Amministratore");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            request.setAttribute("tecnico", ((ApplicationDataLayer) request.getAttribute("datalayer")).getTecnicoDAO().getTecnicoByID(Integer.parseInt(request.getParameter("id"))));
            result.activate("modifica_tecnico.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    private void action_modifica_tecnico(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        String id = request.getParameter("tecnicoID");
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            Tecnico tecnico = dl.getTecnicoDAO().getTecnicoByID(Integer.parseInt(id));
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
                action_modifica_tecnico(request, response);
            } else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException e) {
            handleError(e, request, response);
        }
    }
}