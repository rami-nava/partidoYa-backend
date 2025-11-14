
package com.partidoya.api.dto.req;

import jakarta.validation.constraints.NotBlank;

public record GoogleLoginReq(
                                                                @NotBlank String googleToken

) {

}
