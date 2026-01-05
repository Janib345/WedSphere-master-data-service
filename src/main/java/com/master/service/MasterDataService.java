package com.master.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.master.entity.Caste;
import com.master.entity.Country;
import com.master.entity.Language;
import com.master.entity.MeritalStatus;
import com.master.entity.Religion;
import com.master.repository.CasteRepository;
import com.master.repository.CountryRepository;
import com.master.repository.LanguageRepository;
import com.master.repository.MeritalStatusRepository;
import com.master.repository.ReligionRepository;

@Service
public class MasterDataService {
	@Autowired
	private CountryRepository countryRepo;
	
	@Autowired
	private LanguageRepository languageRepo;
	
	@Autowired
	private MeritalStatusRepository meritalStatusRepo;
	
	@Autowired
	private CasteRepository casteRepo;
	
	@Autowired
	private ReligionRepository religionRepo;
	
	public List<Country> getCountries(){
		return countryRepo.findAll();
	}
	
	public List<Religion> getReligions(){
		return religionRepo.findAll();
		
	}
	
	
	public List<Language> getLanguages(){
		return languageRepo.findAll();
		
	}
	
	public List<MeritalStatus> getMeritalStatus(){
		return meritalStatusRepo.findAll();
	}
	
	public List<Caste> getCasteByReligion(Long religionId){
		return casteRepo.findByReligionId(religionId);
	}
	
	

}
