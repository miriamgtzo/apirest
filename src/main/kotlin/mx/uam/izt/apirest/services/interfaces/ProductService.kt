package mx.uam.izt.apirest.services.interfaces

import mx.uam.izt.apirest.dtos.product.CreateProductDto
import mx.uam.izt.apirest.dtos.product.DeletedProductDto
import mx.uam.izt.apirest.dtos.product.ImageProductDto
import mx.uam.izt.apirest.dtos.product.StatusProductDto
import mx.uam.izt.apirest.dtos.product.UpdateProductDto
import mx.uam.izt.apirest.models.Product
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import java.util.UUID

interface ProductService {

    fun get(
        type: String?,
        status: Boolean?,
        is_deleted: Boolean?,
        pageable: Pageable,
    ): Page<Product>

    fun get(id: UUID): Product

    fun create(product: CreateProductDto): Product

    fun update(
        id: UUID,
        product: UpdateProductDto,
    ): Product

    fun fullUpdate(
        id: UUID,
        createProductDto: CreateProductDto,
    ): Product

    fun delete(id: UUID): DeletedProductDto

    fun restore(id: UUID): DeletedProductDto

    fun search(
        q: String?,
        type: String?,
        status: Boolean?,
        is_deleted: Boolean?,
        pageable: Pageable,
    ): Page<Product>

    fun getByRangeOfPrice(
        min_price: Float,
        max_price: Float,
        type: String,
        status: Boolean,
        is_deleted: Boolean,
        pageable: Pageable,
    ): Page<Product>

    fun updateImage(
        id: UUID,
        image: ImageProductDto,
    ): ImageProductDto

    fun deactivate(id: UUID): StatusProductDto

    fun activate(id: UUID): StatusProductDto
}