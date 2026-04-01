<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Crea richiesta di acquisto - WebMarket</title>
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
    <h3 class="i-name">Crea richiesta di acquisto</h3>
    <h3 class="i-subtitle">2. Seleziona le caratteristiche ed inserisci eventuali note</h3>
    <form action="crea_richiesta_acquisto" method="post">
        <div class="row">
            <input type="hidden" name="categoriaID" value="${categoriaID}">
        </div>
        <#list caratteristiche as caratteristica>
            <h3>${caratteristica.nome}:</h3>
            <div class="row">
                <i class='bx bxs-detail'></i>
                <input type="text" name="${caratteristica.key}" placeholder="Immetti qui il valore desiderato" required>
            </div>
        </#list>
        <h3>Note:</h3>
        <div class="row">
            <i class='bx bxs-note'></i>
            <input type="text" name="note" placeholder="Immetti qui eventuali note">
        </div>
        <div class="row button">
            <input type="submit" name="invia" value="Invia richiesta di acquisto">
        </div>
    </form>
</section>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="scripts/script.js"></script>
</body>
</html>