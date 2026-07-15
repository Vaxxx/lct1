package ng.com.createsoftware.memberservice.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ng.com.createsoftware.memberservice.enums.Gender;
import ng.com.createsoftware.memberservice.enums.MaritalStatus;
import ng.com.createsoftware.memberservice.enums.MembershipStatus;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateMemberRequest {

    private String firstName;

    private String middleName;

    private String lastName;

    private String phone;

    private String email;

    private LocalDate dateOfBirth;

    private String occupation;

    private String address;

    private Boolean bornAgain;

    private Boolean baptized;

    private Boolean worker;

    private Gender gender;

    private MaritalStatus maritalStatus;

    private MembershipStatus membershipStatus;
}