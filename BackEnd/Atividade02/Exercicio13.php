<?php
$nomeProduto = "Smartphone";
$preco = 3800.00;
$quantidadeComprada = 1;

$valorTotal = $preco*$quantidadeComprada;
if($valorTotal >100){
    $valorTotal = $valorTotal - ($valorTotal*0.1);
}

echo "Nome do produto: ".$nomeProduto."<br>";
echo "Total sem desconto: R$".$preco."<br>";
echo "Total com desconto: R$".$valorTotal;

?>