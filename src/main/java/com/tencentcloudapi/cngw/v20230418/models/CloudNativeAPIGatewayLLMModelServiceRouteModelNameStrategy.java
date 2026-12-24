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

public class CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy extends AbstractModel {

    /**
    * <p>ModelService ID.</p>
    */
    @SerializedName("ModelServiceId")
    @Expose
    private String ModelServiceId;

    /**
    * <p>Matched ModelService.</p>
    */
    @SerializedName("MatchModelName")
    @Expose
    private String MatchModelName;

    /**
    * <p>Rewrite model.</p>
    */
    @SerializedName("RewriteModelName")
    @Expose
    private String RewriteModelName;

    /**
    * <p>Standard model name corresponding to ModelServiceId in the current model name matching routing entry. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
    */
    @SerializedName("StandardModelName")
    @Expose
    private String StandardModelName;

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
     * Get <p>Matched ModelService.</p> 
     * @return MatchModelName <p>Matched ModelService.</p>
     */
    public String getMatchModelName() {
        return this.MatchModelName;
    }

    /**
     * Set <p>Matched ModelService.</p>
     * @param MatchModelName <p>Matched ModelService.</p>
     */
    public void setMatchModelName(String MatchModelName) {
        this.MatchModelName = MatchModelName;
    }

    /**
     * Get <p>Rewrite model.</p> 
     * @return RewriteModelName <p>Rewrite model.</p>
     */
    public String getRewriteModelName() {
        return this.RewriteModelName;
    }

    /**
     * Set <p>Rewrite model.</p>
     * @param RewriteModelName <p>Rewrite model.</p>
     */
    public void setRewriteModelName(String RewriteModelName) {
        this.RewriteModelName = RewriteModelName;
    }

    /**
     * Get <p>Standard model name corresponding to ModelServiceId in the current model name matching routing entry. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p> 
     * @return StandardModelName <p>Standard model name corresponding to ModelServiceId in the current model name matching routing entry. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public String getStandardModelName() {
        return this.StandardModelName;
    }

    /**
     * Set <p>Standard model name corresponding to ModelServiceId in the current model name matching routing entry. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     * @param StandardModelName <p>Standard model name corresponding to ModelServiceId in the current model name matching routing entry. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public void setStandardModelName(String StandardModelName) {
        this.StandardModelName = StandardModelName;
    }

    public CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy(CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy source) {
        if (source.ModelServiceId != null) {
            this.ModelServiceId = new String(source.ModelServiceId);
        }
        if (source.MatchModelName != null) {
            this.MatchModelName = new String(source.MatchModelName);
        }
        if (source.RewriteModelName != null) {
            this.RewriteModelName = new String(source.RewriteModelName);
        }
        if (source.StandardModelName != null) {
            this.StandardModelName = new String(source.StandardModelName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelServiceId", this.ModelServiceId);
        this.setParamSimple(map, prefix + "MatchModelName", this.MatchModelName);
        this.setParamSimple(map, prefix + "RewriteModelName", this.RewriteModelName);
        this.setParamSimple(map, prefix + "StandardModelName", this.StandardModelName);

    }
}

