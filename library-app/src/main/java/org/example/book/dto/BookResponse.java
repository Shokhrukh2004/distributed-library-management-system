package org.example.book.dto;

import lombok.*;

@NoArgsConstructor
@Getter
@ToString
public class BookResponse {

    private int id;
    private String title;
    private String author;
    private String isbn;
    private int totalCopies;
    private int availableCopies;

    @Setter
    private String coverUrl;

    public BookResponse(int id, String title, String author,
                        String isbn, int totalCopies, int availableCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }
}
