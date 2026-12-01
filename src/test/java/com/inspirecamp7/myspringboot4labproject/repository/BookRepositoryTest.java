package com.inspirecamp7.myspringboot4labproject.repository;

import com.inspirecamp7.myspringboot4labproject.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

// JPA 관련 bean만 띄우는 테스트. 내장 H2로 DB를 바꿔 끼우고, 테스트마다 끝나면 롤백한다
// → Postman으로 넣은 MariaDB 데이터와 ISBN이 겹치지 않음
@DataJpaTest
class BookRepositoryTest {

    @Autowired
    BookRepository bookRepository;

    private Book springBootBook() {
        return Book.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746425")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build();
    }

    private Book jpaBook() {
        return Book.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746432")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build();
    }

    @Test
    void testCreateBook() {
        // Given
        Book book = springBootBook();
        // When
        Book savedBook = bookRepository.save(book);
        // Then
        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(savedBook.getIsbn()).isEqualTo("9788956746425");
    }

    @Test
    void testFindByIsbn() {
        bookRepository.save(springBootBook());
        bookRepository.save(jpaBook());

        Optional<Book> found = bookRepository.findByIsbn("9788956746432");

        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("JPA 프로그래밍");
        assertThat(bookRepository.findByIsbn("0000000000000")).isEmpty();
    }

    @Test
    void testFindByAuthor() {
        bookRepository.save(springBootBook());
        bookRepository.save(jpaBook());

        List<Book> books = bookRepository.findByAuthor("홍길동");

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("스프링 부트 입문");
    }

    @Test
    void testUpdateBook() {
        Book savedBook = bookRepository.save(springBootBook());

        savedBook.setPrice(32000);
        bookRepository.saveAndFlush(savedBook);

        Book updatedBook = bookRepository.findById(savedBook.getId()).orElseThrow();
        assertThat(updatedBook.getPrice()).isEqualTo(32000);
    }

    @Test
    void testDeleteBook() {
        Book savedBook = bookRepository.save(springBootBook());

        bookRepository.delete(savedBook);

        assertThat(bookRepository.findById(savedBook.getId())).isEmpty();
    }
}
