package com.ifantastici2.webmarket.application.controller.amministratore;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.Tecnico;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.result.TemplateManagerException;
import com.ifantastici2.webmarket.framework.result.TemplateResult;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class GestioneTecniciController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Amministratore");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            request.setAttribute("tecnici", ((ApplicationDataLayer) request.getAttribute("datalayer")).getTecnicoDAO().getAllTecnici());
            result.activate("gestione_tecnici.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("action") != null) {
                if (request.getParameter("action").equalsIgnoreCase("delete")) { // Cancellazione
                    int tecnicoID = Integer.parseInt(request.getParameter("tecnicoID"));

                    ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");
                    Tecnico tecnico = dl.getTecnicoDAO().getTecnicoByID(tecnicoID);
                    dl.getTecnicoDAO().deleteTecnico(tecnico);

                    action_default(request, response);
                } else if (request.getParameter("action").equalsIgnoreCase("edit")) { // Modifica
                    response.sendRedirect("modifica_tecnico?id=" + request.getParameter("tecnicoID"));
                } else { // Aggiunta
                    response.sendRedirect("aggiungi_tecnico");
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
