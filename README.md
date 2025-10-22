# Desafio
## Objetivo
Você deve criar uma anotação de validação customizada chamada @Cep.

A implementação do validador já foi feita. Se preocupe apenas em criar a annotation.

Esta anotação será usada para validar que um campo String representa um CEP válido, no formato "XXXXX-XXX" (cinco dígitos, um hífen, três dígitos).

## Requisitos
1. O nome da interface deve ser Cep.

2. Deve ser "linkada" ao CepValidator (use a anotação @Constraint).

3. Deve ser aplicável apenas a Campos (Fields) de uma classe (use @Target).

4. Deve estar disponível em tempo de execução (use @Retention).

5. Deve ser documentada (use @Documented).

6. Deve definir um método message() que retorna a mensagem de erro padrão. O padrão deve ser "Formato de CEP inválido. Use XXXXX-XXX".

7. Deve incluir os métodos groups() e payload() exigidos pela especificação do Bean Validation.

## Como ela será usada 
Se você criá-la corretamente, ela poderá ser utilizada assim:

<img width="425" height="295" alt="image" src="https://github.com/user-attachments/assets/b8c7c486-42b4-468d-b0c5-35b5a170762b" />

Bons estudos!
