package com.pragma.powerup.infrastructure.out.feignclients;

import com.pragma.powerup.infrastructure.configuration.FeignAuthConfig;
import com.pragma.powerup.infrastructure.out.feignclients.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuarios-service", url = "${usuarios.url}", configuration = FeignAuthConfig.class)
public interface UserFeignClients {

    @GetMapping("/existsUserById/{id}")
    Boolean existsUserById(@PathVariable("id") Long usuarioId);

    @GetMapping("/{id}")
    UserDto getUserById(@PathVariable("id") Long usuarioId);

    @GetMapping("/email/{email}")
    UserDto getUserByCorreo(@PathVariable("email") String correo);
}
