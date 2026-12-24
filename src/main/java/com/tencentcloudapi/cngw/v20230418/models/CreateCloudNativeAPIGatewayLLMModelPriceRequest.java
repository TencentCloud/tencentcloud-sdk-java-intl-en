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

public class CreateCloudNativeAPIGatewayLLMModelPriceRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Type of the model provider.</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>Model name.</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing supports only Fixed.</p>
    */
    @SerializedName("PriceType")
    @Expose
    private String PriceType;

    /**
    * <p>Supported pricing units include Per1KTokens, Per1MTokens, PerSecond, PerMinute, Per1KCharacters, Per10KCharacters, PerImage, PerRequest, and PerCredit. All billable items in the new format share one unit from the PriceUnits catalog.</p>
    */
    @SerializedName("PriceUnit")
    @Expose
    private String PriceUnit;

    /**
    * <p>Currency type of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
    */
    @SerializedName("Currency")
    @Expose
    private String Currency;

    /**
    * <p>Custom provider name.</p>
    */
    @SerializedName("CustomProviderName")
    @Expose
    private String CustomProviderName;

    /**
    * <p>Custom provider ID. Only IDs with the provider- prefix are bound. If this parameter is not passed or is an empty string, no binding is performed. Other values are ignored and are neither stored nor delivered.</p>
    */
    @SerializedName("CustomProviderId")
    @Expose
    private String CustomProviderId;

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
    * <p>Cache hit model input unit price.</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
    * <p>Model tiered price.</p>
    */
    @SerializedName("Tiers")
    @Expose
    private AIGWLLMModelPriceTier [] Tiers;

    /**
    * <p>Time-based pricing configuration.</p>
    */
    @SerializedName("TimePeriods")
    @Expose
    private AIGWModelPriceTimePeriodItem [] TimePeriods;

    /**
    * <p>Default unit price when time-based billing does not hit any time period.</p>
    */
    @SerializedName("DefaultPrice")
    @Expose
    private AIGWModelPriceDefaultPrice DefaultPrice;

    /**
    * <p>Additional parameters.</p>
    */
    @SerializedName("ExtParams")
    @Expose
    private KeyValue [] ExtParams;

    /**
    * <p>Model scenarios support Chat, Embedding, Rerank, Video, ASR, TTS, and Image. For multimodal creation, use the scenarios returned by the directory.</p>
    */
    @SerializedName("SceneType")
    @Expose
    private String SceneType;

    /**
    * <p>Stable ID returned by the catalog API. The new ID is a 32-bit UUID without hyphens and is compatible with historical IDs, with a maximum length of 64 characters. Required for multimodal creation.</p>
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * <p>Catalog version being enabled. Required for multimodal creation.</p>
    */
    @SerializedName("CatalogVersion")
    @Expose
    private Long CatalogVersion;

    /**
    * <p>For multimodal creation, enter 1 to 256 catalog billable items and unit prices, with a maximum of 65535 bytes after serialization.</p>
    */
    @SerializedName("PriceItems")
    @Expose
    private AIGWLLMModelPriceBillingItem [] PriceItems;

    /**
     * Get <p>Gateway instance ID.</p> 
     * @return GatewayId <p>Gateway instance ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance ID.</p>
     * @param GatewayId <p>Gateway instance ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Type of the model provider.</p> 
     * @return Provider <p>Type of the model provider.</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>Type of the model provider.</p>
     * @param Provider <p>Type of the model provider.</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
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
     * Get <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing supports only Fixed.</p> 
     * @return PriceType <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing supports only Fixed.</p>
     */
    public String getPriceType() {
        return this.PriceType;
    }

    /**
     * Set <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing supports only Fixed.</p>
     * @param PriceType <p>Supported unit price types include Fixed, Tiered, and TimeBased. Multimodal pricing supports only Fixed.</p>
     */
    public void setPriceType(String PriceType) {
        this.PriceType = PriceType;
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
     * Get <p>Currency type of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p> 
     * @return Currency <p>Currency type of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>Currency type of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     * @param Currency <p>Currency type of the model unit price.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     */
    public void setCurrency(String Currency) {
        this.Currency = Currency;
    }

    /**
     * Get <p>Custom provider name.</p> 
     * @return CustomProviderName <p>Custom provider name.</p>
     */
    public String getCustomProviderName() {
        return this.CustomProviderName;
    }

    /**
     * Set <p>Custom provider name.</p>
     * @param CustomProviderName <p>Custom provider name.</p>
     */
    public void setCustomProviderName(String CustomProviderName) {
        this.CustomProviderName = CustomProviderName;
    }

    /**
     * Get <p>Custom provider ID. Only IDs with the provider- prefix are bound. If this parameter is not passed or is an empty string, no binding is performed. Other values are ignored and are neither stored nor delivered.</p> 
     * @return CustomProviderId <p>Custom provider ID. Only IDs with the provider- prefix are bound. If this parameter is not passed or is an empty string, no binding is performed. Other values are ignored and are neither stored nor delivered.</p>
     */
    public String getCustomProviderId() {
        return this.CustomProviderId;
    }

    /**
     * Set <p>Custom provider ID. Only IDs with the provider- prefix are bound. If this parameter is not passed or is an empty string, no binding is performed. Other values are ignored and are neither stored nor delivered.</p>
     * @param CustomProviderId <p>Custom provider ID. Only IDs with the provider- prefix are bound. If this parameter is not passed or is an empty string, no binding is performed. Other values are ignored and are neither stored nor delivered.</p>
     */
    public void setCustomProviderId(String CustomProviderId) {
        this.CustomProviderId = CustomProviderId;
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
     * Get <p>Model tiered price.</p> 
     * @return Tiers <p>Model tiered price.</p>
     */
    public AIGWLLMModelPriceTier [] getTiers() {
        return this.Tiers;
    }

    /**
     * Set <p>Model tiered price.</p>
     * @param Tiers <p>Model tiered price.</p>
     */
    public void setTiers(AIGWLLMModelPriceTier [] Tiers) {
        this.Tiers = Tiers;
    }

    /**
     * Get <p>Time-based pricing configuration.</p> 
     * @return TimePeriods <p>Time-based pricing configuration.</p>
     */
    public AIGWModelPriceTimePeriodItem [] getTimePeriods() {
        return this.TimePeriods;
    }

    /**
     * Set <p>Time-based pricing configuration.</p>
     * @param TimePeriods <p>Time-based pricing configuration.</p>
     */
    public void setTimePeriods(AIGWModelPriceTimePeriodItem [] TimePeriods) {
        this.TimePeriods = TimePeriods;
    }

    /**
     * Get <p>Default unit price when time-based billing does not hit any time period.</p> 
     * @return DefaultPrice <p>Default unit price when time-based billing does not hit any time period.</p>
     */
    public AIGWModelPriceDefaultPrice getDefaultPrice() {
        return this.DefaultPrice;
    }

    /**
     * Set <p>Default unit price when time-based billing does not hit any time period.</p>
     * @param DefaultPrice <p>Default unit price when time-based billing does not hit any time period.</p>
     */
    public void setDefaultPrice(AIGWModelPriceDefaultPrice DefaultPrice) {
        this.DefaultPrice = DefaultPrice;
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
     * Get <p>Model scenarios support Chat, Embedding, Rerank, Video, ASR, TTS, and Image. For multimodal creation, use the scenarios returned by the directory.</p> 
     * @return SceneType <p>Model scenarios support Chat, Embedding, Rerank, Video, ASR, TTS, and Image. For multimodal creation, use the scenarios returned by the directory.</p>
     */
    public String getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>Model scenarios support Chat, Embedding, Rerank, Video, ASR, TTS, and Image. For multimodal creation, use the scenarios returned by the directory.</p>
     * @param SceneType <p>Model scenarios support Chat, Embedding, Rerank, Video, ASR, TTS, and Image. For multimodal creation, use the scenarios returned by the directory.</p>
     */
    public void setSceneType(String SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get <p>Stable ID returned by the catalog API. The new ID is a 32-bit UUID without hyphens and is compatible with historical IDs, with a maximum length of 64 characters. Required for multimodal creation.</p> 
     * @return CatalogId <p>Stable ID returned by the catalog API. The new ID is a 32-bit UUID without hyphens and is compatible with historical IDs, with a maximum length of 64 characters. Required for multimodal creation.</p>
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set <p>Stable ID returned by the catalog API. The new ID is a 32-bit UUID without hyphens and is compatible with historical IDs, with a maximum length of 64 characters. Required for multimodal creation.</p>
     * @param CatalogId <p>Stable ID returned by the catalog API. The new ID is a 32-bit UUID without hyphens and is compatible with historical IDs, with a maximum length of 64 characters. Required for multimodal creation.</p>
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get <p>Catalog version being enabled. Required for multimodal creation.</p> 
     * @return CatalogVersion <p>Catalog version being enabled. Required for multimodal creation.</p>
     */
    public Long getCatalogVersion() {
        return this.CatalogVersion;
    }

    /**
     * Set <p>Catalog version being enabled. Required for multimodal creation.</p>
     * @param CatalogVersion <p>Catalog version being enabled. Required for multimodal creation.</p>
     */
    public void setCatalogVersion(Long CatalogVersion) {
        this.CatalogVersion = CatalogVersion;
    }

    /**
     * Get <p>For multimodal creation, enter 1 to 256 catalog billable items and unit prices, with a maximum of 65535 bytes after serialization.</p> 
     * @return PriceItems <p>For multimodal creation, enter 1 to 256 catalog billable items and unit prices, with a maximum of 65535 bytes after serialization.</p>
     */
    public AIGWLLMModelPriceBillingItem [] getPriceItems() {
        return this.PriceItems;
    }

    /**
     * Set <p>For multimodal creation, enter 1 to 256 catalog billable items and unit prices, with a maximum of 65535 bytes after serialization.</p>
     * @param PriceItems <p>For multimodal creation, enter 1 to 256 catalog billable items and unit prices, with a maximum of 65535 bytes after serialization.</p>
     */
    public void setPriceItems(AIGWLLMModelPriceBillingItem [] PriceItems) {
        this.PriceItems = PriceItems;
    }

    public CreateCloudNativeAPIGatewayLLMModelPriceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayLLMModelPriceRequest(CreateCloudNativeAPIGatewayLLMModelPriceRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.PriceType != null) {
            this.PriceType = new String(source.PriceType);
        }
        if (source.PriceUnit != null) {
            this.PriceUnit = new String(source.PriceUnit);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
        if (source.CustomProviderName != null) {
            this.CustomProviderName = new String(source.CustomProviderName);
        }
        if (source.CustomProviderId != null) {
            this.CustomProviderId = new String(source.CustomProviderId);
        }
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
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
        if (source.ExtParams != null) {
            this.ExtParams = new KeyValue[source.ExtParams.length];
            for (int i = 0; i < source.ExtParams.length; i++) {
                this.ExtParams[i] = new KeyValue(source.ExtParams[i]);
            }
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
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "PriceType", this.PriceType);
        this.setParamSimple(map, prefix + "PriceUnit", this.PriceUnit);
        this.setParamSimple(map, prefix + "Currency", this.Currency);
        this.setParamSimple(map, prefix + "CustomProviderName", this.CustomProviderName);
        this.setParamSimple(map, prefix + "CustomProviderId", this.CustomProviderId);
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);
        this.setParamArrayObj(map, prefix + "Tiers.", this.Tiers);
        this.setParamArrayObj(map, prefix + "TimePeriods.", this.TimePeriods);
        this.setParamObj(map, prefix + "DefaultPrice.", this.DefaultPrice);
        this.setParamArrayObj(map, prefix + "ExtParams.", this.ExtParams);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "CatalogVersion", this.CatalogVersion);
        this.setParamArrayObj(map, prefix + "PriceItems.", this.PriceItems);

    }
}

