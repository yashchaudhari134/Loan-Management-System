package com.user.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponse { /*
							 * JWT (JSON Web Token) is a compact, self-contained way to represent claims
							 * (data) between two parties, most commonly used for authentication and
							 * authorization in web apps and APIs — including Spring Boot apps
							 */
    private String accessToken;     //used for short time

    private String refreshToken;    //used for long time

    private String tokenType;

    private Long expiresIn;

}
