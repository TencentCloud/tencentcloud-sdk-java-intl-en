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

public class AIGWLLMModelPrice extends AbstractModel {

    /**
    * <p>Model unit price UUID.</p>
    */
    @SerializedName("ModelPriceId")
    @Expose
    private String ModelPriceId;

    /**
    * <p>Model provider name.</p>
    */
    @SerializedName("ProviderName")
    @Expose
    private String ProviderName;

    /**
    * <p>Custom model provider name.</p>
    */
    @SerializedName("CustomProviderName")
    @Expose
    private String CustomProviderName;

    /**
    * <p>Bound custom provider ID. This parameter is not returned if no provider is bound.</p>
    */
    @SerializedName("CustomProviderId")
    @Expose
    private String CustomProviderId;

    /**
    * <p>Model name.</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>Currency unit of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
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
    * <p>Model output unit price.</p>
    */
    @SerializedName("OutputPrice")
    @Expose
    private String OutputPrice;

    /**
    * <p>Supported pricing units include Per1KTokens, Per1MTokens, PerSecond, PerMinute, Per1KCharacters, Per10KCharacters, PerImage, PerRequest, and PerCredit. All billable items in the new format share one unit from the PriceUnits catalog.</p>
    */
    @SerializedName("PriceUnit")
    @Expose
    private String PriceUnit;

    /**
    * <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing uses Fixed.</p>
    */
    @SerializedName("PriceType")
    @Expose
    private String PriceType;

    /**
    * <p>Model cache hit input unit price.</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
    * <p>Creation time of the model unit price configuration.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Update time of the model unit price configuration.</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>Model tiered price configuration.</p>
    */
    @SerializedName("Tiers")
    @Expose
    private AIGWLLMModelPriceTier [] Tiers;

    /**
    * <p>Official current price status.</p>
    */
    @SerializedName("OfficialPriceStatus")
    @Expose
    private AIGWOfficialModelPriceItem OfficialPriceStatus;

    /**
    * <p>Additional parameters.</p>
    */
    @SerializedName("ExtParams")
    @Expose
    private KeyValue [] ExtParams;

    /**
    * <p>Model provider.</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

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
    * <p>Model billing scenarios include Chat, Embedding, Rerank, Video, ASR, TTS, and Image.</p>
    */
    @SerializedName("SceneType")
    @Expose
    private String SceneType;

    /**
    * <p>ID of the billing catalog bound to the model unit price.</p>
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * <p>Billing catalog version bound to the model unit price.</p>
    */
    @SerializedName("CatalogVersion")
    @Expose
    private Long CatalogVersion;

    /**
    * <p>Configured billable items and unit prices. All billable items share the same PriceUnit.</p>
    */
    @SerializedName("PriceItems")
    @Expose
    private AIGWLLMModelPriceBillingItem [] PriceItems;

    /**
    * <p>Provider ID. The bound custom provider ID is returned first. If no custom provider ID is bound, the catalog ID is returned. This parameter is omitted if no catalog ID is found.</p>
    */
    @SerializedName("ProviderId")
    @Expose
    private String ProviderId;

    /**
     * Get <p>Model unit price UUID.</p> 
     * @return ModelPriceId <p>Model unit price UUID.</p>
     */
    public String getModelPriceId() {
        return this.ModelPriceId;
    }

    /**
     * Set <p>Model unit price UUID.</p>
     * @param ModelPriceId <p>Model unit price UUID.</p>
     */
    public void setModelPriceId(String ModelPriceId) {
        this.ModelPriceId = ModelPriceId;
    }

    /**
     * Get <p>Model provider name.</p> 
     * @return ProviderName <p>Model provider name.</p>
     */
    public String getProviderName() {
        return this.ProviderName;
    }

    /**
     * Set <p>Model provider name.</p>
     * @param ProviderName <p>Model provider name.</p>
     */
    public void setProviderName(String ProviderName) {
        this.ProviderName = ProviderName;
    }

    /**
     * Get <p>Custom model provider name.</p> 
     * @return CustomProviderName <p>Custom model provider name.</p>
     */
    public String getCustomProviderName() {
        return this.CustomProviderName;
    }

    /**
     * Set <p>Custom model provider name.</p>
     * @param CustomProviderName <p>Custom model provider name.</p>
     */
    public void setCustomProviderName(String CustomProviderName) {
        this.CustomProviderName = CustomProviderName;
    }

    /**
     * Get <p>Bound custom provider ID. This parameter is not returned if no provider is bound.</p> 
     * @return CustomProviderId <p>Bound custom provider ID. This parameter is not returned if no provider is bound.</p>
     */
    public String getCustomProviderId() {
        return this.CustomProviderId;
    }

    /**
     * Set <p>Bound custom provider ID. This parameter is not returned if no provider is bound.</p>
     * @param CustomProviderId <p>Bound custom provider ID. This parameter is not returned if no provider is bound.</p>
     */
    public void setCustomProviderId(String CustomProviderId) {
        this.CustomProviderId = CustomProviderId;
    }

