package guru.springframework.springfspetclinic.model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Setter
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@MappedSuperclass
public class NamedEntity extends BaseEntity{
    @Column(name = "name")
    @NotEmpty
    private String name;

    @Override
    public String toString() {
        return name;
    }
}
