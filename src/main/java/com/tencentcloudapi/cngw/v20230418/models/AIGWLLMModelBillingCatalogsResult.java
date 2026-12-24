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

public class AIGWLLMModelBillingCatalogsResult extends AbstractModel {

    /**
    * List of available catalogs after pagination.
    */
    @SerializedName("Items")
    @Expose
    private AIGWLLMModelBillingCatalog [] Items;

    /**
    * Total number of catalogs before pagination.
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
     * Get List of available catalogs after pagination. 
     * @return Items List of available catalogs after pagination.
     */
    public AIGWLLMModelBillingCatalog [] getItems() {
        return this.Items;
    }

    /**
     * Set List of available catalogs after pagination.
     * @param Items List of available catalogs after pagination.
     */
    public void setItems(AIGWLLMModelBillingCatalog [] Items) {
        this.Items = Items;
    }

    /**
     * Get Total number of catalogs before pagination. 
     * @return TotalCount Total number of catalogs before pagination.
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set Total number of catalogs before pagination.
     * @param TotalCount Total number of catalogs before pagination.
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    public AIGWLLMModelBillingCatalogsResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelBillingCatalogsResult(AIGWLLMModelBillingCatalogsResult source) {
        if (source.Items != null) {
            this.Items = new AIGWLLMModelBillingCatalog[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new AIGWLLMModelBillingCatalog(source.Items[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Items.", this.Items);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);

    }
}

