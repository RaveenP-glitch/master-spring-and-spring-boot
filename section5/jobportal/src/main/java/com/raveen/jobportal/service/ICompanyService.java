package com.raveen.jobportal.service;

import com.raveen.jobportal.entity.Company;
import com.raveen.jobportal.dto.CompanyDto;

import java.util.List;

public interface ICompanyService {

    List<CompanyDto> getAllCompanies();

}
