package com.spring.githubactionscicddemo;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CiFailureTest {

    @Test
    void intentionallyFail() {
        assertThat(1 + 1).isEqualTo(2);
    }

    @Test
    void shouldBlockMerge() {
        assertThat(1 + 1).isEqualTo(2);
    }
}