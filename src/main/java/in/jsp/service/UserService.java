package in.jsp.service;

import in.jsp.dto.*;

import java.util.List;

public interface UserService {
    public List<CountryDto> getcountries();
    public List<StateDto> getstate(Integer countryid);
    public List<CityDto> getcities(Integer stateid);
    public boolean isEmailunique(String email);
    public boolean register(UserDto userdto);
    public UserDto login(String email,String pwd);
    public boolean resetpwd(ResetPwdDto resetpwd);
    public QuoteApiResponseDto getQuote();
}
