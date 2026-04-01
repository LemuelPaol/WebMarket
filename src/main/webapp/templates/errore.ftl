<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Errore - WebMarket</title>
    <link rel="icon" href="images/favicon.ico" type="image/x-icon">
    <link rel="stylesheet" href="style/style.css">
    <link rel="stylesheet" href="https://unpkg.com/boxicons@latest/css/boxicons.min.css">
</head>
<body>
<div class="container">
    <div class="wrapper">
        <div class="icon"><i class='bx bxs-message-error'></i></div>
        <div class="title"><span>Errore</span></div>
        <div class="details">
            <p>The system encountered the following error while handling your request:</p>
            <p class="errore">${error!"Unknown error"}</p>
            <div class="link">
                <a href="${referrer!login}">Return to the previous page</a>
            </div>
        </div>
    </div>
</div>
</body>
</html>