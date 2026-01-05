package com.master;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.master.entity.Caste;
import com.master.entity.Country;
import com.master.entity.Language;
import com.master.entity.MeritalStatus;
import com.master.entity.Religion;
import com.master.service.MasterDataService;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/master")
public class MasterDataController {
	@Autowired
	private  MasterDataService service;
	@GetMapping("/countries")
	public List<Country> countries() {
		return service.getCountries();
	}
	
	@GetMapping("/religions")
	public List<Religion> religions(){
		return service.getReligions();
	}
	
	@GetMapping("/castes")
	public List<Caste> castes(@RequestParam Long religionId) {
		return service.getCasteByReligion(religionId);
	}
	
	@GetMapping("/merital-status")
	public List<MeritalStatus> meritalStatus(){
		return service.getMeritalStatus();
	}
	
	@GetMapping("/languages")
	public List<Language> languages() {
		return service.getLanguages();
	}
	
	
	

}
