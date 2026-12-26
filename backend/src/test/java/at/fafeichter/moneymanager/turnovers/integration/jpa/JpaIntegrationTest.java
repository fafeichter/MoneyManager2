package at.fafeichter.moneymanager.turnovers.integration.jpa;

import at.fafeichter.moneymanager.config.jpa.JpaConfig;
import at.fafeichter.moneymanager.model.jpa.DescriptionFieldEntity;
import at.fafeichter.moneymanager.model.jpa.ImportExceptionEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import at.fafeichter.moneymanager.model.tenant.TenantContextHolder;
import at.fafeichter.moneymanager.service.jpa.TimestampHibernateListenerRegistrator;
import at.fafeichter.moneymanager.service.jpa.TimestampPreInsertListener;
import at.fafeichter.moneymanager.service.jpa.TimestampPreUpdateListener;
import at.fafeichter.moneymanager.service.tenant.TenantHibernateListenerRegistrator;
import at.fafeichter.moneymanager.service.tenant.TenantIdPreInsertListener;
import at.fafeichter.moneymanager.service.turnovers.DescriptionHibernateListenerRegistrator;
import at.fafeichter.moneymanager.service.turnovers.DescriptionPreInsertUpdateListener;
import at.fafeichter.moneymanager.test.TestTenant;
import at.fafeichter.moneymanager.test.base.AbstractUnitTest;
import at.fafeichter.moneymanager.test.config.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.convention.TestBean;
import org.springframework.test.context.jdbc.Sql;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace.NONE;

@DataJpaTest
@AutoConfigureTestDatabase(replace = NONE)
@Import({
	JpaConfig.class,
	TimestampHibernateListenerRegistrator.class,
	TimestampPreInsertListener.class,
	TimestampPreUpdateListener.class,
	TenantHibernateListenerRegistrator.class,
	TenantIdPreInsertListener.class,
	DescriptionHibernateListenerRegistrator.class,
	DescriptionPreInsertUpdateListener.class,
	TestcontainersConfiguration.class
})

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Sql("/sql/truncate-tables.sql")
@ActiveProfiles("test")
@DisplayName("JPA")
public class JpaIntegrationTest extends AbstractUnitTest {

	@Autowired
	private TestEntityManager entityManager;

	@TestBean
	private TenantContextAware tenantContext;

	static TenantContextAware tenantContext() {
		return new TenantContextHolder();
	}

	@BeforeEach
	public void beforeEach() {
		tenantContext.setTenantId(TestTenant.DEFAULT.getTenantId());
	}

	@Test
	@DisplayName("Insert Turnover into Database")
	public void testInsertTurnoverIntoDB() {
		TurnoverEntity inserted = new TurnoverEntity()
			.setDate(LocalDate.now())
			.setDescription("abc")
			.setAmount(50.0);

		TurnoverEntity found = entityManager.persist(inserted);

		assertThat(found).isNotNull();
		assertThat(found.getDescription()).isEqualTo(inserted.getDescription());
		isMetaDataCorrect(found);
	}

	@Test
	@DisplayName("Edit Turnover in Database")
	public void testEditTurnoverInDB() throws InterruptedException {
		TurnoverEntity inserted = new TurnoverEntity()
			.setDate(LocalDate.now())
			.setDescription("abc")
			.setAmount(50.0);

		TurnoverEntity found = entityManager.persist(inserted);

		isMetaDataCorrect(found);

		found = entityManager.persistAndFlush(found.setDescription("def"));

		isUpdatedAtTimestampValid(found);
	}

	@Test
	@DisplayName("Insert Import-Exception into Database")
	public void testInsertTurnoverImportExceptionIntoDB() {
		ImportExceptionEntity inserted = new ImportExceptionEntity()
			.setValue("abc");

		ImportExceptionEntity found = entityManager.persist(inserted);

		assertThat(found).isNotNull();
		assertThat(found.getValue()).isEqualTo(inserted.getValue());
		isMetaDataCorrect(found);
	}

	@Test
	@DisplayName("Edit Import-Exception in Database")
	public void testEditTurnoverImportExceptionInDB() throws InterruptedException {
		ImportExceptionEntity inserted = new ImportExceptionEntity()
			.setValue("abc");

		ImportExceptionEntity found = entityManager.persist(inserted);

		isMetaDataCorrect(found);

		found = entityManager.persistAndFlush(found.setValue("def"));

		isUpdatedAtTimestampValid(found);
	}

	@Test
	@DisplayName("Insert Turnover-Description-Field into Database")
	public void testInsertDescriptionFieldIntoDB() {
		DescriptionFieldEntity inserted = new DescriptionFieldEntity()
			.setValue("abc");

		DescriptionFieldEntity found = entityManager.persist(inserted);

		assertThat(found).isNotNull();
		assertThat(found.getValue()).isEqualTo(inserted.getValue());
		isMetaDataCorrect(found);
	}

	@Test
	@DisplayName("Edit Turnover-Description-Field in Database")
	public void testEditDescriptionFieldInDB() throws InterruptedException {
		DescriptionFieldEntity inserted = new DescriptionFieldEntity()
			.setValue("abc");

		DescriptionFieldEntity found = entityManager.persist(inserted);

		isMetaDataCorrect(found);

		found = entityManager.persistAndFlush(found.setValue("def"));

		isUpdatedAtTimestampValid(found);
	}
}