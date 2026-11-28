package guru.springframework.springfspetclinic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "specialties")
public class Speciality extends NamedEntity{
}
