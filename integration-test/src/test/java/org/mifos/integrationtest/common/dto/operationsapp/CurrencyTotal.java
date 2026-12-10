package org.mifos.integrationtest.common.dto.operationsapp;

import java.math.BigDecimal;

/** One currency's batch totals in {@link BatchPaginatedResponse}, as the bff sends them since PHEE-530 (#181). */
public record CurrencyTotal(String currency, long batches, BigDecimal totalAmount, BigDecimal totalApprovedAmount) {
}
