<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Accedi - WebMarket</title>
    <link rel="icon" href="images/favicon.ico" type="image/x-icon">
    <link rel="stylesheet" href="style/style.css">
    <link rel="stylesheet" href="https://unpkg.com/boxicons@latest/css/boxicons.min.css">
</head>
<body>
<div class="container">
    <div class="wrapper">
        <div class="icon"><i class='bx bx-log-in'></i></div>
        <div class="title"><span>Accedi</span></div>
        <form action="login" method="post">
            <#if (referrer??)>
                <input name="referrer" type="hidden" value="${referrer}"/>
            </#if>
            <div class="row">
                <i class='bx bxs-user'></i>
                <input type="text" name="username" placeholder="Inserisci il tuo nome utente" required>
            </div>
            <div class="row">
                <i class='bx bxs-lock-alt'></i>
                <input type="password" name="password" placeholder="Inserisci la tua password" required>
            </div>
            <div class="row">
                <i class='bx bxs-briefcase'></i>
                <select name="ruolo" required>
                    <option value="" selected disabled>Seleziona un ruolo</option>
                    <option>Ordinante</option>
                    <option>Tecnico</option>
                    <option>Amministratore</option>
                </select>
            </div>
            <div class="row button">
                <input type="submit" name="login" value="Accedi">
            </div>
            <div class="login-registrazione-link">Non sei registrato? <a href="registrazione">Registrati</a></div>
        </form>
    </div>
</div>
</body>
</html>