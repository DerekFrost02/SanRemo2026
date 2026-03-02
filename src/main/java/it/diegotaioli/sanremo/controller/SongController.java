package it.diegotaioli.sanremo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import it.diegotaioli.sanremo.exceptions.ResourceNotFoundException;
import it.diegotaioli.sanremo.models.Song;
import it.diegotaioli.sanremo.services.SongService;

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

}
