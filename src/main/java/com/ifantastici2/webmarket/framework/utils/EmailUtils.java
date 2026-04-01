package com.ifantastici2.webmarket.framework.utils;

import com.ifantastici2.webmarket.data.model.StatoProposta;
import com.ifantastici2.webmarket.data.model.StatoRichiesta;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;
import java.util.logging.Logger;

public class EmailUtils {
    private EmailUtils() {
    }

    // Il primo parametro ('a') denota l'indirizzo e-mail del destinatario.
    public static void inviaEmail(String a, StatoRichiesta statoRichiesta) {
        Properties properties = System.getProperties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.ssl.protocols", "TLSv1.2");
        properties.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("webmarket.ifantastici2@gmail.com", "jvnt tkgf ujxl bjql");
            }
        });

        try {
            // Componiamo il messaggio.
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress("webmarket.ifantastici2@gmail.com"));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(a));

            String oggetto = "", messaggio = "";
            switch (statoRichiesta) {
                case NON_ASSEGNATA:
                    oggetto = "Creata richiesta di acquisto.";
                    messaggio = "È stata creata la tua richiesta di acquisto.";
                    break;
                case IN_ATTESA:
                    oggetto = "La tua richiesta è stata assegnata.";
                    messaggio = "La tua richiesta di acquisto è stata assegnata a un tecnico e riceverai la risposta il prima possibile.";
                    break;
                case PROPOSTA_RICEVUTA:
                    oggetto = "Proposta di acquisto ricevuta.";
                    messaggio = "Hai ricevuto la proposta di acquisto da parte del tecnico per la tua richiesta effettuata.";
                    break;
                case ORDINATO:
                    oggetto = "Il tuo prodotto è stato ordinato.";
                    messaggio = "A seguito dell'accettazione della proposta di acquisto da parte del tecnico, il tuo prodotto è stato ordinato.";
                    break;
                case RICHIESTA_ACCETTATA:
                    oggetto = "Chiusura richiesta di acquisto.";
                    messaggio = "A seguito della chiusura della tua richiesta di acquisto, decidi di accettarla.";
                    break;
                case RICHIESTA_RIFIUTATA_NON_CONFORME:
                    oggetto = "Chiusura richiesta di acquisto.";
                    messaggio = "A seguito della chiusura della tua richiesta di acquisto, decidi di rifiutarla per prodotto non conforme.";
                    break;
                case RICHIESTA_RIFIUTATA_DANNEGGIATO:
                    oggetto = "Chiusura richiesta di acquisto.";
                    messaggio = "A seguito della chiusura della tua richiesta di acquisto, decidi di rifiutarla per prodotto danneggiato.";
                    break;
                case RICHIESTA_RIFIUTATA_SCATOLA_APERTA:
                    oggetto = "Chiusura richiesta di acquisto.";
                    messaggio = "A seguito della chiusura della tua richiesta di acquisto, decidi di rifiutarla per scatola aperta.";
                    break;
                default:
                    break;
            }
            message.setSubject(oggetto);
            message.setText(messaggio);

            // Inviamo il messaggio.
            Transport.send(message);

            Logger.getLogger(EmailUtils.class.getName()).info("E-mail inviata con successo!");
        } catch (MessagingException e) {
            Logger.getLogger(EmailUtils.class.getName()).severe(e.getMessage());
        }
    }

    // Il primo parametro ('a') denota l'indirizzo e-mail del destinatario.
    public static void inviaEmail(String a, StatoProposta statoProposta) {
        Properties properties = System.getProperties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.ssl.protocols", "TLSv1.2");
        properties.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("webmarket.ifantastici2@gmail.com", "jvnt tkgf ujxl bjql");
            }
        });

        try {
            // Componiamo il messaggio.
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress("webmarket.ifantastici2@gmail.com"));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(a));

            String oggetto = "", messaggio = "";
            switch (statoProposta) {
                case IN_ATTESA:
                    oggetto = "Hai acquisito la richiesta di acquisto.";
                    messaggio = "Hai acquisito la richiesta di acquisto di questo ordinante.";
                    break;
                case PROPOSTA_ACCETTATA:
                    oggetto = "Accettata proposta di acquisto.";
                    messaggio = "Accettata proposta di acquisto per tale richiesta effettuata.";
                    break;
                case PROPOSTA_RIFIUTATA_NON_CONFORME:
                    oggetto = "Rifiutata proposta di acquisto.";
                    messaggio = "Rifiutata proposta di acquisto per prodotto non conforme.";
                    break;
                case PROPOSTA_RIFIUTATA_NON_DESIDERATO:
                    oggetto = "Rifiutata proposta di acquisto.";
                    messaggio = "Rifiutata proposta di acquisto per prodotto non desiderato.";
                    break;
                case PROPOSTA_RIFIUTATA_COSTOSO:
                    oggetto = "Rifiutata proposta di acquisto.";
                    messaggio = "Rifiutata proposta di acquisto per prodotto costoso.";
                    break;
                default:
                    break;
            }
            message.setSubject(oggetto);
            message.setText(messaggio);

            // Inviamo il messaggio.
            Transport.send(message);

            Logger.getLogger(EmailUtils.class.getName()).info("E-mail inviata con successo!");
        } catch (MessagingException e) {
            Logger.getLogger(EmailUtils.class.getName()).severe(e.getMessage());
        }
    }
}