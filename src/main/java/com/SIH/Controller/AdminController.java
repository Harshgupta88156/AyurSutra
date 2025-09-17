package com.SIH.Controller;






import com.SIH.Dto.AssignRoleRequest;
import com.SIH.Entity.User;
import com.SIH.Service.UserService;
import com.SIH.Util.UserMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final UserService userService;
    public AdminController(UserService userService){ this.userService = userService; }

    @GetMapping("/users")
    public ResponseEntity<?> listAllUsers() {
        List<User> users = userService.findAll();
        return ResponseEntity.ok(users.stream().map(UserMapper::toDto).collect(Collectors.toList()));
    }

    @PostMapping("/users/{id}/roles")
    public ResponseEntity<?> assignRole(@PathVariable Long id, @RequestBody AssignRoleRequest req) {
        userService.assignRole(id, req.roleName);
        return ResponseEntity.ok().build();
    }
}
