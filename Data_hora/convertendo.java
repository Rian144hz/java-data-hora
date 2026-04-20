package Data_hora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class convertendo {
    public static void main(String[] args) {
        // dados que vao ser convertidos
        LocalDate d01 = LocalDate.parse("2026-04-20");
        LocalDateTime d02 = LocalDateTime.parse("2026-04-20T10:19:57");
        Instant d03 = Instant.parse("2026-04-20T10:31:57Z");

        // Convertendo apenas data global para local
        LocalDate resultado1 = LocalDate.ofInstant(d03, ZoneId.systemDefault());
        System.out.println("Resultado 1 = "+resultado1);

        // Convertendo data e hora global para local
        LocalDateTime resultado2 = LocalDateTime.of(2026, 4, 20,11,8);
        System.out.println("Resultado 2 = "+resultado2);


        //pegando dia, mes e ano separados
        System.out.println("D01 DIA ="+d01.getDayOfMonth());
        System.out.println("D01 MÊS ="+d01.getMonth());
        System.out.println("D01 ANO ="+d01.getYear());

        System.out.println("======================================");

        //pegando hora, minuto e segundo separados
        System.out.println("D02 HORA ="+d02.getHour());
        System.out.println("D02 MINUTOS ="+d02.getMinute());
        System.out.println("D02 SEGUNDOS ="+d02.getSecond());


        
    }
}
