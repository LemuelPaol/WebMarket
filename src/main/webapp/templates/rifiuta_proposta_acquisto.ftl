<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Rifiuta proposta di acquisto - WebMarket</title>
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
    <h3 class="i-name">Rifiuta proposta di acquisto</h3>
    <h3 class="i-subtitle">Indica il motivo del rifiuto</h3>
    <form action="rifiuta_proposta_acquisto" method="post">
        <div class="row">
            <i class='bx bxs-category-alt'></i>
            <select name="motivi" required>
                <option value="" selected disabled>Seleziona un motivo</option>
                <#list stati_proposta as stato_proposta>
                    <#if stato_proposta.statoProposta?contains("rifiutata")>
                        <option>${stato_proposta.statoProposta}</option>
                    </#if>
                </#list>
            </select>
        </div>
        <div class="row button">
            <input type="submit" name="invia" value="Invia risposta">
        </div>
        <div class="row">
            <input type="hidden" name="propostaID" value="${proposta.key}">
        </div>
        <div class="row">
            <input type="hidden" name="richiestaID" value="${richiesta.key}">
        </div>
    </form>
</section>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="scripts/script.js"></script>
</body>
</html>