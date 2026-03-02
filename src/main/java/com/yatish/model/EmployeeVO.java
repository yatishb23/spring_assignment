package com.yatish.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement
public record EmployeeVO(int id, String name, String city) {

}
