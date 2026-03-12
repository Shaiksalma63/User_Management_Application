package in.jsp.service;

import in.jsp.dto.*;
import in.jsp.entity.CityEntity;
import in.jsp.entity.CountryEntity;
import in.jsp.entity.StateEntity;
import in.jsp.entity.UserEntity;
import in.jsp.repository.CityRepo;
import in.jsp.repository.CountryRepo;
import in.jsp.repository.StateRepo;
import in.jsp.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{
    private CountryRepo countryRepo;
    private StateRepo stateRepo;
    private CityRepo cityRepo;
    private UserRepo userRepo;
    private EmailService emailService;
    private ModelMapper mapper;

    @Override
    public List<CountryDto> getcountries() {
        List<CountryEntity> countries = countryRepo.findAll();
        return countries.stream()
                .map(country->mapper.map(country,CountryDto.class))
                .collect(Collectors.toList());

    }

    @Override
    public List<StateDto> getstate(Integer countryid) {
        List<StateEntity> states = stateRepo.findByCountryCountryId(countryid);
       return states.stream()
                .map(state->mapper.map(state,StateDto.class))
                .collect(Collectors.toList());

    }

    @Override
    public List<CityDto> getcities(Integer stateid) {
        List<CityEntity> cities = cityRepo.findByStateStateId(stateid);

        return cities.stream()
                .map(city->mapper.map(city, CityDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public boolean isEmailunique(String email) {
        return !userRepo.existsByEmail(email);
    }

    @Override
    public boolean register(UserDto userdto) {
        UserEntity user = mapper.map(userdto, UserEntity.class);
        user.setPwd(generateRandomPwd(5));
        user.setPwdupdated("NO");
        CountryEntity country = countryRepo.findById(userdto.getCountryId()).orElseThrow();
        StateEntity  state = stateRepo.findById(userdto.getStateId()).orElseThrow();
        CityEntity city = cityRepo.findById(userdto.getCityId()).orElseThrow();
        user.setCountry(country);
        user.setState(state);
        user.setCity(city);
        UserEntity savedUser = userRepo.save(user);
        if(savedUser.getUserId()!=null){
            String subject="Salma Shaik -Your Account Created ";
            String body= "<h2> Your Temporary Pwd "+user.getPwd();
            return  emailService.sendEmail(subject,body,userdto.getEmail());
        }
        return false;
    }

    @Override
    public UserDto login(String email, String pwd) {
        UserEntity userEntity = userRepo.findByEmailAndPwd(email, pwd);
        if(userEntity !=null){
            return  mapper.map(userEntity,UserDto.class);
        }
        return null;
    }

    @Override
    public boolean resetpwd(ResetPwdDto resetPwdDto) {
        UserEntity userEntity = userRepo.findByEmail(resetPwdDto.getEmail());
        if(userEntity!=null){
            userEntity.setPwd(resetPwdDto.getNewpwd());
            userEntity.setPwdupdated("Yes");
            UserEntity save = userRepo.save(userEntity);
            return true;
        }
        return false;
    }

    @Override
public QuoteApiResponseDto getQuote() {
        String apiUrl="https://dummyjson.com/quotes/random";
        RestTemplate template= new RestTemplate();
        return   template.getForEntity(apiUrl, QuoteApiResponseDto.class).getBody();

    }
    private  String generateRandomPwd(int pwdlength){ //length 5, 10...
        Random random = new Random();
        String chars= "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789"; //35 character
        StringBuffer buffer=new StringBuffer(pwdlength);
        for(int i=0;i<pwdlength;i++){
            int randomIndex = random.nextInt(chars.length()); //10 23 4 7
            char ch = chars.charAt(randomIndex);
            buffer.append(ch);
        }
        return buffer.toString();
    }
}
