<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Visualizza proposta di acquisto - WebMarket</title>
    <link rel="icon" href="images/favicon.ico" type="image/x-icon">
    <link rel="stylesheet" href="style/area_riservata.css">
    <link rel="stylesheet" href="https://unpkg.com/boxicons@latest/css/boxicons.min.css">
</head>
<body>
<section id="menu">
    <div class="logo">
        <img src="images/logo.png" alt="">
    </div>
    <menu class="items">
        <li><i class='bx bxs-cart'></i><a href="richieste_acquisto_incorso">Richieste di acquisto in corso</a></li>
        <li><i class='bx bxs-check-circle'></i><a href="richieste_acquisto_chiuse">Richieste di acquisto chiuse</a></li>
        <li><i class='bx bxs-user-circle'></i><a href="profilo">Profilo</a></li>
        <li><i class='bx bx-log-out' ></i><a href="logout">Esci</a></li>
    </menu>
</section>
<section id="interface">
    <div class="navigation">
        <div class="n1">
            <i id="menu-btn" class='bx bx-menu'></i>
        </div>
        <div class="profile">
            <h3>Effettuato l'accesso come ${logininfo.username}</h3>
            <i class='bx bx-user-circle'></i>
        </div>
    </div>
    <h3 class="i-name">Visualizza proposta di acquisto</h3>
    <div class="info">
        <input type="hidden" name="propostaID" value="${proposta.key}">
        <p><b>Nome produttore:</b> ${proposta.nomeProduttore}</p>
        <p><b>Nome prodotto:</b> ${proposta.nomeProdotto}</p>
        <p><b>Codice prodotto:</b> ${proposta.codiceProdotto?c}</p>
        <p><b>Prezzo:</b> ${proposta.prezzo?string(",##0.00")} €</p>
        <#if proposta.url??>
            <p><b>URL di approfondimento:</b> <a href="${proposta.url}" target="_blank">Clicca qui</a></p>
        <#else>
            <p><b>URL di approfondimento:</b> Nessun URL</p>
        </#if>
        <#if proposta.note??>
            <p><b>Note:</b> ${proposta.note}</p>
        <#else>
            <p><b>Note:</b> Nessuna nota</p>
        </#if>
        <#switch proposta.statoProposta>
            <#case "IN_ATTESA">
                <div class="accept">
                    <a href="info_proposta_acquisto?action=accetta&propostaID=${proposta.key}&richiestaID=${richiesta.key}">Accetta</a>
                </div>
                <div class="reject">
                    <a href="info_proposta_acquisto?action=rifiuta&propostaID=${proposta.key}&richiestaID=${richiesta.key}">Rifiuta</a>
                </div>
                <#break>
            <#case "PROPOSTA_RIFIUTATA_NON_CONFORME">
                <p class="reject">Proposta di acquisto rifiutata per prodotto non conforme. Il tecnico le proporrà un nuovo prodotto.</p>
                <#break>
            <#case "PROPOSTA_RIFIUTATA_NON_DESIDERATO">
                <p class="reject">Proposta di acquisto rifiutata per prodotto non desiderato. Il tecnico le proporrà un nuovo prodotto.</p>
                <#break>
            <#case "PROPOSTA_RIFIUTATA_COSTOSO">
                <p class="reject">Proposta di acquisto rifiutata per prodotto costoso. Il tecnico le proporrà un nuovo prodotto.</p>
                <#break>
            <#case "PROPOSTA_ACCETTATA">
                <p class="accept">Proposta di acquisto accettata. Il suo prodotto è stato ordinato.</p>
                <div class="add">
                    <a href="info_proposta_acquisto?action=chiudi&richiestaID=${richiesta.key}">Chiudi richiesta</a>
                </div>
                <#break>
            <#default>
                <#break>
        </#switch>
    </div>
</section>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="scripts/script.js"></script>
</body>
</html>