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
		Song song = this.songReposit.findById(id)
				.orElseThrow(
					() ->new ResourceNotFoundException("Canzone con id = " + id + " non trovato")
		);
		return song;
	}
	
	public Song insertSong(Song requestSong) {
		Song songInserted = this.songReposit.save(requestSong);
		return songInserted;
	}
	
	public Song updateSong(Long id, Song requestSong) {
		requestSong.setId(id);
		Song songUpdated = this.songReposit.save(requestSong);
		return songUpdated;
	}
	
	public ResponseEntity<Song> deleteSongById(Long id) {
		this.songReposit.deleteById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}
	
	
}
