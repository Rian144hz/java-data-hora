package Data_hora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public interface data_hora {
    public static void main(String[] args) {
        // apenas dia/mes/ano
        LocalDate agora = LocalDate.now();
        System.out.println("Now, just date " + agora);

        // dia/mes/ano e hora
        LocalDateTime agorawithtime = LocalDateTime.now();
        System.out.println("Now, with time " + agorawithtime);

        // dia/mes/ano e hora com Instant
        Instant agoraInstant = Instant.now();
        System.out.println("Now, with Instant " + agoraInstant);

        // apenas dia/mes/ano editados com parse
        LocalDate miBirthday = LocalDate.parse("2006-02-04");
        System.out.println("Now, just date parse " + miBirthday);

        // dia/mes/ano e hora editados com parse ISO6381
        LocalDateTime BirthdayMa = LocalDateTime.parse("1978-09-27T01:30:26");
        System.out.println("Now, with time parse " + BirthdayMa);

        // dia/mes/ano e hora editados com parse usando Instant que é fuso-hoario ISO8601
        Instant withInstant = Instant.parse("1978-09-27T01:30:26Z");
        System.out.println("Now, with time parse " + withInstant);

        // dia/mes/ano e hora editados com parse usando Instant sem fuso-hoario ISO8601
        Instant semFuso = Instant.parse("1978-09-27T01:30:26-03:00");
        System.out.println("Now, with time parse " + semFuso);


     //data formatada usando o datetimeformatter no formato(dd/MM/yyyy)
        DateTimeFormatter dmft1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate agoraFormatdo = LocalDate.parse("20/04/2026",dmft1);
        System.out.println(agoraFormatdo);

        //data formatada usando o datetimeformatter no formato(dd/MM/yyyy HH:mm)
        DateTimeFormatter dmft2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime time = LocalDateTime.parse("20/04/2026 09:56",dmft2);
        System.out.println(time);

        //usando o 'of' para instanciar dados isolados de data
        LocalDate isolados = LocalDate.of(2026, 4, 20);
        System.out.println(isolados);

        //usando o 'of' para instanciar dados isolados de data e hora
        LocalDateTime comhora = LocalDateTime.of(2026, 4, 20,10,5);
        System.out.println(comhora);

        
    }
}
