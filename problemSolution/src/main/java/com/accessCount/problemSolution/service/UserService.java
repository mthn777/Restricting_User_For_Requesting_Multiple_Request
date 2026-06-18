package com.accessCount.problemSolution.service;

import com.accessCount.problemSolution.dto.AccessEnum;
import com.accessCount.problemSolution.entity.UserEntity;
import com.accessCount.problemSolution.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public AccessEnum accessGrantedOrDenied(String name) {

        // if user has previously tried to access
        if(userRepository.existsByUserName(name)){

            // we will get the last Entry of the user that he has requested.
            UserEntity previousUserEntity = userRepository.findByUserName(name);

            //Check the current time with starting and ending session.
            if(     previousUserEntity.getStartSession().isBefore(LocalTime.now()) &&
                    previousUserEntity.getEndSession().isAfter(LocalTime.now())){

                System.out.println("Entered if loop");

                // We have to check access count
                if(previousUserEntity.getAccessCount() != 0){

                    System.out.println(previousUserEntity.getAccessCount());

                    UserEntity userEntity2 = UserEntity.builder()
                            .userName(name)
                            .accessCount(previousUserEntity.getAccessCount()-1)
                            .startSession(previousUserEntity.getStartSession())
                            .endSession(previousUserEntity.getEndSession())
                            .currTime(LocalTime.now())
                            .build();

                    System.out.println();

                    userRepository.save(userEntity2);

                    return AccessEnum.GRANTED;

                }
                // User has already accessed for 5 time
                else {
                    return AccessEnum.DENIED;
                }


            }
            // User is now requesting from the session 1.
            // Previous Session Over and Next Session Started
            else if(previousUserEntity.getEndSession().isBefore(LocalTime.now())){
                UserEntity userEntity = UserEntity.builder()
                        .userName(name)
                        .accessCount(5)
                        .startSession(LocalTime.now())
                        .endSession(LocalTime.now().plusMinutes(1))
                        .currTime(LocalTime.now())
                        .build();

                userRepository.save(userEntity);
                return AccessEnum.GRANTED;
            }



        }
        //if user has not previously tried to access --> Logged his name to database
        else{
            UserEntity userEntity1 = UserEntity.builder()
                    .userName(name)
                    .accessCount(5)
                    .startSession(LocalTime.now())
                    .endSession(LocalTime.now().plusMinutes(1))
                    .currTime(LocalTime.now())
                    .build();

            userRepository.save(userEntity1);
            return AccessEnum.GRANTED;
        }
        return AccessEnum.GRANTED;
    }
}
