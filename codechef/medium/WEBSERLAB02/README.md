# WEBSERLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### SOAP Currency Conversion Message Builder

Construct valid  **SOAP request and response messages**  for a Currency Conversion service.

The service provides the following operation : `convertCurrency`

It accepts : `fromCurrency`,`toCurrency`, and `amount` and returns : `convertedAmount`

Your task is to complete the SOAP message builder so that a Java client can generate correctly structured SOAP request and response messages.

 **File to Complete** 

Complete only:

```
SoapMessageBuilder.java

```

 **1. Implement `buildRequest()`** 

Complete:

```
buildRequest(String clientId, String fromCurrency,
             String toCurrency, double amount)

```

The generated SOAP request must contain:

- a SOAP Envelope
- a SOAP Header containing clientId
- a SOAP Body
- a convertCurrency element containing: fromCurrency toCurrency amount

 **2. Implement `buildResponse()`** 

Complete:

```
buildResponse(double convertedAmount)

```

The generated SOAP response must contain:

- a SOAP Envelope
- a SOAP Body
- a convertCurrencyResponse element
- a convertedAmount element inside convertCurrencyResponse

 **SOAP Namespace** 

Use the SOAP 1.1 namespace:

```
http://schemas.xmlsoap.org/soap/envelope/

```

Both methods must return valid XML strings.

 **Example** 

For the following request data:

```
clientId = CLIENT101
fromCurrency = USD
toCurrency = INR
amount = 100

```

the generated SOAP request should represent a request to convert `100 USD` to `INR`.

For the following response value:

```
convertedAmount = 8350

```

the generated SOAP response should contain `8350` inside the `convertedAmount` element of the SOAP body.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:20:09.917Z  

```cpp
                        "<toCurrency>" + toCurrency + "</toCurrency>" +
                "<soap:Body>" +
                    "<convertCurrency>" +
                        "<fromCurrency>" + fromCurrency + "</fromCurrency>" +
                "</soap:Header>" +
                    "<clientId>" + clientId + "</clientId>" +
                "<soap:Header>" +
            "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
        return

            double amount) {
            String toCurrency,
            String fromCurrency,
            String clientId,
    public static String buildRequest(
class SoapMessageBuilder {

```

---

[View on CodeChef](https://www.codechef.com/problems/WEBSERLAB02)