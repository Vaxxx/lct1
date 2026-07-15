package ng.com.createsoftware.memberservice.service;

import ng.com.createsoftware.memberservice.dto.request.CreateMemberRequest;
import ng.com.createsoftware.memberservice.dto.request.UpdateMemberRequest;
import ng.com.createsoftware.memberservice.dto.response.MemberResponse;
import ng.com.createsoftware.memberservice.entity.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface MemberService {

    MemberResponse createMember(
            CreateMemberRequest request);

    MemberResponse getMember(
            UUID memberId);

    Page<MemberResponse> getMembers(
            Pageable pageable);

    MemberResponse updateMember(
            UUID memberId,
            UpdateMemberRequest request);

    void deleteMember(
            UUID memberId);

    Page<MemberResponse> searchMembers(
            String keyword,
            Pageable pageable);
}