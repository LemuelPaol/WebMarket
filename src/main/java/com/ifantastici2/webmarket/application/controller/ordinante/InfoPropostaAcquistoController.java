package com.ifantastici2.webmarket.application.controller.ordinante;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.Proposta;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.data.model.StatoProposta;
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

public class InfoPropostaAcquistoController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Ordinante");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            Proposta proposta = dl.getPropostaDAO().getPropostaByID(Integer.parseInt(request.getParameter("propostaID")));
            Richiesta richiesta = dl.getRichiestaDAO().getRichiestaByID(Integer.parseInt(request.getParameter("richiestaID")));
            request.setAttribute("proposta", proposta);
            request.setAttribute("richiesta", richiesta);
            result.activate("info_proposta_acquisto.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    private void action_accetta_proposta(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            // Aggiorniamo la proposta.
            Proposta proposta = dl.getPropostaDAO().getPropostaByID(Integer.parseInt(request.getParameter("propostaID")));
            proposta.setStatoProposta(StatoProposta.PROPOSTA_ACCETTATA);
            dl.getPropostaDAO().storeProposta(proposta);

            // Aggiorniamo la richiesta.
            Richiesta richiesta = dl.getRichiestaDAO().getRichiestaByID(Integer.parseInt(request.getParameter("richiestaID")));
            richiesta.setStatoRichiesta(StatoRichiesta.ORDINATO);
            dl.getRichiestaDAO().storeRichiesta(richiesta);

            // Inviamo le mail.
            EmailUtils.inviaEmail(richiesta.getOrdinante().getEmail(), StatoProposta.PROPOSTA_ACCETTATA);
            EmailUtils.inviaEmail(richiesta.getTecnico().getEmail(), StatoProposta.PROPOSTA_ACCETTATA);
            EmailUtils.inviaEmail(richiesta.getOrdinante().getEmail(), StatoRichiesta.ORDINATO);

            // Ritorniamo alla stessa pagina.
            response.sendRedirect("info_proposta_acquisto?propostaID=" + request.getParameter("propostaID") + "&richiestaID=" + request.getParameter("richiestaID"));
        } catch (DataException e) {
            handleError(e, request, response);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("action") != null) {
                if (request.getParameter("action").equalsIgnoreCase("accetta")) { // Se l'ordinante accetta la proposta.
                    action_accetta_proposta(request, response);
                } else if (request.getParameter("action").equalsIgnoreCase("rifiuta")) { // Se l'ordinante rifiuta la proposta.
                    response.sendRedirect("rifiuta_proposta_acquisto?propostaID=" + request.getParameter("propostaID") + "&richiestaID=" + request.getParameter("richiestaID"));
                } else { // Se l'ordinante chiude la richiesta di acquisto.
                    response.sendRedirect("chiudi_richiesta_acquisto?richiestaID=" + request.getParameter("richiestaID"));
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