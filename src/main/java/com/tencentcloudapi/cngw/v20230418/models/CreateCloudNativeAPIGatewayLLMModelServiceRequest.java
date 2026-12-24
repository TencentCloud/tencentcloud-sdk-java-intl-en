/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateCloudNativeAPIGatewayLLMModelServiceRequest extends AbstractModel {

    /**
    * <p>Gateway ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Service name, containing up to 60 characters, including Chinese characters, uppercase and lowercase English letters, digits, and separators ("-" and "_"). It cannot start with a digit or separator, or end with a separator.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Service type. Currently, only LLMService is supported. Enumeration values: LLMService: Large language model service.</p>
    */
    @SerializedName("ServiceType")
    @Expose
    private String ServiceType;

    /**
    * <p>Specifies the model provider to be selected. Options: OpenAI, Anthropic, Azure OpenAI, and so on.</p>
    */
    @SerializedName("ModelProvider")
    @Expose
    private String ModelProvider;

    /**
    * <p>API protocol standard, which varies dynamically by vendor: OpenAI -> OpenAI/v1, Anthropic -> Anthropic/v1, and so on.</p>
    */
    @SerializedName("ModelProtocol")
    @Expose
    private String ModelProtocol;

    /**
    * <p>Model selection method. Options: Specify (specified model), and PassThrough (pass-through request model).</p>
    */
    @SerializedName("ModelSelector")
    @Expose
    private String ModelSelector;

    /**
    * <p>Authentication token issued by the LLM vendor.</p>
    */
    @SerializedName("SecretKeyIds")
    @Expose
    private String [] SecretKeyIds;

    /**
    * <p>Default model. This parameter is required when the model selection method is `Specify`.</p>
    */
    @SerializedName("DefaultModel")
    @Expose
    private String DefaultModel;

    /**
    * <p>Whether to enable model downgrade. It is required when the model selection method is Specify.</p>
    */
    @SerializedName("EnableModelFallback")
    @Expose
    private Boolean EnableModelFallback;

    /**
    * <p>Fallback model rule that can be configured. This field is required when EnableSpecifyModelFallbackxa0 is set to true.</p>
    */
    @SerializedName("ModelFallbackRule")
    @Expose
    private CloudNativeAPIGatewayLLMModelFallbackRule ModelFallbackRule;

    /**
    * <p>Whether to enable model parameter validation and validate the model parameter passed by the client. This field is required when the model selection mode is PassThrough.</p>
    */
    @SerializedName("EnableModelParamCheck")
    @Expose
    private Boolean EnableModelParamCheck;

    /**
    * <p>Model validation information. It is required when EnableModelParamCheckxa0 is set to true.</p>
    */
    @SerializedName("ModelParamCheckRule")
    @Expose
    private CloudNativeAPIGatewayLLMModelParamCheckInfo ModelParamCheckRule;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Custom url of the service provider.</p>
    */
    @SerializedName("UpstreamURL")
    @Expose
    private String UpstreamURL;

    /**
    * <p>Connection timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 10000.</p>
    */
    @SerializedName("ConnectTimeout")
    @Expose
    private Long ConnectTimeout;

    /**
    * <p>Write timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p>
    */
    @SerializedName("WriteTimeout")
    @Expose
    private Long WriteTimeout;

    /**
    * <p>Read timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p>
    */
    @SerializedName("ReadTimeout")
    @Expose
    private Long ReadTimeout;

    /**
    * <p>Number of retries. Value range: [0, 5]. Unit: count. Default value: 0.</p>
    */
    @SerializedName("Retries")
    @Expose
    private Long Retries;

    /**
    * <p>Path concatenation mode. Valid values: FixedPath: fixed address; AutoConcat: automatic concatenation.</p>
    */
    @SerializedName("UpstreamUrlMode")
    @Expose
    private String UpstreamUrlMode;

    /**
    * <p>sni</p>
    */
    @SerializedName("SNI")
    @Expose
    private String SNI;

    /**
    * <p>Model service-level quota limit (RPM/TPM). Requires gateway version 3.9.4 or later.</p>
    */
    @SerializedName("QuotaLimit")
    @Expose
    private AIGWLLMQuotaLimit QuotaLimit;

    /**
    * <p>Tag.</p>
    */
    @SerializedName("Tags")
    @Expose
    private String [] Tags;

    /**
    * <p>Parameter rewrite rule.</p>
    */
    @SerializedName("ModelRewriteRules")
    @Expose
    private AIGWModelRewriteRule [] ModelRewriteRules;

    /**
    * <p>Custom model provider name.</p>
    */
    @SerializedName("CustomProviderName")
    @Expose
    private String CustomProviderName;

    /**
    * <p>Custom model provider ID.</p>
    */
    @SerializedName("CustomProviderId")
    @Expose
    private String CustomProviderId;

    /**
    * <p>External service source ID.</p>
    */
    @SerializedName("ExternalInstanceId")
    @Expose
    private String ExternalInstanceId;

    /**
    * <p>Other parameters.</p>
    */
    @SerializedName("ExtParams")
    @Expose
    private KeyValue [] ExtParams;

    /**
    * <p>Key rotation switch.</p>
    */
    @SerializedName("KeyRotationEnabled")
    @Expose
    private Boolean KeyRotationEnabled;

    /**
    * <p>Key rotation period. Unit: Days.</p>
    */
    @SerializedName("KeyRotationPeriodDays")
    @Expose
    private Long KeyRotationPeriodDays;

    /**
    * <p>Source service ID.</p>
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * <p>Namespace.</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * <p>Service name.</p>
    */
    @SerializedName("ServiceName")
    @Expose
    private String ServiceName;

    /**
    * <p>Protocol type, such as OpenAI and Custom.</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>CLB configuration.</p>
    */
    @SerializedName("LoadBalanceConfig")
    @Expose
    private AIGWLoadBalanceConfig LoadBalanceConfig;

    /**
    * <p>Intelligent CLB configuration.</p>
    */
    @SerializedName("SmartBalance")
    @Expose
    private AIGWSmartBalanceConfig SmartBalance;

    /**
    * <p>Content length limit configuration.</p>
    */
    @SerializedName("LengthLimitConfig")
    @Expose
    private AIGWLengthLimitConfig LengthLimitConfig;

    /**
     * Get <p>Gateway ID.</p> 
     * @return GatewayId <p>Gateway ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway ID.</p>
     * @param GatewayId <p>Gateway ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Service name, containing up to 60 characters, including Chinese characters, uppercase and lowercase English letters, digits, and separators ("-" and "_"). It cannot start with a digit or separator, or end with a separator.</p> 
     * @return Name <p>Service name, containing up to 60 characters, including Chinese characters, uppercase and lowercase English letters, digits, and separators ("-" and "_"). It cannot start with a digit or separator, or end with a separator.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Service name, containing up to 60 characters, including Chinese characters, uppercase and lowercase English letters, digits, and separators ("-" and "_"). It cannot start with a digit or separator, or end with a separator.</p>
     * @param Name <p>Service name, containing up to 60 characters, including Chinese characters, uppercase and lowercase English letters, digits, and separators ("-" and "_"). It cannot start with a digit or separator, or end with a separator.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Service type. Currently, only LLMService is supported. Enumeration values: LLMService: Large language model service.</p> 
     * @return ServiceType <p>Service type. Currently, only LLMService is supported. Enumeration values: LLMService: Large language model service.</p>
     */
    public String getServiceType() {
        return this.ServiceType;
    }

    /**
     * Set <p>Service type. Currently, only LLMService is supported. Enumeration values: LLMService: Large language model service.</p>
     * @param ServiceType <p>Service type. Currently, only LLMService is supported. Enumeration values: LLMService: Large language model service.</p>
     */
    public void setServiceType(String ServiceType) {
        this.ServiceType = ServiceType;
    }

    /**
     * Get <p>Specifies the model provider to be selected. Options: OpenAI, Anthropic, Azure OpenAI, and so on.</p> 
     * @return ModelProvider <p>Specifies the model provider to be selected. Options: OpenAI, Anthropic, Azure OpenAI, and so on.</p>
     */
    public String getModelProvider() {
        return this.ModelProvider;
    }

    /**
     * Set <p>Specifies the model provider to be selected. Options: OpenAI, Anthropic, Azure OpenAI, and so on.</p>
     * @param ModelProvider <p>Specifies the model provider to be selected. Options: OpenAI, Anthropic, Azure OpenAI, and so on.</p>
     */
    public void setModelProvider(String ModelProvider) {
        this.ModelProvider = ModelProvider;
    }

    /**
     * Get <p>API protocol standard, which varies dynamically by vendor: OpenAI -> OpenAI/v1, Anthropic -> Anthropic/v1, and so on.</p> 
     * @return ModelProtocol <p>API protocol standard, which varies dynamically by vendor: OpenAI -> OpenAI/v1, Anthropic -> Anthropic/v1, and so on.</p>
     */
    public String getModelProtocol() {
        return this.ModelProtocol;
    }

    /**
     * Set <p>API protocol standard, which varies dynamically by vendor: OpenAI -> OpenAI/v1, Anthropic -> Anthropic/v1, and so on.</p>
     * @param ModelProtocol <p>API protocol standard, which varies dynamically by vendor: OpenAI -> OpenAI/v1, Anthropic -> Anthropic/v1, and so on.</p>
     */
    public void setModelProtocol(String ModelProtocol) {
        this.ModelProtocol = ModelProtocol;
    }

    /**
     * Get <p>Model selection method. Options: Specify (specified model), and PassThrough (pass-through request model).</p> 
     * @return ModelSelector <p>Model selection method. Options: Specify (specified model), and PassThrough (pass-through request model).</p>
     */
    public String getModelSelector() {
        return this.ModelSelector;
    }

    /**
     * Set <p>Model selection method. Options: Specify (specified model), and PassThrough (pass-through request model).</p>
     * @param ModelSelector <p>Model selection method. Options: Specify (specified model), and PassThrough (pass-through request model).</p>
     */
    public void setModelSelector(String ModelSelector) {
        this.ModelSelector = ModelSelector;
    }

    /**
     * Get <p>Authentication token issued by the LLM vendor.</p> 
     * @return SecretKeyIds <p>Authentication token issued by the LLM vendor.</p>
     */
    public String [] getSecretKeyIds() {
        return this.SecretKeyIds;
    }

    /**
     * Set <p>Authentication token issued by the LLM vendor.</p>
     * @param SecretKeyIds <p>Authentication token issued by the LLM vendor.</p>
     */
    public void setSecretKeyIds(String [] SecretKeyIds) {
        this.SecretKeyIds = SecretKeyIds;
    }

    /**
     * Get <p>Default model. This parameter is required when the model selection method is `Specify`.</p> 
     * @return DefaultModel <p>Default model. This parameter is required when the model selection method is `Specify`.</p>
     */
    public String getDefaultModel() {
        return this.DefaultModel;
    }

    /**
     * Set <p>Default model. This parameter is required when the model selection method is `Specify`.</p>
     * @param DefaultModel <p>Default model. This parameter is required when the model selection method is `Specify`.</p>
     */
    public void setDefaultModel(String DefaultModel) {
        this.DefaultModel = DefaultModel;
    }

    /**
     * Get <p>Whether to enable model downgrade. It is required when the model selection method is Specify.</p> 
     * @return EnableModelFallback <p>Whether to enable model downgrade. It is required when the model selection method is Specify.</p>
     */
    public Boolean getEnableModelFallback() {
        return this.EnableModelFallback;
    }

    /**
     * Set <p>Whether to enable model downgrade. It is required when the model selection method is Specify.</p>
     * @param EnableModelFallback <p>Whether to enable model downgrade. It is required when the model selection method is Specify.</p>
     */
    public void setEnableModelFallback(Boolean EnableModelFallback) {
        this.EnableModelFallback = EnableModelFallback;
    }

    /**
     * Get <p>Fallback model rule that can be configured. This field is required when EnableSpecifyModelFallbackxa0 is set to true.</p> 
     * @return ModelFallbackRule <p>Fallback model rule that can be configured. This field is required when EnableSpecifyModelFallbackxa0 is set to true.</p>
     */
    public CloudNativeAPIGatewayLLMModelFallbackRule getModelFallbackRule() {
        return this.ModelFallbackRule;
    }

    /**
     * Set <p>Fallback model rule that can be configured. This field is required when EnableSpecifyModelFallbackxa0 is set to true.</p>
     * @param ModelFallbackRule <p>Fallback model rule that can be configured. This field is required when EnableSpecifyModelFallbackxa0 is set to true.</p>
     */
    public void setModelFallbackRule(CloudNativeAPIGatewayLLMModelFallbackRule ModelFallbackRule) {
        this.ModelFallbackRule = ModelFallbackRule;
    }

    /**
     * Get <p>Whether to enable model parameter validation and validate the model parameter passed by the client. This field is required when the model selection mode is PassThrough.</p> 
     * @return EnableModelParamCheck <p>Whether to enable model parameter validation and validate the model parameter passed by the client. This field is required when the model selection mode is PassThrough.</p>
     */
    public Boolean getEnableModelParamCheck() {
        return this.EnableModelParamCheck;
    }

    /**
     * Set <p>Whether to enable model parameter validation and validate the model parameter passed by the client. This field is required when the model selection mode is PassThrough.</p>
     * @param EnableModelParamCheck <p>Whether to enable model parameter validation and validate the model parameter passed by the client. This field is required when the model selection mode is PassThrough.</p>
     */
    public void setEnableModelParamCheck(Boolean EnableModelParamCheck) {
        this.EnableModelParamCheck = EnableModelParamCheck;
    }

    /**
     * Get <p>Model validation information. It is required when EnableModelParamCheckxa0 is set to true.</p> 
     * @return ModelParamCheckRule <p>Model validation information. It is required when EnableModelParamCheckxa0 is set to true.</p>
     */
    public CloudNativeAPIGatewayLLMModelParamCheckInfo getModelParamCheckRule() {
        return this.ModelParamCheckRule;
    }

    /**
     * Set <p>Model validation information. It is required when EnableModelParamCheckxa0 is set to true.</p>
     * @param ModelParamCheckRule <p>Model validation information. It is required when EnableModelParamCheckxa0 is set to true.</p>
     */
    public void setModelParamCheckRule(CloudNativeAPIGatewayLLMModelParamCheckInfo ModelParamCheckRule) {
        this.ModelParamCheckRule = ModelParamCheckRule;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Custom url of the service provider.</p> 
     * @return UpstreamURL <p>Custom url of the service provider.</p>
     */
    public String getUpstreamURL() {
        return this.UpstreamURL;
    }

    /**
     * Set <p>Custom url of the service provider.</p>
     * @param UpstreamURL <p>Custom url of the service provider.</p>
     */
    public void setUpstreamURL(String UpstreamURL) {
        this.UpstreamURL = UpstreamURL;
    }

    /**
     * Get <p>Connection timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 10000.</p> 
     * @return ConnectTimeout <p>Connection timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 10000.</p>
     */
    public Long getConnectTimeout() {
        return this.ConnectTimeout;
    }

    /**
     * Set <p>Connection timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 10000.</p>
     * @param ConnectTimeout <p>Connection timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 10000.</p>
     */
    public void setConnectTimeout(Long ConnectTimeout) {
        this.ConnectTimeout = ConnectTimeout;
    }

    /**
     * Get <p>Write timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p> 
     * @return WriteTimeout <p>Write timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p>
     */
    public Long getWriteTimeout() {
        return this.WriteTimeout;
    }

    /**
     * Set <p>Write timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p>
     * @param WriteTimeout <p>Write timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p>
     */
    public void setWriteTimeout(Long WriteTimeout) {
        this.WriteTimeout = WriteTimeout;
    }

    /**
     * Get <p>Read timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p> 
     * @return ReadTimeout <p>Read timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p>
     */
    public Long getReadTimeout() {
        return this.ReadTimeout;
    }

    /**
     * Set <p>Read timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p>
     * @param ReadTimeout <p>Read timeout period. Value range: [1, 3600000]. Unit: Milliseconds. Default value: 60000.</p>
     */
    public void setReadTimeout(Long ReadTimeout) {
        this.ReadTimeout = ReadTimeout;
    }

    /**
     * Get <p>Number of retries. Value range: [0, 5]. Unit: count. Default value: 0.</p> 
     * @return Retries <p>Number of retries. Value range: [0, 5]. Unit: count. Default value: 0.</p>
     */
    public Long getRetries() {
        return this.Retries;
    }

    /**
     * Set <p>Number of retries. Value range: [0, 5]. Unit: count. Default value: 0.</p>
     * @param Retries <p>Number of retries. Value range: [0, 5]. Unit: count. Default value: 0.</p>
     */
    public void setRetries(Long Retries) {
        this.Retries = Retries;
    }

    /**
     * Get <p>Path concatenation mode. Valid values: FixedPath: fixed address; AutoConcat: automatic concatenation.</p> 
     * @return UpstreamUrlMode <p>Path concatenation mode. Valid values: FixedPath: fixed address; AutoConcat: automatic concatenation.</p>
     */
    public String getUpstreamUrlMode() {
        return this.UpstreamUrlMode;
    }

    /**
     * Set <p>Path concatenation mode. Valid values: FixedPath: fixed address; AutoConcat: automatic concatenation.</p>
     * @param UpstreamUrlMode <p>Path concatenation mode. Valid values: FixedPath: fixed address; AutoConcat: automatic concatenation.</p>
     */
    public void setUpstreamUrlMode(String UpstreamUrlMode) {
        this.UpstreamUrlMode = UpstreamUrlMode;
    }

    /**
     * Get <p>sni</p> 
     * @return SNI <p>sni</p>
     */
    public String getSNI() {
        return this.SNI;
    }

    /**
     * Set <p>sni</p>
     * @param SNI <p>sni</p>
     */
    public void setSNI(String SNI) {
        this.SNI = SNI;
    }

    /**
     * Get <p>Model service-level quota limit (RPM/TPM). Requires gateway version 3.9.4 or later.</p> 
     * @return QuotaLimit <p>Model service-level quota limit (RPM/TPM). Requires gateway version 3.9.4 or later.</p>
     */
    public AIGWLLMQuotaLimit getQuotaLimit() {
        return this.QuotaLimit;
    }

    /**
     * Set <p>Model service-level quota limit (RPM/TPM). Requires gateway version 3.9.4 or later.</p>
     * @param QuotaLimit <p>Model service-level quota limit (RPM/TPM). Requires gateway version 3.9.4 or later.</p>
     */
    public void setQuotaLimit(AIGWLLMQuotaLimit QuotaLimit) {
        this.QuotaLimit = QuotaLimit;
    }

    /**
     * Get <p>Tag.</p> 
     * @return Tags <p>Tag.</p>
     */
    public String [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Tag.</p>
     * @param Tags <p>Tag.</p>
     */
    public void setTags(String [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Parameter rewrite rule.</p> 
     * @return ModelRewriteRules <p>Parameter rewrite rule.</p>
     */
    public AIGWModelRewriteRule [] getModelRewriteRules() {
        return this.ModelRewriteRules;
    }

    /**
     * Set <p>Parameter rewrite rule.</p>
     * @param ModelRewriteRules <p>Parameter rewrite rule.</p>
     */
    public void setModelRewriteRules(AIGWModelRewriteRule [] ModelRewriteRules) {
        this.ModelRewriteRules = ModelRewriteRules;
    }

    /**
     * Get <p>Custom model provider name.</p> 
     * @return CustomProviderName <p>Custom model provider name.</p>
     */
    public String getCustomProviderName() {
        return this.CustomProviderName;
    }

    /**
     * Set <p>Custom model provider name.</p>
     * @param CustomProviderName <p>Custom model provider name.</p>
     */
    public void setCustomProviderName(String CustomProviderName) {
        this.CustomProviderName = CustomProviderName;
    }

    /**
     * Get <p>Custom model provider ID.</p> 
     * @return CustomProviderId <p>Custom model provider ID.</p>
     */
    public String getCustomProviderId() {
        return this.CustomProviderId;
    }

    /**
     * Set <p>Custom model provider ID.</p>
     * @param CustomProviderId <p>Custom model provider ID.</p>
     */
    public void setCustomProviderId(String CustomProviderId) {
        this.CustomProviderId = CustomProviderId;
    }

    /**
     * Get <p>External service source ID.</p> 
     * @return ExternalInstanceId <p>External service source ID.</p>
     */
    public String getExternalInstanceId() {
        return this.ExternalInstanceId;
    }

    /**
     * Set <p>External service source ID.</p>
     * @param ExternalInstanceId <p>External service source ID.</p>
     */
    public void setExternalInstanceId(String ExternalInstanceId) {
        this.ExternalInstanceId = ExternalInstanceId;
    }

    /**
     * Get <p>Other parameters.</p> 
     * @return ExtParams <p>Other parameters.</p>
     */
    public KeyValue [] getExtParams() {
        return this.ExtParams;
    }

    /**
     * Set <p>Other parameters.</p>
     * @param ExtParams <p>Other parameters.</p>
     */
    public void setExtParams(KeyValue [] ExtParams) {
        this.ExtParams = ExtParams;
    }

    /**
     * Get <p>Key rotation switch.</p> 
     * @return KeyRotationEnabled <p>Key rotation switch.</p>
     */
    public Boolean getKeyRotationEnabled() {
        return this.KeyRotationEnabled;
    }

    /**
     * Set <p>Key rotation switch.</p>
     * @param KeyRotationEnabled <p>Key rotation switch.</p>
     */
    public void setKeyRotationEnabled(Boolean KeyRotationEnabled) {
        this.KeyRotationEnabled = KeyRotationEnabled;
    }

    /**
     * Get <p>Key rotation period. Unit: Days.</p> 
     * @return KeyRotationPeriodDays <p>Key rotation period. Unit: Days.</p>
     */
    public Long getKeyRotationPeriodDays() {
        return this.KeyRotationPeriodDays;
    }

    /**
     * Set <p>Key rotation period. Unit: Days.</p>
     * @param KeyRotationPeriodDays <p>Key rotation period. Unit: Days.</p>
     */
    public void setKeyRotationPeriodDays(Long KeyRotationPeriodDays) {
        this.KeyRotationPeriodDays = KeyRotationPeriodDays;
    }

    /**
     * Get <p>Source service ID.</p> 
     * @return SourceId <p>Source service ID.</p>
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set <p>Source service ID.</p>
     * @param SourceId <p>Source service ID.</p>
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get <p>Namespace.</p> 
     * @return Namespace <p>Namespace.</p>
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>Namespace.</p>
     * @param Namespace <p>Namespace.</p>
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get <p>Service name.</p> 
     * @return ServiceName <p>Service name.</p>
     */
    public String getServiceName() {
        return this.ServiceName;
    }

    /**
     * Set <p>Service name.</p>
     * @param ServiceName <p>Service name.</p>
     */
    public void setServiceName(String ServiceName) {
        this.ServiceName = ServiceName;
    }

    /**
     * Get <p>Protocol type, such as OpenAI and Custom.</p> 
     * @return Protocol <p>Protocol type, such as OpenAI and Custom.</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>Protocol type, such as OpenAI and Custom.</p>
     * @param Protocol <p>Protocol type, such as OpenAI and Custom.</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>CLB configuration.</p> 
     * @return LoadBalanceConfig <p>CLB configuration.</p>
     */
    public AIGWLoadBalanceConfig getLoadBalanceConfig() {
        return this.LoadBalanceConfig;
    }

    /**
     * Set <p>CLB configuration.</p>
     * @param LoadBalanceConfig <p>CLB configuration.</p>
     */
    public void setLoadBalanceConfig(AIGWLoadBalanceConfig LoadBalanceConfig) {
        this.LoadBalanceConfig = LoadBalanceConfig;
    }

    /**
     * Get <p>Intelligent CLB configuration.</p> 
     * @return SmartBalance <p>Intelligent CLB configuration.</p>
     */
    public AIGWSmartBalanceConfig getSmartBalance() {
        return this.SmartBalance;
    }

    /**
     * Set <p>Intelligent CLB configuration.</p>
     * @param SmartBalance <p>Intelligent CLB configuration.</p>
     */
    public void setSmartBalance(AIGWSmartBalanceConfig SmartBalance) {
        this.SmartBalance = SmartBalance;
    }

    /**
     * Get <p>Content length limit configuration.</p> 
     * @return LengthLimitConfig <p>Content length limit configuration.</p>
     */
    public AIGWLengthLimitConfig getLengthLimitConfig() {
        return this.LengthLimitConfig;
    }

    /**
     * Set <p>Content length limit configuration.</p>
     * @param LengthLimitConfig <p>Content length limit configuration.</p>
     */
    public void setLengthLimitConfig(AIGWLengthLimitConfig LengthLimitConfig) {
        this.LengthLimitConfig = LengthLimitConfig;
    }

    public CreateCloudNativeAPIGatewayLLMModelServiceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayLLMModelServiceRequest(CreateCloudNativeAPIGatewayLLMModelServiceRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ServiceType != null) {
            this.ServiceType = new String(source.ServiceType);
        }
        if (source.ModelProvider != null) {
            this.ModelProvider = new String(source.ModelProvider);
        }
        if (source.ModelProtocol != null) {
            this.ModelProtocol = new String(source.ModelProtocol);
        }
        if (source.ModelSelector != null) {
            this.ModelSelector = new String(source.ModelSelector);
        }
        if (source.SecretKeyIds != null) {
            this.SecretKeyIds = new String[source.SecretKeyIds.length];
            for (int i = 0; i < source.SecretKeyIds.length; i++) {
                this.SecretKeyIds[i] = new String(source.SecretKeyIds[i]);
            }
        }
        if (source.DefaultModel != null) {
            this.DefaultModel = new String(source.DefaultModel);
        }
        if (source.EnableModelFallback != null) {
            this.EnableModelFallback = new Boolean(source.EnableModelFallback);
        }
        if (source.ModelFallbackRule != null) {
            this.ModelFallbackRule = new CloudNativeAPIGatewayLLMModelFallbackRule(source.ModelFallbackRule);
        }
        if (source.EnableModelParamCheck != null) {
            this.EnableModelParamCheck = new Boolean(source.EnableModelParamCheck);
        }
        if (source.ModelParamCheckRule != null) {
            this.ModelParamCheckRule = new CloudNativeAPIGatewayLLMModelParamCheckInfo(source.ModelParamCheckRule);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.UpstreamURL != null) {
            this.UpstreamURL = new String(source.UpstreamURL);
        }
        if (source.ConnectTimeout != null) {
            this.ConnectTimeout = new Long(source.ConnectTimeout);
        }
        if (source.WriteTimeout != null) {
            this.WriteTimeout = new Long(source.WriteTimeout);
        }
        if (source.ReadTimeout != null) {
            this.ReadTimeout = new Long(source.ReadTimeout);
        }
        if (source.Retries != null) {
            this.Retries = new Long(source.Retries);
        }
        if (source.UpstreamUrlMode != null) {
            this.UpstreamUrlMode = new String(source.UpstreamUrlMode);
        }
        if (source.SNI != null) {
            this.SNI = new String(source.SNI);
        }
        if (source.QuotaLimit != null) {
            this.QuotaLimit = new AIGWLLMQuotaLimit(source.QuotaLimit);
        }
        if (source.Tags != null) {
            this.Tags = new String[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new String(source.Tags[i]);
            }
        }
        if (source.ModelRewriteRules != null) {
            this.ModelRewriteRules = new AIGWModelRewriteRule[source.ModelRewriteRules.length];
            for (int i = 0; i < source.ModelRewriteRules.length; i++) {
                this.ModelRewriteRules[i] = new AIGWModelRewriteRule(source.ModelRewriteRules[i]);
            }
        }
        if (source.CustomProviderName != null) {
            this.CustomProviderName = new String(source.CustomProviderName);
        }
        if (source.CustomProviderId != null) {
            this.CustomProviderId = new String(source.CustomProviderId);
        }
        if (source.ExternalInstanceId != null) {
            this.ExternalInstanceId = new String(source.ExternalInstanceId);
        }
        if (source.ExtParams != null) {
            this.ExtParams = new KeyValue[source.ExtParams.length];
            for (int i = 0; i < source.ExtParams.length; i++) {
                this.ExtParams[i] = new KeyValue(source.ExtParams[i]);
            }
        }
        if (source.KeyRotationEnabled != null) {
            this.KeyRotationEnabled = new Boolean(source.KeyRotationEnabled);
        }
        if (source.KeyRotationPeriodDays != null) {
            this.KeyRotationPeriodDays = new Long(source.KeyRotationPeriodDays);
        }
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
        if (source.ServiceName != null) {
            this.ServiceName = new String(source.ServiceName);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.LoadBalanceConfig != null) {
            this.LoadBalanceConfig = new AIGWLoadBalanceConfig(source.LoadBalanceConfig);
        }
        if (source.SmartBalance != null) {
            this.SmartBalance = new AIGWSmartBalanceConfig(source.SmartBalance);
        }
        if (source.LengthLimitConfig != null) {
            this.LengthLimitConfig = new AIGWLengthLimitConfig(source.LengthLimitConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ServiceType", this.ServiceType);
        this.setParamSimple(map, prefix + "ModelProvider", this.ModelProvider);
        this.setParamSimple(map, prefix + "ModelProtocol", this.ModelProtocol);
        this.setParamSimple(map, prefix + "ModelSelector", this.ModelSelector);
        this.setParamArraySimple(map, prefix + "SecretKeyIds.", this.SecretKeyIds);
        this.setParamSimple(map, prefix + "DefaultModel", this.DefaultModel);
        this.setParamSimple(map, prefix + "EnableModelFallback", this.EnableModelFallback);
        this.setParamObj(map, prefix + "ModelFallbackRule.", this.ModelFallbackRule);
        this.setParamSimple(map, prefix + "EnableModelParamCheck", this.EnableModelParamCheck);
        this.setParamObj(map, prefix + "ModelParamCheckRule.", this.ModelParamCheckRule);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "UpstreamURL", this.UpstreamURL);
        this.setParamSimple(map, prefix + "ConnectTimeout", this.ConnectTimeout);
        this.setParamSimple(map, prefix + "WriteTimeout", this.WriteTimeout);
        this.setParamSimple(map, prefix + "ReadTimeout", this.ReadTimeout);
        this.setParamSimple(map, prefix + "Retries", this.Retries);
        this.setParamSimple(map, prefix + "UpstreamUrlMode", this.UpstreamUrlMode);
        this.setParamSimple(map, prefix + "SNI", this.SNI);
        this.setParamObj(map, prefix + "QuotaLimit.", this.QuotaLimit);
        this.setParamArraySimple(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "ModelRewriteRules.", this.ModelRewriteRules);
        this.setParamSimple(map, prefix + "CustomProviderName", this.CustomProviderName);
        this.setParamSimple(map, prefix + "CustomProviderId", this.CustomProviderId);
        this.setParamSimple(map, prefix + "ExternalInstanceId", this.ExternalInstanceId);
        this.setParamArrayObj(map, prefix + "ExtParams.", this.ExtParams);
        this.setParamSimple(map, prefix + "KeyRotationEnabled", this.KeyRotationEnabled);
        this.setParamSimple(map, prefix + "KeyRotationPeriodDays", this.KeyRotationPeriodDays);
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "ServiceName", this.ServiceName);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamObj(map, prefix + "LoadBalanceConfig.", this.LoadBalanceConfig);
        this.setParamObj(map, prefix + "SmartBalance.", this.SmartBalance);
        this.setParamObj(map, prefix + "LengthLimitConfig.", this.LengthLimitConfig);

    }
}

