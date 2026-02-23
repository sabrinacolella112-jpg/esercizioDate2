import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String date = "2023-03-01T13:00:00Z";
        OffsetDateTime date1 = OffsetDateTime.parse(date);
        System.out.println(date1);
        String dateString = date1.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG));
        System.out.println(dateString);
    }
}