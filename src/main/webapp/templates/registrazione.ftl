<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrazione - WebMarket</title>
    <link rel="icon" href="images/favicon.ico" type="image/x-icon">
    <link rel="stylesheet" href="style/style.css">
    <link rel="stylesheet" href="https://unpkg.com/boxicons@latest/css/boxicons.min.css">
</head>
<body>
<div class="container">
    <div class="wrapper">
        <div class="icon"><i class='bx bxs-user-plus'></i></div>
        <div class="title"><span>Registrati</span></div>
        <form action="registrazione" method="post">
            <div class="row">
                <i class='bx bxs-envelope'></i>
                <input type="email" name="email" placeholder="Inserisci la tua e-mail" required>
            </div>
            <div class="row">
                <i class='bx bxs-user'></i>
                <input type="text" name="username" placeholder="Inserisci il tuo nome utente" required>
            </div>
            <div class="row">
                <i class='bx bxs-lock-alt'></i>
                <input type="password" name="password" placeholder="Inserisci la tua password" required>
            </div>
            <div class="row button">
                <input type="submit" name="registrazione" value="Registrati">
            </div>
            <div class="login-registrazione-link">Sei già registrato? <a href="login">Accedi</a></div>
        </form>
    </div>
</div>
</body>
</html>