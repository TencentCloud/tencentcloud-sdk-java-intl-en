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

public class CloudNativeAPIGatewayLLMModelServiceRoute extends AbstractModel {

    /**
    * <p>Effective routing policy. The array must contain exactly one item. Top-level supports Weighted, ModelName, IntentRoute, LatencyPriority, TokenLengthRoute, CacheAwareRoute, and Auto. Secondary targets of TokenLengthRoute support ModelService, Weighted, and LatencyPriority. If Auto is selected, AutoRouteConfig must be filled in, and the gateway version must be 3.9.9 or later and support intelligent routing. When AUTO intelligent compression is enabled, the scenario must be text generation (Chat).</p>
    */
    @SerializedName("SelectedTypes")
    @Expose
    private String [] SelectedTypes;

    /**
    * <p>Weighted routing configuration, up to 10 entries.</p>
    */
    @SerializedName("WeightedConfig")
    @Expose
    private CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] WeightedConfig;

    /**
    * <p>Model name routing configuration, up to 10 entries.</p>
    */
    @SerializedName("ModelNameConfig")
    @Expose
    private CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] ModelNameConfig;

    /**
    * <p>Intent recognition.</p>
    */
    @SerializedName("IntentRouteConfig")
    @Expose
    private AIGWIntentRoute IntentRouteConfig;

    /**
    * <p>Delayed routing.</p>
    */
    @SerializedName("LatencyPriorityConfig")
    @Expose
    private AIGWLatencyPriorityConfig LatencyPriorityConfig;

    /**
    * <p>Prefix cache-aware routing.</p>
    */
    @SerializedName("CacheAwareRouteConfig")
    @Expose
    private AIGWCacheAwareRouteConfig CacheAwareRouteConfig;

    /**
    * <p>token length route.</p>
    */
    @SerializedName("TokenLengthRouteConfig")
    @Expose
    private AIGWTokenLengthRoute TokenLengthRouteConfig;

    /**
    * <p>Route session affinity configuration.</p>
    */
    @SerializedName("RouteSessionAffinityConfig")
    @Expose
    private AIGWRouteSessionAffinityConfig RouteSessionAffinityConfig;

    /**
    * <p>AUTO intelligent routing configuration. Required when SelectedTypes is Auto.</p>
    */
    @SerializedName("AutoRouteConfig")
    @Expose
    private AIGWAutoRouteConfig AutoRouteConfig;

    /**
    * <p>Whether model name matching is case-insensitive. When enabled, the request model name is compared with the MatchModelName rule without case sensitivity during ModelName routing. This is supported only when the gateway version &gt;= 3.9.9. For earlier versions, this field is returned as null.</p>
    */
    @SerializedName("CaseInsensitive")
    @Expose
    private Boolean CaseInsensitive;

    /**
     * Get <p>Effective routing policy. The array must contain exactly one item. Top-level supports Weighted, ModelName, IntentRoute, LatencyPriority, TokenLengthRoute, CacheAwareRoute, and Auto. Secondary targets of TokenLengthRoute support ModelService, Weighted, and LatencyPriority. If Auto is selected, AutoRouteConfig must be filled in, and the gateway version must be 3.9.9 or later and support intelligent routing. When AUTO intelligent compression is enabled, the scenario must be text generation (Chat).</p> 
     * @return SelectedTypes <p>Effective routing policy. The array must contain exactly one item. Top-level supports Weighted, ModelName, IntentRoute, LatencyPriority, TokenLengthRoute, CacheAwareRoute, and Auto. Secondary targets of TokenLengthRoute support ModelService, Weighted, and LatencyPriority. If Auto is selected, AutoRouteConfig must be filled in, and the gateway version must be 3.9.9 or later and support intelligent routing. When AUTO intelligent compression is enabled, the scenario must be text generation (Chat).</p>
     */
    public String [] getSelectedTypes() {
        return this.SelectedTypes;
    }

    /**
     * Set <p>Effective routing policy. The array must contain exactly one item. Top-level supports Weighted, ModelName, IntentRoute, LatencyPriority, TokenLengthRoute, CacheAwareRoute, and Auto. Secondary targets of TokenLengthRoute support ModelService, Weighted, and LatencyPriority. If Auto is selected, AutoRouteConfig must be filled in, and the gateway version must be 3.9.9 or later and support intelligent routing. When AUTO intelligent compression is enabled, the scenario must be text generation (Chat).</p>
     * @param SelectedTypes <p>Effective routing policy. The array must contain exactly one item. Top-level supports Weighted, ModelName, IntentRoute, LatencyPriority, TokenLengthRoute, CacheAwareRoute, and Auto. Secondary targets of TokenLengthRoute support ModelService, Weighted, and LatencyPriority. If Auto is selected, AutoRouteConfig must be filled in, and the gateway version must be 3.9.9 or later and support intelligent routing. When AUTO intelligent compression is enabled, the scenario must be text generation (Chat).</p>
     */
    public void setSelectedTypes(String [] SelectedTypes) {
        this.SelectedTypes = SelectedTypes;
    }

    /**
     * Get <p>Weighted routing configuration, up to 10 entries.</p> 
     * @return WeightedConfig <p>Weighted routing configuration, up to 10 entries.</p>
     */
    public CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] getWeightedConfig() {
        return this.WeightedConfig;
    }

    /**
     * Set <p>Weighted routing configuration, up to 10 entries.</p>
     * @param WeightedConfig <p>Weighted routing configuration, up to 10 entries.</p>
     */
    public void setWeightedConfig(CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] WeightedConfig) {
        this.WeightedConfig = WeightedConfig;
    }

    /**
     * Get <p>Model name routing configuration, up to 10 entries.</p> 
     * @return ModelNameConfig <p>Model name routing configuration, up to 10 entries.</p>
     */
    public CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] getModelNameConfig() {
        return this.ModelNameConfig;
    }

    /**
     * Set <p>Model name routing configuration, up to 10 entries.</p>
     * @param ModelNameConfig <p>Model name routing configuration, up to 10 entries.</p>
     */
    public void setModelNameConfig(CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] ModelNameConfig) {
        this.ModelNameConfig = ModelNameConfig;
    }

    /**
     * Get <p>Intent recognition.</p> 
     * @return IntentRouteConfig <p>Intent recognition.</p>
     */
    public AIGWIntentRoute getIntentRouteConfig() {
        return this.IntentRouteConfig;
    }

    /**
     * Set <p>Intent recognition.</p>
     * @param IntentRouteConfig <p>Intent recognition.</p>
     */
    public void setIntentRouteConfig(AIGWIntentRoute IntentRouteConfig) {
        this.IntentRouteConfig = IntentRouteConfig;
    }

    /**
     * Get <p>Delayed routing.</p> 
     * @return LatencyPriorityConfig <p>Delayed routing.</p>
     */
    public AIGWLatencyPriorityConfig getLatencyPriorityConfig() {
        return this.LatencyPriorityConfig;
    }

    /**
     * Set <p>Delayed routing.</p>
     * @param LatencyPriorityConfig <p>Delayed routing.</p>
     */
    public void setLatencyPriorityConfig(AIGWLatencyPriorityConfig LatencyPriorityConfig) {
        this.LatencyPriorityConfig = LatencyPriorityConfig;
    }

    /**
     * Get <p>Prefix cache-aware routing.</p> 
     * @return CacheAwareRouteConfig <p>Prefix cache-aware routing.</p>
     */
    public AIGWCacheAwareRouteConfig getCacheAwareRouteConfig() {
        return this.CacheAwareRouteConfig;
    }

    /**
     * Set <p>Prefix cache-aware routing.</p>
     * @param CacheAwareRouteConfig <p>Prefix cache-aware routing.</p>
     */
    public void setCacheAwareRouteConfig(AIGWCacheAwareRouteConfig CacheAwareRouteConfig) {
        this.CacheAwareRouteConfig = CacheAwareRouteConfig;
    }

    /**
     * Get <p>token length route.</p> 
     * @return TokenLengthRouteConfig <p>token length route.</p>
     */
    public AIGWTokenLengthRoute getTokenLengthRouteConfig() {
        return this.TokenLengthRouteConfig;
    }

    /**
     * Set <p>token length route.</p>
     * @param TokenLengthRouteConfig <p>token length route.</p>
     */
    public void setTokenLengthRouteConfig(AIGWTokenLengthRoute TokenLengthRouteConfig) {
        this.TokenLengthRouteConfig = TokenLengthRouteConfig;
    }

    /**
     * Get <p>Route session affinity configuration.</p> 
     * @return RouteSessionAffinityConfig <p>Route session affinity configuration.</p>
     */
    public AIGWRouteSessionAffinityConfig getRouteSessionAffinityConfig() {
        return this.RouteSessionAffinityConfig;
    }

    /**
     * Set <p>Route session affinity configuration.</p>
     * @param RouteSessionAffinityConfig <p>Route session affinity configuration.</p>
     */
    public void setRouteSessionAffinityConfig(AIGWRouteSessionAffinityConfig RouteSessionAffinityConfig) {
        this.RouteSessionAffinityConfig = RouteSessionAffinityConfig;
    }

    /**
     * Get <p>AUTO intelligent routing configuration. Required when SelectedTypes is Auto.</p> 
     * @return AutoRouteConfig <p>AUTO intelligent routing configuration. Required when SelectedTypes is Auto.</p>
     */
    public AIGWAutoRouteConfig getAutoRouteConfig() {
        return this.AutoRouteConfig;
    }

    /**
     * Set <p>AUTO intelligent routing configuration. Required when SelectedTypes is Auto.</p>
     * @param AutoRouteConfig <p>AUTO intelligent routing configuration. Required when SelectedTypes is Auto.</p>
     */
    public void setAutoRouteConfig(AIGWAutoRouteConfig AutoRouteConfig) {
        this.AutoRouteConfig = AutoRouteConfig;
    }

    /**
     * Get <p>Whether model name matching is case-insensitive. When enabled, the request model name is compared with the MatchModelName rule without case sensitivity during ModelName routing. This is supported only when the gateway version &gt;= 3.9.9. For earlier versions, this field is returned as null.</p> 
     * @return CaseInsensitive <p>Whether model name matching is case-insensitive. When enabled, the request model name is compared with the MatchModelName rule without case sensitivity during ModelName routing. This is supported only when the gateway version &gt;= 3.9.9. For earlier versions, this field is returned as null.</p>
     */
    public Boolean getCaseInsensitive() {
        return this.CaseInsensitive;
    }

    /**
     * Set <p>Whether model name matching is case-insensitive. When enabled, the request model name is compared with the MatchModelName rule without case sensitivity during ModelName routing. This is supported only when the gateway version &gt;= 3.9.9. For earlier versions, this field is returned as null.</p>
     * @param CaseInsensitive <p>Whether model name matching is case-insensitive. When enabled, the request model name is compared with the MatchModelName rule without case sensitivity during ModelName routing. This is supported only when the gateway version &gt;= 3.9.9. For earlier versions, this field is returned as null.</p>
     */
    public void setCaseInsensitive(Boolean CaseInsensitive) {
        this.CaseInsensitive = CaseInsensitive;
    }

    public CloudNativeAPIGatewayLLMModelServiceRoute() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudNativeAPIGatewayLLMModelServiceRoute(CloudNativeAPIGatewayLLMModelServiceRoute source) {
        if (source.SelectedTypes != null) {
            this.SelectedTypes = new String[source.SelectedTypes.length];
            for (int i = 0; i < source.SelectedTypes.length; i++) {
                this.SelectedTypes[i] = new String(source.SelectedTypes[i]);
            }
        }
        if (source.WeightedConfig != null) {
            this.WeightedConfig = new CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy[source.WeightedConfig.length];
            for (int i = 0; i < source.WeightedConfig.length; i++) {
                this.WeightedConfig[i] = new CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy(source.WeightedConfig[i]);
            }
        }
        if (source.ModelNameConfig != null) {
            this.ModelNameConfig = new CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy[source.ModelNameConfig.length];
            for (int i = 0; i < source.ModelNameConfig.length; i++) {
                this.ModelNameConfig[i] = new CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy(source.ModelNameConfig[i]);
            }
        }
        if (source.IntentRouteConfig != null) {
            this.IntentRouteConfig = new AIGWIntentRoute(source.IntentRouteConfig);
        }
        if (source.LatencyPriorityConfig != null) {
            this.LatencyPriorityConfig = new AIGWLatencyPriorityConfig(source.LatencyPriorityConfig);
        }
        if (source.CacheAwareRouteConfig != null) {
            this.CacheAwareRouteConfig = new AIGWCacheAwareRouteConfig(source.CacheAwareRouteConfig);
        }
        if (source.TokenLengthRouteConfig != null) {
            this.TokenLengthRouteConfig = new AIGWTokenLengthRoute(source.TokenLengthRouteConfig);
        }
        if (source.RouteSessionAffinityConfig != null) {
            this.RouteSessionAffinityConfig = new AIGWRouteSessionAffinityConfig(source.RouteSessionAffinityConfig);
        }
        if (source.AutoRouteConfig != null) {
            this.AutoRouteConfig = new AIGWAutoRouteConfig(source.AutoRouteConfig);
        }
        if (source.CaseInsensitive != null) {
            this.CaseInsensitive = new Boolean(source.CaseInsensitive);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SelectedTypes.", this.SelectedTypes);
        this.setParamArrayObj(map, prefix + "WeightedConfig.", this.WeightedConfig);
        this.setParamArrayObj(map, prefix + "ModelNameConfig.", this.ModelNameConfig);
        this.setParamObj(map, prefix + "IntentRouteConfig.", this.IntentRouteConfig);
        this.setParamObj(map, prefix + "LatencyPriorityConfig.", this.LatencyPriorityConfig);
        this.setParamObj(map, prefix + "CacheAwareRouteConfig.", this.CacheAwareRouteConfig);
        this.setParamObj(map, prefix + "TokenLengthRouteConfig.", this.TokenLengthRouteConfig);
        this.setParamObj(map, prefix + "RouteSessionAffinityConfig.", this.RouteSessionAffinityConfig);
        this.setParamObj(map, prefix + "AutoRouteConfig.", this.AutoRouteConfig);
        this.setParamSimple(map, prefix + "CaseInsensitive", this.CaseInsensitive);

    }
}

