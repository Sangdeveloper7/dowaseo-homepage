package com.withhelp.coomooz.data.dto.introduce;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LocationSaveDto {
    private String location;
    private String phone_number;
    private String email;
}
