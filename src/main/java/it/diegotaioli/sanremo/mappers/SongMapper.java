package it.diegotaioli.sanremo.mappers;

import it.diegotaioli.sanremo.dto.ResponseSongDto;
import it.diegotaioli.sanremo.models.Song;

public class SongMapper {
	
	public static ResponseSongDto toDto(Song song) {
		
		ResponseSongDto responseSongDto = new ResponseSongDto();
		responseSongDto.setId(song.getId());
		responseSongDto.setSong(song.getSong());
		responseSongDto.setDuration(song.getDuration());
		
		return responseSongDto;
	}

}
