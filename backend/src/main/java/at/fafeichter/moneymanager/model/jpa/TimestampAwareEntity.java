package at.fafeichter.moneymanager.model.jpa;

import java.time.LocalDateTime;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public interface TimestampAwareEntity {

	LocalDateTime getCreatedAt();

	LocalDateTime getUpdatedAt();
}