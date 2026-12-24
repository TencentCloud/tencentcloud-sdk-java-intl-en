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

public class AIGWLLMModelBillingCatalog extends AbstractModel {

    /**
    * Stable catalog ID. The new ID is a 32-bit UUID without hyphens, which is used by the client as the return value.
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * Catalog version. Submit it as-is when saving the unit price.
    */
    @SerializedName("CatalogVersion")
    @Expose
    private Long CatalogVersion;

    /**
    * Vendor type identifier.
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * Model ID.
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * Display name of the model in the catalog.
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * Non-chat scenarios: Embedding / Rerank / Video / ASR / TTS / Image.
    */
    @SerializedName("SceneType")
    @Expose
    private String SceneType;

    /**
    * Optional array of pricing units. It must be non-empty and contain no duplicate units, and only include adapted units of the same dimension. When creating a unit price, select one PriceUnit to submit.
    */
    @SerializedName("PriceUnits")
    @Expose
    private String [] PriceUnits;

    /**
    * Operation display information. It is not used for billing selection.
    */
    @SerializedName("SupportedOperations")
    @Expose
    private String [] SupportedOperations;

    /**
    * Fixed billable item definition. Unit, Metric, or Conditions are not returned.
    */
    @SerializedName("PriceItemDefinitions")
    @Expose
    private AIGWLLMModelBillingItemDefinition [] PriceItemDefinitions;

    /**
    * Minimum gateway version. For multimodal pricing in this release, the minimum version is 3.9.9.
    */
    @SerializedName("MinGatewayVersion")
    @Expose
    private String MinGatewayVersion;

    /**
    * Indicates whether the catalog is available. Currently, only available items are returned.
    */
    @SerializedName("Available")
    @Expose
    private Boolean Available;

    /**
    * Reason why the catalog is unavailable. Currently, unavailable catalogs are filtered out, so this field is usually omitted.
    */
    @SerializedName("UnavailableReason")
    @Expose
    private String UnavailableReason;

    /**
     * Get Stable catalog ID. The new ID is a 32-bit UUID without hyphens, which is used by the client as the return value. 
     * @return CatalogId Stable catalog ID. The new ID is a 32-bit UUID without hyphens, which is used by the client as the return value.
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set Stable catalog ID. The new ID is a 32-bit UUID without hyphens, which is used by the client as the return value.
     * @param CatalogId Stable catalog ID. The new ID is a 32-bit UUID without hyphens, which is used by the client as the return value.
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get Catalog version. Submit it as-is when saving the unit price. 
     * @return CatalogVersion Catalog version. Submit it as-is when saving the unit price.
     */
    public Long getCatalogVersion() {
        return this.CatalogVersion;
    }

    /**
     * Set Catalog version. Submit it as-is when saving the unit price.
     * @param CatalogVersion Catalog version. Submit it as-is when saving the unit price.
     */
    public void setCatalogVersion(Long CatalogVersion) {
        this.CatalogVersion = CatalogVersion;
    }

    /**
     * Get Vendor type identifier. 
     * @return Provider Vendor type identifier.
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set Vendor type identifier.
     * @param Provider Vendor type identifier.
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get Model ID. 
     * @return ModelName Model ID.
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set Model ID.
     * @param ModelName Model ID.
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get Display name of the model in the catalog. 
     * @return DisplayName Display name of the model in the catalog.
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set Display name of the model in the catalog.
     * @param DisplayName Display name of the model in the catalog.
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get Non-chat scenarios: Embedding / Rerank / Video / ASR / TTS / Image. 
     * @return SceneType Non-chat scenarios: Embedding / Rerank / Video / ASR / TTS / Image.
     */
    public String getSceneType() {
        return this.SceneType;
    }

