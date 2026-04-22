package mx.uam.izt.apirest.services.implementations

import mx.uam.izt.apirest.dtos.product.CreateProductDto
import mx.uam.izt.apirest.dtos.product.DeletedProductDto
import mx.uam.izt.apirest.dtos.product.ImageProductDto
import mx.uam.izt.apirest.dtos.product.StatusProductDto
import mx.uam.izt.apirest.dtos.product.UpdateProductDto
import mx.uam.izt.apirest.exceptions.product.ProductInvalidDataException
import mx.uam.izt.apirest.exceptions.product.ProductNotFoundException
import mx.uam.izt.apirest.models.Product
import mx.uam.izt.apirest.repositories.product.ProductRepository
import mx.uam.izt.apirest.repositories.product.ProductSpecification
import mx.uam.izt.apirest.services.interfaces.ProductService
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID

@Service
class ProductServiceImpl(
    private val productRepository: ProductRepository,
) : ProductService {

    override fun get(
        type: String?,
        status: Boolean?,
        is_deleted: Boolean?,
        pageable: Pageable,
    ): Page<Product> {
        val specs =
            ProductSpecification.hasType(type).and(ProductSpecification.itsStatus(status)).and(
                ProductSpecification.isDeleted(is_deleted),
            )

        val productsPage = productRepository.findAll(specs, pageable)

        if (productsPage.isEmpty) {
            throw RuntimeException()
        }

        return productsPage
    }

    override fun get(id: UUID): Product {
        val product = productRepository.findById(id).orElseThrow { throw ProductNotFoundException() }

        return product
    }

    override fun create(createProductDto: CreateProductDto): Product {
        createProductDto.product_key?.let {
            productRepository
                .findByProductKey(it)
                .ifPresent {
                    throw ProductInvalidDataException("Conflicto (product_key ya registrado)")
                }
        }

        val now = LocalDateTime.now()
        val product =
            Product(
                id = UUID.randomUUID(),
                createdAt = now,
                modifiedAt = now,
                isDeleted = false,
                deletedAt = null,
                type = createProductDto.type,
                name = createProductDto.name,
                price = createProductDto.price,
                status = createProductDto.status,
                description = createProductDto.description,
                productKey = createProductDto.product_key,
                imageLink = createProductDto.image_link,
            )

        val newProduct = productRepository.save(product)
        return newProduct
    }

    override fun update(
        id: UUID,
        productUpdateDto: UpdateProductDto,
    ): Product {
        productUpdateDto.product_key?.let {
            productRepository.findByProductKey(it).ifPresent { throw ProductInvalidDataException("Conflicto (product_key ya registrado)") }
        }

        val product = productRepository.findById(id).orElseThrow { throw ProductNotFoundException() }

        val now = LocalDateTime.now()
        productUpdateDto.type?.let { product.type = it }
        productUpdateDto.name?.let { product.name = it }
        productUpdateDto.price?.let { product.price = it }
        productUpdateDto.status?.let { product.status = it }
        productUpdateDto.description?.let { product.description = it }
        productUpdateDto.product_key?.let { product.productKey = it }
        productUpdateDto.image_link?.let { product.imageLink = it }
        product.modifiedAt = now

        val updatedProduct = productRepository.save(product)

        return updatedProduct
    }

    override fun fullUpdate(
        id: UUID,
        updateProductDto: CreateProductDto,
    ): Product {
        val product = productRepository.findById(id).orElseThrow { throw ProductNotFoundException() }

        updateProductDto.product_key?.let {
            productRepository.findByProductKey(it).ifPresent { throw ProductInvalidDataException("Conflicto (product_key ya registrado)") }
        }

        val now = LocalDateTime.now()

        product.type = updateProductDto.type
        product.name = updateProductDto.name
        product.price = updateProductDto.price
        product.status = updateProductDto.status
        product.description = updateProductDto.description
        product.productKey = updateProductDto.product_key
        product.imageLink = updateProductDto.image_link
        product.modifiedAt = now

        val updateProduct = productRepository.save(product)

        return updateProduct
    }

    override fun delete(id: UUID): DeletedProductDto {
        val product = productRepository.findById(id).orElseThrow { throw ProductNotFoundException() }

        if (product.isDeleted) {
            throw ProductInvalidDataException("El producto ya estaba eliminado")
        }

        val now = LocalDateTime.now()

        product.isDeleted = true
        product.deletedAt = now

        val productDeleted = productRepository.save(product)
        return DeletedProductDto(
            id = productDeleted.id,
            is_deleted = productDeleted.isDeleted,
            deleted_at = productDeleted.deletedAt,
        )
    }

    override fun restore(id: UUID): DeletedProductDto {
        val product = productRepository.findById(id).orElseThrow { throw ProductNotFoundException() }

        if (!product.isDeleted) {
            throw ProductInvalidDataException("El producto no estaba eliminado")
        }

        product.isDeleted = false
        product.deletedAt = null

        val productRestored = productRepository.save(product)
        return DeletedProductDto(
            id = productRestored.id,
            is_deleted = productRestored.isDeleted,
            deleted_at = productRestored.deletedAt,
        )
    }

    override fun search(
        q: String?,
        type: String?,
        status: Boolean?,
        is_deleted: Boolean?,
        pageable: Pageable,
    ): Page<Product> {
        q ?: throw ProductInvalidDataException("Consulta de búsqueda inválida")

        val specs =
            ProductSpecification
                .containsName(q)
                .or(ProductSpecification.containsDescription(q))
                .and(
                    ProductSpecification.hasType(type),
                ).and(ProductSpecification.itsStatus(status))
                .and(ProductSpecification.isDeleted(is_deleted))

        val products = productRepository.findAll(specs, pageable)

        if (products.isEmpty) {
            throw ProductNotFoundException("No se encontraron productos")
        }

        return products
    }

    override fun getByRangeOfPrice(
        min_price: Float,
        max_price: Float,
        type: String,
        status: Boolean,
        is_deleted: Boolean,
        pageable: Pageable,
    ): Page<Product> {
        if (min_price > max_price) {
            throw ProductInvalidDataException("Rango de precios inválido")
        }

        val specs =
            ProductSpecification
                .isInRangeOfPrice(min_price, max_price)
                .and(ProductSpecification.hasType(type))
                .and(
                    ProductSpecification.itsStatus(status),
                ).and(ProductSpecification.isDeleted(is_deleted))

        val products = productRepository.findAll(specs, pageable)

        if (products.isEmpty) {
            throw ProductNotFoundException("No se encontraron productos en ese rango de precios")
        }

        return products
    }

    override fun updateImage(
        id: UUID,
        image: ImageProductDto,
    ): ImageProductDto {
        image.image_link?.let {
            if (it.length > 200) {
                throw ProductInvalidDataException("URL inválida o excede el límite de caracteres")
            }
        }

        val product = productRepository.findById(id).orElseThrow { throw ProductNotFoundException() }

        val now = LocalDateTime.now()

        product.imageLink = image.image_link
        product.modifiedAt = now

        val updateProduct = productRepository.save(product)
        return ImageProductDto(
            id = updateProduct.id,
            image_link = updateProduct.imageLink,
            modified_at = updateProduct.modifiedAt,
        )
    }

    override fun deactivate(id: UUID): StatusProductDto {
        val product = productRepository.findById(id).orElseThrow { throw ProductNotFoundException() }
        if (!product.status) {
            throw ProductInvalidDataException("El producto ya estaba desactivado")
        }

        val now = LocalDateTime.now()
        product.status = false
        product.modifiedAt = now

        val deactivateProduct = productRepository.save(product)
        return StatusProductDto(
            id = deactivateProduct.id,
            status = deactivateProduct.status,
            modified_at = deactivateProduct.modifiedAt,
        )
    }

    override fun activate(id: UUID): StatusProductDto {
        val product = productRepository.findById(id).orElseThrow { throw ProductNotFoundException() }

        if (product.status) {
            throw ProductInvalidDataException("El producto ya estaba activado")
        }

        val now = LocalDateTime.now()
        product.status = true
        product.modifiedAt = now

        val activateProduct = productRepository.save(product)
        return StatusProductDto(
            id = activateProduct.id,
            status = activateProduct.status,
            modified_at = activateProduct.modifiedAt,
        )
    }
}