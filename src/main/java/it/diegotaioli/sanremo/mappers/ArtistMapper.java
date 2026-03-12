package it.diegotaioli.sanremo.mappers;

import it.diegotaioli.sanremo.dto.ResponseArtistDto;
import it.diegotaioli.sanremo.models.Artist;

public class ArtistMapper {
	
	public static ResponseArtistDto toDto(Artist artist) {
		
		ResponseArtistDto responseArtistDto = new ResponseArtistDto();
		responseArtistDto.setId(artist.getId());
		responseArtistDto.setName(artist.getName());
		responseArtistDto.setGenere(artist.getGenere());
		responseArtistDto.setCountry(artist.getCountry());
		responseArtistDto.setDebut(artist.getDebut());
		responseArtistDto.setActive(artist.getActive());
		
		return responseArtistDto;
	}

}
