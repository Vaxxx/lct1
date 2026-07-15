package ng.com.createsoftware.memberservice.entity;

import jakarta.persistence.*;
import lombok.*;
import ng.com.createsoftware.memberservice.enums.Gender;
import ng.com.createsoftware.memberservice.enums.MaritalStatus;
import ng.com.createsoftware.memberservice.enums.MembershipStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(
        name = "members",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_member_number",
                        columnNames = "member_number"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "member_number", nullable = false)
    private String memberNumber;

    @Column(nullable = false)
    private String firstName;

    private String middleName;

    @Column(nullable = false)
    private String lastName;

    private String phone;

    private String email;

    private LocalDate dateOfBirth;

    private String occupation;

    private String address;

    private LocalDate joinedDate;

    private Boolean bornAgain;

    private Boolean baptized;

    private Boolean worker;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private MaritalStatus maritalStatus;

    @Enumerated(EnumType.STRING)
    private MembershipStatus membershipStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}