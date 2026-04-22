package mx.uam.izt.apirest.repositories.user

import mx.uam.izt.apirest.models.User
import org.springframework.data.jpa.domain.Specification

object UserSpecification {

    fun isActive(isActive: Boolean?): Specification<User> =
        Specification { root, _, criteriaBuilder ->
            isActive?.let {
                criteriaBuilder.equal(root.get<Boolean>("isActive"), it)
            }
        }

    fun isDeleted(isDeleted: Boolean?): Specification<User> =
        Specification { root, _, criteriaBuilder ->
            isDeleted?.let {
                criteriaBuilder.equal(root.get<Boolean>("isDeleted"), it)
            }
        }

    fun isSuperUser(isSuperuser: Boolean?): Specification<User> =
        Specification { root, _, criteriaBuilder ->
            isSuperuser?.let {
                criteriaBuilder.equal(root.get<Boolean>("isSuperUser"), it)
            }
        }

    fun hasEmailVerified(emailVerified: Boolean?): Specification<User> =
        Specification { root, _, criteriaBuilder ->
            emailVerified?.let {
                criteriaBuilder.equal(root.get<Boolean>("emailVerified"), it)
            }
        }
}