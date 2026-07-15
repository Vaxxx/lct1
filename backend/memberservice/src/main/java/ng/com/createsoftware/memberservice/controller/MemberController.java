package ng.com.createsoftware.memberservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.common_response.ApiResponse;
import ng.com.createsoftware.memberservice.dto.request.CreateMemberRequest;
import ng.com.createsoftware.memberservice.dto.request.UpdateMemberRequest;
import ng.com.createsoftware.memberservice.dto.response.MemberResponse;
import ng.com.createsoftware.memberservice.service.MemberService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;


@RestController
@RequestMapping("/api/v1/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<ApiResponse<MemberResponse>> createMember(
            @Valid @RequestBody CreateMemberRequest request) {
        System.out.println("CREATE MEMBER HIT");

        return ResponseEntity.ok(
                ApiResponse.<MemberResponse>builder()
                        .success(true)
                        .message("Member created successfully")
                        .data(memberService.createMember(request))
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<ApiResponse<MemberResponse>> getMember(
            @PathVariable UUID memberId) {

        return ResponseEntity.ok(
                ApiResponse.<MemberResponse>builder()
                        .success(true)
                        .message("Member retrieved successfully")
                        .data(memberService.getMember(memberId))
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @PutMapping("/{memberId}")
    public ResponseEntity<ApiResponse<MemberResponse>> updateMember(
            @PathVariable UUID memberId,
            @RequestBody UpdateMemberRequest request) {

        return ResponseEntity.ok(
                ApiResponse.<MemberResponse>builder()
                        .success(true)
                        .message("Member updated successfully")
                        .data(memberService.updateMember(memberId, request))
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<ApiResponse<Void>> deleteMember(
            @PathVariable UUID memberId) {

        memberService.deleteMember(memberId);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Member deleted successfully")
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<MemberResponse>>> getMembers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(
                ApiResponse.<Page<MemberResponse>>builder()
                        .success(true)
                        .message("Members retrieved successfully")
                        .data(memberService.getMembers(pageable))
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<MemberResponse>>> searchMembers(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(
                ApiResponse.<Page<MemberResponse>>builder()
                        .success(true)
                        .message("Search completed")
                        .data(
                                memberService.searchMembers(
                                        keyword,
                                        pageable
                                )
                        )
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
}