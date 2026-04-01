package com.ifantastici2.webmarket.application.controller.amministratore;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.Ordinante;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.result.TemplateManagerException;
import com.ifantastici2.webmarket.framework.result.TemplateResult;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class GestioneOrdinantiController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Amministratore");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            request.setAttribute("ordinanti", ((ApplicationDataLayer) request.getAttribute("datalayer")).getOrdinanteDAO().getAllOrdinanti());
            result.activate("gestione_ordinanti.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");
        try {
            if (request.getParameter("action") != null) {
                if (request.getParameter("action").equalsIgnoreCase("delete")) { // Cancellazione
                    int ordinanteID = Integer.parseInt(request.getParameter("ordinanteID"));
                    Ordinante ordinante = dl.getOrdinanteDAO().getOrdinanteByID(ordinanteID);
                    dl.getOrdinanteDAO().deleteOrdinante(ordinante);

                    action_default(request, response);
                } else if (request.getParameter("action").equalsIgnoreCase("edit")) { // Modifica
                    response.sendRedirect("modifica_ordinante?id=" + request.getParameter("ordinanteID"));
                } else { // Aggiunta
                    response.sendRedirect("aggiungi_ordinante");
                }
            }
            else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException | DataException e) {
            handleError(e, request, response);
        }
    }
}