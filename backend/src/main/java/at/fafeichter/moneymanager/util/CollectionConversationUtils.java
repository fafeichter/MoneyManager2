package at.fafeichter.moneymanager.util;

import lombok.NonNull;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class CollectionConversationUtils {

	/**
	 * Extrahiert die Werte des angegebenen Feldes aus der angegebenen Liste.
	 *
	 * @param list  Liste
	 * @param field Feld
	 * @param <T>   Typ der Liste
	 * @param <R>   Typ des Feldes
	 * @return Liste mit den extrahierten Werten des angegebenen Feldes aus der Liste
	 */
	public static <T, R> List<R> extractField(@NonNull Iterable<T> list, @NonNull Function<T, R> field) {
		return StreamSupport.stream(list.spliterator(), false)
			.map(field)
			.collect(Collectors.toList());
	}
}