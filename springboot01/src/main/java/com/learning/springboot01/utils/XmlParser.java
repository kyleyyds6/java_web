package com.learning.springboot01.utils;

import com.learning.springboot01.pojo.Emp;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class XmlParser {

    public static List<Emp> parse(InputStream inputStream) throws DocumentException {
        SAXReader saxReader = new SAXReader();
        Document document = saxReader.read(inputStream);
        Element rootElement = document.getRootElement();
        List<Element> empElements = rootElement.elements("emp");
        List<Emp> emps = new ArrayList<>();
        for (Element empElement : empElements) {
            Emp emp = new Emp();
            emp.setName(empElement.elementText("name"));
            emp.setAge(Integer.parseInt(empElement.elementText("age")));
            emp.setGender(empElement.elementText("gender"));
            emps.add(emp);
        }
        return emps;
    }
}