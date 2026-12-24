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

public class ModifyCloudNativeAPIGatewayLLMModelAPIRequest extends AbstractModel {

    /**
    * <p>Gateway ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>ModelAPI ID, which is a globally unique identifier.</p>
    */
    @SerializedName("ModelAPIId")
    @Expose
    private String ModelAPIId;

    /**
    * <p>Model API name, containing up to 60 characters.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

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
    * <p>List of associated ModelService IDs, 1 to 10 items. When modifying ModelService routes, you must pass in both non-empty ListModelServiceId and ModelServiceRoute, or omit both fields at the same time.</p>
    */
    @SerializedName("ListModelServiceId")
    @Expose
    private String [] ListModelServiceId;

    /**
    * <p>Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled. When modifying ModelService routes, you must pass in both ModelServiceRoute and non-empty ListModelServiceId, or omit both fields at the same time.</p>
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
    * <p>Full final state configuration for matching the model API by the top-level model field in the request body. To retain the current value, you must submit the complete object. Omission or null indicates clearing.</p>
    */
    @SerializedName("ModelNameRoute")
    @Expose
    private AIGWModelNameRoute ModelNameRoute;

    /**
    * <p>Whether to enable cross-service Fallback.</p>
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
    * <p>Log output configuration. Requires gateway version 3.9.4 or later.</p>
    */
    @SerializedName("LogConfig")
    @Expose
    private AIGWLogConfig LogConfig;

    /**
    * <p>Configuration for the maximum document count limit in the AI Gateway Rerank scenario.</p>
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
    * <p>Request priority configuration.</p>
    */
    @SerializedName("PriorityScheduleConfig")
    @Expose
    private AIGWPriorityScheduleConfig PriorityScheduleConfig;

    /**
    * <p>Top-level standard model name of a single-model API. If not passed, the original value is retained. Pass an empty string to clear it, or pass a non-empty string to set a new value. It can be set only in single-model scenarios. If a top-level standard model name is already configured, clear this field before switching to multi-model routing. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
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
     * Get <p>ModelAPI ID, which is a globally unique identifier.</p> 
     * @return ModelAPIId <p>ModelAPI ID, which is a globally unique identifier.</p>
     */
    public String getModelAPIId() {
        return this.ModelAPIId;
    }

    /**
     * Set <p>ModelAPI ID, which is a globally unique identifier.</p>
     * @param ModelAPIId <p>ModelAPI ID, which is a globally unique identifier.</p>
     */
    public void setModelAPIId(String ModelAPIId) {
        this.ModelAPIId = ModelAPIId;
    }

    /**
     * Get <p>Model API name, containing up to 60 characters.</p> 
     * @return Name <p>Model API name, containing up to 60 characters.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Model API name, containing up to 60 characters.</p>
     * @param Name <p>Model API name, containing up to 60 characters.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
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
     * Get <p>List of associated ModelService IDs, 1 to 10 items. When modifying ModelService routes, you must pass in both non-empty ListModelServiceId and ModelServiceRoute, or omit both fields at the same time.</p> 
     * @return ListModelServiceId <p>List of associated ModelService IDs, 1 to 10 items. When modifying ModelService routes, you must pass in both non-empty ListModelServiceId and ModelServiceRoute, or omit both fields at the same time.</p>
     */
    public String [] getListModelServiceId() {
        return this.ListModelServiceId;
    }

    /**
     * Set <p>List of associated ModelService IDs, 1 to 10 items. When modifying ModelService routes, you must pass in both non-empty ListModelServiceId and ModelServiceRoute, or omit both fields at the same time.</p>
     * @param ListModelServiceId <p>List of associated ModelService IDs, 1 to 10 items. When modifying ModelService routes, you must pass in both non-empty ListModelServiceId and ModelServiceRoute, or omit both fields at the same time.</p>
     */
    public void setListModelServiceId(String [] ListModelServiceId) {
        this.ListModelServiceId = ListModelServiceId;
    }

    /**
     * Get <p>Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled. When modifying ModelService routes, you must pass in both ModelServiceRoute and non-empty ListModelServiceId, or omit both fields at the same time.</p> 
     * @return ModelServiceRoute <p>Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled. When modifying ModelService routes, you must pass in both ModelServiceRoute and non-empty ListModelServiceId, or omit both fields at the same time.</p>
     */
    public CloudNativeAPIGatewayLLMModelServiceRoute getModelServiceRoute() {
        return this.ModelServiceRoute;
    }

    /**
     * Set <p>Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled. When modifying ModelService routes, you must pass in both ModelServiceRoute and non-empty ListModelServiceId, or omit both fields at the same time.</p>
     * @param ModelServiceRoute <p>Multi-model service routing policy. AUTO intelligent compression is controlled by AutoRouteConfig.CompressionEnabled. Route modification is a full replacement, and if this switch is not passed, intelligent compression is considered disabled. When modifying ModelService routes, you must pass in both ModelServiceRoute and non-empty ListModelServiceId, or omit both fields at the same time.</p>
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
     * Get <p>Full final state configuration for matching the model API by the top-level model field in the request body. To retain the current value, you must submit the complete object. Omission or null indicates clearing.</p> 
     * @return ModelNameRoute <p>Full final state configuration for matching the model API by the top-level model field in the request body. To retain the current value, you must submit the complete object. Omission or null indicates clearing.</p>
     */
    public AIGWModelNameRoute getModelNameRoute() {
        return this.ModelNameRoute;
    }