    /**
     * Get <p>Model name.</p> 
     * @return ModelName <p>Model name.</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>Model name.</p>
     * @param ModelName <p>Model name.</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>Currency unit of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p> 
     * @return Currency <p>Currency unit of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>Currency unit of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     * @param Currency <p>Currency unit of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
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
     * Get <p>Supported pricing units include Per1KTokens, Per1MTokens, PerSecond, PerMinute, Per1KCharacters, Per10KCharacters, PerImage, PerRequest, and PerCredit. All billable items in the new format share one unit from the PriceUnits catalog.</p> 
     * @return PriceUnit <p>Supported pricing units include Per1KTokens, Per1MTokens, PerSecond, PerMinute, Per1KCharacters, Per10KCharacters, PerImage, PerRequest, and PerCredit. All billable items in the new format share one unit from the PriceUnits catalog.</p>
     */
    public String getPriceUnit() {
        return this.PriceUnit;
    }

    /**
     * Set <p>Supported pricing units include Per1KTokens, Per1MTokens, PerSecond, PerMinute, Per1KCharacters, Per10KCharacters, PerImage, PerRequest, and PerCredit. All billable items in the new format share one unit from the PriceUnits catalog.</p>
     * @param PriceUnit <p>Supported pricing units include Per1KTokens, Per1MTokens, PerSecond, PerMinute, Per1KCharacters, Per10KCharacters, PerImage, PerRequest, and PerCredit. All billable items in the new format share one unit from the PriceUnits catalog.</p>
     */
    public void setPriceUnit(String PriceUnit) {
        this.PriceUnit = PriceUnit;
    }

    /**
     * Get <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing uses Fixed.</p> 
     * @return PriceType <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing uses Fixed.</p>
     */
    public String getPriceType() {
        return this.PriceType;
    }

