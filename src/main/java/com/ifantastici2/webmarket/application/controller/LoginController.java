package com.ifantastici2.webmarket.application.controller;

import com.ifantastici2.webmarket.application.ApplicationBaseController;
import com.ifantastici2.webmarket.application.ApplicationDataLayer;
import com.ifantastici2.webmarket.data.model.Utente;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.result.TemplateManagerException;
import com.ifantastici2.webmarket.framework.result.TemplateResult;
import com.ifantastici2.webmarket.framework.security.SecurityHelpers;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoginController extends ApplicationBaseController {
    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException {
        TemplateResult result = new TemplateResult(getServletContext());
        request.setAttribute("referrer", request.getParameter("referrer"));
        result.activate("login.ftl", request, response);
    }

    private void action_login(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String ruolo_selezionato = request.getParameter("ruolo");

        try {
            Utente utente = null;
            ApplicationDataLayer dl = (ApplicationDataLayer) request.getAttribute("datalayer");

            switch (ruolo_selezionato) {
                case "Amministratore":
                    utente = dl.getAmministratoreDAO().getAmministratoreByUsername(username);
                    break;
                case "Tecnico":
                    utente = dl.getTecnicoDAO().getTecnicoByUsername(username);
                    break;
                case "Ordinante":
                    utente = dl.getOrdinanteDAO().getOrdinanteByUsername(username);
                    break;
                default:
                    handleError("Login fallito!", request, response);
            }

            if (utente != null && SecurityHelpers.checkPasswordHashPBKDF2(password, utente.getPassword())) {
                // Se la validazione ha successo.
                SecurityHelpers.createSession(request, utente.getEmail(), username, ruolo_selezionato, utente.getKey());

                // Se è stato trasmesso un URL di origine, torniamo a quell'indirizzo.
                if (request.getParameter("referrer") != null) {
                    response.sendRedirect(request.getParameter("referrer"));
                } else {
                    switch (ruolo_selezionato) {
                        case "Amministratore":
                            response.sendRedirect("gestione_tecnici");
                            break;
                        case "Tecnico":
                            response.sendRedirect("richieste_acquisto_incaricate");
                            break;
                        case "Ordinante":
                            response.sendRedirect("richieste_acquisto_incorso");
                            break;
                        default:
                            handleError("Login fallito!", request, response);
                    }
                }
            } else {
                handleError("Login fallito!", request, response);
            }
        } catch (NoSuchAlgorithmException | InvalidKeySpecException | DataException e) {
            Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            if (request.getParameter("login") != null) {
                action_login(request, response);
            } else {
                String https_redirect_url = SecurityHelpers.checkHttps(request);
                request.setAttribute("https-redirect", https_redirect_url);
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException e) {
            handleError(e, request, response);
        }
    }
}