    /**
     * Set Non-chat scenarios: Embedding / Rerank / Video / ASR / TTS / Image.
     * @param SceneType Non-chat scenarios: Embedding / Rerank / Video / ASR / TTS / Image.
     */
    public void setSceneType(String SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get Optional array of pricing units. It must be non-empty and contain no duplicate units, and only include adapted units of the same dimension. When creating a unit price, select one PriceUnit to submit. 
     * @return PriceUnits Optional array of pricing units. It must be non-empty and contain no duplicate units, and only include adapted units of the same dimension. When creating a unit price, select one PriceUnit to submit.
     */
    public String [] getPriceUnits() {
        return this.PriceUnits;
    }

    /**
     * Set Optional array of pricing units. It must be non-empty and contain no duplicate units, and only include adapted units of the same dimension. When creating a unit price, select one PriceUnit to submit.
     * @param PriceUnits Optional array of pricing units. It must be non-empty and contain no duplicate units, and only include adapted units of the same dimension. When creating a unit price, select one PriceUnit to submit.
     */
    public void setPriceUnits(String [] PriceUnits) {
        this.PriceUnits = PriceUnits;
    }

    /**
     * Get Operation display information. It is not used for billing selection. 
     * @return SupportedOperations Operation display information. It is not used for billing selection.
     */
    public String [] getSupportedOperations() {
        return this.SupportedOperations;
    }

    /**
     * Set Operation display information. It is not used for billing selection.
     * @param SupportedOperations Operation display information. It is not used for billing selection.
     */
    public void setSupportedOperations(String [] SupportedOperations) {
        this.SupportedOperations = SupportedOperations;
    }

    /**
     * Get Fixed billable item definition. Unit, Metric, or Conditions are not returned. 
     * @return PriceItemDefinitions Fixed billable item definition. Unit, Metric, or Conditions are not returned.
     */
    public AIGWLLMModelBillingItemDefinition [] getPriceItemDefinitions() {
        return this.PriceItemDefinitions;
    }

    /**
     * Set Fixed billable item definition. Unit, Metric, or Conditions are not returned.
     * @param PriceItemDefinitions Fixed billable item definition. Unit, Metric, or Conditions are not returned.
     */
    public void setPriceItemDefinitions(AIGWLLMModelBillingItemDefinition [] PriceItemDefinitions) {
        this.PriceItemDefinitions = PriceItemDefinitions;
    }

    /**
     * Get Minimum gateway version. For multimodal pricing in this release, the minimum version is 3.9.9. 
     * @return MinGatewayVersion Minimum gateway version. For multimodal pricing in this release, the minimum version is 3.9.9.
     */
    public String getMinGatewayVersion() {
        return this.MinGatewayVersion;
    }

    /**
     * Set Minimum gateway version. For multimodal pricing in this release, the minimum version is 3.9.9.
     * @param MinGatewayVersion Minimum gateway version. For multimodal pricing in this release, the minimum version is 3.9.9.
     */
    public void setMinGatewayVersion(String MinGatewayVersion) {
        this.MinGatewayVersion = MinGatewayVersion;
    }

    /**
     * Get Indicates whether the catalog is available. Currently, only available items are returned. 
     * @return Available Indicates whether the catalog is available. Currently, only available items are returned.
     */
    public Boolean getAvailable() {
        return this.Available;
    }

    /**
     * Set Indicates whether the catalog is available. Currently, only available items are returned.
     * @param Available Indicates whether the catalog is available. Currently, only available items are returned.
     */
    public void setAvailable(Boolean Available) {
        this.Available = Available;
    }

    /**
     * Get Reason why the catalog is unavailable. Currently, unavailable catalogs are filtered out, so this field is usually omitted. 
     * @return UnavailableReason Reason why the catalog is unavailable. Currently, unavailable catalogs are filtered out, so this field is usually omitted.
     */
    public String getUnavailableReason() {
        return this.UnavailableReason;
    }

    /**
     * Set Reason why the catalog is unavailable. Currently, unavailable catalogs are filtered out, so this field is usually omitted.
     * @param UnavailableReason Reason why the catalog is unavailable. Currently, unavailable catalogs are filtered out, so this field is usually omitted.
     */
    public void setUnavailableReason(String UnavailableReason) {
        this.UnavailableReason = UnavailableReason;
    }

    public AIGWLLMModelBillingCatalog() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelBillingCatalog(AIGWLLMModelBillingCatalog source) {
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.CatalogVersion != null) {
            this.CatalogVersion = new Long(source.CatalogVersion);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.SceneType != null) {
            this.SceneType = new String(source.SceneType);
        }
        if (source.PriceUnits != null) {
            this.PriceUnits = new String[source.PriceUnits.length];
            for (int i = 0; i < source.PriceUnits.length; i++) {
                this.PriceUnits[i] = new String(source.PriceUnits[i]);
            }
        }
        if (source.SupportedOperations != null) {
            this.SupportedOperations = new String[source.SupportedOperations.length];
            for (int i = 0; i < source.SupportedOperations.length; i++) {
                this.SupportedOperations[i] = new String(source.SupportedOperations[i]);
            }
        }
        if (source.PriceItemDefinitions != null) {
            this.PriceItemDefinitions = new AIGWLLMModelBillingItemDefinition[source.PriceItemDefinitions.length];
            for (int i = 0; i < source.PriceItemDefinitions.length; i++) {
                this.PriceItemDefinitions[i] = new AIGWLLMModelBillingItemDefinition(source.PriceItemDefinitions[i]);
            }
        }
        if (source.MinGatewayVersion != null) {
            this.MinGatewayVersion = new String(source.MinGatewayVersion);
        }
        if (source.Available != null) {
            this.Available = new Boolean(source.Available);
        }
        if (source.UnavailableReason != null) {
            this.UnavailableReason = new String(source.UnavailableReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "CatalogVersion", this.CatalogVersion);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamArraySimple(map, prefix + "PriceUnits.", this.PriceUnits);
        this.setParamArraySimple(map, prefix + "SupportedOperations.", this.SupportedOperations);
        this.setParamArrayObj(map, prefix + "PriceItemDefinitions.", this.PriceItemDefinitions);
        this.setParamSimple(map, prefix + "MinGatewayVersion", this.MinGatewayVersion);
        this.setParamSimple(map, prefix + "Available", this.Available);
        this.setParamSimple(map, prefix + "UnavailableReason", this.UnavailableReason);

    }
}

