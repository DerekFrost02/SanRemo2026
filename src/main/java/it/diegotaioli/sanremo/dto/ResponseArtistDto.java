package it.diegotaioli.sanremo.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor
public class ResponseArtistDto {
	
	private Long id;
	private String name;
	private String genere;
	private String country;
	private LocalDate debut;
	private Boolean active;

}
