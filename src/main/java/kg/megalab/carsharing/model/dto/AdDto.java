package kg.megalab.carsharing.model.dto;

public record AdDto(
        String model,
        Integer year,
        double rentPerDayPrice,
        Long customerId
) {}
