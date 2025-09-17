package com.wellcare.DoctorService.event;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorRegisteredEvent implements Serializable {
	
	private static final long serialVersionUID = 1L;

    private Long userId;
    private String name;
    private String email;
    private String username;
	
}
