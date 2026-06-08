package org.indivaragroup.jdt17.task9.model;

public class Book {

    private final String idBook;
    private final String titleBook;
    private final Integer scoreBook;

    public Book(String idBook, String titleBook, Integer scoreBook) {
        this.idBook = idBook;
        this.titleBook = titleBook;
        this.scoreBook = scoreBook;
    }

    @Override
    public String toString(){
        return idBook + "\t\t" + titleBook + "\t\t" + scoreBook.toString();
    }

    public String getIdBook() {
        return idBook;
    }

    public String getTitleBook() {
        return titleBook;
    }

    public Integer getScoreBook() {
        return scoreBook;
    }
}
