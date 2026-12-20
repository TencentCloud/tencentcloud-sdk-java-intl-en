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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModelFreeTrialInfo extends AbstractModel {

    /**
    * Recommended sequence. A smaller value indicates a higher position. If empty, the default model weight is used.
    */
    @SerializedName("RecommendWeight")
    @Expose
    private Long RecommendWeight;

    /**
    * Experience package capacity.
    */
    @SerializedName("CapacitySize")
    @Expose
    private Long CapacitySize;

    /**
    * Capacity unit. Value: token.
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * Validity period in days (for example, 90 days). Being empty indicates no deadline.
    */
    @SerializedName("ValidityDays")
    @Expose
    private Long ValidityDays;

    /**
     * Get Recommended sequence. A smaller value indicates a higher position. If empty, the default model weight is used. 
     * @return RecommendWeight Recommended sequence. A smaller value indicates a higher position. If empty, the default model weight is used.
     */
    public Long getRecommendWeight() {
        return this.RecommendWeight;
    }

    /**
     * Set Recommended sequence. A smaller value indicates a higher position. If empty, the default model weight is used.
     * @param RecommendWeight Recommended sequence. A smaller value indicates a higher position. If empty, the default model weight is used.
     */
    public void setRecommendWeight(Long RecommendWeight) {
        this.RecommendWeight = RecommendWeight;
    }

    /**
     * Get Experience package capacity. 
     * @return CapacitySize Experience package capacity.
     */
    public Long getCapacitySize() {
        return this.CapacitySize;
    }

    /**
     * Set Experience package capacity.
     * @param CapacitySize Experience package capacity.
     */
    public void setCapacitySize(Long CapacitySize) {
        this.CapacitySize = CapacitySize;
    }

    /**
     * Get Capacity unit. Value: token. 
     * @return Unit Capacity unit. Value: token.
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set Capacity unit. Value: token.
     * @param Unit Capacity unit. Value: token.
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get Validity period in days (for example, 90 days). Being empty indicates no deadline. 
     * @return ValidityDays Validity period in days (for example, 90 days). Being empty indicates no deadline.
     */
    public Long getValidityDays() {
        return this.ValidityDays;
    }

    /**
     * Set Validity period in days (for example, 90 days). Being empty indicates no deadline.
     * @param ValidityDays Validity period in days (for example, 90 days). Being empty indicates no deadline.
     */
    public void setValidityDays(Long ValidityDays) {
        this.ValidityDays = ValidityDays;
    }

    public ModelFreeTrialInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelFreeTrialInfo(ModelFreeTrialInfo source) {
        if (source.RecommendWeight != null) {
            this.RecommendWeight = new Long(source.RecommendWeight);
        }
        if (source.CapacitySize != null) {
            this.CapacitySize = new Long(source.CapacitySize);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
        if (source.ValidityDays != null) {
            this.ValidityDays = new Long(source.ValidityDays);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RecommendWeight", this.RecommendWeight);
        this.setParamSimple(map, prefix + "CapacitySize", this.CapacitySize);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "ValidityDays", this.ValidityDays);

    }
}

