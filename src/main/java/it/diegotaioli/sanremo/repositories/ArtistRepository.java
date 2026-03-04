package it.diegotaioli.sanremo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import it.diegotaioli.sanremo.models.Artist;

public interface ArtistRepository extends JpaRepository<Artist,Long>{

}
