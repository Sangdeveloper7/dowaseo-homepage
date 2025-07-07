package com.withhelp.coomooz.data.dto.introduce;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LocationResponseDto {
    private Long uid;
    private String location;
    private String phone_number;
    private String email;
}
