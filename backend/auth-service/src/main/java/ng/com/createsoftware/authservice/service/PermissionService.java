package ng.com.createsoftware.authservice.service;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.authservice.dto.response.PermissionResponse;
import ng.com.createsoftware.authservice.mapper.PermissionMapper;
import ng.com.createsoftware.authservice.repository.PermissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PermissionService {

    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    public List<PermissionResponse> getAll() {

        return permissionRepository.findAll()
                .stream()
                .map(permissionMapper::toResponse)
                .toList();
    }
}
