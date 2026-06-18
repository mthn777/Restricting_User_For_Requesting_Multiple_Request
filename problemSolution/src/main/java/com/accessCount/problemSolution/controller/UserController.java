package com.accessCount.problemSolution.controller;

import com.accessCount.problemSolution.dto.AccessEnum;
import com.accessCount.problemSolution.dto.UserDto;
import com.accessCount.problemSolution.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(value = "/requestProblem")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{userName}")
    public ResponseEntity<UserDto> getAccessToRoom(@PathVariable (name = "userName") String name){

        AccessEnum accessStatus = userService.accessGrantedOrDenied(name);

        if(accessStatus == AccessEnum.GRANTED){
            UserDto userDto = UserDto.builder()
                    .name(name)
                    .accessStatus(accessStatus)
                    .build();
            return new ResponseEntity<>(userDto, HttpStatus.ACCEPTED);
        }
        else {
            UserDto userDto = UserDto.builder()
                    .name(name)
                    .accessStatus(accessStatus)
                    .build();
            return new ResponseEntity<>(userDto, HttpStatus.FORBIDDEN);
        }

    }


}
