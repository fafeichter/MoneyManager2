package at.fafeichter.moneymanager.config.aot;

import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverMonthSummaryEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverYearStatisticEntity;
import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoverDto;
import at.fafeichter.moneymanager.model.tenant.TenantContextAccessor;
import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Configuration
@Profile("native")
@RegisterReflectionForBinding({
	TurnoverEntity.class,
	TurnoverMonthSummaryEntity.class,
	TurnoverYearStatisticEntity.class,
	ElbaTurnoverDto.class,
	TenantContextAccessor.class
})
public class AotConfig {

}