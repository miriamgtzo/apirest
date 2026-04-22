package mx.uam.izt.apirest.repositories.product

import mx.uam.izt.apirest.models.Product
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import java.util.Optional
import java.util.UUID

interface ProductRepository :
    JpaRepository<Product, UUID>,
    JpaSpecificationExecutor<Product> {

    fun findByProductKey(productKey: String): Optional<Product>
}