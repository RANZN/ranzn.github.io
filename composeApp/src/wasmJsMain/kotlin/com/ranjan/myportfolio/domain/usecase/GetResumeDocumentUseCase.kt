package com.ranjan.myportfolio.domain.usecase

import com.ranjan.myportfolio.domain.models.ResumeDocument
import com.ranjan.myportfolio.domain.repository.PortfolioRepository

class GetResumeDocumentUseCase(
    private val repository: PortfolioRepository
) {
    operator fun invoke(): ResumeDocument = repository.getResumeDocument()
}
