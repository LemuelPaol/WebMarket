package com.ifantastici2.webmarket.application.controller.ordinante;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.data.model.StatoRichiesta;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.result.TemplateManagerException;
import com.ifantastici2.webmarket.framework.result.TemplateResult;
import com.ifantastici2.webmarket.framework.utils.EmailUtils;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ChiudiRichiestaAcquistoController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Ordinante");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            Richiesta richiesta = dl.getRichiestaDAO().getRichiestaByID(Integer.parseInt(request.getParameter("richiestaID")));
            request.setAttribute("richiesta", richiesta);
            result.activate("chiudi_richiesta_acquisto.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    private void action_accetta(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            // Aggiorniamo la richiesta.
            Richiesta richiesta = dl.getRichiestaDAO().getRichiestaByID(Integer.parseInt(request.getParameter("richiestaID")));
            richiesta.setStatoRichiesta(StatoRichiesta.RICHIESTA_ACCETTATA);
            dl.getRichiestaDAO().storeRichiesta(richiesta);

            // Inviamo la mail.
            EmailUtils.inviaEmail(richiesta.getOrdinante().getEmail(), StatoRichiesta.RICHIESTA_ACCETTATA);

            // Ritorniamo alla pagina delle richieste di acquisto in corso.
            response.sendRedirect("richieste_acquisto_incorso");
        } catch (DataException e) {
            handleError(e, request, response);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("action") != null) {
                if (request.getParameter("action").equalsIgnoreCase("accetta")) { // Se l'ordinante accetta la richiesta.
                    action_accetta(request, response);
                } else { // Se l'ordinante rifiuta la richiesta.
                    response.sendRedirect("rifiuta_richiesta_acquisto?richiestaID=" + request.getParameter("richiestaID"));
                }
            }
            else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException e) {
            handleError(e, request, response);
        }
    }
}