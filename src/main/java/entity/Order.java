package entity;

import lombok.*;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@With
public record Order(
        String id,
        List<Product> products,
        Status status,
        LocalDateTime createdAt) {

    // Programmierung: Bestelldatum
    public Order(String id, List<Product> products, Status status) {
        this(id,products,status,LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES));
    }

    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", products=" + products +
                ", status=" + status +
                ", createdAt=" + createdAt +
                '}';
    }

    @RequiredArgsConstructor
    @Getter
    public enum Status {
        PROCESSING(1, "In Bearbeitung"),
        IN_DELIVERY(5, "In der Zustellung"),
        COMPLETED(10, "Abgeschlossen");

        final int id;
        final String titel;

        public static Optional<Status> findById(int id) {
            return Arrays.stream(values())
                    .filter(v -> v.id == id).findFirst();
        }
    }

}
