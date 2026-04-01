package com.ifantastici2.webmarket.application.controller.ordinante;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.*;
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

public class RifiutaPropostaAcquistoController extends ApplicationBaseController {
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
            request.setAttribute("stati_proposta", StatoProposta.values());
            result.activate("rifiuta_proposta_acquisto.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    private void action_rifiuta_proposta(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            // Prendiamoci dal menù a tendina il motivo selezionato.
            StatoProposta statoProposta = null;
            switch (request.getParameter("motivi")) {
                case "Proposta rifiutata (prodotto non conforme)":
                    statoProposta = StatoProposta.PROPOSTA_RIFIUTATA_NON_CONFORME;
                    break;
                case "Proposta rifiutata (prodotto non desiderato)":
                    statoProposta = StatoProposta.PROPOSTA_RIFIUTATA_NON_DESIDERATO;
                    break;
                case "Proposta rifiutata (prodotto costoso)":
                    statoProposta = StatoProposta.PROPOSTA_RIFIUTATA_COSTOSO;
                    break;
                default:
                    break;
            }

            // Aggiorniamo la proposta.
            Proposta proposta = dl.getPropostaDAO().getPropostaByID(Integer.parseInt(request.getParameter("propostaID")));
            proposta.setStatoProposta(statoProposta);
            dl.getPropostaDAO().storeProposta(proposta);

            // Aggiorniamo la richiesta.
            Richiesta richiesta = dl.getRichiestaDAO().getRichiestaByID(Integer.parseInt(request.getParameter("richiestaID")));
            richiesta.setStatoRichiesta(StatoRichiesta.IN_ATTESA);
            dl.getRichiestaDAO().storeRichiesta(richiesta);

            // Inviamo le mail.
            EmailUtils.inviaEmail(richiesta.getOrdinante().getEmail(), statoProposta);
            EmailUtils.inviaEmail(richiesta.getTecnico().getEmail(), statoProposta);

            // Ritorniamo alla pagina delle info.
            response.sendRedirect("info_proposta_acquisto?propostaID=" + request.getParameter("propostaID") + "&richiestaID=" + request.getParameter("richiestaID"));
        } catch (DataException e) {
            handleError(e, request, response);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("invia") != null) {
                action_rifiuta_proposta(request, response);
            }
            else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException e) {
            handleError(e, request, response);
        }
    }
}