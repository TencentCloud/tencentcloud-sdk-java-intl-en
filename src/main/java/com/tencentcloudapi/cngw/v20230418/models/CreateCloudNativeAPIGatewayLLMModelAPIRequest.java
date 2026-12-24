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

public class CreateCloudNativeAPIGatewayLLMModelAPIRequest extends AbstractModel {

    /**
    * <p>Gateway ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Model API name, containing up to 60 characters. It must be unique within the same gateway.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Business scenario.</p><p>Valid values:</p><ul><li>Chat: Chat</li><li>Image: Image (requires gateway version 3.9.3 or later)</li></ul>
    */
    @SerializedName("SceneType")
    @Expose
    private String SceneType;

    /**
    * <p>Request protocol (lowercase). Currently, only the following is supported:</p><ul><li>openai</li></ul>
    */
    @SerializedName("RequestProtocol")
    @Expose
    private String RequestProtocol;

    /**
    * <p>List of associated ModelService IDs, 1 to 10 items.</p><p>Note: The field name is recommended to be changed to ModelServiceIds, and is currently retained for compatibility.</p>
    */
    @SerializedName("ListModelServiceId")
    @Expose
    private String [] ListModelServiceId;

    /**
    * <p>Route list, containing at least 1 route. Each route includes Kong route attributes such as Methods, Paths, and Hosts.</p>
    */
    @SerializedName("RouteList")
    @Expose
    private DefaultKongRoute [] RouteList;

    /**
    * <p>Unified prefix path (optional). For example, /v1/openai.</p>
    */
    @SerializedName("BasePath")
    @Expose
    private String BasePath;

    /**
    * <p>Model API description, containing up to 200 characters.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled.
    */
    @SerializedName("ModelServiceRoute")
    @Expose
    private CloudNativeAPIGatewayLLMModelServiceRoute ModelServiceRoute;

    /**
    * <p>Header route matching rule. Currently, only Operator=exact is supported.</p>
    */
    @SerializedName("MatchHeaders")
    @Expose
    private AIGWKVMatch [] MatchHeaders;

    /**
    * <p>Whether to enable cross-service Fallback. If enabled, CrossServiceFallbackConfig is required.</p>
    */
    @SerializedName("EnableCrossServiceFallback")
    @Expose
    private Boolean EnableCrossServiceFallback;

    /**
    * <p>Cross-service Fallback configuration. Required when EnableCrossServiceFallback=true.</p>
    */
    @SerializedName("CrossServiceFallbackConfig")
    @Expose
    private AIGWCrossServiceFallbackConfig CrossServiceFallbackConfig;

    /**
    * <p>Tag filtering policy. Requires gateway version 3.9.4 or later.</p>
    */
    @SerializedName("TagFilter")
    @Expose
    private AIGWTagFilter TagFilter;

    /**
    * <p>Log output configuration (request/response payloads are written to LLM Log). Requires gateway version 3.9.4 or later.</p>
    */
    @SerializedName("LogConfig")
    @Expose
    private AIGWLogConfig LogConfig;

    /**
    * <p>Advanced configuration for the maximum document count in the Rerank scenario.</p>
    */
    @SerializedName("MaxDocumentsConfig")
    @Expose
    private AIGWRerankMaxDocumentsConfig MaxDocumentsConfig;

    /**
    * Sensitive information routing configuration. PolicyIds can select up to 10 unique content security policies that are enabled and whose effective scope covers this model API.
    */
    @SerializedName("SensitiveWordRoute")
    @Expose
    private AIGWSensitiveWordRoute SensitiveWordRoute;

    /**
    * <p>Request priority scheduling configuration.</p>
    */
    @SerializedName("PriorityScheduleConfig")
    @Expose
    private AIGWPriorityScheduleConfig PriorityScheduleConfig;

    /**
    * <p>Entry routing configuration for selecting a model API based on the top-level model field in the request body. Passing an object enables this feature, and ModelNames must be a non-empty list. If not passed, this feature is disabled. It is used only for supported POST routes in the Chat scenario: /v1/chat/completions and /v1/responses of the openai protocol, or /v1/messages of the anthropic protocol. For public cloud, gateway version 3.9.8 or later is required. For TCS, version 3.9.6 or later is required.</p>
    */
    @SerializedName("ModelNameRoute")
    @Expose
    private AIGWModelNameRoute ModelNameRoute;

