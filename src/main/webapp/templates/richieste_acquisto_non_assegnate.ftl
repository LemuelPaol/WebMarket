<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Richieste di acquisto non assegnate - WebMarket</title>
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
    <h3 class="i-name">Richieste di acquisto non assegnate</h3>
    <#if (richieste?size>0)>
        <div class="board">
            <table>
                <thead>
                <tr>
                    <td>ID</td>
                    <td>Data</td>
                    <td>Ordinante</td>
                    <td></td>
                </tr>
                </thead>
                <tbody>
                <#list richieste as richiesta>
                    <tr>
                        <td class="people-des">
                            <p>${richiesta.key}</p>
                        </td>
                        <td class="people-des">
                            <p>${(richiesta.dataOra).format('dd/MM/yyyy HH:mm:ss')}</p>
                        </td>
                        <td class="people-des">
                            <p>${richiesta.ordinante.username}</p>
                        </td>
                        <td class="action">
                            <a href="richieste_acquisto_non_assegnate?action=update&richiestaID=${richiesta.key}">Acquisisci richiesta</a>
                        </td>
                    </tr>
                </#list>
                </tbody>
            </table>
        </div>
    <#else>
        <div class="info">
            <p>Nessuna richiesta di acquisto da acquisire.</p>
        </div>
    </#if>
</section>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="scripts/script.js"></script>
</body>
</html>