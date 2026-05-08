<?php
$pessoa = [
   "nome" => "Carlos",
   "idade" => 30,
   "cidade" => "Belo Horizonte"
];
foreach ($pessoa as $chave => $valor) {
    echo "$chave: $valor <br>";
}
?>