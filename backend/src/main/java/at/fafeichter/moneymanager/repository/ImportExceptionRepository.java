package at.fafeichter.moneymanager.repository;

import at.fafeichter.moneymanager.model.jpa.ImportExceptionEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface ImportExceptionRepository extends GenericQueryRepository<ImportExceptionEntity, Integer> {

}