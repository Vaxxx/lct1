package ng.com.createsoftware.memberservice.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import ng.com.createsoftware.memberservice.enums.Gender;
import ng.com.createsoftware.memberservice.enums.MaritalStatus;

import java.time.LocalDate;

@Getter
@Setter
public class CreateMemberRequest {

    @NotBlank
    private String firstName;

    private String middleName;

    @NotBlank
    private String lastName;

    private String phone;

    @Email
    private String email;

    private LocalDate dateOfBirth;

    private String occupation;

    private String address;

    private LocalDate joinedDate;

    private Boolean bornAgain;

    private Boolean baptized;

    private Boolean worker;

    private Gender gender;

    private MaritalStatus maritalStatus;
}
