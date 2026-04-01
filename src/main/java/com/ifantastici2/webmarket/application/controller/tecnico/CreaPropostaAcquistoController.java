package com.ifantastici2.webmarket.application.controller.tecnico;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.Proposta;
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

public class CreaPropostaAcquistoController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Tecnico");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            Richiesta richiesta = dl.getRichiestaDAO().getRichiestaByID(Integer.parseInt(request.getParameter("id")));
            request.setAttribute("richiesta", richiesta);
            request.setAttribute("caratteristiche_valore", dl.getCompostaDAO().getCaratteristicheConValore(richiesta));
            if (request.getParameter("error") != null) {
                request.setAttribute("error", "Prezzo e/o codice prodotto errato!");
            }
            result.activate("crea_proposta_acquisto.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    private void action_invia_proposta(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");
            int propostaID = 0;


            // Creiamo la proposta.
            String nomeProduttore = request.getParameter("nome_produttore");
            String nomeProdotto = request.getParameter("nome_prodotto");
            String codiceProdotto = request.getParameter("codice_prodotto");
            String prezzo = request.getParameter("prezzo");
            String url = request.getParameter("url");
            String note = request.getParameter("note");

            Proposta proposta = dl.getPropostaDAO().createProposta();
            proposta.setNomeProduttore(nomeProduttore);
            proposta.setNomeProdotto(nomeProdotto);
            proposta.setCodiceProdotto(Long.parseLong(codiceProdotto));
            proposta.setPrezzo(Double.parseDouble(prezzo));
            proposta.setUrl(url);
            proposta.setNote(note);
            propostaID = dl.getPropostaDAO().storeProposta(proposta);


            // Aggiorniamo 'nuovamente' la richiesta pre-esistente.
            String richiestaID = request.getParameter("richiestaID");

            Richiesta richiesta = dl.getRichiestaDAO().getRichiestaByID(Integer.parseInt(richiestaID));
            richiesta.setProposta(dl.getPropostaDAO().getPropostaByID(propostaID));
            richiesta.setStatoRichiesta(StatoRichiesta.PROPOSTA_RICEVUTA);
            dl.getRichiestaDAO().storeRichiesta(richiesta);


            // Inviamo le mail.
            EmailUtils.inviaEmail(richiesta.getOrdinante().getEmail(), StatoRichiesta.PROPOSTA_RICEVUTA);


            // Ritorniamo alla pagina delle richieste di acquisto incaricate.
            response.sendRedirect("richieste_acquisto_incaricate");
        } catch (DataException e) {
            handleError(e, request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect("crea_proposta_acquisto?id=" + request.getParameter("richiestaID") + "&error=1");
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("invia") != null) {
                action_invia_proposta(request, response);
            } else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException e) {
            handleError(e, request, response);
        }
    }
}