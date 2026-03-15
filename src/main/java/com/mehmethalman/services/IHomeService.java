package com.mehmethalman.services;

import com.mehmethalman.dto.DtoHome;

public interface IHomeService {

    public DtoHome findHomeById(Long id);

}
