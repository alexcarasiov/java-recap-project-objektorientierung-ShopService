package entity;

import lombok.With;

import java.math.BigDecimal;

public record Product(String id,
                      String name,
                      @With
                      BigDecimal amount) {

    public Product(String id, String name, Double amount) {
       this(id, name, BigDecimal.valueOf(amount));
    }

}

