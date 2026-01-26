<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>createStoredPaymentMethod</name>
   <tag></tag>
   <elementGuidId>93ee4df3-b422-49d5-aa82-8e477ec1887d</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <authorizationRequest>
      <authorizationInfo>
         <entry>
            <key>bearerToken</key>
            <value>aWFobWVkOmhlbGxvMjIyMg==</value>
         </entry>
      </authorizationInfo>
      <authorizationType>Bearer</authorizationType>
   </authorizationRequest>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>0</connectionTimeout>
   <followRedirects>true</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n   \&quot;header\&quot; : {\n      \&quot;clientAccountNumber\&quot; : \&quot;${clientAccountNumber}\&quot;,\n      \&quot;applicationID\&quot; : \&quot;${applicationID}\&quot;,\n      \&quot;customerID\&quot; : \&quot;${customerID}\&quot;\n   },\n   \&quot;paymentMethod\&quot; : {\n      \&quot;paymentMethodType\&quot; : \&quot;${paymentMethodType}\&quot;,\n      \&quot;accountNumber\&quot; : \&quot;${accountNumber}\&quot;,\n      \&quot;routingNumber\&quot; : \&quot;${routingNumber}\&quot;\n   },\n   \&quot;customerInformation\&quot; : {\n      \&quot;firstName\&quot; : \&quot;${firstName}\&quot;,\n      \&quot;lastName\&quot; : \&quot;${lastName}\&quot;,\n      \&quot;companyName\&quot; : \&quot;${companyName}\&quot;,\n      \&quot;addressLine1\&quot; : \&quot;${addressLine1}\&quot;,\n      \&quot;city\&quot; : \&quot;${city}\&quot;,\n      \&quot;state\&quot; : \&quot;${state}\&quot;,\n      \&quot;zip\&quot; : \&quot;${zip}\&quot;,\n      \&quot;country\&quot; : \&quot;${country}\&quot;\n   }\n}&quot;,
  &quot;contentType&quot;: &quot;application/json&quot;,
  &quot;charset&quot;: &quot;UTF-8&quot;
}</httpBodyContent>
   <httpBodyType>text</httpBodyType>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>BASIC aWFobWVkOmhlbGxvMjIyMg==</value>
      <webElementGuid>6fd16f60-c8dc-47d9-8617-c7244b7664cb</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>12f22d0b-fc61-442e-b35e-651c760c25b8</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.7.5</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>https://qa.velocitypayment.com/vtps/rest/createACHStoredPayment</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>0</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>37311b10-ea3b-40d0-9edc-6431dd64dd11</id>
      <masked>false</masked>
      <name>clientAccountNumber</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>a0094ac1-c181-441d-8cbb-73cb7bb4a690</id>
      <masked>false</masked>
      <name>applicationID</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>b4a5a4a2-b440-4246-b98c-29c4fbd4cff0</id>
      <masked>false</masked>
      <name>customerID</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>9b73ee6e-56d1-4463-a819-9bd738912f28</id>
      <masked>false</masked>
      <name>paymentMethodType</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>8530f6d7-8bd0-4a81-937a-2559bd8559e6</id>
      <masked>false</masked>
      <name>accountNumber</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>3ad38514-2023-49aa-8dc6-d886c781b0b1</id>
      <masked>false</masked>
      <name>routingNumber</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>013c9722-a01f-4b22-934a-d7f34d9c5326</id>
      <masked>false</masked>
      <name>firstName</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>dc0f16f3-2efb-46c8-aac8-28ea55d4e007</id>
      <masked>false</masked>
      <name>lastName</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>f9560df8-c470-40ac-b1f6-52b1ca40aa37</id>
      <masked>false</masked>
      <name>companyName</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>194ec528-b48b-42f1-bea8-e1f95218304a</id>
      <masked>false</masked>
      <name>addressLine1</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>f9bb1c54-ef09-472e-bc04-9cd861b9de07</id>
      <masked>false</masked>
      <name>city</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>1670d301-20db-4ff5-b585-d45b6a8c85cf</id>
      <masked>false</masked>
      <name>state</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>17dccbe8-371b-4d58-932b-c91cb425e311</id>
      <masked>false</masked>
      <name>zip</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>c9fedd8c-5524-44e4-a24d-d50ad2399db0</id>
      <masked>false</masked>
      <name>country</name>
   </variables>
   <verificationScript>import static org.assertj.core.api.Assertions.*

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager

import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable

RequestObject request = WSResponseManager.getInstance().getCurrentRequest()

ResponseObject response = WSResponseManager.getInstance().getCurrentResponse()</verificationScript>
   <wsdlAddress></wsdlAddress>
</WebServiceRequestEntity>
