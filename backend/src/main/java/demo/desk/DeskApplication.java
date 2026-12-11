package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Desk stationery bundle","Catalogue steward west","Office supplies","Received","UNIT-17",LocalDate.now().plusDays(2),"One stationery item matches the expected unit and two need a second check.",1,3));
  repo.insert("2",new DeskRecord.Input("Maintenance box sizes","Catalogue steward desk","Site supplies","Comparing","UNIT-18",LocalDate.now().plusDays(6),"The sample catalogue uses boxes where two contract lines refer to cases.",2,4));
  repo.insert("3",new DeskRecord.Input("Service hours pack","Catalogue steward north","Service bundles","Approved","UNIT-19",LocalDate.now().plusDays(10),"All three service-hour units were compared and matched.",3,3));
  repo.insert("4",new DeskRecord.Input("Paper order units","Catalogue steward west","Office supplies","Received","UNIT-21",LocalDate.now().plusDays(14),"One paper line matches the expected pack and another is pending.",1,2));
  repo.insert("5",new DeskRecord.Input("Site filter case check","Catalogue steward desk","Site supplies","Comparing","UNIT-22",LocalDate.now().plusDays(18),"Two filter sizes were matched and one order unit needs clarification.",2,3));
  repo.insert("6",new DeskRecord.Input("Cleaning service unit set","Catalogue steward north","Service bundles","Approved","UNIT-23",LocalDate.now().plusDays(22),"The cleaning bundle uses the same units on all four sample lines.",4,4));
  }};
 }
}
