package at.fafeichter.moneymanager.repository;

import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@NoRepositoryBean
public interface GenericQueryRepository<T, ID> extends JpaRepository<T, ID> {

	// --- GENERIC @QUERY METHODS WITH TENANT FILTERING ---

	@Override
	@Query("SELECT e FROM #{#entityName} e WHERE e.id = :id AND e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	T getReferenceById(@Param("id") @NonNull ID id);

	@Override
	@Query("SELECT e FROM #{#entityName} e WHERE e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	List<T> findAll();

	@Override
	@Query("SELECT e FROM #{#entityName} e WHERE e.id IN :ids AND e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	List<T> findAllById(@Param("ids") @NonNull Iterable<ID> ids);

	@Override
	@Query("SELECT e FROM #{#entityName} e WHERE e.id = :id AND e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	Optional<T> findById(@Param("id") @NonNull ID id);

	@Override
	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM #{#entityName} e WHERE e.id = :id AND e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	boolean existsById(@Param("id") @NonNull ID id);

	@Override
	@Query("SELECT e FROM #{#entityName} e WHERE e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	List<T> findAll(@NonNull Sort sort);

	@Override
	@Query("SELECT e FROM #{#entityName} e WHERE e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	Page<T> findAll(@NonNull Pageable pageable);

	@Override
	@Modifying
	@Query("delete from #{#entityName} e where e in :entities and e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	void deleteAllInBatch(@NonNull Iterable<T> entities);

	@Override
	@Modifying
	@Query("delete from #{#entityName} e where e.id in :ids and e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	void deleteAllByIdInBatch(@NonNull Iterable<ID> ids);

	@Override
	@Modifying
	@Query("delete from #{#entityName} e where e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	void deleteAllInBatch();

	@Override
	@Query("select count(e) from #{#entityName} e where e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	long count();

	@Override
	@Modifying
	@Query("delete from #{#entityName} e where e.id = :id and e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	void deleteById(@NonNull ID id);

	@Override
	@Modifying
	@Query("delete from #{#entityName} e where e = :entity and e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	void delete(@NonNull T entity);

	@Override
	@Modifying
	@Query("delete from #{#entityName} e where e.id in :ids and e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	void deleteAllById(@NonNull Iterable<? extends ID> ids);

	@Override
	@Modifying
	@Query("delete from #{#entityName} e where e in :entities and e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	void deleteAll(@NonNull Iterable<? extends T> entities);

	@Override
	@Modifying
	@Query("delete from #{#entityName} e where e.tenantId = :#{T(at.fafeichter.moneymanager.model.tenant.TenantContextAccessor).getTenantId()}")
	void deleteAll();

	// --- UNSUPPORTED DYNAMIC METHODS ---

	@Override
	default <S extends T> List<S> findAll(@NonNull Example<S> example) {
		throw new UnsupportedOperationException("Query by Example not supported");
	}

	@Override
	default <S extends T> List<S> findAll(@NonNull Example<S> example, @NonNull Sort sort) {
		throw new UnsupportedOperationException("Query by Example not supported");
	}

	@Override
	default <S extends T> Optional<S> findOne(@NonNull Example<S> example) {
		throw new UnsupportedOperationException("findOne by Example not supported");
	}

	@Override
	default <S extends T> Page<S> findAll(@NonNull Example<S> example, @NonNull Pageable pageable) {
		throw new UnsupportedOperationException("Pagination by Example not supported");
	}

	@Override
	default <S extends T> long count(@NonNull Example<S> example) {
		throw new UnsupportedOperationException("Count by Example not supported");
	}

	@Override
	default <S extends T> boolean exists(@NonNull Example<S> example) {
		throw new UnsupportedOperationException("Exists by Example not supported");
	}

	@Override
	default <S extends T, R> R findBy(@NonNull Example<S> example, @NonNull Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
		throw new UnsupportedOperationException("FluentQuery not supported");
	}
}