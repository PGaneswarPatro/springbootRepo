package com.imaag.springJdbc.jdbcTemplateMethods;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LifafaService {
    @Autowired
    private LifafaDAO lifafaDAO;

    @PostConstruct
    public void init() {
        lifafaDAO.createTable();
    }


}
