package mx.uam.izt.apirest.services.interfaces

import mx.uam.izt.apirest.dtos.TokenRequest
import mx.uam.izt.apirest.models.TokenBlackList

interface TokenBlackListService {
    fun logout(token: TokenRequest): TokenBlackList
    fun isATokenValid(token: TokenRequest): Boolean
}