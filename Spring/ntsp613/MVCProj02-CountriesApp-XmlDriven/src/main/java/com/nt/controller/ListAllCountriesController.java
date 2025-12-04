package com.nt.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

import com.nt.service.ILocaleMgmtService;

public class ListAllCountriesController implements Controller {
	private ILocaleMgmtService service;
	
	public ListAllCountriesController(ILocaleMgmtService service) {
		System.out.println("ListAllCountriesController.ListAllCountriesController(-)");
		this.service=service;
	}

	@Override
	public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// use service
		List<String>listCountries=service.fetchAllCountries();
		//return MAV
		return new ModelAndView("result","countriesInfo",listCountries);
	}

}
