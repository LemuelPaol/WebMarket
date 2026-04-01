<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Crea proposta di acquisto - WebMarket</title>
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
        <li><i class='bx bxs-check-circle'></i><a href="richieste_acquisto_incaricate">Richieste acquisto incaricate</a></li>
        <li><i class='bx bxs-cart'></i><a href="richieste_acquisto_non_assegnate">Richieste acquisto non assegnate</a></li>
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
    <h3 class="i-name">Crea proposta di acquisto</h3>
    <div class="info">
        <p>L'ordinante <b>${richiesta.ordinante.username}</b> ha richiesto quanto segue:</p>
        <h3 class="i-subtitle">Categoria:</h3>
        <h3 class="i-subtitle">${richiesta.categoria.nome}</h3>
        <p></p>
        <h3 class="i-subtitle">Caratteristiche:</h3>
        <#list caratteristiche_valore as caratteristica_valore>
            <h3 class="i-subtitle"><b>${caratteristica_valore.caratteristica.nome}:</b> ${caratteristica_valore.valore}</h3>
        </#list>
        <p></p>
        <h3 class="i-subtitle">Note:</h3>
        <#if richiesta.note??>
            <h3 class="i-subtitle">${richiesta.note}</h3>
        <#else>
            <h3 class="i-subtitle">Nessuna nota</h3>
        </#if>
        <p><b>Proponi questo prodotto:</b></p>
        <#if error??>
            <p class="reject">${error}</p>
        </#if>
    </div>
    <form action="crea_proposta_acquisto" method="post">
        <div class="row">
            <i class='bx bxs-factory'></i>
            <input type="text" name="nome_produttore" placeholder="Inserisci nome produttore" required>
        </div>
        <div class="row">
            <i class='bx bxs-package'></i>
            <input type="text" name="nome_prodotto" placeholder="Inserisci nome prodotto" required>
        </div>
        <div class="row">
            <i class='bx bx-barcode-reader'></i>
            <input type="text" name="codice_prodotto" placeholder="Inserisci codice prodotto" required>
        </div>
        <div class="row">
            <i class='bx bx-euro'></i>
            <input type="text" name="prezzo" placeholder="Inserisci prezzo del prodotto" required>
        </div>
        <div class="row">
            <i class='bx bx-link'></i>
            <input type="text" name="url" placeholder="Inserisci eventuale URL del prodotto">
        </div>
        <div class="row">
            <i class='bx bxs-detail'></i>
            <input type="text" name="note" placeholder="Inserisci eventuali note">
        </div>
        <div class="row button">
            <input type="submit" name="invia" value="Invia proposta di acquisto">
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