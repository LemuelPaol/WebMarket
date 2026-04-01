<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestione ordinanti - WebMarket</title>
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
    <h3 class="i-name">Tutti gli ordinanti</h3>
    <div class="add">
        <a href="gestione_ordinanti?action=insert">Aggiungi ordinante</a>
    </div>
    <#if (ordinanti?size>0)>
        <div class="board">
            <table>
                <thead>
                <tr>
                    <td>ID</td>
                    <td>E-mail</td>
                    <td>Username</td>
                    <td></td>
                    <td></td>
                </tr>
                </thead>
                <tbody>
                <#list ordinanti as ordinante>
                    <tr>
                        <td class="people-des">
                            <p>${ordinante.key}</p>
                        </td>
                        <td class="people-des">
                            <p>${ordinante.email}</p>
                        </td>
                        <td class="people-des">
                            <p>${ordinante.username}</p>
                        </td>
                        <td class="action">
                            <a href="gestione_ordinanti?action=edit&ordinanteID=${ordinante.key}"><i class='bx bxs-edit'></i></a>
                        </td>
                        <td class="action">
                            <a href="gestione_ordinanti?action=delete&ordinanteID=${ordinante.key}"><i class='bx bxs-trash'></i></a>
                        </td>
                    </tr>
                </#list>
                </tbody>
            </table>
        </div>
    <#else>
        <div class="info">
            <p>Nessun ordinante presente nel sistema.</p>
        </div>
    </#if>
</section>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="scripts/script.js"></script>
</body>
</html>