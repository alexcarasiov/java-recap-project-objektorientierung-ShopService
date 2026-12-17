package entity;

import lombok.With;

public record Product(String id,
                      String name,
                      @With
                      Double amount) {
}

