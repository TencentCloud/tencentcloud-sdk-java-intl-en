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

public class CloudNativeAPIGatewayLLMModelAPI extends AbstractModel {

    /**
    * <p>ModelAPI ID.</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Modification time.</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>Unique identifier name of the AI gateway LLM model API. Format: 2 to 50 characters, supporting letters, digits, and underscores.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Specifies the business scenario to be selected. Valid value: Chat.</p>
    */
    @SerializedName("SceneType")
    @Expose
    private String SceneType;

    /**
    * <p>Request protocol corresponding to the business scenario. Valid value: OpenAI (Currently, only OpenAI is supported).</p>
    */
    @SerializedName("RequestProtocol")
    @Expose
    private String RequestProtocol;

    /**
    * <p>List of routes.</p>
    */
    @SerializedName("RouteList")
    @Expose
    private DefaultKongRoute [] RouteList;

    /**
    * <p>Specifies the unified prefix for the API. Format: It starts with a slash (/) and can contain letters, digits, and hyphens.</p>
    */
    @SerializedName("BasePath")
    @Expose
    private String BasePath;

    /**
    * <p>Path simplification.<br>When enabled: client request path -> remove Base Path -> the backend receives a simplified path.<br>When disabled: client request path -> passed to the backend in full.</p>
    */
    @SerializedName("StripPath")
    @Expose
    private Boolean StripPath;

    /**
    * <p>Description of the ModelAPI.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>ModelService ID.</p>
    */
    @SerializedName("ModelServiceId")
    @Expose
    private String ModelServiceId;

    /**
    * <p>ModelService name.</p>
    */
    @SerializedName("ModelServiceName")
    @Expose
    private String ModelServiceName;

    /**
    * <p>ModelService routing policy (how to route to the ModelService).</p>
    */
    @SerializedName("ModelServiceRoute")
    @Expose
    private CloudNativeAPIGatewayLLMModelServiceRoute ModelServiceRoute;

    /**
    * <p>HTTP request header matching rule, used to route to different ModelServices based on request headers.</p>
    */
    @SerializedName("MatchHeaders")
    @Expose
    private AIGWKVMatch [] MatchHeaders;

    /**
    * <p>Whether to enable cross-service fallback.</p>
    */
    @SerializedName("EnableCrossServiceFallback")
    @Expose
    private Boolean EnableCrossServiceFallback;

    /**
    * <p>Cross-service fallback configuration details.</p>
    */
    @SerializedName("CrossServiceFallbackConfig")
    @Expose
    private AIGWCrossServiceFallbackConfig CrossServiceFallbackConfig;

    /**
    * <p>Whether to display the ModelAPI.</p>
    */
    @SerializedName("DescribeCloudNativeAPIGatewayLLMModelAPI")
    @Expose
    private Boolean DescribeCloudNativeAPIGatewayLLMModelAPI;

    /**
    * <p>Tag.</p>
    */
    @SerializedName("TagFilter")
    @Expose
    private AIGWTagFilter TagFilter;

    /**
    * <p>Log display-related switches.</p>
    */
    @SerializedName("LogConfig")
    @Expose
    private AIGWLogConfig LogConfig;

    /**
    * <p>Log data masking rule.</p>
    */
    @SerializedName("LogDesensitizeConfig")
    @Expose
    private AIGWLogDesensitizeConfig LogDesensitizeConfig;

    /**
    * <p>Forwarding data masking rule.</p>
    */
    @SerializedName("ForwardDesensitizeConfig")
    @Expose
    private AIGWForwardDesensitizeConfig ForwardDesensitizeConfig;

    /**
    * <p>Upper limit of rerank documents.</p>
    */
    @SerializedName("MaxDocumentsConfig")
    @Expose
    private AIGWRerankMaxDocumentsConfig MaxDocumentsConfig;

    /**
    * <p>Sensitive word routing configuration.</p>
    */
    @SerializedName("SensitiveWordRoute")
    @Expose
    private AIGWSensitiveWordRoute SensitiveWordRoute;

