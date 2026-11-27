package in.ashokit.rest;

import in.ashokit.dto.Credentials;
import in.ashokit.dto.JwtResponse;
import in.ashokit.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthRestController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtil jwtUtil;

    @PostMapping(value = "/login")
    public ResponseEntity<JwtResponse> clientLogin(@RequestBody Credentials credentials) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(credentials.getUsername(), credentials.getPassword());
        authenticationManager.authenticate(authentication);
        String token = jwtUtil.generateToken(credentials.getUsername());
        JwtResponse  jwtResponse = new JwtResponse();
        jwtResponse.setUsername(credentials.getUsername());
        jwtResponse.setToken(token);
        return ResponseEntity.ok(jwtResponse);
    }
}
