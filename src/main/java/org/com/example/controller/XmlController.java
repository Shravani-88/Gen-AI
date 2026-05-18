package org.com.example.controller;


import org.com.example.service.XmlValidationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/xml")
public class XmlController {

    private final XmlValidationService service;

    public XmlController(XmlValidationService service) {
        this.service = service;
    }

    @PostMapping("/validate")
    public String validateXml(@RequestBody String xml) {
        return service.validate(xml);
    }
}