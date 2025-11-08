package com.soap.temperatura.temperature.endpoint;

import com.soap.temperatura.temperature.generated.GetTemperatureRequest;
import com.soap.temperatura.temperature.generated.GetTemperatureResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class TemperatureEndpoint {

    private static final String NAMESPACE_URI = "http://soap.com/temperatura/temperature";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getTemperatureRequest")
    @ResponsePayload
    public GetTemperatureResponse getTemperature(@RequestPayload GetTemperatureRequest request) {
        GetTemperatureResponse response = new GetTemperatureResponse();

        double value = request.getValue();
        String conversionType = request.getConversionType();
        double result;

        switch (conversionType.toUpperCase()) {
            case "CTOF":
                // Celsius to Fahrenheit: (C * 9/5) + 32
                result = (value * 9.0 / 5.0) + 32;
                break;
            case "FTOC":
                // Fahrenheit to Celsius: (F - 32) * 5/9
                result = (value - 32) * 5.0 / 9.0;
                break;
            case "FTOK":
                // Fahrenheit to Kelvin: (F - 32) * 5/9 + 273.15
                result = (value - 32) * 5.0 / 9.0 + 273.15;
                break;
            default:
                throw new IllegalArgumentException("Invalid conversion type: " + conversionType +
                    ". Valid types are: CtoF, FtoC, FtoK");
        }

        response.setResult(result);
        return response;
    }
}
