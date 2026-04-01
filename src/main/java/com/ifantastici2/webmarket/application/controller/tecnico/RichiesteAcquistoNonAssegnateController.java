package com.ifantastici2.webmarket.application.controller.tecnico;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.data.model.StatoProposta;
import com.ifantastici2.webmarket.data.model.StatoRichiesta;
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
import java.util.List;

public class RichiesteAcquistoNonAssegnateController extends ApplicationBaseController {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.ruoliAutorizzati = List.of("Tecnico");
    }

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            request.setAttribute("richieste", dl.getRichiestaDAO().getRichiesteNonAssegnate());
            result.activate("richieste_acquisto_non_assegnate.ftl", request, response);
        } catch (DataException e) {
            handleError("Data access exception: " + e.getMessage(), request, response);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("action") != null) {
                int richiestaID = Integer.parseInt(request.getParameter("richiestaID"));

                ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");
                Richiesta richiesta = dl.getRichiestaDAO().getRichiestaByID(richiestaID);
                richiesta.setTecnico(dl.getTecnicoDAO().getTecnicoByID((int) SecurityHelpers.checkSession(request).getAttribute("userid")));
                richiesta.setStatoRichiesta(StatoRichiesta.IN_ATTESA);
                dl.getRichiestaDAO().storeRichiesta(richiesta);

                // Inviamo le mail.
                EmailUtils.inviaEmail(richiesta.getTecnico().getEmail(), StatoProposta.IN_ATTESA);
                EmailUtils.inviaEmail(richiesta.getOrdinante().getEmail(), StatoRichiesta.IN_ATTESA);

                action_default(request, response);
            }
            else {
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException | DataException e) {
            handleError(e, request, response);
        }
    }
}