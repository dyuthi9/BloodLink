package com.mvc.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.model.Donor;
import com.mvc.service.DonorService;

import jakarta.servlet.http.HttpSession;

@Controller
public class DonorController {
	DonorService service;
	
	public DonorController(DonorService service) {
		super();
		this.service = service;
	}

	@RequestMapping("/registerServlet")
	public ModelAndView saveDonor(@ModelAttribute Donor donor) {
		if (donor.getAvailable() == null) {
            donor.setAvailable("no");
        }
		Donor obj = service.saveDonor(donor);
		ModelAndView mv = new ModelAndView("register.jsp");
		if(obj.getId()!=0) {
			mv.addObject("status", "Registration Successfull....");
		}else {
			mv.addObject("status", "Error In Registration..");
		}
		
		return mv;
	}
	
	@RequestMapping("/AdminLoginServlet")
	public ModelAndView adminLogin(@RequestParam String email, @RequestParam String password,HttpSession session) {
		ModelAndView mv;
		String admin="admin";
		if((email.equals("admin@gmail.com")) && (password.equals("123456"))) {
			mv = new ModelAndView("AdminDashboardServlet");
			session.setAttribute("email",email);
		    session.setAttribute("role", admin);
		}else {
			mv = new ModelAndView("admin-login.jsp");
			mv.addObject("status","Invalid credentials");
		}		
		return mv;
	}
	
	@RequestMapping("/AdminDashboardServlet")
	public ModelAndView adminDashboard(HttpSession session) {
	    if (!"admin".equals(session.getAttribute("role"))) {
	        return new ModelAndView("admin-login.jsp");
	    }
	    List<Donor> donors = service.getAllDonor(null, null);

	    int totalCount = donors.size();
	    int availableCount = 0;
	    int unavailableCount = 0;
	    for (Donor donor : donors) {

	        if ("yes".equalsIgnoreCase(donor.getAvailable())) {
	            availableCount++;
	        } else {
	            unavailableCount++;
	        }
	    }
	    ModelAndView mv = new ModelAndView("admin-home.jsp");

	    mv.addObject("totalCount", totalCount);
	    mv.addObject("availableCount", availableCount);
	    mv.addObject("unavailableCount", unavailableCount);

	    return mv;
	}
	
	@RequestMapping("/loginServlet")
	public ModelAndView donorLogin(@RequestParam String email, @RequestParam String password,HttpSession session) {
		Donor obj = service.donorLogin(email,password);
		ModelAndView mv;
		String donor="donor";
		if(obj.getId()!=0) {
			mv = new ModelAndView("donor-dashboard.jsp");
			session.setAttribute("email",obj.getEmail());
			session.setAttribute("donorId", obj.getId());
		    session.setAttribute("donor", obj);
		    session.setAttribute("role", donor);
		}else {
			mv = new ModelAndView("login.jsp");
			mv.addObject("status","Invalid credentials");
		}		
		return mv;
	}
	
	@RequestMapping("/LogoutServlet")
	public ModelAndView logout(HttpSession session) {
		session.invalidate();
		ModelAndView mv = new ModelAndView("index.jsp");
		return mv;
	}
	
	@RequestMapping("/SearchDonorServlet")
	public ModelAndView searchDonor(@RequestParam(required = false) String bloodGroup , @RequestParam(required = false) String city,HttpSession session) {
		List<Donor> donor =service.getAllDonor(bloodGroup,city);
		ModelAndView mv;
		 String role = (String) session.getAttribute("role");
		    if ("admin".equals(role)) {
		        mv = new ModelAndView("admin-search-donors.jsp");
		    } else {
		        mv = new ModelAndView("search-donor.jsp");
		    }
		mv.addObject("donor",donor);
		return mv;
	}

	
	@RequestMapping("/UpdateDonorServlet")
	public ModelAndView updateDonor(@ModelAttribute Donor donor, HttpSession session) {
	

	    Donor existingDonor = service.searchDonorById(donor.getId());
	    ModelAndView mv;

	    existingDonor.setName(donor.getName());
	    existingDonor.setEmail(donor.getEmail());
	    existingDonor.setPhone(donor.getPhone());
	    existingDonor.setAge(donor.getAge());
	    existingDonor.setGender(donor.getGender());
	    existingDonor.setBloodGroup(donor.getBloodGroup());
	    existingDonor.setCity(donor.getCity());
	    existingDonor.setAddress(donor.getAddress());
	    existingDonor.setAvailable(donor.getAvailable());
	    session.setAttribute("donor", existingDonor);
	    service.saveDonor(existingDonor);
	    String role = (String) session.getAttribute("role");
	    if ("donor".equals(role)) {
	        mv = new ModelAndView("donor-dashboard.jsp");
	    } else {
	        mv = new ModelAndView("SearchDonorServlet");
	    }
	   
	    return mv;
	}

	@RequestMapping("/EditDonorServlet")
	public ModelAndView editDonor(@RequestParam int id) {
	    Donor obj = service.searchDonorById(id);
	    ModelAndView mv = new ModelAndView("edit-donor.jsp");
	    mv.addObject("donor", obj);
	    return mv;
	}
	
	@RequestMapping("/DeleteDonorServlet")
	public ModelAndView deleteDonor(@RequestParam int id, HttpSession session) {
	    Donor donor = service.searchDonorById(id);
	    service.deleteDonor(id);
	    return new ModelAndView("SearchDonorServlet");
	}
	
}
