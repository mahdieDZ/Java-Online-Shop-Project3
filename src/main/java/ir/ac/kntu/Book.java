package ir.ac.kntu;
public class Book extends Product {
    private String author;
    private int page;
    private String genere;
    private String groupe;
    private String isbn;

    public Book(String name,double price, int exist,
                String author, int page, String genere, String groupe, String isbn, Seller seller) {
        super("book",name,seller, exist, price );
        this.author = author;
        this.page = page;
        this.genere = genere;
        this.groupe = groupe;
        this.isbn = isbn;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public void setGroupe(String groupe) {
        this.groupe = groupe;
    }

    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public int getPage() {
        return page;
    }

    public String getGroupe() {
        return groupe;
    }

    public String getGenere() {
        return genere;
    }

    public String getISBN() {
        return isbn;
    }

    @Override
    public String toString() {
        return super.toString() + ", author: " + author + ", page: " + page +
                ", groupe: " + groupe + ", genere: " + genere + ", ISBN: " + isbn;
    }
}