    /**
    * <p>Consumer group model scope.</p>
    */
    @SerializedName("ConsumerGroupModelScopes")
    @Expose
    private AIGWAuthModelScopeItem [] ConsumerGroupModelScopes;

    /**
    * <p>Model scope inherited by the consumer.</p>
    */
    @SerializedName("ConsumerInheritModelScope")
    @Expose
    private AIGWConsumerModelScope ConsumerInheritModelScope;

    /**
    * <p>Consumer model scope.</p>
    */
    @SerializedName("ConsumerDirectModelScopes")
    @Expose
    private AIGWAuthModelScopeItem [] ConsumerDirectModelScopes;

    /**
    * <p>Consumer key model scope.</p>
    */
    @SerializedName("SecretKeyModelScopes")
    @Expose
    private AIGWAuthModelScopeItem [] SecretKeyModelScopes;

    /**
    * <p>Request priority configuration.</p>
    */
    @SerializedName("PriorityScheduleConfig")
    @Expose
    private AIGWPriorityScheduleConfig PriorityScheduleConfig;

    /**
    * <p>Whether the ModelAPI supports debugging in Playground.</p>
    */
    @SerializedName("PlaygroundAvailable")
    @Expose
    private Boolean PlaygroundAvailable;

    /**
    * <p>Entry model name routing rule currently configured for the model API. It matches the name or alias in ModelNames based on the top-level model field in the request body. If not configured, this entry routing rule is not enabled.</p>
    */
    @SerializedName("ModelNameRoute")
    @Expose
    private AIGWModelNameRoute ModelNameRoute;

    /**
    * <p>Top-level standard model name currently configured for the single-model API. It applies only to the associated TIONE model service. If empty, it is not configured. In multi-model scenarios, the standard model name is returned in each route or fallback entry.</p>
    */
    @SerializedName("StandardModelName")
    @Expose
    private String StandardModelName;

