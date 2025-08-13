package sn.etude.dev.eshop.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import sn.etude.dev.eshop.entities.Produit;

@RepositoryRestResource(collectionResourceRel = "produits", path = "produits")
public interface ProduitRepo extends JpaRepository<Produit, Long> {
}
