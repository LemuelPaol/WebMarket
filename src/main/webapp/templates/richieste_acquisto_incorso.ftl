<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Richieste di acquisto in corso - WebMarket</title>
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
    <h3 class="i-name">Richieste di acquisto in corso</h3>
    <div class="add">
        <a href="richieste_acquisto_incorso?action=insert">Crea nuova richiesta</a>
    </div>
    <#if (richieste?size>0)>
        <div class="board">
            <table>
                <thead>
                <tr>
                    <td>ID</td>
                    <td>Data e ora</td>
                    <td>Stato</td>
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
                        <td class="active">
                            <#switch richiesta.statoRichiesta>
                                <#case "NON_ASSEGNATA">
                                    <p class="yellow">Non assegnata</p>
                                    <#break>
                                <#case "IN_ATTESA">
                                    <p class="orange">In attesa</p>
                                    <#break>
                                <#case "PROPOSTA_RICEVUTA">
                                    <p class="pink">Proposta ricevuta</p>
                                    <#break>
                                <#case "ORDINATO">
                                    <p class="violet">Ordinato</p>
                                    <#break>
                                <#case "RICHIESTA_ACCETTATA">
                                    <p class="green">Accettata</p>
                                    <#break>
                                <#case "RICHIESTA_RIFIUTATA_NON_CONFORME">
                                    <p class="red">Rifiutata (prodotto non conforme)</p>
                                    <#break>
                                <#case "RICHIESTA_RIFIUTATA_DANNEGGIATO">
                                    <p class="red">Rifiutata (prodotto danneggiato)</p>
                                    <#break>
                                <#case "RICHIESTA_RIFIUTATA_SCATOLA_APERTA">
                                    <p class="red">Rifiutata (scatola aperta)</p>
                                    <#break>
                                <#default>
                                    <#break>
                            </#switch>
                        </td>
                        <td class="action">
                            <a href="richieste_acquisto_incorso?action=info&richiestaID=${richiesta.key}"><i class='bx bxs-info-circle'></i></a>
                        </td>
                    </tr>
                </#list>
                </tbody>
            </table>
        </div>
    <#else>
        <div class="info">
            <p>Nessuna richiesta di acquisto in corso.</p>
        </div>
    </#if>
</section>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="scripts/script.js"></script>
</body>
</html>