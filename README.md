# 📅 Estudo de Java: Date-Time

Repositório dedicado ao aprendizado da nova API de datas do Java (`java.time`), explorando cálculos de períodos, manipulação de fusos horários e operações aritméticas com tempo.

## 🧠 O que aprendi hoje

Dominar datas em Java vai além de saber a sintaxe; é entender a compatibilidade entre os tipos.

### 1. As Classes Principais
* **`LocalDate`**: Apenas data (ex: 2026-04-20).
* **`LocalDateTime`**: Data e hora local.
* **`Instant`**: Tempo global (UTC), essencial para bancos de dados como PostgreSQL.
* **`Duration`**: Utilizada para medir intervalos de tempo (horas, minutos).

### 2. Resolvendo o "Pulo do Gato" 🐈
O maior aprendizado foi entender que a classe `Duration` **não funciona** com `LocalDate` puro, pois ela precisa de precisão de nanosegundos (horas/minutos). 

**Soluções aplicadas:**
* Usar `.atStartOfDay()` para dar um horário a uma data.
* Utilizar `ChronoUnit.DAYS` para cálculos simples entre datas.

## 💻 Exemplo de Código Praticado

```java
// Cálculo de uma semana atrás com Instant
Instant d03 = Instant.parse("2026-04-20T10:31:57Z");
Instant semanaPassada = d03.minus(7, ChronoUnit.DAYS);

// Cálculo de duração (Necessário tipos compatíveis com tempo)
Duration duracao = Duration.between(semanaPassada, d03);
System.out.println("Dias passados: " + duracao.toDays());
