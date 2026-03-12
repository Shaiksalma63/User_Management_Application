package in.jsp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@Table(name="user_master")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;
    private String name;
    private String email;
    private String pwd;
    private String pwdupdated;
    private Long phno;
    @ManyToOne
    @JoinColumn(name="country_id")
    private CountryEntity country;
    @ManyToOne
    @JoinColumn(name="state_id")
    private StateEntity state;
    @ManyToOne
    @JoinColumn(name="city_id")
    private CityEntity city;
    @CreationTimestamp
    private LocalDate createdat;
    @UpdateTimestamp
    private LocalDate updatedat;

}
