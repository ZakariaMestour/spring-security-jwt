package poo.backenduserauth.mappers;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import poo.backenduserauth.dto.UserDTO;
import poo.backenduserauth.entities.User;

@Component
public class UserManager {
    public User toUser(UserDTO userDTO) {
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        return user;
    }
}