    /**
     * Set <p>Full final state configuration for matching the model API by the top-level model field in the request body. To retain the current value, you must submit the complete object. Omission or null indicates clearing.</p>
     * @param ModelNameRoute <p>Full final state configuration for matching the model API by the top-level model field in the request body. To retain the current value, you must submit the complete object. Omission or null indicates clearing.</p>
     */
    public void setModelNameRoute(AIGWModelNameRoute ModelNameRoute) {
        this.ModelNameRoute = ModelNameRoute;
    }

    /**
     * Get <p>Whether to enable cross-service Fallback.</p> 
     * @return EnableCrossServiceFallback <p>Whether to enable cross-service Fallback.</p>
     */
    public Boolean getEnableCrossServiceFallback() {
        return this.EnableCrossServiceFallback;
    }

    /**
     * Set <p>Whether to enable cross-service Fallback.</p>
     * @param EnableCrossServiceFallback <p>Whether to enable cross-service Fallback.</p>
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
     * Get <p>Log output configuration. Requires gateway version 3.9.4 or later.</p> 
     * @return LogConfig <p>Log output configuration. Requires gateway version 3.9.4 or later.</p>
     */
    public AIGWLogConfig getLogConfig() {
        return this.LogConfig;
    }

    /**
     * Set <p>Log output configuration. Requires gateway version 3.9.4 or later.</p>
     * @param LogConfig <p>Log output configuration. Requires gateway version 3.9.4 or later.</p>
     */
    public void setLogConfig(AIGWLogConfig LogConfig) {
        this.LogConfig = LogConfig;
    }

    /**
     * Get <p>Configuration for the maximum document count limit in the AI Gateway Rerank scenario.</p> 
     * @return MaxDocumentsConfig <p>Configuration for the maximum document count limit in the AI Gateway Rerank scenario.</p>
     */
    public AIGWRerankMaxDocumentsConfig getMaxDocumentsConfig() {
        return this.MaxDocumentsConfig;
    }

    /**
     * Set <p>Configuration for the maximum document count limit in the AI Gateway Rerank scenario.</p>
     * @param MaxDocumentsConfig <p>Configuration for the maximum document count limit in the AI Gateway Rerank scenario.</p>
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
     * Get <p>Top-level standard model name of a single-model API. If not passed, the original value is retained. Pass an empty string to clear it, or pass a non-empty string to set a new value. It can be set only in single-model scenarios. If a top-level standard model name is already configured, clear this field before switching to multi-model routing. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p> 
     * @return StandardModelName <p>Top-level standard model name of a single-model API. If not passed, the original value is retained. Pass an empty string to clear it, or pass a non-empty string to set a new value. It can be set only in single-model scenarios. If a top-level standard model name is already configured, clear this field before switching to multi-model routing. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public String getStandardModelName() {
        return this.StandardModelName;
    }

    /**
     * Set <p>Top-level standard model name of a single-model API. If not passed, the original value is retained. Pass an empty string to clear it, or pass a non-empty string to set a new value. It can be set only in single-model scenarios. If a top-level standard model name is already configured, clear this field before switching to multi-model routing. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     * @param StandardModelName <p>Top-level standard model name of a single-model API. If not passed, the original value is retained. Pass an empty string to clear it, or pass a non-empty string to set a new value. It can be set only in single-model scenarios. If a top-level standard model name is already configured, clear this field before switching to multi-model routing. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public void setStandardModelName(String StandardModelName) {
        this.StandardModelName = StandardModelName;
    }

    public ModifyCloudNativeAPIGatewayLLMModelAPIRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewayLLMModelAPIRequest(ModifyCloudNativeAPIGatewayLLMModelAPIRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ModelAPIId != null) {
            this.ModelAPIId = new String(source.ModelAPIId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.BasePath != null) {
            this.BasePath = new String(source.BasePath);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ListModelServiceId != null) {
            this.ListModelServiceId = new String[source.ListModelServiceId.length];
            for (int i = 0; i < source.ListModelServiceId.length; i++) {
                this.ListModelServiceId[i] = new String(source.ListModelServiceId[i]);
            }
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
        if (source.ModelNameRoute != null) {
            this.ModelNameRoute = new AIGWModelNameRoute(source.ModelNameRoute);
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
        if (source.StandardModelName != null) {
            this.StandardModelName = new String(source.StandardModelName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ModelAPIId", this.ModelAPIId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "BasePath", this.BasePath);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArraySimple(map, prefix + "ListModelServiceId.", this.ListModelServiceId);
        this.setParamObj(map, prefix + "ModelServiceRoute.", this.ModelServiceRoute);
        this.setParamArrayObj(map, prefix + "MatchHeaders.", this.MatchHeaders);
        this.setParamObj(map, prefix + "ModelNameRoute.", this.ModelNameRoute);
        this.setParamSimple(map, prefix + "EnableCrossServiceFallback", this.EnableCrossServiceFallback);
        this.setParamObj(map, prefix + "CrossServiceFallbackConfig.", this.CrossServiceFallbackConfig);
        this.setParamObj(map, prefix + "TagFilter.", this.TagFilter);
        this.setParamObj(map, prefix + "LogConfig.", this.LogConfig);
        this.setParamObj(map, prefix + "MaxDocumentsConfig.", this.MaxDocumentsConfig);
        this.setParamObj(map, prefix + "SensitiveWordRoute.", this.SensitiveWordRoute);
        this.setParamObj(map, prefix + "PriorityScheduleConfig.", this.PriorityScheduleConfig);
        this.setParamSimple(map, prefix + "StandardModelName", this.StandardModelName);

    }
}

