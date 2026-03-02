package it.diegotaioli.sanremo.services;

import java.util.List;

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
					() ->new ResourceNotFoundException("Evento con id = " + id + " non trovato")
		);
		return event;
	}
	
	
}
