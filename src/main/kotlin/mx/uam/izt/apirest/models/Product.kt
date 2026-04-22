package mx.uam.izt.apirest.models

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "products")
data class Product(
    @Id
    @Column(name = "id", columnDefinition = "uuid", updatable = false, nullable = false)
    var id: UUID,
    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime,
    @Column(name = "modified_at", nullable = false)
    var modifiedAt: LocalDateTime,
    @Column(name = "is_deleted", nullable = false)
    var isDeleted: Boolean,
    @Column(name = "deleted_at")
    var deletedAt: LocalDateTime? = null,
    @Column(name = "type", nullable = false)
    var type: String,
    @Column(name = "name", nullable = false)
    var name: String,
    @Column(name = "price", nullable = false)
    var price: Float,
    @Column(name = "status", nullable = false)
    var status: Boolean,
    @Column(name = "description")
    var description: String? = null,
    @Column(name = "product_key")
    var productKey: String? = null,
    @Column(name = "image_link")
    var imageLink: String? = null,
)