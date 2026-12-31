package com.restassured.generic.fileutility;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;

public class XMLUtility {



	    public String getDataFromXMLFile(String key) throws Exception {

	        File file = new File("./src/test/resources/commondata.xml");

	        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

	        DocumentBuilder builder = factory.newDocumentBuilder();

	        Document document = builder.parse(file);

	        document.getDocumentElement().normalize();

	        String data = document.getElementsByTagName(key).item(0).getTextContent();

	        return data;
	    }
	}