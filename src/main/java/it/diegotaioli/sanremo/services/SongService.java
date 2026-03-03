package it.diegotaioli.sanremo.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import it.diegotaioli.sanremo.exceptions.ResourceNotFoundException;
import it.diegotaioli.sanremo.models.Song;
import it.diegotaioli.sanremo.repositories.SongRepository;

@Service
public class SongService {
	
	private SongRepository songReposit;
	
	public SongService(SongRepository songReposit) {
		this.songReposit = songReposit;
	}
	
	public List<Song> getAll(){
		return this.songReposit.findAll();
	}
	
	public Song getById(Long id) throws ResourceNotFoundException
	{
		Song event = this.songReposit.findById(id)
				.orElseThrow(
					() ->new ResourceNotFoundException("Canzone con id = " + id + " non trovato")
		);
		return event;
	}
	
	public Song insertEvent(Song requestSong) {
		Song songInserted = this.songReposit.save(requestSong);
		return songInserted;
	}
	
	public Song updateEvent(Long id, Song requestSong) {
		requestSong.setId(id);
		Song songUpdated = this.songReposit.save(requestSong);
		return songUpdated;
	}
	
	public ResponseEntity<?> deleteEventById(Long id) {
		this.songReposit.deleteById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}
	
	
}
