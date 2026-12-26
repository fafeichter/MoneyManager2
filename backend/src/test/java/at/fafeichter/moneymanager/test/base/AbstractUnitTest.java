package at.fafeichter.moneymanager.test.base;

import at.fafeichter.moneymanager.model.jpa.BaseEntity;
import at.fafeichter.moneymanager.model.jpa.TenantAwareEntity;
import at.fafeichter.moneymanager.model.jpa.TimestampAwareEntity;
import lombok.NonNull;
import org.apache.commons.collections4.IterableUtils;

import java.lang.reflect.InvocationTargetException;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.StreamSupport;

import static at.fafeichter.moneymanager.util.DateConversationUtils.localDateTimeToDate;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public abstract class AbstractUnitTest {

	/**
	 * Prüft, ob das angegebene {@link Iterable} die erwartete Größe hat.
	 *
	 * @param list Liste
	 * @param size erwartete Größe
	 */
	protected <T> void isListSizeEqualTo(@NonNull Iterable<T> list, @NonNull Integer size) {
		assertThat(list).isNotEmpty();
		assertThat(list).hasSize(size);
	}

	/**
	 * Prüft, ob das angegebene {@link Iterable} keine Duplikate enthält.
	 *
	 * @param list Liste
	 */
	protected void isDuplicateFree(@NonNull Iterable<Integer> list) {
		assertThat(StreamSupport
			.stream(list.spliterator(), false)
			.distinct()
			.count())
			.isEqualTo(IterableUtils.size(list));
	}

	/**
	 * Prüft, ob die ID eines Objektes der angegebenen ID entspricht.
	 *
	 * @param object Objekt
	 * @param id     ID
	 */
	protected void isIdEqualTo(@NonNull Object object, @NonNull Integer id) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
		assertThat(object).isNotNull();

		Integer objectId = Integer.valueOf(object.getClass().getMethod("getId").invoke(object).toString());
		assertThat(objectId).isEqualTo(id);
	}

	/**
	 * Prüft, ob die angegebene {@link List} die erwartete Größe hat.
	 *
	 * @param list Liste
	 * @param size erwartete Größe
	 */
	protected void isSizeEqualTo(@NonNull List<?> list, @NonNull Integer size) {
		assertThat(list).isNotEmpty();
		assertThat(list).hasSize(size);
	}

	/**
	 * Prüft, ob die angegebene {@link List} die angegebene Reihenfolge hat.
	 *
	 * @param list       Liste
	 * @param comparator Vergleichs-Funktion
	 * @param <T>        Typ der Elemente in der {@link List}
	 */
	protected <T> void isInOrder(@NonNull List<T> list, @NonNull Comparator<T> comparator) {
		assertThat(list).isSortedAccordingTo(comparator);
	}

	protected void isMetaDataCorrect(BaseEntity found) {
		isCreatedAtTimestampValid(found);
		isTenantIdValid(found);
	}

	/**
	 * Prüft, ob der Zeitstempel für das Erstelldatum korrekt gesetzt wurde.
	 *
	 * @param entity Entity
	 */
	protected void isCreatedAtTimestampValid(TimestampAwareEntity entity) {
		Date createdAt = localDateTimeToDate(entity.getCreatedAt());

		assertThat(entity.getCreatedAt()).isNotNull();
		assertThat(createdAt).isInThePast();

		assertThat(entity.getUpdatedAt()).isNull();
	}

	/**
	 * Prüft, ob der Zeitstempel für das Änderungsdatum korrekt gesetzt wurde.
	 *
	 * @param entity Entity
	 */
	protected void isUpdatedAtTimestampValid(TimestampAwareEntity entity) throws InterruptedException {
		Thread.sleep(5);
		Date createdAt = localDateTimeToDate(entity.getCreatedAt());
		Date updatedAt = localDateTimeToDate(entity.getUpdatedAt());

		assertThat(entity.getUpdatedAt()).isNotNull();
		assertThat(updatedAt).isInThePast();

		assertThat(createdAt).isNotEqualTo(updatedAt);
	}

	/**
	 * Prüft, ob die Tenant-ID korrekt gesetzt wurde.
	 *
	 * @param entity Entity
	 */
	private void isTenantIdValid(TenantAwareEntity entity) {
		assertThat(entity.getTenantId()).isNotNull();
		//assertThat(entity.getTenantId()).isEqualTo(TenantContextHolder.getTenantId());
	}
}