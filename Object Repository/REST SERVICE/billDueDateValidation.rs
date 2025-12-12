<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>billDueDateValidation</name>
   <tag></tag>
   <elementGuidId>12446490-e574-467c-8ad0-be47d8284a37</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <authorizationRequest>
      <authorizationInfo>
         <entry>
            <key>bearerToken</key>
            <value>F22SwtaGJfFquuPsF3C8</value>
         </entry>
      </authorizationInfo>
      <authorizationType>Bearer</authorizationType>
   </authorizationRequest>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>0</connectionTimeout>
   <followRedirects>true</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n  \&quot;language\&quot;: \&quot;${lang}\&quot;,\n  \&quot;month\&quot;: \&quot;${month}\&quot;,\n  \&quot;year\&quot;: \&quot;${year}\&quot;,\n  \&quot;prompt\&quot;: \&quot;${prompt}\&quot;,\n  \&quot;results_page\&quot;: \&quot;\&quot;,\n  \&quot;audio_path\&quot;: \&quot;\&quot;,\n  \&quot;day_of_month\&quot;: \&quot;${day_of_month}\&quot;\n}&quot;,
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
      <webElementGuid>f534d0f8-12f0-451c-a8cf-9167b5396530</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>BASIC aWFobWVkOmhlbGxvMjIyMg==</value>
      <webElementGuid>a1362da4-e9fe-4282-8210-00f2e5c03b69</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.7.5</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>https://qa.velocitypayment.com/vtps/rest/billDueDateValidation</restUrl>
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
      <id>2f8be9e7-c54d-4096-8fc7-790f1e4c7a02</id>
      <masked>false</masked>
      <name>lang</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>e36d3d8c-c3ec-4649-bf5d-d0ba6bfd2ebd</id>
      <masked>false</masked>
      <name>month</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>1aa86720-ed92-41cf-8f34-fc62850936fc</id>
      <masked>false</masked>
      <name>year</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>6a6467b5-b977-42fa-ab80-a114181fc74a</id>
      <masked>false</masked>
      <name>prompt</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>90b5d1f4-b2ba-49eb-b204-69c781b8004a</id>
      <masked>false</masked>
      <name>results_page</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>7e60cafa-f332-4e83-91b0-24a72b5f0efd</id>
      <masked>false</masked>
      <name>audio_path</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>3b5bfda2-6546-45c1-a969-a89baf2c02dd</id>
      <masked>false</masked>
      <name>day_of_month</name>
   </variables>
   <verificationScript>import static org.assertj.core.api.Assertions.*

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager

import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable

RequestObject request = WSResponseManager.getInstance().getCurrentRequest()

ResponseObject response = WSResponseManager.getInstance().getCurrentResponse()



WS.verifyResponseStatusCode(response, 200)

assertThat(response.getStatusCode()).isEqualTo(200)


//WS.verifyElementPropertyValue(response, 'play[1].prompt_value', 'december.wav')
//WS.verifyElementPropertyValue(response, 'play[2].prompt_value', '15th.wav')</verificationScript>
   <wsdlAddress></wsdlAddress>
</WebServiceRequestEntity>
