package in.jsp.dto;

import in.jsp.entity.StateEntity;

import lombok.Data;

@Data
public class CityDto {
    private Integer cityId;
    private String cityName;
    private StateEntity state;
}
