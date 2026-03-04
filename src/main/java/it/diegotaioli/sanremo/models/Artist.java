package it.diegotaioli.sanremo.models;

import java.time.LocalDate;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class Artist {
	
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotEmpty(message = "name required")
	private String name;
	
	@NotEmpty(message = "type of music required")
	private String genere;
	
	@NotEmpty(message = "country required")
	private String country;
	
	@NotEmpty(message = "debut date required")
	private LocalDate debutDate;
	
	private Boolean active;

}
