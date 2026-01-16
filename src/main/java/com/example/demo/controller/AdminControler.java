package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Admin;

@RestController
public class AdminControler {
	
	Map<Integer,Admin> map=new HashMap<>();
	
	@GetMapping
	public Admin grettings() {
 		System.out.println("grettings running..............");
		return new Admin(1,"kk",1234);
	}
	
	@GetMapping("/{id}")
	public Admin getAdminbyid(@PathVariable int id) {
		System.out.println("getAdminbyid running.............."+id);
		return map.get(id);
	}
	
	@PostMapping
	public Admin save(@RequestBody Admin admin) {
		System.out.println(" save running.............."+admin );
		map.put(admin.getId(),admin);
		return admin;
	}
	
	@DeleteMapping("/{id}")
	public Admin deleteAdminbyid(@PathVariable int id) {
		System.out.println("deleteAdminbyid running.............."+id);
		return map.remove(id);
	}
	
	@GetMapping("/getalladmin")
	public Map<Integer,Admin> getalladmin() {
 		System.out.println("getalladmin running..............");
		return map;
	}
	
	@PatchMapping
	public Admin update(@RequestBody Admin admin) {
		System.out.println(" update running.............."+admin );
		map.put(admin.getId(),admin);
		return admin;
	}

}
