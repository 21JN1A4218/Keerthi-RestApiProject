package com.sathya.restapi.models;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiErrorResponse {
	private String Message;
	private int statuscode;
	private LocalDateTime datetime;

}
