
# IMC App (Maven)

## Regras de Negócio Testadas
- Peso e altura devem ser maiores que zero
- Cálculo: IMC = peso / (altura²)
- Classificação:
  - < 18.5 → Abaixo do peso
  - < 25 → Peso normal
  - < 30 → Sobrepeso
  - >= 30 → Obesidade

## Como rodar no IntelliJ
- Abra o projeto
- Clique em "Load Maven Project"
- Vá em IMCServiceTest e clique ▶️

## Gerar cobertura (JaCoCo)
No terminal:
mvn test

Relatório em:
target/site/jacoco/index.html

<img width="886" height="462" alt="image" src="https://github.com/user-attachments/assets/cfd31990-c0c6-4457-ae7d-0e5f2b25d50c" />


<img width="886" height="463" alt="image" src="https://github.com/user-attachments/assets/5987b2a4-6a32-47ae-a369-7bcf63e148f7" />
