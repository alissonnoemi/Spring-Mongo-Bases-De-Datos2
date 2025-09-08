package com.itsqmet.service;

import com.itsqmet.entity.Demo;
import com.itsqmet.repository.demoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DemoServicio {
    @Autowired
    private demoRepositorio demoRepositorio;

    public void guardarDemo(Demo demo) {
        demoRepositorio.save(demo);
    }
}
