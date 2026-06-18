package com.accessCount.problemSolution.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {

    private String name;
    private AccessEnum accessStatus;

}
