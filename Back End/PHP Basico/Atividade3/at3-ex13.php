<?php
$alunos = ["Alice", "Maria", "João", "Pedro", "Ana", "Lucas"];
foreach ($alunos as $aluno) {
    if ($aluno === "João" || $aluno === "Maria") {
        echo "Aluno: $aluno <br>";
    }
}
?>