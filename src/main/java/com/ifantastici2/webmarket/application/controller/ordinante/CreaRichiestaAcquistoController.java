package com.ifantastici2.webmarket.application.controller.ordinante;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.*;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.result.TemplateManagerException;
import com.ifantastici2.webmarket.framework.result.TemplateResult;
import com.ifantastici2.webmarket.framework.security.SecurityHelpers;
import com.ifantastici2.webmarket.framework.utils.EmailUtils;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreaRichiestaAcquistoController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Ordinante");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            request.setAttribute("categorie", ((ApplicationDataLayer) request.getAttribute("datalayer")).getCategoriaDAO().getAllCategorie());
            result.activate("crea_richiesta_acquisto_step1.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    private void action_visualizza_step_successivo(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            Categoria categoria = dl.getCategoriaDAO().getCategoriaByID(Integer.parseInt(request.getParameter("categorie")));
            request.setAttribute("caratteristiche", dl.getCaratteristicaDAO().getCaratteristicheByCategoria(categoria));
            request.setAttribute("categoriaID", Integer.parseInt(request.getParameter("categorie")));
            result.activate("crea_richiesta_acquisto_step2.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    private void action_invia_richiesta(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");
            String categoriaID = request.getParameter("categoriaID");
            int richiestaID = 0;


            // Creiamo la 'richiesta'.
            String note = request.getParameter("note");

            Richiesta richiesta = dl.getRichiestaDAO().createRichiesta();
            richiesta.setNote(note);
            richiesta.setOrdinante(dl.getOrdinanteDAO().getOrdinanteByID((int) SecurityHelpers.checkSession(request).getAttribute("userid")));
            richiesta.setCategoria(dl.getCategoriaDAO().getCategoriaByID(Integer.parseInt(categoriaID)));
            richiestaID = dl.getRichiestaDAO().storeRichiesta(richiesta);


            // Inseriamo tutti i valori immessi dall'ordinante all'interno della tabella 'composta'.
            Map<Integer, String> caratteristicheConValori = new HashMap<>();

            for (Caratteristica caratteristica : dl.getCaratteristicaDAO().getCaratteristicheByCategoria(dl.getCategoriaDAO().getCategoriaByID(Integer.parseInt(categoriaID)))) {
                caratteristicheConValori.put(caratteristica.getKey(), request.getParameter(String.valueOf(caratteristica.getKey())));
            }

            for (Map.Entry<Integer, String> entry : caratteristicheConValori.entrySet()) {
                // Notare che setKey() non viene invocato per il fatto che la chiave primaria di 'Composta' è l'unione delle chiavi esterne.
                Composta composta = dl.getCompostaDAO().createComposta();
                composta.setRichiesta(dl.getRichiestaDAO().getRichiestaByID(richiestaID));
                composta.setCaratteristica(dl.getCaratteristicaDAO().getCaratteristicaByID(entry.getKey()));
                composta.setValore(entry.getValue());

                dl.getCompostaDAO().storeComposta(composta);
            }


            // Inviamo la mail.
            EmailUtils.inviaEmail(dl.getOrdinanteDAO().getOrdinanteByID((int) SecurityHelpers.checkSession(request).getAttribute("userid")).getEmail(), StatoRichiesta.NON_ASSEGNATA);
        } catch (DataException e) {
            handleError(e, request, response);
        }

        // Ritorniamo alla pagina delle richieste di acquisto in corso.
        response.sendRedirect("richieste_acquisto_incorso");
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("continua") != null) {
                action_visualizza_step_successivo(request, response);
            } else if (request.getParameter("invia") != null) {
                action_invia_richiesta(request, response);
            } else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException e) {
            handleError(e, request, response);
        }
    }
}