package org.com.example.service;

import org.com.example.util.XmlValidatorUtil;
import org.springframework.stereotype.Service;

@Service
public class XmlValidationService {

    private final GenAIService genAIService;

    public XmlValidationService(GenAIService genAIService) {
        this.genAIService = genAIService;
    }

    public String validate(String xml) {

        String error = XmlValidatorUtil.validate(xml);

        if (error == null) {
            return "XML is valid";
        }

        return genAIService.getFriendlyMessage(error);
    }
}
