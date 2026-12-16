import lombok.With;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@With
public record Order(
        String id,
        List<Product> products,
        Status status) {


    enum Status {
        PROCESSING(1), IN_DELIVERY(5), COMPLETED(10);
        int id;

        Status(int id) {
            this.id = id;
        }
        static Optional<Status> findById(int id) {
            return Arrays.stream(values())
                    .filter(v -> v.id == id).findFirst();
        }
    }

}
