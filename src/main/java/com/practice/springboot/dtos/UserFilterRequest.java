package com.practice.springboot.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserFilterRequest {
   // may contain name, phone number, govId;
    private String searchString;

    // filter criteria

    @Min(1)
    private String ageFrom;

    @Min(1)
    private String ageTo;
    private String city;
    private String state;
}
