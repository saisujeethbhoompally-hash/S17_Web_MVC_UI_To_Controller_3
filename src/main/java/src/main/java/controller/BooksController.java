package src.main.java.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import src.main.java.formentity.BooksFormEntity;
import src.main.java.repository.IBooksRepository;

@Controller
public class BooksController {

	private IBooksRepository ibr;
	BooksController(IBooksRepository ibr){
		this.ibr=ibr;
	}
	@GetMapping("/defaultPage")
	public String defaultBooksPage(Model modelObj) {
		BooksFormEntity bfe=new BooksFormEntity();
		modelObj.addAttribute("booksEntity", bfe);
		return "defaultBooksPage";
	}
	
	@PostMapping("/savedBookData")
	public String saveBooksData(BooksFormEntity bfe ,Model modelObj) {
		BooksFormEntity bfev=ibr.save(bfe);
		modelObj.addAttribute("savedBookData",bfev.toString());
		return "enteredBookData";
	}
	
	@GetMapping("/viewBooksList")
	public String getBooksData(BooksFormEntity bfe,Model modelObj) {
		List<BooksFormEntity> bfel=ibr.findAll();
		modelObj.addAttribute("BooksList", bfel);
		return "viewBooks";
		
	}
}
