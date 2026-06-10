package src.main.java.formentity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="books")
public class BooksFormEntity {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="book_id")
private int bookID;
	
	@Column(name="name")
private String name;
	
	@Column(name="rate")
private Double price;
	
	@Column(name="")
private String nameOfAuthor;

@Column(name="author_gender")
private String authorGender;

@Column(name="price_mode")
private String priceMode;

@Column(name="time_took")
private String takentime;

@CreationTimestamp
@Column(name="created_dtm")
private LocalDateTime createdDateTime;

@UpdateTimestamp
@Column(name="lst_updt_dtm")
private LocalDateTime lastUpdatedDateTime;

public int getBookID() {
return bookID;
}
public void setBookID(int bookID) {
	this.bookID=bookID;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Double getPrice() {
	return price;
}
public void setPrice(Double price) {
	this.price = price;
}
public String getNameOfAuthor() {
	return nameOfAuthor;
}
public void setNameOfAuthor(String nameOfAuthor) {
	this.nameOfAuthor = nameOfAuthor;
}
public String getAuthorGender() {
	return authorGender;
}
public void setAuthorGender(String authorGender) {
	this.authorGender = authorGender;
}
public String getPriceMode() {
	return priceMode;
}
public void setPriceMode(String priceMode) {
	this.priceMode = priceMode;
}
public String getTakentime() {
	return takentime;
}
public void setTakentime(String takentime) {
	this.takentime = takentime;
}
public LocalDateTime getCreatedDateTime() {
	return createdDateTime;
}
public void setCreatedDateTime(LocalDateTime createdDateTime) {
	this.createdDateTime = createdDateTime;
}
public LocalDateTime getLastUpdatedDateTime() {
	return lastUpdatedDateTime;
}
public void setLastUpdatedDateTime(LocalDateTime lastUpdatedDateTime) {
	this.lastUpdatedDateTime = lastUpdatedDateTime;
}
@Override
public String toString() {
	return "BooksFormEntity [bookID=" + bookID + ", name=" + name + ", price=" + price + ", nameOfAuthor="
			+ nameOfAuthor + ", authorGender=" + authorGender + ", priceMode=" + priceMode + ", takentime=" + takentime
			+ ", createdDateTime=" + createdDateTime + ", lastUpdatedDateTime=" + lastUpdatedDateTime + "]";
}





}
