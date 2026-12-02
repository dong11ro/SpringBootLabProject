package com.inspirecamp7.myspringboot4labproject.controller.dto;

import com.inspirecamp7.myspringboot4labproject.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.time.LocalDate;

// 클라이언트 ↔ 서버 사이에 주고받는 데이터를 엔티티와 분리해서 정의한다
public class BookDTO {

    // 도서 등록 요청: 모든 항목 필수
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {
        @NotBlank(message = "제목은 필수입니다")
        private String title;

        @NotBlank(message = "저자는 필수입니다")
        private String author;

        @NotBlank(message = "ISBN은 필수입니다")
        @Pattern(regexp = "^\\d{10}(\\d{3})?$", message = "ISBN은 10자리 또는 13자리 숫자여야 합니다")
        private String isbn;

        @NotNull(message = "가격은 필수입니다")
        @PositiveOrZero(message = "가격은 0 이상이어야 합니다")
        private Integer price;

        @NotNull(message = "출판일은 필수입니다")
        @PastOrPresent(message = "출판일은 오늘 이후일 수 없습니다")
        private LocalDate publishDate;

        public Book toEntity() {
            return Book.builder()
                    .title(title)
                    .author(author)
                    .isbn(isbn)
                    .price(price)
                    .publishDate(publishDate)
                    .build();
        }
    }

    // 도서 수정 요청: 보낸 항목만 수정하므로 모두 선택(null 허용), 값이 있으면 검증
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {
        @PositiveOrZero(message = "가격은 0 이상이어야 합니다")
        private Integer price;

        @Pattern(regexp = ".*\\S.*", message = "제목은 공백일 수 없습니다")
        private String title;

        @Pattern(regexp = ".*\\S.*", message = "저자는 공백일 수 없습니다")
        private String author;

        @PastOrPresent(message = "출판일은 오늘 이후일 수 없습니다")
        private LocalDate publishDate;
    }

    // 응답: 엔티티를 그대로 내보내지 않고 필요한 값만 담는다
    @Getter
    @Builder
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        public static BookResponse from(Book book) {
            return BookResponse.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .publishDate(book.getPublishDate())
                    .build();
        }
    }
}
