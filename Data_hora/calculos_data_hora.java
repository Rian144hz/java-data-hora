package Data_hora;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class calculos_data_hora {
    public static void main(String[] args) {
        // dados que vao ser calculados
        LocalDate d01 = LocalDate.parse("2026-04-20");
        LocalDateTime d02 = LocalDateTime.parse("2026-04-20T10:19:57");
        Instant d03 = Instant.parse("2026-04-20T10:31:57Z");

        // operaçoes com localDate(dias)
        LocalDate semanaPassada = d01.minusDays(7);
        LocalDate proximaSemana = d01.plusDays(7);
        System.out.println("Semana Passada: " + semanaPassada);
        System.out.println("Próxima semana: " + proximaSemana);

        System.out.println("====================================");

        // operaçoes com localDate(anos)
        LocalDate anoMinhaFormacao = d01.plusYears(3);
        LocalDate comeceiMinhaFacul = d01.minusYears(1);
        System.out.println("Ano da minha formação: " + anoMinhaFormacao);
        System.out.println("Ano que iniciei a faculdade: " + comeceiMinhaFacul);

        System.out.println("====================================");
        // operaçoes com localDateTime(dias)
        LocalDateTime semanaPassadaTime = d02.minusDays(7);
        LocalDateTime proximaSemanaTime = d02.plusDays(7);
        System.out.println("Semana Passada: " + semanaPassadaTime);
        System.out.println("Próxima semana: " + proximaSemanaTime);

        System.out.println("====================================");
        // operaçoes com Instant(dias)
        Instant semanaPassadaInstant = d03.minus(7, ChronoUnit.DAYS);
        Instant proximaSemanaInstant = d03.plus(7, ChronoUnit.DAYS);
        System.out.println("Semana Passada: " + semanaPassadaInstant);
        System.out.println("Próxima semana: " + proximaSemanaInstant);

        System.out.println("====================================");

        // calculando a duração LocalDateTime(dias)
        Duration duracaoDias = Duration.between(semanaPassadaTime, d02);
        System.out.println("A duração do dia 13 ao dia 20 é de: " + duracaoDias.toDays());

        // calculando a duração LocalDate(dias)
        Duration duracaoDiasDate = Duration.between(semanaPassada.atTime(0, 0), d01.atTime(0, 0));
        System.out.println("A duração do dia 13 ao dia 20 é de: " + duracaoDiasDate.toDays());

        // calculando a duração Intant(dias)
        Duration duracaoDiasInstant = Duration.between(semanaPassadaInstant, d03);
        System.out.println("A duração do dia 13 ao dia 20 é de: " + duracaoDiasInstant.toDays());

    }
}
