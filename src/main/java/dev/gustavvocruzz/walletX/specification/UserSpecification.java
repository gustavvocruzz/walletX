package dev.gustavvocruzz.walletX.specification;

import dev.gustavvocruzz.walletX.dtos.request.UserFilterRequest;
import dev.gustavvocruzz.walletX.entity.User;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {

    private UserSpecification() {}

    public static Specification<User> withFilters(UserFilterRequest filter) {
        return Specification
                .where(firstNameHas(filter.firstName()))
                .and(lastNameHas(filter.lastName()))
                .and(emailHas(filter.email()))
                .and(documentHas(filter.document()))
                .and(phoneHas(filter.phone()));
    }

    private static Specification<User> firstNameHas(String firstName) {
        return (root, query, criteriaBuilder) -> {
            if (firstName == null || firstName.isBlank()) {
                return null;
            }
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")), "%" + firstName.trim().toLowerCase() + "%");
        };
    }

    private static Specification<User> lastNameHas(String lastName) {
        return (root, query, criteriaBuilder) -> {
            if( lastName == null || lastName.isBlank() ){
                return null;
            }
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")), "%" + lastName.trim().toLowerCase() + "%");
        };
    }

    private static Specification<User> emailHas(String email) {
        return (root, query, criteriaBuilder) -> {
            if( email == null || email.isBlank()){
                return null;
            }
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("email")), "%" + email.trim().toLowerCase() + "%");
        };
    }


    private static Specification<User> phoneHas(String phone) {
        return (root, query, criteriaBuilder) -> {
            if( phone == null || phone.isBlank()){
                return null;
            }
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("phone")), "%" + phone.trim().toLowerCase() + "%");
        };
    }


    private static Specification<User> documentHas(String document) {
        return (root, query, criteriaBuilder) -> {
            if(document == null || document.isBlank()){
                return null;
            }
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("document")), "%" + document.trim().toLowerCase() + "%");
        };
    }


}
