package com.sathyalabmanual.java8;

public class BookClient2 {
private Integer bookId;
private String bookName;
private String bookAuthor;
private Double bookPrice;
public BookClient2(Integer bookId, String bookName, String bookAuthor, Double bookPrice) {
	super();
	this.bookId = bookId;
	this.bookName = bookName;
	this.bookAuthor = bookAuthor;
	this.bookPrice = bookPrice;
}
public Integer getBookId() {
	return bookId;
}
public void setBookId(Integer bookId) {
	this.bookId = bookId;
}
public String getBookName() {
	return bookName;
}
public void setBookName(String bookName) {
	this.bookName = bookName;
}
public String getBookAuthor() {
	return bookAuthor;
}
public void setBookAuthor(String bookAuthor) {
	this.bookAuthor = bookAuthor;
}
public Double getBookPrice() {
	return bookPrice;
}
public void setBookPrice(Double bookPrice) {
	this.bookPrice = bookPrice;
}
@Override
public String toString() {
	return "BookClient2 [bookId=" + bookId + ", bookName=" + bookName + ", bookAuthor=" + bookAuthor + ", bookPrice="
			+ bookPrice + "]";
}

}
