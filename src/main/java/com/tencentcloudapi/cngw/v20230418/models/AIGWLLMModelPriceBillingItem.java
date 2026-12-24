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

public class AIGWLLMModelPriceBillingItem extends AbstractModel {

    /**
    * Code of the fixed billable item returned by the catalog. Custom condition expressions are not supported.
    */
    @SerializedName("ItemCode")
    @Expose
    private String ItemCode;

    /**
    * Non-negative decimal string of the unit price in CNY, with up to 8 integer digits and 8 decimal digits. Zero price is allowed. Scientific notation is not supported.
    */
    @SerializedName("Price")
    @Expose
    private String Price;

    /**
     * Get Code of the fixed billable item returned by the catalog. Custom condition expressions are not supported. 
     * @return ItemCode Code of the fixed billable item returned by the catalog. Custom condition expressions are not supported.
     */
    public String getItemCode() {
        return this.ItemCode;
    }

    /**
     * Set Code of the fixed billable item returned by the catalog. Custom condition expressions are not supported.
     * @param ItemCode Code of the fixed billable item returned by the catalog. Custom condition expressions are not supported.
     */
    public void setItemCode(String ItemCode) {
        this.ItemCode = ItemCode;
    }

    /**
     * Get Non-negative decimal string of the unit price in CNY, with up to 8 integer digits and 8 decimal digits. Zero price is allowed. Scientific notation is not supported. 
     * @return Price Non-negative decimal string of the unit price in CNY, with up to 8 integer digits and 8 decimal digits. Zero price is allowed. Scientific notation is not supported.
     */
    public String getPrice() {
        return this.Price;
    }

    /**
     * Set Non-negative decimal string of the unit price in CNY, with up to 8 integer digits and 8 decimal digits. Zero price is allowed. Scientific notation is not supported.
     * @param Price Non-negative decimal string of the unit price in CNY, with up to 8 integer digits and 8 decimal digits. Zero price is allowed. Scientific notation is not supported.
     */
    public void setPrice(String Price) {
        this.Price = Price;
    }

    public AIGWLLMModelPriceBillingItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelPriceBillingItem(AIGWLLMModelPriceBillingItem source) {
        if (source.ItemCode != null) {
            this.ItemCode = new String(source.ItemCode);
        }
        if (source.Price != null) {
            this.Price = new String(source.Price);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemCode", this.ItemCode);
        this.setParamSimple(map, prefix + "Price", this.Price);

    }
}

