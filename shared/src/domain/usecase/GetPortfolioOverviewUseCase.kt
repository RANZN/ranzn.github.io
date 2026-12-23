package com.ranjan.myportfolio.domain.usecase

import com.ranjan.myportfolio.domain.models.PortfolioOverview
import com.ranjan.myportfolio.domain.repository.PortfolioRepository

class GetPortfolioOverviewUseCase(
    private val repository: PortfolioRepository
) {
    operator fun invoke(): PortfolioOverview = repository.getPortfolioOverview()
}
