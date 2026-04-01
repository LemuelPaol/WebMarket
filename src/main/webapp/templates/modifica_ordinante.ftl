<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Modifica ordinante - WebMarket</title>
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
        <li><i class='bx bxs-hard-hat'></i><a href="gestione_tecnici">Gestione tecnici</a></li>
        <li><i class='bx bxs-user'></i><a href="gestione_ordinanti">Gestione ordinanti</a></li>
        <li><i class='bx bx-log-out'></i><a href="logout">Esci</a></li>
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
    <h3 class="i-name">Modifica ordinante</h3>
    <form action="modifica_ordinante" method="post">
        <div class="row">
            <input type="hidden" name="ordinanteID" value="${ordinante.key}">
        </div>
        <div class="row">
            <i class='bx bxs-envelope'></i>
            <input type="email" name="email" placeholder="Inserisci e-mail" value="${ordinante.email}" required>
        </div>
        <div class="row">
            <i class='bx bxs-user'></i>
            <input type="text" name="username" placeholder="Inserisci nome utente" value="${ordinante.username}" required>
        </div>
        <div class="row">
            <i class='bx bxs-lock-alt'></i>
            <input type="password" name="password" placeholder="Inserisci password" value="${ordinante.password}" required>
        </div>
        <div class="row button">
            <input type="submit" name="action" value="Modifica ordinante">
        </div>
    </form>
</section>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="scripts/script.js"></script>
</body>
</html>