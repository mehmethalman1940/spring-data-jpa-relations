package com.mehmethalman.controller;

import com.mehmethalman.dto.DtoHome;

public interface IHomeController {

    public DtoHome findHomeById(Long id);

}
