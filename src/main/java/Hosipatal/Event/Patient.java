package Hosipatal.Event;

import jakarta.persistence.*;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@ToString
@Table(name="Patient_Data")
public class Patient {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)

   private long id;
   @Column(name="PhoneNumber",unique = true)
   private String name;
   private String email;
   private String gender;
   @ToString.Exclude
   private LocalDate birthdate;
}
