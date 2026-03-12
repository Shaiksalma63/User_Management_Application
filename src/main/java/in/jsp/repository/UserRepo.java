package in.jsp.repository;

import in.jsp.entity.CityEntity;
import in.jsp.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity,Integer> {
    public boolean existsByEmail(String email);
    public  UserEntity findByEmailAndPwd(String email,String pwd);
    public  UserEntity findByEmail(String email);
}
