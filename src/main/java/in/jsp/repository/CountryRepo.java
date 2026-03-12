package in.jsp.repository;

import in.jsp.entity.CityEntity;
import in.jsp.entity.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepo extends JpaRepository<CountryEntity,Integer> {
}