    /**
     * Get <p>ModelAPI ID.</p> 
     * @return Id <p>ModelAPI ID.</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>ModelAPI ID.</p>
     * @param Id <p>ModelAPI ID.</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Modification time.</p> 
     * @return ModifyTime <p>Modification time.</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>Modification time.</p>
     * @param ModifyTime <p>Modification time.</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>Unique identifier name of the AI gateway LLM model API. Format: 2 to 50 characters, supporting letters, digits, and underscores.</p> 
     * @return Name <p>Unique identifier name of the AI gateway LLM model API. Format: 2 to 50 characters, supporting letters, digits, and underscores.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Unique identifier name of the AI gateway LLM model API. Format: 2 to 50 characters, supporting letters, digits, and underscores.</p>
     * @param Name <p>Unique identifier name of the AI gateway LLM model API. Format: 2 to 50 characters, supporting letters, digits, and underscores.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Specifies the business scenario to be selected. Valid value: Chat.</p> 
     * @return SceneType <p>Specifies the business scenario to be selected. Valid value: Chat.</p>
     */
    public String getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>Specifies the business scenario to be selected. Valid value: Chat.</p>
     * @param SceneType <p>Specifies the business scenario to be selected. Valid value: Chat.</p>
     */
    public void setSceneType(String SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get <p>Request protocol corresponding to the business scenario. Valid value: OpenAI (Currently, only OpenAI is supported).</p> 
     * @return RequestProtocol <p>Request protocol corresponding to the business scenario. Valid value: OpenAI (Currently, only OpenAI is supported).</p>
     */
    public String getRequestProtocol() {
        return this.RequestProtocol;
    }

    /**
     * Set <p>Request protocol corresponding to the business scenario. Valid value: OpenAI (Currently, only OpenAI is supported).</p>
     * @param RequestProtocol <p>Request protocol corresponding to the business scenario. Valid value: OpenAI (Currently, only OpenAI is supported).</p>
     */
    public void setRequestProtocol(String RequestProtocol) {
        this.RequestProtocol = RequestProtocol;
    }

    /**
     * Get <p>List of routes.</p> 
     * @return RouteList <p>List of routes.</p>
     */
    public DefaultKongRoute [] getRouteList() {
        return this.RouteList;
    }

    /**
     * Set <p>List of routes.</p>
     * @param RouteList <p>List of routes.</p>
     */
    public void setRouteList(DefaultKongRoute [] RouteList) {
        this.RouteList = RouteList;
    }

    /**
     * Get <p>Specifies the unified prefix for the API. Format: It starts with a slash (/) and can contain letters, digits, and hyphens.</p> 
     * @return BasePath <p>Specifies the unified prefix for the API. Format: It starts with a slash (/) and can contain letters, digits, and hyphens.</p>
     */
    public String getBasePath() {
        return this.BasePath;
    }

    /**
     * Set <p>Specifies the unified prefix for the API. Format: It starts with a slash (/) and can contain letters, digits, and hyphens.</p>
     * @param BasePath <p>Specifies the unified prefix for the API. Format: It starts with a slash (/) and can contain letters, digits, and hyphens.</p>
     */
    public void setBasePath(String BasePath) {
        this.BasePath = BasePath;
    }

    /**
     * Get <p>Path simplification.<br>When enabled: client request path -> remove Base Path -> the backend receives a simplified path.<br>When disabled: client request path -> passed to the backend in full.</p> 
     * @return StripPath <p>Path simplification.<br>When enabled: client request path -> remove Base Path -> the backend receives a simplified path.<br>When disabled: client request path -> passed to the backend in full.</p>
     */
    public Boolean getStripPath() {
        return this.StripPath;
    }

    /**
     * Set <p>Path simplification.<br>When enabled: client request path -> remove Base Path -> the backend receives a simplified path.<br>When disabled: client request path -> passed to the backend in full.</p>
     * @param StripPath <p>Path simplification.<br>When enabled: client request path -> remove Base Path -> the backend receives a simplified path.<br>When disabled: client request path -> passed to the backend in full.</p>
     */
    public void setStripPath(Boolean StripPath) {
        this.StripPath = StripPath;
    }

    /**
     * Get <p>Description of the ModelAPI.</p> 
     * @return Description <p>Description of the ModelAPI.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description of the ModelAPI.</p>
     * @param Description <p>Description of the ModelAPI.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>ModelService ID.</p> 
     * @return ModelServiceId <p>ModelService ID.</p>
     */
    public String getModelServiceId() {
        return this.ModelServiceId;
    }

    /**
     * Set <p>ModelService ID.</p>
     * @param ModelServiceId <p>ModelService ID.</p>
     */
    public void setModelServiceId(String ModelServiceId) {
        this.ModelServiceId = ModelServiceId;
    }

    /**
     * Get <p>ModelService name.</p> 
     * @return ModelServiceName <p>ModelService name.</p>
     */
    public String getModelServiceName() {
        return this.ModelServiceName;
    }

    /**
     * Set <p>ModelService name.</p>
     * @param ModelServiceName <p>ModelService name.</p>
     */
    public void setModelServiceName(String ModelServiceName) {
        this.ModelServiceName = ModelServiceName;
    }

    /**
     * Get <p>ModelService routing policy (how to route to the ModelService).</p> 
     * @return ModelServiceRoute <p>ModelService routing policy (how to route to the ModelService).</p>
     */
    public CloudNativeAPIGatewayLLMModelServiceRoute getModelServiceRoute() {
        return this.ModelServiceRoute;
    }

    /**
     * Set <p>ModelService routing policy (how to route to the ModelService).</p>
     * @param ModelServiceRoute <p>ModelService routing policy (how to route to the ModelService).</p>
     */
    public void setModelServiceRoute(CloudNativeAPIGatewayLLMModelServiceRoute ModelServiceRoute) {
        this.ModelServiceRoute = ModelServiceRoute;
    }

    /**
     * Get <p>HTTP request header matching rule, used to route to different ModelServices based on request headers.</p> 
     * @return MatchHeaders <p>HTTP request header matching rule, used to route to different ModelServices based on request headers.</p>
     */
    public AIGWKVMatch [] getMatchHeaders() {
        return this.MatchHeaders;
    }

    /**
     * Set <p>HTTP request header matching rule, used to route to different ModelServices based on request headers.</p>
     * @param MatchHeaders <p>HTTP request header matching rule, used to route to different ModelServices based on request headers.</p>
     */
    public void setMatchHeaders(AIGWKVMatch [] MatchHeaders) {
        this.MatchHeaders = MatchHeaders;
    }

    /**
     * Get <p>Whether to enable cross-service fallback.</p> 
     * @return EnableCrossServiceFallback <p>Whether to enable cross-service fallback.</p>
     */
    public Boolean getEnableCrossServiceFallback() {
        return this.EnableCrossServiceFallback;
    }

    /**
     * Set <p>Whether to enable cross-service fallback.</p>
     * @param EnableCrossServiceFallback <p>Whether to enable cross-service fallback.</p>
     */
    public void setEnableCrossServiceFallback(Boolean EnableCrossServiceFallback) {
        this.EnableCrossServiceFallback = EnableCrossServiceFallback;
    }

    /**
     * Get <p>Cross-service fallback configuration details.</p> 
     * @return CrossServiceFallbackConfig <p>Cross-service fallback configuration details.</p>
     */
    public AIGWCrossServiceFallbackConfig getCrossServiceFallbackConfig() {
        return this.CrossServiceFallbackConfig;
    }

    /**
     * Set <p>Cross-service fallback configuration details.</p>
     * @param CrossServiceFallbackConfig <p>Cross-service fallback configuration details.</p>
     */
    public void setCrossServiceFallbackConfig(AIGWCrossServiceFallbackConfig CrossServiceFallbackConfig) {
        this.CrossServiceFallbackConfig = CrossServiceFallbackConfig;
    }

    /**
     * Get <p>Whether to display the ModelAPI.</p> 
     * @return DescribeCloudNativeAPIGatewayLLMModelAPI <p>Whether to display the ModelAPI.</p>
     */
    public Boolean getDescribeCloudNativeAPIGatewayLLMModelAPI() {
        return this.DescribeCloudNativeAPIGatewayLLMModelAPI;
    }

    /**
     * Set <p>Whether to display the ModelAPI.</p>
     * @param DescribeCloudNativeAPIGatewayLLMModelAPI <p>Whether to display the ModelAPI.</p>
     */
    public void setDescribeCloudNativeAPIGatewayLLMModelAPI(Boolean DescribeCloudNativeAPIGatewayLLMModelAPI) {
        this.DescribeCloudNativeAPIGatewayLLMModelAPI = DescribeCloudNativeAPIGatewayLLMModelAPI;
    }

    /**
     * Get <p>Tag.</p> 
     * @return TagFilter <p>Tag.</p>
     */
    public AIGWTagFilter getTagFilter() {
        return this.TagFilter;
    }

    /**
     * Set <p>Tag.</p>
     * @param TagFilter <p>Tag.</p>
     */
    public void setTagFilter(AIGWTagFilter TagFilter) {
        this.TagFilter = TagFilter;
    }

    /**
     * Get <p>Log display-related switches.</p> 
     * @return LogConfig <p>Log display-related switches.</p>
     */
    public AIGWLogConfig getLogConfig() {
        return this.LogConfig;
    }

    /**
     * Set <p>Log display-related switches.</p>
     * @param LogConfig <p>Log display-related switches.</p>
     */
    public void setLogConfig(AIGWLogConfig LogConfig) {
        this.LogConfig = LogConfig;
    }

    /**
     * Get <p>Log data masking rule.</p> 
     * @return LogDesensitizeConfig <p>Log data masking rule.</p>
     */
    public AIGWLogDesensitizeConfig getLogDesensitizeConfig() {
        return this.LogDesensitizeConfig;
    }

    /**
     * Set <p>Log data masking rule.</p>
     * @param LogDesensitizeConfig <p>Log data masking rule.</p>
     */
    public void setLogDesensitizeConfig(AIGWLogDesensitizeConfig LogDesensitizeConfig) {
        this.LogDesensitizeConfig = LogDesensitizeConfig;
    }

    /**
     * Get <p>Forwarding data masking rule.</p> 
     * @return ForwardDesensitizeConfig <p>Forwarding data masking rule.</p>
     */
    public AIGWForwardDesensitizeConfig getForwardDesensitizeConfig() {
        return this.ForwardDesensitizeConfig;
    }

    /**
     * Set <p>Forwarding data masking rule.</p>
     * @param ForwardDesensitizeConfig <p>Forwarding data masking rule.</p>
     */
    public void setForwardDesensitizeConfig(AIGWForwardDesensitizeConfig ForwardDesensitizeConfig) {
        this.ForwardDesensitizeConfig = ForwardDesensitizeConfig;
    }

    /**
     * Get <p>Upper limit of rerank documents.</p> 
     * @return MaxDocumentsConfig <p>Upper limit of rerank documents.</p>
     */
    public AIGWRerankMaxDocumentsConfig getMaxDocumentsConfig() {
        return this.MaxDocumentsConfig;
    }

    /**
     * Set <p>Upper limit of rerank documents.</p>
     * @param MaxDocumentsConfig <p>Upper limit of rerank documents.</p>
     */
    public void setMaxDocumentsConfig(AIGWRerankMaxDocumentsConfig MaxDocumentsConfig) {
        this.MaxDocumentsConfig = MaxDocumentsConfig;
    }

    /**
     * Get <p>Sensitive word routing configuration.</p> 
     * @return SensitiveWordRoute <p>Sensitive word routing configuration.</p>
     */
    public AIGWSensitiveWordRoute getSensitiveWordRoute() {
        return this.SensitiveWordRoute;
    }

    /**
     * Set <p>Sensitive word routing configuration.</p>
     * @param SensitiveWordRoute <p>Sensitive word routing configuration.</p>
     */
    public void setSensitiveWordRoute(AIGWSensitiveWordRoute SensitiveWordRoute) {
        this.SensitiveWordRoute = SensitiveWordRoute;
    }

    /**
     * Get <p>Consumer group model scope.</p> 
     * @return ConsumerGroupModelScopes <p>Consumer group model scope.</p>
     */
    public AIGWAuthModelScopeItem [] getConsumerGroupModelScopes() {
        return this.ConsumerGroupModelScopes;
    }

    /**
     * Set <p>Consumer group model scope.</p>
     * @param ConsumerGroupModelScopes <p>Consumer group model scope.</p>
     */
    public void setConsumerGroupModelScopes(AIGWAuthModelScopeItem [] ConsumerGroupModelScopes) {
        this.ConsumerGroupModelScopes = ConsumerGroupModelScopes;
    }

    /**
     * Get <p>Model scope inherited by the consumer.</p> 
     * @return ConsumerInheritModelScope <p>Model scope inherited by the consumer.</p>
     */
    public AIGWConsumerModelScope getConsumerInheritModelScope() {
        return this.ConsumerInheritModelScope;
    }

    /**
     * Set <p>Model scope inherited by the consumer.</p>
     * @param ConsumerInheritModelScope <p>Model scope inherited by the consumer.</p>
     */
    public void setConsumerInheritModelScope(AIGWConsumerModelScope ConsumerInheritModelScope) {
        this.ConsumerInheritModelScope = ConsumerInheritModelScope;
    }

    /**
     * Get <p>Consumer model scope.</p> 
     * @return ConsumerDirectModelScopes <p>Consumer model scope.</p>
     */
    public AIGWAuthModelScopeItem [] getConsumerDirectModelScopes() {
        return this.ConsumerDirectModelScopes;
    }

    /**
     * Set <p>Consumer model scope.</p>
     * @param ConsumerDirectModelScopes <p>Consumer model scope.</p>
     */
    public void setConsumerDirectModelScopes(AIGWAuthModelScopeItem [] ConsumerDirectModelScopes) {
        this.ConsumerDirectModelScopes = ConsumerDirectModelScopes;
    }

    /**
     * Get <p>Consumer key model scope.</p> 
     * @return SecretKeyModelScopes <p>Consumer key model scope.</p>
     */
    public AIGWAuthModelScopeItem [] getSecretKeyModelScopes() {
        return this.SecretKeyModelScopes;
    }

    /**
     * Set <p>Consumer key model scope.</p>
     * @param SecretKeyModelScopes <p>Consumer key model scope.</p>
     */
    public void setSecretKeyModelScopes(AIGWAuthModelScopeItem [] SecretKeyModelScopes) {
        this.SecretKeyModelScopes = SecretKeyModelScopes;
    }

    /**
     * Get <p>Request priority configuration.</p> 
     * @return PriorityScheduleConfig <p>Request priority configuration.</p>
     */
    public AIGWPriorityScheduleConfig getPriorityScheduleConfig() {
        return this.PriorityScheduleConfig;
    }

    /**
     * Set <p>Request priority configuration.</p>
     * @param PriorityScheduleConfig <p>Request priority configuration.</p>
     */
    public void setPriorityScheduleConfig(AIGWPriorityScheduleConfig PriorityScheduleConfig) {
        this.PriorityScheduleConfig = PriorityScheduleConfig;
    }

    /**
     * Get <p>Whether the ModelAPI supports debugging in Playground.</p> 
     * @return PlaygroundAvailable <p>Whether the ModelAPI supports debugging in Playground.</p>
     */
    public Boolean getPlaygroundAvailable() {
        return this.PlaygroundAvailable;
    }

    /**
     * Set <p>Whether the ModelAPI supports debugging in Playground.</p>
     * @param PlaygroundAvailable <p>Whether the ModelAPI supports debugging in Playground.</p>
     */
    public void setPlaygroundAvailable(Boolean PlaygroundAvailable) {
        this.PlaygroundAvailable = PlaygroundAvailable;
    }

    /**
     * Get <p>Entry model name routing rule currently configured for the model API. It matches the name or alias in ModelNames based on the top-level model field in the request body. If not configured, this entry routing rule is not enabled.</p> 
     * @return ModelNameRoute <p>Entry model name routing rule currently configured for the model API. It matches the name or alias in ModelNames based on the top-level model field in the request body. If not configured, this entry routing rule is not enabled.</p>
     */
    public AIGWModelNameRoute getModelNameRoute() {
        return this.ModelNameRoute;
    }

    /**
     * Set <p>Entry model name routing rule currently configured for the model API. It matches the name or alias in ModelNames based on the top-level model field in the request body. If not configured, this entry routing rule is not enabled.</p>
     * @param ModelNameRoute <p>Entry model name routing rule currently configured for the model API. It matches the name or alias in ModelNames based on the top-level model field in the request body. If not configured, this entry routing rule is not enabled.</p>
     */
    public void setModelNameRoute(AIGWModelNameRoute ModelNameRoute) {
        this.ModelNameRoute = ModelNameRoute;
    }

    /**
     * Get <p>Top-level standard model name currently configured for the single-model API. It applies only to the associated TIONE model service. If empty, it is not configured. In multi-model scenarios, the standard model name is returned in each route or fallback entry.</p> 
     * @return StandardModelName <p>Top-level standard model name currently configured for the single-model API. It applies only to the associated TIONE model service. If empty, it is not configured. In multi-model scenarios, the standard model name is returned in each route or fallback entry.</p>
     */
    public String getStandardModelName() {
        return this.StandardModelName;
    }

    /**
     * Set <p>Top-level standard model name currently configured for the single-model API. It applies only to the associated TIONE model service. If empty, it is not configured. In multi-model scenarios, the standard model name is returned in each route or fallback entry.</p>
     * @param StandardModelName <p>Top-level standard model name currently configured for the single-model API. It applies only to the associated TIONE model service. If empty, it is not configured. In multi-model scenarios, the standard model name is returned in each route or fallback entry.</p>
     */
    public void setStandardModelName(String StandardModelName) {
        this.StandardModelName = StandardModelName;
    }

    public CloudNativeAPIGatewayLLMModelAPI() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudNativeAPIGatewayLLMModelAPI(CloudNativeAPIGatewayLLMModelAPI source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.SceneType != null) {
            this.SceneType = new String(source.SceneType);
        }
        if (source.RequestProtocol != null) {
            this.RequestProtocol = new String(source.RequestProtocol);
        }
        if (source.RouteList != null) {
            this.RouteList = new DefaultKongRoute[source.RouteList.length];
            for (int i = 0; i < source.RouteList.length; i++) {
                this.RouteList[i] = new DefaultKongRoute(source.RouteList[i]);
            }
        }
        if (source.BasePath != null) {
            this.BasePath = new String(source.BasePath);
        }
        if (source.StripPath != null) {
            this.StripPath = new Boolean(source.StripPath);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ModelServiceId != null) {
            this.ModelServiceId = new String(source.ModelServiceId);
        }
        if (source.ModelServiceName != null) {
            this.ModelServiceName = new String(source.ModelServiceName);
        }
        if (source.ModelServiceRoute != null) {
            this.ModelServiceRoute = new CloudNativeAPIGatewayLLMModelServiceRoute(source.ModelServiceRoute);
        }
        if (source.MatchHeaders != null) {
            this.MatchHeaders = new AIGWKVMatch[source.MatchHeaders.length];
            for (int i = 0; i < source.MatchHeaders.length; i++) {
                this.MatchHeaders[i] = new AIGWKVMatch(source.MatchHeaders[i]);
            }
        }
        if (source.EnableCrossServiceFallback != null) {
            this.EnableCrossServiceFallback = new Boolean(source.EnableCrossServiceFallback);
        }
        if (source.CrossServiceFallbackConfig != null) {
            this.CrossServiceFallbackConfig = new AIGWCrossServiceFallbackConfig(source.CrossServiceFallbackConfig);
        }
        if (source.DescribeCloudNativeAPIGatewayLLMModelAPI != null) {
            this.DescribeCloudNativeAPIGatewayLLMModelAPI = new Boolean(source.DescribeCloudNativeAPIGatewayLLMModelAPI);
        }
        if (source.TagFilter != null) {
            this.TagFilter = new AIGWTagFilter(source.TagFilter);
        }
        if (source.LogConfig != null) {
            this.LogConfig = new AIGWLogConfig(source.LogConfig);
        }
        if (source.LogDesensitizeConfig != null) {
            this.LogDesensitizeConfig = new AIGWLogDesensitizeConfig(source.LogDesensitizeConfig);
        }
        if (source.ForwardDesensitizeConfig != null) {
            this.ForwardDesensitizeConfig = new AIGWForwardDesensitizeConfig(source.ForwardDesensitizeConfig);
        }
        if (source.MaxDocumentsConfig != null) {
            this.MaxDocumentsConfig = new AIGWRerankMaxDocumentsConfig(source.MaxDocumentsConfig);
        }
        if (source.SensitiveWordRoute != null) {
            this.SensitiveWordRoute = new AIGWSensitiveWordRoute(source.SensitiveWordRoute);
        }
        if (source.ConsumerGroupModelScopes != null) {
            this.ConsumerGroupModelScopes = new AIGWAuthModelScopeItem[source.ConsumerGroupModelScopes.length];
            for (int i = 0; i < source.ConsumerGroupModelScopes.length; i++) {
                this.ConsumerGroupModelScopes[i] = new AIGWAuthModelScopeItem(source.ConsumerGroupModelScopes[i]);
            }
        }
        if (source.ConsumerInheritModelScope != null) {
            this.ConsumerInheritModelScope = new AIGWConsumerModelScope(source.ConsumerInheritModelScope);
        }
        if (source.ConsumerDirectModelScopes != null) {
            this.ConsumerDirectModelScopes = new AIGWAuthModelScopeItem[source.ConsumerDirectModelScopes.length];
            for (int i = 0; i < source.ConsumerDirectModelScopes.length; i++) {
                this.ConsumerDirectModelScopes[i] = new AIGWAuthModelScopeItem(source.ConsumerDirectModelScopes[i]);
            }
        }
        if (source.SecretKeyModelScopes != null) {
            this.SecretKeyModelScopes = new AIGWAuthModelScopeItem[source.SecretKeyModelScopes.length];
            for (int i = 0; i < source.SecretKeyModelScopes.length; i++) {
                this.SecretKeyModelScopes[i] = new AIGWAuthModelScopeItem(source.SecretKeyModelScopes[i]);
            }
        }
        if (source.PriorityScheduleConfig != null) {
            this.PriorityScheduleConfig = new AIGWPriorityScheduleConfig(source.PriorityScheduleConfig);
        }
        if (source.PlaygroundAvailable != null) {
            this.PlaygroundAvailable = new Boolean(source.PlaygroundAvailable);
        }
        if (source.ModelNameRoute != null) {
            this.ModelNameRoute = new AIGWModelNameRoute(source.ModelNameRoute);
        }
        if (source.StandardModelName != null) {
            this.StandardModelName = new String(source.StandardModelName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamSimple(map, prefix + "RequestProtocol", this.RequestProtocol);
        this.setParamArrayObj(map, prefix + "RouteList.", this.RouteList);
        this.setParamSimple(map, prefix + "BasePath", this.BasePath);
        this.setParamSimple(map, prefix + "StripPath", this.StripPath);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ModelServiceId", this.ModelServiceId);
        this.setParamSimple(map, prefix + "ModelServiceName", this.ModelServiceName);
        this.setParamObj(map, prefix + "ModelServiceRoute.", this.ModelServiceRoute);
        this.setParamArrayObj(map, prefix + "MatchHeaders.", this.MatchHeaders);
        this.setParamSimple(map, prefix + "EnableCrossServiceFallback", this.EnableCrossServiceFallback);
        this.setParamObj(map, prefix + "CrossServiceFallbackConfig.", this.CrossServiceFallbackConfig);
        this.setParamSimple(map, prefix + "DescribeCloudNativeAPIGatewayLLMModelAPI", this.DescribeCloudNativeAPIGatewayLLMModelAPI);
        this.setParamObj(map, prefix + "TagFilter.", this.TagFilter);
        this.setParamObj(map, prefix + "LogConfig.", this.LogConfig);
        this.setParamObj(map, prefix + "LogDesensitizeConfig.", this.LogDesensitizeConfig);
        this.setParamObj(map, prefix + "ForwardDesensitizeConfig.", this.ForwardDesensitizeConfig);
        this.setParamObj(map, prefix + "MaxDocumentsConfig.", this.MaxDocumentsConfig);
        this.setParamObj(map, prefix + "SensitiveWordRoute.", this.SensitiveWordRoute);
        this.setParamArrayObj(map, prefix + "ConsumerGroupModelScopes.", this.ConsumerGroupModelScopes);
        this.setParamObj(map, prefix + "ConsumerInheritModelScope.", this.ConsumerInheritModelScope);
        this.setParamArrayObj(map, prefix + "ConsumerDirectModelScopes.", this.ConsumerDirectModelScopes);
        this.setParamArrayObj(map, prefix + "SecretKeyModelScopes.", this.SecretKeyModelScopes);
        this.setParamObj(map, prefix + "PriorityScheduleConfig.", this.PriorityScheduleConfig);
        this.setParamSimple(map, prefix + "PlaygroundAvailable", this.PlaygroundAvailable);
        this.setParamObj(map, prefix + "ModelNameRoute.", this.ModelNameRoute);
        this.setParamSimple(map, prefix + "StandardModelName", this.StandardModelName);

    }
}

