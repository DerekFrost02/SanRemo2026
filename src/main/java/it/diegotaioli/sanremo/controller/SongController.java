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
import org.springframework.web.bind.annotation.RestController;

import it.diegotaioli.sanremo.exceptions.BadRequestException;
import it.diegotaioli.sanremo.exceptions.ResourceNotFoundException;
import it.diegotaioli.sanremo.models.Song;
import it.diegotaioli.sanremo.services.SongService;
import jakarta.validation.Valid;

@RestController
public class SongController {
	
	private SongService songServ;
	
	public SongController(SongService songServ) {
		this.songServ = songServ;
	}
	
	@GetMapping("api")
	public ResponseEntity<String> home(){
		return ResponseEntity.ok("up");
	}
	
	@GetMapping("api/sanremo")
	public ResponseEntity<List<Song>> index(){
		List<Song> songs = this.songServ.getAll();
		return ResponseEntity.ok(songs);
	}
	
	@GetMapping("api/sanremo/{id}")
	public ResponseEntity<Song> indexById(@PathVariable String id) throws ResourceNotFoundException
	{
		Long chiave = Long.parseLong(id);
		Song song = this.songServ.getById(chiave);
		return ResponseEntity.ok(song);
	}
	
	@PostMapping("api/sanremo")
	public ResponseEntity<Song> store(
			@Valid @RequestBody Song requestSong,
			BindingResult result
			) throws BadRequestException {
		if(result.hasErrors()) {
			ArrayList<String> errors = new ArrayList<String>();
			result.getAllErrors().forEach(error -> errors.add(error.getDefaultMessage()));
			throw new BadRequestException(errors);
		}
		
		Song songInserted = this.songServ.insertEvent(requestSong);
		return new ResponseEntity<>(songInserted, HttpStatus.CREATED);
	}
	
	@PutMapping("api/events/{id}")
	public ResponseEntity<Song> update(
		@PathVariable Long id,
		@Valid @RequestBody Song eventRequest,
		BindingResult result
	) throws BadRequestException, ResourceNotFoundException {
		if(result.hasErrors()) {
			ArrayList<String> errors = new ArrayList<String>();
			result.getAllErrors().forEach(error -> errors.add(error.getDefaultMessage()));
			throw new BadRequestException(errors);
		}
		Song songUpdated = this.songServ.updateEvent(id, eventRequest);
		return ResponseEntity.status(HttpStatus.OK).body(songUpdated);
	}
	
	@DeleteMapping("api/events/{id}")
	public void destroy(@PathVariable Long id) {
		
	}

}
