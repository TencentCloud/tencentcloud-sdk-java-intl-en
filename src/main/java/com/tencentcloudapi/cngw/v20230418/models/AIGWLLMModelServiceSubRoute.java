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

public class AIGWLLMModelServiceSubRoute extends AbstractModel {

    /**
    * <p>Effective routing algorithm type: weighted routing, model name routing, parameter routing, etc. Weighted/ModelName/Query (multiple values are reserved, but only one can be specified for now).</p>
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
    * <p>Delayed routing.</p>
    */
    @SerializedName("LatencyPriorityConfig")
    @Expose
    private AIGWLatencyPriorityConfig LatencyPriorityConfig;

    /**
    * <p>Specifies the model route (currently only used for sub-route selection during Token length-based routing).</p>
    */
    @SerializedName("ModelServiceConfig")
    @Expose
    private AIGWRouteModelServiceConfig ModelServiceConfig;

    /**
     * Get <p>Effective routing algorithm type: weighted routing, model name routing, parameter routing, etc. Weighted/ModelName/Query (multiple values are reserved, but only one can be specified for now).</p> 
     * @return SelectedTypes <p>Effective routing algorithm type: weighted routing, model name routing, parameter routing, etc. Weighted/ModelName/Query (multiple values are reserved, but only one can be specified for now).</p>
     */
    public String [] getSelectedTypes() {
        return this.SelectedTypes;
    }

    /**
     * Set <p>Effective routing algorithm type: weighted routing, model name routing, parameter routing, etc. Weighted/ModelName/Query (multiple values are reserved, but only one can be specified for now).</p>
     * @param SelectedTypes <p>Effective routing algorithm type: weighted routing, model name routing, parameter routing, etc. Weighted/ModelName/Query (multiple values are reserved, but only one can be specified for now).</p>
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
     * Get <p>Specifies the model route (currently only used for sub-route selection during Token length-based routing).</p> 
     * @return ModelServiceConfig <p>Specifies the model route (currently only used for sub-route selection during Token length-based routing).</p>
     */
    public AIGWRouteModelServiceConfig getModelServiceConfig() {
        return this.ModelServiceConfig;
    }

    /**
     * Set <p>Specifies the model route (currently only used for sub-route selection during Token length-based routing).</p>
     * @param ModelServiceConfig <p>Specifies the model route (currently only used for sub-route selection during Token length-based routing).</p>
     */
    public void setModelServiceConfig(AIGWRouteModelServiceConfig ModelServiceConfig) {
        this.ModelServiceConfig = ModelServiceConfig;
    }

    public AIGWLLMModelServiceSubRoute() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelServiceSubRoute(AIGWLLMModelServiceSubRoute source) {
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
        if (source.LatencyPriorityConfig != null) {
            this.LatencyPriorityConfig = new AIGWLatencyPriorityConfig(source.LatencyPriorityConfig);
        }
        if (source.ModelServiceConfig != null) {
            this.ModelServiceConfig = new AIGWRouteModelServiceConfig(source.ModelServiceConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SelectedTypes.", this.SelectedTypes);
        this.setParamArrayObj(map, prefix + "WeightedConfig.", this.WeightedConfig);
        this.setParamObj(map, prefix + "LatencyPriorityConfig.", this.LatencyPriorityConfig);
        this.setParamObj(map, prefix + "ModelServiceConfig.", this.ModelServiceConfig);

    }
}

