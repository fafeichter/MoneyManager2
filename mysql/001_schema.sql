CREATE TABLE import_exceptions
(
	id         int UNSIGNED NOT NULL,
	value      text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
	created_at timestamp                               NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	tenant_id  varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE turnovers
(
	id          int UNSIGNED NOT NULL,
	date        date                                    NOT NULL,
	description text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
	amount      decimal(13, 2)                          NOT NULL,
	created_at  timestamp                               NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at  timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	tenant_id   varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE turnover_description_fields
(
	id         int UNSIGNED NOT NULL,
	value      text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
	overrides  int UNSIGNED DEFAULT NULL,
	created_at timestamp                               NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	tenant_id  varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

ALTER TABLE import_exceptions
	ADD PRIMARY KEY (id);

ALTER TABLE turnovers
	ADD PRIMARY KEY (id);

ALTER TABLE turnover_description_fields
	ADD PRIMARY KEY (id),
  ADD KEY fk_turnover_description_fields_overrides (overrides);


ALTER TABLE import_exceptions
	MODIFY id int UNSIGNED NOT NULL AUTO_INCREMENT;

ALTER TABLE turnovers
	MODIFY id int UNSIGNED NOT NULL AUTO_INCREMENT;

ALTER TABLE turnover_description_fields
	MODIFY id int UNSIGNED NOT NULL AUTO_INCREMENT;


ALTER TABLE turnover_description_fields
	ADD CONSTRAINT fk_turnover_description_fields_overrides FOREIGN KEY (overrides) REFERENCES turnover_description_fields (id);