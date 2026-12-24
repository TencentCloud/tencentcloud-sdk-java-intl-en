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

public class AIGWModelPriceDefaultPrice extends AbstractModel {

    /**
    * <p>Model input unit price.</p>
    */
    @SerializedName("InputPrice")
    @Expose
    private String InputPrice;

    /**
    * <p>Model cache hit input unit price.</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
    * <p>Model output unit price.</p>
    */
    @SerializedName("OutputPrice")
    @Expose
    private String OutputPrice;

    /**
     * Get <p>Model input unit price.</p> 
     * @return InputPrice <p>Model input unit price.</p>
     */
    public String getInputPrice() {
        return this.InputPrice;
    }

    /**
     * Set <p>Model input unit price.</p>
     * @param InputPrice <p>Model input unit price.</p>
     */
    public void setInputPrice(String InputPrice) {
        this.InputPrice = InputPrice;
    }

    /**
     * Get <p>Model cache hit input unit price.</p> 
     * @return CachedInputPrice <p>Model cache hit input unit price.</p>
     */
    public String getCachedInputPrice() {
        return this.CachedInputPrice;
    }

    /**
     * Set <p>Model cache hit input unit price.</p>
     * @param CachedInputPrice <p>Model cache hit input unit price.</p>
     */
    public void setCachedInputPrice(String CachedInputPrice) {
        this.CachedInputPrice = CachedInputPrice;
    }

    /**
     * Get <p>Model output unit price.</p> 
     * @return OutputPrice <p>Model output unit price.</p>
     */
    public String getOutputPrice() {
        return this.OutputPrice;
    }

    /**
     * Set <p>Model output unit price.</p>
     * @param OutputPrice <p>Model output unit price.</p>
     */
    public void setOutputPrice(String OutputPrice) {
        this.OutputPrice = OutputPrice;
    }

    public AIGWModelPriceDefaultPrice() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWModelPriceDefaultPrice(AIGWModelPriceDefaultPrice source) {
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);

    }
}

