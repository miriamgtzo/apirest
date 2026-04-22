package mx.uam.izt.apirest.repositories.product

import mx.uam.izt.apirest.models.Product
import jakarta.persistence.criteria.Predicate
import org.springframework.data.jpa.domain.Specification

object ProductSpecification {

    fun hasType(type: String?): Specification<Product> =
        Specification { root, _, criteriaBuilder ->
            type?.let {
                criteriaBuilder.equal(root.get<String>("type"), it)
            }
        }

    fun itsStatus(status: Boolean?): Specification<Product> =
        Specification { root, _, criteriaBuilder ->
            status?.let {
                criteriaBuilder.equal(root.get<Boolean>("status"), it)
            }
        }

    fun isDeleted(isDeleted: Boolean?): Specification<Product> =
        Specification { root, _, criteriaBuilder ->
            isDeleted?.let {
                criteriaBuilder.equal(root.get<Boolean>("isDeleted"), it)
            }
        }

    fun containsDescription(q: String): Specification<Product> =
        Specification { root, _, criteriaBuilder ->
            q.let {
                criteriaBuilder.like(root.get<String>("description"), "%$it%")
            }
        }

    fun containsName(q: String): Specification<Product> =
        Specification { root, _, criteriaBuilder ->
            q.let {
                criteriaBuilder.like(root.get<String>("name"), "%$it%")
            }
        }

    fun isInRangeOfPrice(
        min_price: Float,
        max_price: Float,
    ): Specification<Product> =
        Specification { root, _, criteriaBuilder ->
            val predicates = mutableListOf<Predicate>()
            min_price.let {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), it))
            }
            max_price.let {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), it))
            }
            criteriaBuilder.and(*predicates.toTypedArray())
        }
}