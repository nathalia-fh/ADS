<?php
$senha = "12324";
do {
    if ($senha === "1234") {
        echo "Acesso concedido!";
        break;
    } else {
        echo "Senha incorreta. Tente novamente.\n";
        break;
    }
} while (true);
?>