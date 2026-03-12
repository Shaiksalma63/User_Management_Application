package in.jsp.dto;

import in.jsp.entity.CountryEntity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class StateDto {
    private Integer stateId;
    private String stateName;
    private CountryEntity country;
}
