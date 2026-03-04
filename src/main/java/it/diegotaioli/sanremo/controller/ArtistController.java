package it.diegotaioli.sanremo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.diegotaioli.sanremo.exceptions.BadRequestException;
import it.diegotaioli.sanremo.exceptions.ResourceNotFoundException;
import it.diegotaioli.sanremo.models.Artist;
import it.diegotaioli.sanremo.services.ArtistService;
import jakarta.validation.Valid;

@RestController 
@RequestMapping("api/artists")
public class ArtistController {
	
	private ArtistService artistServ;
	
	public ArtistController(ArtistService artistServ) {
		this.artistServ = artistServ;
	}
	
	@GetMapping()
	public ResponseEntity<List<Artist>> index(){
		List<Artist> artists = this.artistServ.getAll();
		return ResponseEntity.ok(artists);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Artist> indexById(@PathVariable Long id) throws ResourceNotFoundException{
		Artist artist = this.artistServ.getById(id);
		return ResponseEntity.ok(artist);
	}
	
	@PostMapping()
	public ResponseEntity<Artist> addArtist(
			@Valid @RequestBody Artist requestArtist,
			BindingResult result
			) throws BadRequestException{
		if(result.hasErrors()) {
			ArrayList<String> errors = new ArrayList<String>();
			result.getAllErrors().forEach(null);
			throw new BadRequestException(errors);
		}
		
		Artist artistInserted = this.artistServ.insertArtist(requestArtist);
		return new ResponseEntity<>(artistInserted, HttpStatus.CREATED);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Artist> updateArtist(
			@PathVariable Long id,
			@Valid @RequestBody Artist artistRequest,
			BindingResult result
			) throws BadRequestException, ResourceNotFoundException{
		if(result.hasErrors()) {
			ArrayList<String> errors = new ArrayList<String>();
			result.getAllErrors().forEach(null);
			throw new BadRequestException(errors);
		}
		
		Artist artistUpdated = this.artistServ.updatedArtist(id, artistRequest);
		return ResponseEntity.status(HttpStatus.OK).body(artistUpdated);
		
	}
	
	@DeleteMapping("/{id}")
	public void destroy(@PathVariable Long id) {
		this.artistServ.deleteArtistById(id);
	}

}