    /**
     * Set <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing uses Fixed.</p>
     * @param PriceType <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing uses Fixed.</p>
     */
    public void setPriceType(String PriceType) {
        this.PriceType = PriceType;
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
     * Get <p>Creation time of the model unit price configuration.</p> 
     * @return CreateTime <p>Creation time of the model unit price configuration.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time of the model unit price configuration.</p>
     * @param CreateTime <p>Creation time of the model unit price configuration.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Update time of the model unit price configuration.</p> 
     * @return UpdateTime <p>Update time of the model unit price configuration.</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update time of the model unit price configuration.</p>
     * @param UpdateTime <p>Update time of the model unit price configuration.</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>Model tiered price configuration.</p> 
     * @return Tiers <p>Model tiered price configuration.</p>
     */
    public AIGWLLMModelPriceTier [] getTiers() {
        return this.Tiers;
    }

    /**
     * Set <p>Model tiered price configuration.</p>
     * @param Tiers <p>Model tiered price configuration.</p>
     */
    public void setTiers(AIGWLLMModelPriceTier [] Tiers) {
        this.Tiers = Tiers;
    }

    /**
     * Get <p>Official current price status.</p> 
     * @return OfficialPriceStatus <p>Official current price status.</p>
     */
    public AIGWOfficialModelPriceItem getOfficialPriceStatus() {
        return this.OfficialPriceStatus;
    }

    /**
     * Set <p>Official current price status.</p>
     * @param OfficialPriceStatus <p>Official current price status.</p>
     */
    public void setOfficialPriceStatus(AIGWOfficialModelPriceItem OfficialPriceStatus) {
        this.OfficialPriceStatus = OfficialPriceStatus;
    }

    /**
     * Get <p>Additional parameters.</p> 
     * @return ExtParams <p>Additional parameters.</p>
     */
    public KeyValue [] getExtParams() {
        return this.ExtParams;
    }

    /**
     * Set <p>Additional parameters.</p>
     * @param ExtParams <p>Additional parameters.</p>
     */
    public void setExtParams(KeyValue [] ExtParams) {
        this.ExtParams = ExtParams;
    }

    /**
     * Get <p>Model provider.</p> 
     * @return Provider <p>Model provider.</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>Model provider.</p>
     * @param Provider <p>Model provider.</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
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

    /**
     * Get <p>Model billing scenarios include Chat, Embedding, Rerank, Video, ASR, TTS, and Image.</p> 
     * @return SceneType <p>Model billing scenarios include Chat, Embedding, Rerank, Video, ASR, TTS, and Image.</p>
     */
    public String getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>Model billing scenarios include Chat, Embedding, Rerank, Video, ASR, TTS, and Image.</p>
     * @param SceneType <p>Model billing scenarios include Chat, Embedding, Rerank, Video, ASR, TTS, and Image.</p>
     */
    public void setSceneType(String SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get <p>ID of the billing catalog bound to the model unit price.</p> 
     * @return CatalogId <p>ID of the billing catalog bound to the model unit price.</p>
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set <p>ID of the billing catalog bound to the model unit price.</p>
     * @param CatalogId <p>ID of the billing catalog bound to the model unit price.</p>
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get <p>Billing catalog version bound to the model unit price.</p> 
     * @return CatalogVersion <p>Billing catalog version bound to the model unit price.</p>
     */
    public Long getCatalogVersion() {
        return this.CatalogVersion;
    }

    /**
     * Set <p>Billing catalog version bound to the model unit price.</p>
     * @param CatalogVersion <p>Billing catalog version bound to the model unit price.</p>
     */
    public void setCatalogVersion(Long CatalogVersion) {
        this.CatalogVersion = CatalogVersion;
    }

    /**
     * Get <p>Configured billable items and unit prices. All billable items share the same PriceUnit.</p> 
     * @return PriceItems <p>Configured billable items and unit prices. All billable items share the same PriceUnit.</p>
     */
    public AIGWLLMModelPriceBillingItem [] getPriceItems() {
        return this.PriceItems;
    }

    /**
     * Set <p>Configured billable items and unit prices. All billable items share the same PriceUnit.</p>
     * @param PriceItems <p>Configured billable items and unit prices. All billable items share the same PriceUnit.</p>
     */
    public void setPriceItems(AIGWLLMModelPriceBillingItem [] PriceItems) {
        this.PriceItems = PriceItems;
    }

    /**
     * Get <p>Provider ID. The bound custom provider ID is returned first. If no custom provider ID is bound, the catalog ID is returned. This parameter is omitted if no catalog ID is found.</p> 
     * @return ProviderId <p>Provider ID. The bound custom provider ID is returned first. If no custom provider ID is bound, the catalog ID is returned. This parameter is omitted if no catalog ID is found.</p>
     */
    public String getProviderId() {
        return this.ProviderId;
    }

    /**
     * Set <p>Provider ID. The bound custom provider ID is returned first. If no custom provider ID is bound, the catalog ID is returned. This parameter is omitted if no catalog ID is found.</p>
     * @param ProviderId <p>Provider ID. The bound custom provider ID is returned first. If no custom provider ID is bound, the catalog ID is returned. This parameter is omitted if no catalog ID is found.</p>
     */
    public void setProviderId(String ProviderId) {
        this.ProviderId = ProviderId;
    }

    public AIGWLLMModelPrice() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelPrice(AIGWLLMModelPrice source) {
        if (source.ModelPriceId != null) {
            this.ModelPriceId = new String(source.ModelPriceId);
        }
        if (source.ProviderName != null) {
            this.ProviderName = new String(source.ProviderName);
        }
        if (source.CustomProviderName != null) {
            this.CustomProviderName = new String(source.CustomProviderName);
        }
        if (source.CustomProviderId != null) {
            this.CustomProviderId = new String(source.CustomProviderId);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
        if (source.PriceUnit != null) {
            this.PriceUnit = new String(source.PriceUnit);
        }
        if (source.PriceType != null) {
            this.PriceType = new String(source.PriceType);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Tiers != null) {
            this.Tiers = new AIGWLLMModelPriceTier[source.Tiers.length];
            for (int i = 0; i < source.Tiers.length; i++) {
                this.Tiers[i] = new AIGWLLMModelPriceTier(source.Tiers[i]);
            }
        }
        if (source.OfficialPriceStatus != null) {
            this.OfficialPriceStatus = new AIGWOfficialModelPriceItem(source.OfficialPriceStatus);
        }
        if (source.ExtParams != null) {
            this.ExtParams = new KeyValue[source.ExtParams.length];
            for (int i = 0; i < source.ExtParams.length; i++) {
                this.ExtParams[i] = new KeyValue(source.ExtParams[i]);
            }
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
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
        if (source.SceneType != null) {
            this.SceneType = new String(source.SceneType);
        }
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.CatalogVersion != null) {
            this.CatalogVersion = new Long(source.CatalogVersion);
        }
        if (source.PriceItems != null) {
            this.PriceItems = new AIGWLLMModelPriceBillingItem[source.PriceItems.length];
            for (int i = 0; i < source.PriceItems.length; i++) {
                this.PriceItems[i] = new AIGWLLMModelPriceBillingItem(source.PriceItems[i]);
            }
        }
        if (source.ProviderId != null) {
            this.ProviderId = new String(source.ProviderId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelPriceId", this.ModelPriceId);
        this.setParamSimple(map, prefix + "ProviderName", this.ProviderName);
        this.setParamSimple(map, prefix + "CustomProviderName", this.CustomProviderName);
        this.setParamSimple(map, prefix + "CustomProviderId", this.CustomProviderId);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "Currency", this.Currency);
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);
        this.setParamSimple(map, prefix + "PriceUnit", this.PriceUnit);
        this.setParamSimple(map, prefix + "PriceType", this.PriceType);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamArrayObj(map, prefix + "Tiers.", this.Tiers);
        this.setParamObj(map, prefix + "OfficialPriceStatus.", this.OfficialPriceStatus);
        this.setParamArrayObj(map, prefix + "ExtParams.", this.ExtParams);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamArrayObj(map, prefix + "TimePeriods.", this.TimePeriods);
        this.setParamObj(map, prefix + "DefaultPrice.", this.DefaultPrice);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "CatalogVersion", this.CatalogVersion);
        this.setParamArrayObj(map, prefix + "PriceItems.", this.PriceItems);
        this.setParamSimple(map, prefix + "ProviderId", this.ProviderId);

    }
}

