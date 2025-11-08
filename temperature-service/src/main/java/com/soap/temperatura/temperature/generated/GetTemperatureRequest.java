package com.soap.temperatura.temperature.generated;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "value",
    "conversionType"
})
@XmlRootElement(name = "getTemperatureRequest", namespace = "http://soap.com/temperatura/temperature")
public class GetTemperatureRequest {

    @XmlElement(namespace = "http://soap.com/temperatura/temperature", required = true)
    protected double value;

    @XmlElement(namespace = "http://soap.com/temperatura/temperature", required = true)
    protected String conversionType;

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getConversionType() {
        return conversionType;
    }

    public void setConversionType(String conversionType) {
        this.conversionType = conversionType;
    }
}
