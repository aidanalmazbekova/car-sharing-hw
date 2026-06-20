package kg.megalab.carsharing.model.dto;

public record CreateCarOwnerDto(
        String name,
        String mail,
        String phoneNumber
) {
}
