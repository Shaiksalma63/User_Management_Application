package in.jsp.repository;

import in.jsp.entity.CityEntity;
import in.jsp.entity.StateEntity;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StateRepo extends JpaRepository<StateEntity,Integer> {
    public List<StateEntity> findByCountryCountryId(Integer countryId);
}
