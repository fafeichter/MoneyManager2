package at.fafeichter.moneymanager.repository;

import at.fafeichter.moneymanager.model.jpa.DescriptionFieldEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface DescriptionFieldRepository extends GenericQueryRepository<DescriptionFieldEntity, Integer> {

}