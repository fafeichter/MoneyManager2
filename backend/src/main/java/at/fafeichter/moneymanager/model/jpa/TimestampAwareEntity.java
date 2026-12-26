package at.fafeichter.moneymanager.model.jpa;

import java.time.LocalDateTime;

public interface TimestampAwareEntity {

	LocalDateTime getCreatedAt();

	LocalDateTime getUpdatedAt();
}