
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
