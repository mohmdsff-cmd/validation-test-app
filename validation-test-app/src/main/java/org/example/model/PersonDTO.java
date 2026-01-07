package org.example.model;

import com.custom.validation.annotation.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class PersonDTO {

//    @ValidIdNumber
//    private String idNumber;

    @ValidName
    private String name;
//
//    @ValidMiddleName
//    private String middleName;
//
//    @ValidDateOfBirth
//    private LocalDate dateOfBirth;
//
//    @ValidIssueDate
//    private LocalDate issueDate;
//
//    @ValidEmailAddress
//    private String email;
//
//    @ValidPhoneNumber
//    private String phone;
//
//    @ValidAddress
//    private String address;
//
//    @ValidBirthPlace
//    private String birthPlace;
//
//    @ValidAge
//    private Integer age;
}
