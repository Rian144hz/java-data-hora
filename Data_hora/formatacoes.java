package Data_hora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class formatacoes {
    public static void main(String[] args) {
        // dados que vao ser fomatados
        LocalDate d01 = LocalDate.parse("2026-04-20");
        LocalDateTime d02 = LocalDateTime.parse("2026-04-20T10:19:57");
        Instant d03 = Instant.parse("2026-04-20T10:31:57Z");
        LocalDateTime d04 = LocalDateTime.parse("2026-04-20T10:31:57");
        Instant d05 = Instant.parse("2026-04-20T10:31:57Z");

        // formatação com apenas data
        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("d01= " + d01.format(fmt1));
        // formatação com data e hora.
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("d02= " + d02.format(fmt2));
        // formatação com data e hora com Instant que é global
        DateTimeFormatter fmt3 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss").withZone(ZoneId.systemDefault());
        System.out.println("d03= " + fmt3.format(d03));

        // formatação com data e hora padrão ISO8601
        DateTimeFormatter fmt4 = DateTimeFormatter.ISO_DATE_TIME;
        System.out.println("d04= " + fmt4.format(d04));

        // formatação com data e hora padrão ISO8601 usando instance
        DateTimeFormatter fmt5 = DateTimeFormatter.ISO_INSTANT;
        System.out.println("d05= " + fmt5.format(d05));

    }
}
