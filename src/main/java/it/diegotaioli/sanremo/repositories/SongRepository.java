package it.diegotaioli.sanremo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import it.diegotaioli.sanremo.models.Song;

public interface SongRepository extends JpaRepository<Song, Long>{

}
