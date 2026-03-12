package it.diegotaioli.sanremo.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor
public class ResponseSongDto {
	
	private Long id;
	private String song;
	private int duration;

}
