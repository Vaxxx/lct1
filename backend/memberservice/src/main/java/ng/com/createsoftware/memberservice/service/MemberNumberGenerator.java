package ng.com.createsoftware.memberservice.service;

import org.springframework.stereotype.Component;

@Component
public class MemberNumberGenerator {

    public String generate(Long sequence) {

        return String.format(
                "LCT-%06d",
                sequence
        );
    }
}