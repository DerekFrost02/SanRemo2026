package it.diegotaioli.sanremo.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import it.diegotaioli.sanremo.models.Song;
import it.diegotaioli.sanremo.services.SongService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/songs")
public class SongController {
	
	private SongService songServ;
	
	public SongController(SongService songServ) {
		this.songServ = songServ;
	}
	
	@GetMapping()
	public ResponseEntity<List<Song>> index(){
		List<Song> songs = this.songServ.getAll();
		return ResponseEntity.ok(songs);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Song> indexById(@PathVariable Long id) throws ResourceNotFoundException
	{
		Song song = this.songServ.getById(id);
		return ResponseEntity.ok(song);
	}
	
	@PostMapping()
	public ResponseEntity<Song> store(
			@Valid @RequestBody Song requestSong,
			BindingResult result
			) throws BadRequestException {
		if(result.hasErrors()) {
			ArrayList<String> errors = new ArrayList<String>();
			result.getAllErrors().forEach(error -> errors.add(error.getDefaultMessage()));
			throw new BadRequestException(errors);
		}
		
		Song songInserted = this.songServ.insertSong(requestSong);
		return new ResponseEntity<>(songInserted, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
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
		Song songUpdated = this.songServ.updateSong(id, eventRequest);
		return ResponseEntity.status(HttpStatus.OK).body(songUpdated);
	}
	
	@DeleteMapping("/{id}")
	public void destroy(@PathVariable Long id) {
		this.songServ.deleteSongById(id);
	}

}
