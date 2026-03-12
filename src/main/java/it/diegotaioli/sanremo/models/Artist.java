package it.diegotaioli.sanremo.models;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@Entity @Table(name="artists")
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
	private LocalDate debut;
	
	private Boolean active;
	
	@OneToMany(mappedBy = "artist")
	private List<Song> songs;

}
