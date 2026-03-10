package spring_mvc1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Controller1 {

	@RequestMapping("/insert")
	@ResponseBody
	public String insert() {
		return "data inserted";
		
	}
	
	@RequestMapping("/delete")
	@ResponseBody
	public String delete() {
		return "data deleted";
		
	}
}
