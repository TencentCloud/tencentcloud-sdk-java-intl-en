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

public class AIGWSensitiveWordRoute extends AbstractModel {

    /**
    * <p>Whether to enable the feature.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>List of model API IDs.</p>
    */
    @SerializedName("ModelServiceRefs")
    @Expose
    private String [] ModelServiceRefs;

    /**
    * <p>The query API returns a list of model API names.</p>
    */
    @SerializedName("ModelServiceNames")
    @Expose
    private String [] ModelServiceNames;

    /**
    * <p>Routing method.</p><p>Valid values:</p><ul><li>Weighted: weighted routing</li><li>ModelName: routing by model name</li></ul>
    */
    @SerializedName("SelectedTypes")
    @Expose
    private String [] SelectedTypes;

    /**
    * <p>Weighted routing configuration.</p>
    */
    @SerializedName("WeightedConfig")
    @Expose
    private CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] WeightedConfig;

    /**
    * <p>Route configuration by route name.</p>
    */
    @SerializedName("ModelNameConfig")
    @Expose
    private CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] ModelNameConfig;

    /**
    * <p>Standard model name for direct selection of a single model in sensitive word routing. It can be set only when Enabled=true, SelectedTypes is empty, and ModelServiceRefs contains only one model service. When the Weighted or ModelName policy is used, enter the name in the corresponding configuration entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
    */
    @SerializedName("StandardModelName")
    @Expose
    private String StandardModelName;

    /**
     * Get <p>Whether to enable the feature.</p> 
     * @return Enabled <p>Whether to enable the feature.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Whether to enable the feature.</p>
     * @param Enabled <p>Whether to enable the feature.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>List of model API IDs.</p> 
     * @return ModelServiceRefs <p>List of model API IDs.</p>
     */
    public String [] getModelServiceRefs() {
        return this.ModelServiceRefs;
    }

    /**
     * Set <p>List of model API IDs.</p>
     * @param ModelServiceRefs <p>List of model API IDs.</p>
     */
    public void setModelServiceRefs(String [] ModelServiceRefs) {
        this.ModelServiceRefs = ModelServiceRefs;
    }

    /**
     * Get <p>The query API returns a list of model API names.</p> 
     * @return ModelServiceNames <p>The query API returns a list of model API names.</p>
     */
    public String [] getModelServiceNames() {
        return this.ModelServiceNames;
    }

    /**
     * Set <p>The query API returns a list of model API names.</p>
     * @param ModelServiceNames <p>The query API returns a list of model API names.</p>
     */
    public void setModelServiceNames(String [] ModelServiceNames) {
        this.ModelServiceNames = ModelServiceNames;
    }

    /**
     * Get <p>Routing method.</p><p>Valid values:</p><ul><li>Weighted: weighted routing</li><li>ModelName: routing by model name</li></ul> 
     * @return SelectedTypes <p>Routing method.</p><p>Valid values:</p><ul><li>Weighted: weighted routing</li><li>ModelName: routing by model name</li></ul>
     */
    public String [] getSelectedTypes() {
        return this.SelectedTypes;
    }

    /**
     * Set <p>Routing method.</p><p>Valid values:</p><ul><li>Weighted: weighted routing</li><li>ModelName: routing by model name</li></ul>
     * @param SelectedTypes <p>Routing method.</p><p>Valid values:</p><ul><li>Weighted: weighted routing</li><li>ModelName: routing by model name</li></ul>
     */
    public void setSelectedTypes(String [] SelectedTypes) {
        this.SelectedTypes = SelectedTypes;
    }

    /**
     * Get <p>Weighted routing configuration.</p> 
     * @return WeightedConfig <p>Weighted routing configuration.</p>
     */
    public CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] getWeightedConfig() {
        return this.WeightedConfig;
    }

    /**
     * Set <p>Weighted routing configuration.</p>
     * @param WeightedConfig <p>Weighted routing configuration.</p>
     */
    public void setWeightedConfig(CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] WeightedConfig) {
        this.WeightedConfig = WeightedConfig;
    }

    /**
     * Get <p>Route configuration by route name.</p> 
     * @return ModelNameConfig <p>Route configuration by route name.</p>
     */
    public CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] getModelNameConfig() {
        return this.ModelNameConfig;
    }

    /**
     * Set <p>Route configuration by route name.</p>
     * @param ModelNameConfig <p>Route configuration by route name.</p>
     */
    public void setModelNameConfig(CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] ModelNameConfig) {
        this.ModelNameConfig = ModelNameConfig;
    }

    /**
     * Get <p>Standard model name for direct selection of a single model in sensitive word routing. It can be set only when Enabled=true, SelectedTypes is empty, and ModelServiceRefs contains only one model service. When the Weighted or ModelName policy is used, enter the name in the corresponding configuration entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p> 
     * @return StandardModelName <p>Standard model name for direct selection of a single model in sensitive word routing. It can be set only when Enabled=true, SelectedTypes is empty, and ModelServiceRefs contains only one model service. When the Weighted or ModelName policy is used, enter the name in the corresponding configuration entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public String getStandardModelName() {
        return this.StandardModelName;
    }

    /**
     * Set <p>Standard model name for direct selection of a single model in sensitive word routing. It can be set only when Enabled=true, SelectedTypes is empty, and ModelServiceRefs contains only one model service. When the Weighted or ModelName policy is used, enter the name in the corresponding configuration entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     * @param StandardModelName <p>Standard model name for direct selection of a single model in sensitive word routing. It can be set only when Enabled=true, SelectedTypes is empty, and ModelServiceRefs contains only one model service. When the Weighted or ModelName policy is used, enter the name in the corresponding configuration entry. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public void setStandardModelName(String StandardModelName) {
        this.StandardModelName = StandardModelName;
    }

    public AIGWSensitiveWordRoute() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWSensitiveWordRoute(AIGWSensitiveWordRoute source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.ModelServiceRefs != null) {
            this.ModelServiceRefs = new String[source.ModelServiceRefs.length];
            for (int i = 0; i < source.ModelServiceRefs.length; i++) {
                this.ModelServiceRefs[i] = new String(source.ModelServiceRefs[i]);
            }
        }
        if (source.ModelServiceNames != null) {
            this.ModelServiceNames = new String[source.ModelServiceNames.length];
            for (int i = 0; i < source.ModelServiceNames.length; i++) {
                this.ModelServiceNames[i] = new String(source.ModelServiceNames[i]);
            }
        }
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
        if (source.StandardModelName != null) {
            this.StandardModelName = new String(source.StandardModelName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamArraySimple(map, prefix + "ModelServiceRefs.", this.ModelServiceRefs);
        this.setParamArraySimple(map, prefix + "ModelServiceNames.", this.ModelServiceNames);
        this.setParamArraySimple(map, prefix + "SelectedTypes.", this.SelectedTypes);
        this.setParamArrayObj(map, prefix + "WeightedConfig.", this.WeightedConfig);
        this.setParamArrayObj(map, prefix + "ModelNameConfig.", this.ModelNameConfig);
        this.setParamSimple(map, prefix + "StandardModelName", this.StandardModelName);

    }
}

