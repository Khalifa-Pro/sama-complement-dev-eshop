package sn.etude.dev.eshop.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import sn.etude.dev.eshop.entities.Categorie;

@RepositoryRestResource(collectionResourceRel = "categories", path = "categories")
public interface CategorieRepo extends JpaRepository<Categorie, Integer> {
}
