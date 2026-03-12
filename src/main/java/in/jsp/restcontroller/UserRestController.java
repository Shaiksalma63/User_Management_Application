package in.jsp.restcontroller;

import in.jsp.dto.*;
import in.jsp.service.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class UserRestController {
    private UserServiceImpl userservice;
       @GetMapping("/countries")
    public ResponseEntity<ApiResponse<List<CountryDto>>> getCountries() {
        ApiResponse response = new ApiResponse();
        List<CountryDto> countries = userservice.getcountries();
        if (countries.isEmpty()) {
            response.setStatus(500);
            response.setMessage("No Countries Found");
            response.setData(null);
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        } else {
            response.setStatus(200);
            response.setMessage("Fetched Countries Successfully");
            response.setData(countries);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }
    @GetMapping("/states/{countryId}")
    public ResponseEntity<ApiResponse<List<StateDto>>> getStates(@PathVariable Integer countryId){
        ApiResponse<List<StateDto>> response=new ApiResponse();
       List<StateDto> states=userservice.getstate(countryId);
       if(states.isEmpty()){
           response.setStatus(500);
           response.setMessage("No States Found");
           response.setData(null);
           return new ResponseEntity<>(response ,HttpStatus.INTERNAL_SERVER_ERROR);
       }
       else{
           response.setStatus(200);
           response.setMessage("Fetched States Successfully");
           response.setData(states);
           return new ResponseEntity<>(response, HttpStatus.OK);
       }
}
@GetMapping("/city/{stateId}")
public ResponseEntity<ApiResponse<List<CityDto>>> getCities( @PathVariable Integer stateId){
           ApiResponse<List<CityDto>> response=new ApiResponse();
    List<CityDto> getcities = userservice.getcities(stateId);
    if(getcities.isEmpty()){
        response.setStatus(500);
        response.setMessage("No Cities Found");
        response.setData(null);
        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    else {
        response.setStatus(200);
        response.setMessage("Fetched Cities Successfully");
        response.setData(getcities);
        return  new ResponseEntity<>(response,HttpStatus.OK);
    }
}
@GetMapping("/unique/{Email}")
public  ResponseEntity<ApiResponse<String>> checkEmail(@PathVariable String Email){
           ApiResponse<String> response=new ApiResponse();
    boolean emailunique = userservice.isEmailunique(Email);
    if(emailunique){
        response.setStatus(200);
        response.setMessage("No Email Found"); //means same email id is not found
        response.setData("Unique");
        return  new ResponseEntity<>(response,HttpStatus.OK);
    }
    else{
        response.setStatus(200);
        response.setMessage(" NO Email Found");
        response.setData("Duplicate");
        return  new ResponseEntity<>(response,HttpStatus.OK);
    }
}
@PostMapping("/registeruser")
public ResponseEntity<ApiResponse<String>> registeruser(@RequestBody  UserDto userDto){
           ApiResponse<String> response=new ApiResponse<>();
    boolean register = userservice.register(userDto);
    if(register){
        response.setStatus(200);
        response.setMessage("Registration Successful"); //means same email id is not found
        response.setData("Success");
        return  new ResponseEntity<>(response,HttpStatus.OK);
    }
    else{
        response.setStatus(500);
        response.setMessage(" Failed To Register");
        response.setData("Failed");
        return  new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
    }
       }
       @PostMapping("/login")
       public ResponseEntity<ApiResponse<UserDto>> login(@RequestBody UserDto userDto){
           ApiResponse<UserDto> response=new ApiResponse<>();
           UserDto loginuser = userservice.login(userDto.getEmail(), userDto.getPwd());
           if(loginuser!=null){
               response.setStatus(200);
               response.setMessage("Login Successful");
               response.setData(loginuser);
               return  new ResponseEntity<>(response,HttpStatus.OK);
           }
           else{
               response.setStatus(401);
               response.setMessage(" Login Credential are InValid");
               response.setData(null);
               return  new ResponseEntity<>(response,HttpStatus.UNAUTHORIZED);
           }
       }
       @PostMapping("/resetpwd")
       public ResponseEntity<ApiResponse<String>> login(@RequestBody ResetPwdDto resetPwdDto){
           ApiResponse<String> response=new ApiResponse<>();
           boolean isPwdUpdated = userservice.resetpwd(resetPwdDto);
           if(isPwdUpdated){
               response.setStatus(200);
               response.setMessage("Password Updated Successfully");
               response.setData("Success");
               return  new ResponseEntity<>(response,HttpStatus.OK);
           }
           else{
               response.setStatus(400);
               response.setMessage(" Record Not Found");
               response.setData("Failed");
               return  new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
           }
           }
    @PostMapping("/quote")
    public ResponseEntity<ApiResponse<QuoteApiResponseDto>> getQuotes(){
        ApiResponse<QuoteApiResponseDto> response=new ApiResponse<>();
        QuoteApiResponseDto quotes = userservice.getQuote();
        if(quotes!=null){
            response.setStatus(200);
            response.setMessage("Quote Fetched Successfully");
            response.setData(quotes);
            return  new ResponseEntity<>(response,HttpStatus.OK);
        }
        else{
            response.setStatus(500);
            response.setMessage(" Quote Fetching Fail");
            response.setData(null);
            return  new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
       }



