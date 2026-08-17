package za.ac.cput.ordersystem.domain;

public record LoginRequest(
        String username,
        String password
) {
}
