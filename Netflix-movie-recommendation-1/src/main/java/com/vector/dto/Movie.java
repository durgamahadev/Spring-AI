package com.vector.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Movie {
	private String name;
	private String description;
	private float[] embedd;
}
