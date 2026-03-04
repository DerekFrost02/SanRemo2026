package it.diegotaioli.sanremo.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import it.diegotaioli.sanremo.exceptions.ResourceNotFoundException;
import it.diegotaioli.sanremo.models.Artist;
import it.diegotaioli.sanremo.repositories.ArtistRepository;

@Service
public class ArtistService {
	
	private ArtistRepository artistRepo;
	
	public ArtistService(ArtistRepository artistRepo) {
		this.artistRepo = artistRepo;
	}
	
	public List<Artist> getAll(){
		return this.artistRepo.findAll();
	}
	
	public Artist getById(Long id) throws ResourceNotFoundException {
		
		Artist art = this.artistRepo.findById(id)
				.orElseThrow(
						() ->new ResourceNotFoundException("Artista con id"+id+"non trovato")
				);
		return art;
	}
	
	public Artist insertArtist(Artist artist) {
		Artist artistInserted = this.artistRepo.save(artist);
		return artistInserted;
	}
	
	public Artist updatedArtist(Long id, Artist requestArtist) {
		requestArtist.setId(id);
		Artist artistUpdated = this.artistRepo.save(requestArtist);
		return artistUpdated;
	}
	
	public ResponseEntity<Artist> deleteArtistById(Long id){
		this.artistRepo.deleteById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}

}
