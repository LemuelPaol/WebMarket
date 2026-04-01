<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Visualizza richiesta di acquisto - WebMarket</title>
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
    <h3 class="i-name">Visualizza richiesta di acquisto</h3>
    <div class="info">
        <input type="hidden" name="richiestaID" value="${richiesta.key}">
        <p><b>Categoria:</b> ${richiesta.categoria.nome}</p>
        <#list caratteristiche_valore as caratteristica_valore>
            <p><b>${caratteristica_valore.caratteristica.nome}:</b> ${caratteristica_valore.valore}</p>
        </#list>
        <#if richiesta.note??>
            <p><b>Note:</b> ${richiesta.note}</p>
        <#else>
            <p><b>Note:</b> Nessuna nota</p>
        </#if>
        <#if richiesta.statoRichiesta != "RICHIESTA_ACCETTATA" && richiesta.statoRichiesta != "RICHIESTA_RIFIUTATA_NON_CONFORME" && richiesta.statoRichiesta != "RICHIESTA_RIFIUTATA_DANNEGGIATO" && richiesta.statoRichiesta != "RICHIESTA_RIFIUTATA_SCATOLA_APERTA">
            <#if richiesta.proposta??>
                <div class="add">
                    <a href="info_richiesta_acquisto?action=info&propostaID=${richiesta.proposta.key}&richiestaID=${richiesta.key}">Visualizza proposta</a>
                </div>
            </#if>
        </#if>
    </div>
</section>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="scripts/script.js"></script>
</body>
</html>