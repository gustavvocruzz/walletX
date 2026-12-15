package dev.gustavvocruzz.walletX.dtos.request;

public record UserFilterRequest(
        String firstName,
        String lastName,
        String email,
        String phone,
        String document
) {
}
