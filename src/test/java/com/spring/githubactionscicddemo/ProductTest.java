package com.spring.githubactionscicddemo;

import com.spring.githubactionscicddemo.product.Product;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProductTest {

    @Test
    void 할인가를_계산한다() {
        Product product = new Product("키보드", 100_000);

        assertThat(product.discountedPrice(10)).isEqualTo(90_000);
    }
}
