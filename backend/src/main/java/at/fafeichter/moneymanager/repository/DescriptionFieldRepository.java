package at.fafeichter.moneymanager.repository;

import at.fafeichter.moneymanager.model.jpa.DescriptionFieldEntity;
import org.springframework.stereotype.Repository;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Repository
public interface DescriptionFieldRepository extends GenericQueryRepository<DescriptionFieldEntity, Integer> {

}