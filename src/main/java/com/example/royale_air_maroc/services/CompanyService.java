package com.example.royale_air_maroc.services;

import com.example.royale_air_maroc.dto.Company.RequestCompany;

import java.util.List;

public interface CompanyService {

    RequestCompany getCompany(String companyName);

    List<RequestCompany> getAllCompany();

    RequestCompany createNewCompany(RequestCompany companyInfo);

    RequestCompany updateCompanyInfo(String nameCompany, RequestCompany companyInfo);

    boolean deleteCompany(String companyName);
}
