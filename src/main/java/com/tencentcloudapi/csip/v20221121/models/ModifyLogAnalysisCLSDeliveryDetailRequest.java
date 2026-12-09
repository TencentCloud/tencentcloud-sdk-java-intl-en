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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyLogAnalysisCLSDeliveryDetailRequest extends AbstractModel {

    /**
    * <p>Member id of the organization account.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Delivery configuration aggregated by log category.</p>
    */
    @SerializedName("DeliveryCategories")
    @Expose
    private LogAnalysisDeliveryCategory [] DeliveryCategories;

    /**
     * Get <p>Member id of the organization account.</p> 
     * @return MemberId <p>Member id of the organization account.</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the organization account.</p>
     * @param MemberId <p>Member id of the organization account.</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Delivery configuration aggregated by log category.</p> 
     * @return DeliveryCategories <p>Delivery configuration aggregated by log category.</p>
     */
    public LogAnalysisDeliveryCategory [] getDeliveryCategories() {
        return this.DeliveryCategories;
    }

    /**
     * Set <p>Delivery configuration aggregated by log category.</p>
     * @param DeliveryCategories <p>Delivery configuration aggregated by log category.</p>
     */
    public void setDeliveryCategories(LogAnalysisDeliveryCategory [] DeliveryCategories) {
        this.DeliveryCategories = DeliveryCategories;
    }

    public ModifyLogAnalysisCLSDeliveryDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogAnalysisCLSDeliveryDetailRequest(ModifyLogAnalysisCLSDeliveryDetailRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.DeliveryCategories != null) {
            this.DeliveryCategories = new LogAnalysisDeliveryCategory[source.DeliveryCategories.length];
            for (int i = 0; i < source.DeliveryCategories.length; i++) {
                this.DeliveryCategories[i] = new LogAnalysisDeliveryCategory(source.DeliveryCategories[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArrayObj(map, prefix + "DeliveryCategories.", this.DeliveryCategories);

    }
}

