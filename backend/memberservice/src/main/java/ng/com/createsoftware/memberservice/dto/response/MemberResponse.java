package ng.com.createsoftware.memberservice.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import ng.com.createsoftware.memberservice.enums.MembershipStatus;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
public class MemberResponse {

    private UUID id;

    private String memberNumber;

    private String firstName;

    private String middleName;

    private String lastName;

    private String phone;

    private String email;

    private LocalDate joinedDate;

    private MembershipStatus membershipStatus;
}
