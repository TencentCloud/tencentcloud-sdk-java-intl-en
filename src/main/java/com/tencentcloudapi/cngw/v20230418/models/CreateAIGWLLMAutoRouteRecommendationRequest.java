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

public class CreateAIGWLLMAutoRouteRecommendationRequest extends AbstractModel {

    /**
    * <p>Gateway ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>List of candidate ModelService IDs, 2 to 200 items, no duplicates. Each service belongs to this instance, specifies a model, and has at least one capability feature.</p>
    */
    @SerializedName("ModelServiceIds")
    @Expose
    private String [] ModelServiceIds;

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
     * Get <p>List of candidate ModelService IDs, 2 to 200 items, no duplicates. Each service belongs to this instance, specifies a model, and has at least one capability feature.</p> 
     * @return ModelServiceIds <p>List of candidate ModelService IDs, 2 to 200 items, no duplicates. Each service belongs to this instance, specifies a model, and has at least one capability feature.</p>
     */
    public String [] getModelServiceIds() {
        return this.ModelServiceIds;
    }

    /**
     * Set <p>List of candidate ModelService IDs, 2 to 200 items, no duplicates. Each service belongs to this instance, specifies a model, and has at least one capability feature.</p>
     * @param ModelServiceIds <p>List of candidate ModelService IDs, 2 to 200 items, no duplicates. Each service belongs to this instance, specifies a model, and has at least one capability feature.</p>
     */
    public void setModelServiceIds(String [] ModelServiceIds) {
        this.ModelServiceIds = ModelServiceIds;
    }

    public CreateAIGWLLMAutoRouteRecommendationRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAIGWLLMAutoRouteRecommendationRequest(CreateAIGWLLMAutoRouteRecommendationRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ModelServiceIds != null) {
            this.ModelServiceIds = new String[source.ModelServiceIds.length];
            for (int i = 0; i < source.ModelServiceIds.length; i++) {
                this.ModelServiceIds[i] = new String(source.ModelServiceIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamArraySimple(map, prefix + "ModelServiceIds.", this.ModelServiceIds);

    }
}

