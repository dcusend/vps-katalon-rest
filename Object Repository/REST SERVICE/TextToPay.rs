<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>TextToPay</name>
   <tag></tag>
   <elementGuidId>3688c8f0-2a9f-44a3-a3c4-b177aa3c69f6</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>0</connectionTimeout>
   <followRedirects>true</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n   \&quot;applicationID\&quot; : \&quot;${appID}\&quot;,\n   \&quot;customerID\&quot; : \&quot;${custID}\&quot;,\n   \&quot;clientAccountNumber\&quot; : \&quot;${canNum}\&quot;,\n   \&quot;lookup1\&quot; : \&quot;${lookup1}\&quot;,\n   \&quot;lookup2\&quot; : \&quot;${lookup2}\&quot;,\n   \&quot;lookup3\&quot; : \&quot;${lookup3}\&quot;,\n   \&quot;phoneNumber\&quot; : \&quot;${phnNumber}\&quot;,\n   \&quot;email\&quot; : \&quot;${email}\&quot;,\n   \&quot;amount\&quot; : \&quot;${amount}\&quot;\n}&quot;,
  &quot;contentType&quot;: &quot;application/json&quot;,
  &quot;charset&quot;: &quot;UTF-8&quot;
}</httpBodyContent>
   <httpBodyType>text</httpBodyType>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>4be2e130-fbea-4891-ae7b-3f29e33c39b8</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>aWFobWVkOmhlbGxvMjIyMg==</value>
      <webElementGuid>156187a8-f06f-4312-99c1-a1e7d0742b69</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.7.5</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>https://qa.velocitypayment.com/vtps/rest/texttopay</restUrl>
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
      <id>1a0799d8-dfff-4017-823c-daa5db14fd51</id>
      <masked>false</masked>
      <name>appID</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>c03f37b1-2b5e-4c1b-8d42-919873ef01d9</id>
      <masked>false</masked>
      <name>custID</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>7d0795d2-f69e-4758-9110-eba4626a839a</id>
      <masked>false</masked>
      <name>canNum</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>f1b393e0-df7d-40ec-83dd-0935cb30e4b0</id>
      <masked>false</masked>
      <name>lookup1</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>763cd648-d3df-4aa0-901d-b51c7e269501</id>
      <masked>false</masked>
      <name>lookup2</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>96421969-f19b-4f9c-84da-3801122caf04</id>
      <masked>false</masked>
      <name>lookup3</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>5ae7b48c-a364-4854-b7ee-4304197b6ec0</id>
      <masked>false</masked>
      <name>phoneNumber</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>1bac10f2-4491-42c3-adf4-9609e8dc0c5e</id>
      <masked>false</masked>
      <name>email</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>333197e4-0d9f-4ca0-87ba-042993fa8837</id>
      <masked>false</masked>
      <name>variable</name>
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
