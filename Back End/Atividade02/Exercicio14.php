<?php
$nome = "Gustavo";
$nota1 = 9;
$nota2 = 8;
$freq = 80;

$mediaFinal = ($nota1+$nota2)/2;

echo "Aluno: {$nome}<br>Média final: {$mediaFinal}<br>Frequencia: {$freq}%<br>";

if($mediaFinal >= 7 && $freq >= 75){
    echo "Aluno aprovado";
}else{
    echo "Aluno reprovado";
}
?>