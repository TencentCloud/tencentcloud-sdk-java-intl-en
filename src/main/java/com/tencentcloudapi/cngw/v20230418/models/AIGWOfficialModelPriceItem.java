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

public class AIGWOfficialModelPriceItem extends AbstractModel {

    /**
    * <p>Unit price type.</p><p>Enumeration values:</p><ul><li>Fixed: fixed price</li><li>Tiered: tiered price</li></ul>
    */
    @SerializedName("PriceType")
    @Expose
    private String PriceType;

    /**
    * <p>Unit price measurement unit.</p><p>Enumeration values:</p><ul><li>Per1KTokens: per 1K Tokens</li><li>Per1MTokens: per 1M Tokens</li></ul>
    */
    @SerializedName("PriceUnit")
    @Expose
    private String PriceUnit;

    /**
    * <p>Currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
    */
    @SerializedName("Currency")
    @Expose
    private String Currency;

    /**
    * <p>Model input unit price.</p>
    */
    @SerializedName("InputPrice")
    @Expose
    private String InputPrice;

    /**
    * <p>Cache hit model input unit price.</p>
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
    * <p>Tiered price configuration.</p>
    */
    @SerializedName("Tiers")
    @Expose
    private AIGWLLMModelPriceTier [] Tiers;

    /**
    * <p>Time-based unit price configuration.</p>
    */
    @SerializedName("TimePeriods")
    @Expose
    private AIGWModelPriceTimePeriodItem [] TimePeriods;

    /**
    * <p>Default price used when time-based billing does not hit any time period.</p>
    */
    @SerializedName("DefaultPrice")
    @Expose
    private AIGWModelPriceDefaultPrice DefaultPrice;

    /**
     * Get <p>Unit price type.</p><p>Enumeration values:</p><ul><li>Fixed: fixed price</li><li>Tiered: tiered price</li></ul> 
     * @return PriceType <p>Unit price type.</p><p>Enumeration values:</p><ul><li>Fixed: fixed price</li><li>Tiered: tiered price</li></ul>
     */
    public String getPriceType() {
        return this.PriceType;
    }

    /**
     * Set <p>Unit price type.</p><p>Enumeration values:</p><ul><li>Fixed: fixed price</li><li>Tiered: tiered price</li></ul>
     * @param PriceType <p>Unit price type.</p><p>Enumeration values:</p><ul><li>Fixed: fixed price</li><li>Tiered: tiered price</li></ul>
     */
    public void setPriceType(String PriceType) {
        this.PriceType = PriceType;
    }

    /**
     * Get <p>Unit price measurement unit.</p><p>Enumeration values:</p><ul><li>Per1KTokens: per 1K Tokens</li><li>Per1MTokens: per 1M Tokens</li></ul> 
     * @return PriceUnit <p>Unit price measurement unit.</p><p>Enumeration values:</p><ul><li>Per1KTokens: per 1K Tokens</li><li>Per1MTokens: per 1M Tokens</li></ul>
     */
    public String getPriceUnit() {
        return this.PriceUnit;
    }

    /**
     * Set <p>Unit price measurement unit.</p><p>Enumeration values:</p><ul><li>Per1KTokens: per 1K Tokens</li><li>Per1MTokens: per 1M Tokens</li></ul>
     * @param PriceUnit <p>Unit price measurement unit.</p><p>Enumeration values:</p><ul><li>Per1KTokens: per 1K Tokens</li><li>Per1MTokens: per 1M Tokens</li></ul>
     */
    public void setPriceUnit(String PriceUnit) {
        this.PriceUnit = PriceUnit;
    }

    /**
     * Get <p>Currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p> 
     * @return Currency <p>Currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>Currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     * @param Currency <p>Currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     */
    public void setCurrency(String Currency) {
        this.Currency = Currency;
    }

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
     * Get <p>Cache hit model input unit price.</p> 
     * @return CachedInputPrice <p>Cache hit model input unit price.</p>
     */
    public String getCachedInputPrice() {
        return this.CachedInputPrice;
    }

    /**
     * Set <p>Cache hit model input unit price.</p>
     * @param CachedInputPrice <p>Cache hit model input unit price.</p>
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

    /**
     * Get <p>Tiered price configuration.</p> 
     * @return Tiers <p>Tiered price configuration.</p>
     */
    public AIGWLLMModelPriceTier [] getTiers() {
        return this.Tiers;
    }

    /**
     * Set <p>Tiered price configuration.</p>
     * @param Tiers <p>Tiered price configuration.</p>
     */
    public void setTiers(AIGWLLMModelPriceTier [] Tiers) {
        this.Tiers = Tiers;
    }

    /**
     * Get <p>Time-based unit price configuration.</p> 
     * @return TimePeriods <p>Time-based unit price configuration.</p>
     */
    public AIGWModelPriceTimePeriodItem [] getTimePeriods() {
        return this.TimePeriods;
    }

    /**
     * Set <p>Time-based unit price configuration.</p>
     * @param TimePeriods <p>Time-based unit price configuration.</p>
     */
    public void setTimePeriods(AIGWModelPriceTimePeriodItem [] TimePeriods) {
        this.TimePeriods = TimePeriods;
    }

    /**
     * Get <p>Default price used when time-based billing does not hit any time period.</p> 
     * @return DefaultPrice <p>Default price used when time-based billing does not hit any time period.</p>
     */
    public AIGWModelPriceDefaultPrice getDefaultPrice() {
        return this.DefaultPrice;
    }

    /**
     * Set <p>Default price used when time-based billing does not hit any time period.</p>
     * @param DefaultPrice <p>Default price used when time-based billing does not hit any time period.</p>
     */
    public void setDefaultPrice(AIGWModelPriceDefaultPrice DefaultPrice) {
        this.DefaultPrice = DefaultPrice;
    }

    public AIGWOfficialModelPriceItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWOfficialModelPriceItem(AIGWOfficialModelPriceItem source) {
        if (source.PriceType != null) {
            this.PriceType = new String(source.PriceType);
        }
        if (source.PriceUnit != null) {
            this.PriceUnit = new String(source.PriceUnit);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
        if (source.Tiers != null) {
            this.Tiers = new AIGWLLMModelPriceTier[source.Tiers.length];
            for (int i = 0; i < source.Tiers.length; i++) {
                this.Tiers[i] = new AIGWLLMModelPriceTier(source.Tiers[i]);
            }
        }
        if (source.TimePeriods != null) {
            this.TimePeriods = new AIGWModelPriceTimePeriodItem[source.TimePeriods.length];
            for (int i = 0; i < source.TimePeriods.length; i++) {
                this.TimePeriods[i] = new AIGWModelPriceTimePeriodItem(source.TimePeriods[i]);
            }
        }
        if (source.DefaultPrice != null) {
            this.DefaultPrice = new AIGWModelPriceDefaultPrice(source.DefaultPrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PriceType", this.PriceType);
        this.setParamSimple(map, prefix + "PriceUnit", this.PriceUnit);
        this.setParamSimple(map, prefix + "Currency", this.Currency);
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);
        this.setParamArrayObj(map, prefix + "Tiers.", this.Tiers);
        this.setParamArrayObj(map, prefix + "TimePeriods.", this.TimePeriods);
        this.setParamObj(map, prefix + "DefaultPrice.", this.DefaultPrice);

    }
}

