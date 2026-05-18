package org.com.example.util;

import javax.xml.XMLConstants;
import javax.xml.validation.*;
import javax.xml.transform.stream.StreamSource;
import java.io.*;

public class XmlValidatorUtil {

    public static String validate(String xml) {
        try {
            File xsd = new File("src/main/resources/customer.xsd");

            SchemaFactory factory =
                    SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

            Schema schema = factory.newSchema(xsd);

            Validator validator = schema.newValidator();

            validator.validate(new StreamSource(new StringReader(xml)));

            return null;

        } catch (Exception e) {
            return e.getMessage();
        }
    }
}