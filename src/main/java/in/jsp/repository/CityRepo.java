package in.jsp.repository;

import in.jsp.entity.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepo extends JpaRepository<CityEntity,Integer> {
    public List<CityEntity> findByStateStateId( Integer stateId);
}
