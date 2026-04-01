package com.ifantastici2.webmarket.application.controller.tecnico;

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
import java.util.List;

public class RichiesteAcquistoIncaricateController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Tecnico");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            Tecnico tecnico = dl.getTecnicoDAO().getTecnicoByID((int) SecurityHelpers.checkSession(request).getAttribute("userid"));
            request.setAttribute("richieste", dl.getRichiestaDAO().getRichiesteIncaricateByTecnico(tecnico));
            result.activate("richieste_acquisto_incaricate.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("action") != null) {
                response.sendRedirect("crea_proposta_acquisto?id=" + request.getParameter("richiestaID"));
            }
            else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException e) {
            handleError(e, request, response);
        }
    }
}