    /**
    * <p>Top-level standard model name of a single-model API. It can be set only when ListModelServiceId contains one model service and ModelServiceRoute is not configured. In multi-model scenarios, configure it in the corresponding route or fallback entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
    */
    @SerializedName("StandardModelName")
    @Expose
    private String StandardModelName;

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
     * Get <p>Model API name, containing up to 60 characters. It must be unique within the same gateway.</p> 
     * @return Name <p>Model API name, containing up to 60 characters. It must be unique within the same gateway.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Model API name, containing up to 60 characters. It must be unique within the same gateway.</p>
     * @param Name <p>Model API name, containing up to 60 characters. It must be unique within the same gateway.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Business scenario.</p><p>Valid values:</p><ul><li>Chat: Chat</li><li>Image: Image (requires gateway version 3.9.3 or later)</li></ul> 
     * @return SceneType <p>Business scenario.</p><p>Valid values:</p><ul><li>Chat: Chat</li><li>Image: Image (requires gateway version 3.9.3 or later)</li></ul>
     */
    public String getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>Business scenario.</p><p>Valid values:</p><ul><li>Chat: Chat</li><li>Image: Image (requires gateway version 3.9.3 or later)</li></ul>
     * @param SceneType <p>Business scenario.</p><p>Valid values:</p><ul><li>Chat: Chat</li><li>Image: Image (requires gateway version 3.9.3 or later)</li></ul>
     */
    public void setSceneType(String SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get <p>Request protocol (lowercase). Currently, only the following is supported:</p><ul><li>openai</li></ul> 
     * @return RequestProtocol <p>Request protocol (lowercase). Currently, only the following is supported:</p><ul><li>openai</li></ul>
     */
    public String getRequestProtocol() {
        return this.RequestProtocol;
    }

    /**
     * Set <p>Request protocol (lowercase). Currently, only the following is supported:</p><ul><li>openai</li></ul>
     * @param RequestProtocol <p>Request protocol (lowercase). Currently, only the following is supported:</p><ul><li>openai</li></ul>
     */
    public void setRequestProtocol(String RequestProtocol) {
        this.RequestProtocol = RequestProtocol;
    }

    /**
     * Get <p>List of associated ModelService IDs, 1 to 10 items.</p><p>Note: The field name is recommended to be changed to ModelServiceIds, and is currently retained for compatibility.</p> 
     * @return ListModelServiceId <p>List of associated ModelService IDs, 1 to 10 items.</p><p>Note: The field name is recommended to be changed to ModelServiceIds, and is currently retained for compatibility.</p>
     */
    public String [] getListModelServiceId() {
        return this.ListModelServiceId;
    }

    /**
     * Set <p>List of associated ModelService IDs, 1 to 10 items.</p><p>Note: The field name is recommended to be changed to ModelServiceIds, and is currently retained for compatibility.</p>
     * @param ListModelServiceId <p>List of associated ModelService IDs, 1 to 10 items.</p><p>Note: The field name is recommended to be changed to ModelServiceIds, and is currently retained for compatibility.</p>
     */
    public void setListModelServiceId(String [] ListModelServiceId) {
        this.ListModelServiceId = ListModelServiceId;
    }

    /**
     * Get <p>Route list, containing at least 1 route. Each route includes Kong route attributes such as Methods, Paths, and Hosts.</p> 
     * @return RouteList <p>Route list, containing at least 1 route. Each route includes Kong route attributes such as Methods, Paths, and Hosts.</p>
     */
    public DefaultKongRoute [] getRouteList() {
        return this.RouteList;
    }

    /**
     * Set <p>Route list, containing at least 1 route. Each route includes Kong route attributes such as Methods, Paths, and Hosts.</p>
     * @param RouteList <p>Route list, containing at least 1 route. Each route includes Kong route attributes such as Methods, Paths, and Hosts.</p>
     */
    public void setRouteList(DefaultKongRoute [] RouteList) {
        this.RouteList = RouteList;
    }

    /**
     * Get <p>Unified prefix path (optional). For example, /v1/openai.</p> 
     * @return BasePath <p>Unified prefix path (optional). For example, /v1/openai.</p>
     */
    public String getBasePath() {
        return this.BasePath;
    }

    /**
     * Set <p>Unified prefix path (optional). For example, /v1/openai.</p>
     * @param BasePath <p>Unified prefix path (optional). For example, /v1/openai.</p>
     */
    public void setBasePath(String BasePath) {
        this.BasePath = BasePath;
    }

    /**
     * Get <p>Model API description, containing up to 200 characters.</p> 
     * @return Description <p>Model API description, containing up to 200 characters.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Model API description, containing up to 200 characters.</p>
     * @param Description <p>Model API description, containing up to 200 characters.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled. 
     * @return ModelServiceRoute Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled.
     */
    public CloudNativeAPIGatewayLLMModelServiceRoute getModelServiceRoute() {
        return this.ModelServiceRoute;
    }

    /**
     * Set Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled.
     * @param ModelServiceRoute Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled.
     */
    public void setModelServiceRoute(CloudNativeAPIGatewayLLMModelServiceRoute ModelServiceRoute) {
        this.ModelServiceRoute = ModelServiceRoute;
    }

    /**
     * Get <p>Header route matching rule. Currently, only Operator=exact is supported.</p> 
     * @return MatchHeaders <p>Header route matching rule. Currently, only Operator=exact is supported.</p>
     */
    public AIGWKVMatch [] getMatchHeaders() {
        return this.MatchHeaders;
    }

    /**
     * Set <p>Header route matching rule. Currently, only Operator=exact is supported.</p>
     * @param MatchHeaders <p>Header route matching rule. Currently, only Operator=exact is supported.</p>
     */
    public void setMatchHeaders(AIGWKVMatch [] MatchHeaders) {
        this.MatchHeaders = MatchHeaders;
    }

    /**
     * Get <p>Whether to enable cross-service Fallback. If enabled, CrossServiceFallbackConfig is required.</p> 
     * @return EnableCrossServiceFallback <p>Whether to enable cross-service Fallback. If enabled, CrossServiceFallbackConfig is required.</p>
     */
    public Boolean getEnableCrossServiceFallback() {
        return this.EnableCrossServiceFallback;
    }

    /**
     * Set <p>Whether to enable cross-service Fallback. If enabled, CrossServiceFallbackConfig is required.</p>
     * @param EnableCrossServiceFallback <p>Whether to enable cross-service Fallback. If enabled, CrossServiceFallbackConfig is required.</p>
     */
    public void setEnableCrossServiceFallback(Boolean EnableCrossServiceFallback) {
        this.EnableCrossServiceFallback = EnableCrossServiceFallback;
    }

    /**
     * Get <p>Cross-service Fallback configuration. Required when EnableCrossServiceFallback=true.</p> 
     * @return CrossServiceFallbackConfig <p>Cross-service Fallback configuration. Required when EnableCrossServiceFallback=true.</p>
     */
    public AIGWCrossServiceFallbackConfig getCrossServiceFallbackConfig() {
        return this.CrossServiceFallbackConfig;
    }

    /**
     * Set <p>Cross-service Fallback configuration. Required when EnableCrossServiceFallback=true.</p>
     * @param CrossServiceFallbackConfig <p>Cross-service Fallback configuration. Required when EnableCrossServiceFallback=true.</p>
     */
    public void setCrossServiceFallbackConfig(AIGWCrossServiceFallbackConfig CrossServiceFallbackConfig) {
        this.CrossServiceFallbackConfig = CrossServiceFallbackConfig;
    }

    /**
     * Get <p>Tag filtering policy. Requires gateway version 3.9.4 or later.</p> 
     * @return TagFilter <p>Tag filtering policy. Requires gateway version 3.9.4 or later.</p>
     */
    public AIGWTagFilter getTagFilter() {
        return this.TagFilter;
    }

    /**
     * Set <p>Tag filtering policy. Requires gateway version 3.9.4 or later.</p>
     * @param TagFilter <p>Tag filtering policy. Requires gateway version 3.9.4 or later.</p>
     */
    public void setTagFilter(AIGWTagFilter TagFilter) {
        this.TagFilter = TagFilter;
    }

    /**
     * Get <p>Log output configuration (request/response payloads are written to LLM Log). Requires gateway version 3.9.4 or later.</p> 
     * @return LogConfig <p>Log output configuration (request/response payloads are written to LLM Log). Requires gateway version 3.9.4 or later.</p>
     */
    public AIGWLogConfig getLogConfig() {
        return this.LogConfig;
    }

    /**
     * Set <p>Log output configuration (request/response payloads are written to LLM Log). Requires gateway version 3.9.4 or later.</p>
     * @param LogConfig <p>Log output configuration (request/response payloads are written to LLM Log). Requires gateway version 3.9.4 or later.</p>
     */
    public void setLogConfig(AIGWLogConfig LogConfig) {
        this.LogConfig = LogConfig;
    }

    /**
     * Get <p>Advanced configuration for the maximum document count in the Rerank scenario.</p> 
     * @return MaxDocumentsConfig <p>Advanced configuration for the maximum document count in the Rerank scenario.</p>
     */
    public AIGWRerankMaxDocumentsConfig getMaxDocumentsConfig() {
        return this.MaxDocumentsConfig;
    }

    /**
     * Set <p>Advanced configuration for the maximum document count in the Rerank scenario.</p>
     * @param MaxDocumentsConfig <p>Advanced configuration for the maximum document count in the Rerank scenario.</p>
     */
    public void setMaxDocumentsConfig(AIGWRerankMaxDocumentsConfig MaxDocumentsConfig) {
        this.MaxDocumentsConfig = MaxDocumentsConfig;
    }

    /**
     * Get Sensitive information routing configuration. PolicyIds can select up to 10 unique content security policies that are enabled and whose effective scope covers this model API. 
     * @return SensitiveWordRoute Sensitive information routing configuration. PolicyIds can select up to 10 unique content security policies that are enabled and whose effective scope covers this model API.
     */
    public AIGWSensitiveWordRoute getSensitiveWordRoute() {
        return this.SensitiveWordRoute;
    }

    /**
     * Set Sensitive information routing configuration. PolicyIds can select up to 10 unique content security policies that are enabled and whose effective scope covers this model API.
     * @param SensitiveWordRoute Sensitive information routing configuration. PolicyIds can select up to 10 unique content security policies that are enabled and whose effective scope covers this model API.
     */
    public void setSensitiveWordRoute(AIGWSensitiveWordRoute SensitiveWordRoute) {
        this.SensitiveWordRoute = SensitiveWordRoute;
    }

    /**
     * Get <p>Request priority scheduling configuration.</p> 
     * @return PriorityScheduleConfig <p>Request priority scheduling configuration.</p>
     */
    public AIGWPriorityScheduleConfig getPriorityScheduleConfig() {
        return this.PriorityScheduleConfig;
    }

    /**
     * Set <p>Request priority scheduling configuration.</p>
     * @param PriorityScheduleConfig <p>Request priority scheduling configuration.</p>
     */
    public void setPriorityScheduleConfig(AIGWPriorityScheduleConfig PriorityScheduleConfig) {
        this.PriorityScheduleConfig = PriorityScheduleConfig;
    }

    /**
     * Get <p>Entry routing configuration for selecting a model API based on the top-level model field in the request body. Passing an object enables this feature, and ModelNames must be a non-empty list. If not passed, this feature is disabled. It is used only for supported POST routes in the Chat scenario: /v1/chat/completions and /v1/responses of the openai protocol, or /v1/messages of the anthropic protocol. For public cloud, gateway version 3.9.8 or later is required. For TCS, version 3.9.6 or later is required.</p> 
     * @return ModelNameRoute <p>Entry routing configuration for selecting a model API based on the top-level model field in the request body. Passing an object enables this feature, and ModelNames must be a non-empty list. If not passed, this feature is disabled. It is used only for supported POST routes in the Chat scenario: /v1/chat/completions and /v1/responses of the openai protocol, or /v1/messages of the anthropic protocol. For public cloud, gateway version 3.9.8 or later is required. For TCS, version 3.9.6 or later is required.</p>
     */
    public AIGWModelNameRoute getModelNameRoute() {
        return this.ModelNameRoute;
    }

    /**
     * Set <p>Entry routing configuration for selecting a model API based on the top-level model field in the request body. Passing an object enables this feature, and ModelNames must be a non-empty list. If not passed, this feature is disabled. It is used only for supported POST routes in the Chat scenario: /v1/chat/completions and /v1/responses of the openai protocol, or /v1/messages of the anthropic protocol. For public cloud, gateway version 3.9.8 or later is required. For TCS, version 3.9.6 or later is required.</p>
     * @param ModelNameRoute <p>Entry routing configuration for selecting a model API based on the top-level model field in the request body. Passing an object enables this feature, and ModelNames must be a non-empty list. If not passed, this feature is disabled. It is used only for supported POST routes in the Chat scenario: /v1/chat/completions and /v1/responses of the openai protocol, or /v1/messages of the anthropic protocol. For public cloud, gateway version 3.9.8 or later is required. For TCS, version 3.9.6 or later is required.</p>
     */
    public void setModelNameRoute(AIGWModelNameRoute ModelNameRoute) {
        this.ModelNameRoute = ModelNameRoute;
    }

    /**
     * Get <p>Top-level standard model name of a single-model API. It can be set only when ListModelServiceId contains one model service and ModelServiceRoute is not configured. In multi-model scenarios, configure it in the corresponding route or fallback entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p> 
     * @return StandardModelName <p>Top-level standard model name of a single-model API. It can be set only when ListModelServiceId contains one model service and ModelServiceRoute is not configured. In multi-model scenarios, configure it in the corresponding route or fallback entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public String getStandardModelName() {
        return this.StandardModelName;
    }

    /**
     * Set <p>Top-level standard model name of a single-model API. It can be set only when ListModelServiceId contains one model service and ModelServiceRoute is not configured. In multi-model scenarios, configure it in the corresponding route or fallback entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     * @param StandardModelName <p>Top-level standard model name of a single-model API. It can be set only when ListModelServiceId contains one model service and ModelServiceRoute is not configured. In multi-model scenarios, configure it in the corresponding route or fallback entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public void setStandardModelName(String StandardModelName) {
        this.StandardModelName = StandardModelName;
    }

    public CreateCloudNativeAPIGatewayLLMModelAPIRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayLLMModelAPIRequest(CreateCloudNativeAPIGatewayLLMModelAPIRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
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
        if (source.ListModelServiceId != null) {
            this.ListModelServiceId = new String[source.ListModelServiceId.length];
            for (int i = 0; i < source.ListModelServiceId.length; i++) {
                this.ListModelServiceId[i] = new String(source.ListModelServiceId[i]);
            }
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
        if (source.Description != null) {
            this.Description = new String(source.Description);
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
        if (source.TagFilter != null) {
            this.TagFilter = new AIGWTagFilter(source.TagFilter);
        }
        if (source.LogConfig != null) {
            this.LogConfig = new AIGWLogConfig(source.LogConfig);
        }
        if (source.MaxDocumentsConfig != null) {
            this.MaxDocumentsConfig = new AIGWRerankMaxDocumentsConfig(source.MaxDocumentsConfig);
        }
        if (source.SensitiveWordRoute != null) {
            this.SensitiveWordRoute = new AIGWSensitiveWordRoute(source.SensitiveWordRoute);
        }
        if (source.PriorityScheduleConfig != null) {
            this.PriorityScheduleConfig = new AIGWPriorityScheduleConfig(source.PriorityScheduleConfig);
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
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamSimple(map, prefix + "RequestProtocol", this.RequestProtocol);
        this.setParamArraySimple(map, prefix + "ListModelServiceId.", this.ListModelServiceId);
        this.setParamArrayObj(map, prefix + "RouteList.", this.RouteList);
        this.setParamSimple(map, prefix + "BasePath", this.BasePath);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamObj(map, prefix + "ModelServiceRoute.", this.ModelServiceRoute);
        this.setParamArrayObj(map, prefix + "MatchHeaders.", this.MatchHeaders);
        this.setParamSimple(map, prefix + "EnableCrossServiceFallback", this.EnableCrossServiceFallback);
        this.setParamObj(map, prefix + "CrossServiceFallbackConfig.", this.CrossServiceFallbackConfig);
        this.setParamObj(map, prefix + "TagFilter.", this.TagFilter);
        this.setParamObj(map, prefix + "LogConfig.", this.LogConfig);
        this.setParamObj(map, prefix + "MaxDocumentsConfig.", this.MaxDocumentsConfig);
        this.setParamObj(map, prefix + "SensitiveWordRoute.", this.SensitiveWordRoute);
        this.setParamObj(map, prefix + "PriorityScheduleConfig.", this.PriorityScheduleConfig);
        this.setParamObj(map, prefix + "ModelNameRoute.", this.ModelNameRoute);
        this.setParamSimple(map, prefix + "StandardModelName", this.StandardModelName);

    }
}

