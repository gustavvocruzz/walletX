package dev.gustavvocruzz.walletX.specification;

import dev.gustavvocruzz.walletX.dtos.request.TransactionFilterRequest;
import dev.gustavvocruzz.walletX.entity.Transaction;
import org.springframework.data.jpa.domain.Specification;

public class TransactionSpecification {

    public static Specification<Transaction> withFilters(TransactionFilterRequest filter) {
        return Specification
                .where(statusHas(filter.status()))
                .and(createdFrom(filter.from()))
                .and(createdTo(filter.to()))
                .and(amountGreaterThanOrEqual(filter.minAmount()))
                .and(amountLessThanOrEqual(filter.maxAmount()));
    }

    private static Specification<Transaction> statusHas(dev.gustavvocruzz.walletX.entity.TransactionStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null ? null : criteriaBuilder.equal(root.get("status"), status);
    }

    private static Specification<Transaction> createdFrom(java.time.LocalDate from) {
        return (root, query, criteriaBuilder) ->
                from == null ? null : criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), from.atStartOfDay());
    }

    private static Specification<Transaction> createdTo(java.time.LocalDate to) {
        return (root, query, criteriaBuilder) ->
                to == null ? null : criteriaBuilder.lessThan(root.get("createdAt"), to.plusDays(1).atStartOfDay());
    }

    private static Specification<Transaction> amountGreaterThanOrEqual(java.math.BigDecimal minAmount) {
        return (root, query, criteriaBuilder) ->
                minAmount == null ? null : criteriaBuilder.greaterThanOrEqualTo(root.get("amount"), minAmount);
    }

    private static Specification<Transaction> amountLessThanOrEqual(java.math.BigDecimal maxAmount) {
        return (root, query, criteriaBuilder) ->
                maxAmount == null ? null : criteriaBuilder.lessThanOrEqualTo(root.get("amount"), maxAmount);
    }
}
