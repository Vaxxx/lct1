package ng.com.createsoftware.memberservice.service;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.memberservice.repository.MemberRepository;
import ng.com.createsoftware.memberservice.dto.request.CreateMemberRequest;
import ng.com.createsoftware.memberservice.dto.request.UpdateMemberRequest;
import ng.com.createsoftware.memberservice.dto.response.MemberResponse;
import ng.com.createsoftware.memberservice.entity.Member;
import ng.com.createsoftware.memberservice.enums.MembershipStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    @Override
    public MemberResponse createMember(
            CreateMemberRequest request) {

        Member member = Member.builder()
                .memberNumber(
                        UUID.randomUUID()
                                .toString()
                                .substring(0, 8)
                )
                .firstName(request.getFirstName())
                .middleName(request.getMiddleName())
                .lastName(request.getLastName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .dateOfBirth(request.getDateOfBirth())
                .occupation(request.getOccupation())
                .address(request.getAddress())
                .joinedDate(
                        request.getJoinedDate() != null
                                ? request.getJoinedDate()
                                : LocalDate.now()
                )
                .bornAgain(
                        request.getBornAgain() != null
                                ? request.getBornAgain()
                                : false
                )
                .baptized(
                        request.getBaptized() != null
                                ? request.getBaptized()
                                : false
                )
                .worker(
                        request.getWorker() != null
                                ? request.getWorker()
                                : false
                )
                .gender(request.getGender())
                .maritalStatus(request.getMaritalStatus())
                .membershipStatus(MembershipStatus.MEMBER)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Member saved =
                memberRepository.save(member);

        return map(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public MemberResponse getMember(UUID memberId) {

        Member member =
                memberRepository.findById(memberId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Member not found"
                                )
                        );

        return map(member);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MemberResponse> getMembers(
            Pageable pageable) {

        return memberRepository.findAll(pageable)
                .map(this::map);
    }

    @Override
    public MemberResponse updateMember(
            UUID memberId,
            UpdateMemberRequest request) {

        Member member =
                memberRepository.findById(memberId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Member not found"
                                )
                        );

        member.setFirstName(request.getFirstName());
        member.setMiddleName(request.getMiddleName());
        member.setLastName(request.getLastName());
        member.setPhone(request.getPhone());
        member.setEmail(request.getEmail());
        member.setOccupation(request.getOccupation());
        member.setAddress(request.getAddress());
        member.setUpdatedAt(LocalDateTime.now());

        Member updated =
                memberRepository.save(member);

        return map(updated);
    }

    @Override
    public void deleteMember(UUID memberId) {

        memberRepository.deleteById(memberId);
    }

    private MemberResponse map(
            Member member) {

        return MemberResponse.builder()
                .id(member.getId())
                .memberNumber(member.getMemberNumber())
                .firstName(member.getFirstName())
                .middleName(member.getMiddleName())
                .lastName(member.getLastName())
                .phone(member.getPhone())
                .email(member.getEmail())
                .joinedDate(member.getJoinedDate())
                .membershipStatus(
                        member.getMembershipStatus()
                )
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MemberResponse> searchMembers(
            String keyword,
            Pageable pageable) {

        return memberRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                )
                .map(this::map);
    }
}