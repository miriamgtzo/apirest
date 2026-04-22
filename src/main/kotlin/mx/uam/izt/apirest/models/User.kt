package mx.uam.izt.apirest.models

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "users")
data class User(
    @Id
    @Column(name = "id", columnDefinition = "uuid", updatable = false, nullable = false)
    var id: UUID,

    @Column(name = "password", nullable = false)
    var password: String,

    @Column(name = "last_login")
    var lastLogin: LocalDateTime? = null,

    @Column(name = "is_superuser", nullable = false)
    var isSuperUser: Boolean,

    @Column(name = "first_name", nullable = false)
    var firstName: String,

    @Column(name = "last_name", nullable = false)
    var lastName: String,

    @Column(name = "is_active", nullable = false)
    var isActive: Boolean,

    @Column(name = "date_joined", nullable = false)
    var dateJoined: LocalDateTime,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime,

    @Column(name = "modified_at", nullable = false)
    var modifiedAt: LocalDateTime,

    @Column(name = "is_deleted", nullable = false)
    var isDeleted: Boolean,

    @Column(name = "deleted_at")
    var deletedAt: LocalDateTime? = null,

    @Column(name = "username", nullable = false, unique = true)
    var username: String,

    @Column(name = "email", unique = true)
    var email: String? = null,

    @Column(name = "profile_picture")
    var profilePicture: String? = null,

    @Column(name = "email_verified", nullable = false)
    var emailVerified: Boolean,

    @Column(name = "email_verified_at")
    var emailVerifiedAt: LocalDateTime? = null,

    @Column(name = "nationality")
    var nationality: String? = null,

    @Column(name = "occupation")
    var occupation: String? = null,

    @Column(name = "date_of_birth")
    var dateOfBirth: LocalDate? = null,

    @Column(name = "contact_phone_number")
    var contactPhoneNumber: String? = null,

    @Column(name = "gender")
    var gender: String? = null,

    @Column(name = "address")
    var address: String? = null,

    @Column(name = "address_number")
    var addressNumber: String? = null,

    @Column(name = "address_interior_number")
    var addressInteriorNumber: String? = null,

    @Column(name = "address_complement")
    var addressComplement: String? = null,

    @Column(name = "address_neighborhood")
    var addressNeighborhood: String? = null,

    @Column(name = "address_zip_code")
    var addressZipCode: String? = null,

    @Column(name = "address_city")
    var addressCity: String? = null,

    @Column(name = "address_state")
    var addressState: String? = null,

    @Column(name = "role")
    var role: String? = null,
)