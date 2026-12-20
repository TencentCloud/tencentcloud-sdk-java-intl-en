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

public class Model extends AbstractModel {

    /**
    * <p>Model name.</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>Model ID.</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>Model id alias list</p>
    */
    @SerializedName("ExtraModelIds")
    @Expose
    private String [] ExtraModelIds;

    /**
    * <p>Model display name.</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>Model description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Model overview.</p>
    */
    @SerializedName("Summary")
    @Expose
    private String Summary;

    /**
    * <p>Model type. Parameter values: Text, Vision, Multimodal, Speech, Embedding.</p><p>Enumeration values:</p><ul><li>Text: language model</li><li>Vision: vision model</li><li>Multimodal: multimodal model</li></ul>
    */
    @SerializedName("ModelType")
    @Expose
    private String ModelType;

    /**
    * <p>Model brand.</p>
    */
    @SerializedName("Brand")
    @Expose
    private String Brand;

    /**
    * <p>Model icon.</p>
    */
    @SerializedName("ModelImage")
    @Expose
    private ModelImage ModelImage;

    /**
    * <p>Model provider.</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>Model provider details of markdown native content</p>
    */
    @SerializedName("ProviderIntroduction")
    @Expose
    private String ProviderIntroduction;

    /**
    * <p>Model status. Value: online, offline.</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Tag list.</p>
    */
    @SerializedName("Tags")
    @Expose
    private String [] Tags;

    /**
    * <p>Billing information list.</p>
    */
    @SerializedName("ModelChargingInfo")
    @Expose
    private ModelChargingInfo [] ModelChargingInfo;

    /**
    * <p>Model specification.</p>
    */
    @SerializedName("ModelSpec")
    @Expose
    private ModelSpec ModelSpec;

    /**
    * <p>Release time.</p>
    */
    @SerializedName("ReleaseAt")
    @Expose
    private String ReleaseAt;

    /**
    * <p>Recommended sequence. A smaller value indicates a higher position.</p>
    */
    @SerializedName("RecommendWeight")
    @Expose
    private Long RecommendWeight;

    /**
    * <p>Model access information, including the availability configuration of the model in each site and region. If empty, it means no regional information is configured and the model is unavailable.</p>
    */
    @SerializedName("ModelAccessInfo")
    @Expose
    private ModelAccessInfo ModelAccessInfo;

    /**
    * <p>Trial package information.</p>
    */
    @SerializedName("FreeTrialInfo")
    @Expose
    private ModelFreeTrialInfo FreeTrialInfo;

    /**
    * <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p>
    */
    @SerializedName("OfflineAt")
    @Expose
    private String OfflineAt;

    /**
    * <p>Cessation of purchase time</p>
    */
    @SerializedName("DiscontinuedAt")
    @Expose
    private String DiscontinuedAt;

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
     * Get <p>Model ID.</p> 
     * @return ModelId <p>Model ID.</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>Model ID.</p>
     * @param ModelId <p>Model ID.</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>Model id alias list</p> 
     * @return ExtraModelIds <p>Model id alias list</p>
     */
    public String [] getExtraModelIds() {
        return this.ExtraModelIds;
    }

    /**
     * Set <p>Model id alias list</p>
     * @param ExtraModelIds <p>Model id alias list</p>
     */
    public void setExtraModelIds(String [] ExtraModelIds) {
        this.ExtraModelIds = ExtraModelIds;
    }

    /**
     * Get <p>Model display name.</p> 
     * @return DisplayName <p>Model display name.</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>Model display name.</p>
     * @param DisplayName <p>Model display name.</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>Model description.</p> 
     * @return Description <p>Model description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Model description.</p>
     * @param Description <p>Model description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Model overview.</p> 
     * @return Summary <p>Model overview.</p>
     */
    public String getSummary() {
        return this.Summary;
    }

    /**
     * Set <p>Model overview.</p>
     * @param Summary <p>Model overview.</p>
     */
    public void setSummary(String Summary) {
        this.Summary = Summary;
    }

    /**
     * Get <p>Model type. Parameter values: Text, Vision, Multimodal, Speech, Embedding.</p><p>Enumeration values:</p><ul><li>Text: language model</li><li>Vision: vision model</li><li>Multimodal: multimodal model</li></ul> 
     * @return ModelType <p>Model type. Parameter values: Text, Vision, Multimodal, Speech, Embedding.</p><p>Enumeration values:</p><ul><li>Text: language model</li><li>Vision: vision model</li><li>Multimodal: multimodal model</li></ul>
     */
    public String getModelType() {
        return this.ModelType;
    }

    /**
     * Set <p>Model type. Parameter values: Text, Vision, Multimodal, Speech, Embedding.</p><p>Enumeration values:</p><ul><li>Text: language model</li><li>Vision: vision model</li><li>Multimodal: multimodal model</li></ul>
     * @param ModelType <p>Model type. Parameter values: Text, Vision, Multimodal, Speech, Embedding.</p><p>Enumeration values:</p><ul><li>Text: language model</li><li>Vision: vision model</li><li>Multimodal: multimodal model</li></ul>
     */
    public void setModelType(String ModelType) {
        this.ModelType = ModelType;
    }

    /**
     * Get <p>Model brand.</p> 
     * @return Brand <p>Model brand.</p>
     */
    public String getBrand() {
        return this.Brand;
    }

    /**
     * Set <p>Model brand.</p>
     * @param Brand <p>Model brand.</p>
     */
    public void setBrand(String Brand) {
        this.Brand = Brand;
    }

    /**
     * Get <p>Model icon.</p> 
     * @return ModelImage <p>Model icon.</p>
     */
    public ModelImage getModelImage() {
        return this.ModelImage;
    }

    /**
     * Set <p>Model icon.</p>
     * @param ModelImage <p>Model icon.</p>
     */
    public void setModelImage(ModelImage ModelImage) {
        this.ModelImage = ModelImage;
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
     * Get <p>Model provider details of markdown native content</p> 
     * @return ProviderIntroduction <p>Model provider details of markdown native content</p>
     */
    public String getProviderIntroduction() {
        return this.ProviderIntroduction;
    }

    /**
     * Set <p>Model provider details of markdown native content</p>
     * @param ProviderIntroduction <p>Model provider details of markdown native content</p>
     */
    public void setProviderIntroduction(String ProviderIntroduction) {
        this.ProviderIntroduction = ProviderIntroduction;
    }

    /**
     * Get <p>Model status. Value: online, offline.</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li></ul> 
     * @return Status <p>Model status. Value: online, offline.</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Model status. Value: online, offline.</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li></ul>
     * @param Status <p>Model status. Value: online, offline.</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Tag list.</p> 
     * @return Tags <p>Tag list.</p>
     */
    public String [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Tag list.</p>
     * @param Tags <p>Tag list.</p>
     */
    public void setTags(String [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Billing information list.</p> 
     * @return ModelChargingInfo <p>Billing information list.</p>
     */
    public ModelChargingInfo [] getModelChargingInfo() {
        return this.ModelChargingInfo;
    }

    /**
     * Set <p>Billing information list.</p>
     * @param ModelChargingInfo <p>Billing information list.</p>
     */
    public void setModelChargingInfo(ModelChargingInfo [] ModelChargingInfo) {
        this.ModelChargingInfo = ModelChargingInfo;
    }

    /**
     * Get <p>Model specification.</p> 
     * @return ModelSpec <p>Model specification.</p>
     */
    public ModelSpec getModelSpec() {
        return this.ModelSpec;
    }

    /**
     * Set <p>Model specification.</p>
     * @param ModelSpec <p>Model specification.</p>
     */
    public void setModelSpec(ModelSpec ModelSpec) {
        this.ModelSpec = ModelSpec;
    }

    /**
     * Get <p>Release time.</p> 
     * @return ReleaseAt <p>Release time.</p>
     */
    public String getReleaseAt() {
        return this.ReleaseAt;
    }

    /**
     * Set <p>Release time.</p>
     * @param ReleaseAt <p>Release time.</p>
     */
    public void setReleaseAt(String ReleaseAt) {
        this.ReleaseAt = ReleaseAt;
    }

    /**
     * Get <p>Recommended sequence. A smaller value indicates a higher position.</p> 
     * @return RecommendWeight <p>Recommended sequence. A smaller value indicates a higher position.</p>
     */
    public Long getRecommendWeight() {
        return this.RecommendWeight;
    }

    /**
     * Set <p>Recommended sequence. A smaller value indicates a higher position.</p>
     * @param RecommendWeight <p>Recommended sequence. A smaller value indicates a higher position.</p>
     */
    public void setRecommendWeight(Long RecommendWeight) {
        this.RecommendWeight = RecommendWeight;
    }

    /**
     * Get <p>Model access information, including the availability configuration of the model in each site and region. If empty, it means no regional information is configured and the model is unavailable.</p> 
     * @return ModelAccessInfo <p>Model access information, including the availability configuration of the model in each site and region. If empty, it means no regional information is configured and the model is unavailable.</p>
     */
    public ModelAccessInfo getModelAccessInfo() {
        return this.ModelAccessInfo;
    }

    /**
     * Set <p>Model access information, including the availability configuration of the model in each site and region. If empty, it means no regional information is configured and the model is unavailable.</p>
     * @param ModelAccessInfo <p>Model access information, including the availability configuration of the model in each site and region. If empty, it means no regional information is configured and the model is unavailable.</p>
     */
    public void setModelAccessInfo(ModelAccessInfo ModelAccessInfo) {
        this.ModelAccessInfo = ModelAccessInfo;
    }

    /**
     * Get <p>Trial package information.</p> 
     * @return FreeTrialInfo <p>Trial package information.</p>
     */
    public ModelFreeTrialInfo getFreeTrialInfo() {
        return this.FreeTrialInfo;
    }

    /**
     * Set <p>Trial package information.</p>
     * @param FreeTrialInfo <p>Trial package information.</p>
     */
    public void setFreeTrialInfo(ModelFreeTrialInfo FreeTrialInfo) {
        this.FreeTrialInfo = FreeTrialInfo;
    }

    /**
     * Get <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p> 
     * @return OfflineAt <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p>
     */
    public String getOfflineAt() {
        return this.OfflineAt;
    }

    /**
     * Set <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p>
     * @param OfflineAt <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p>
     */
    public void setOfflineAt(String OfflineAt) {
        this.OfflineAt = OfflineAt;
    }

    /**
     * Get <p>Cessation of purchase time</p> 
     * @return DiscontinuedAt <p>Cessation of purchase time</p>
     */
    public String getDiscontinuedAt() {
        return this.DiscontinuedAt;
    }

    /**
     * Set <p>Cessation of purchase time</p>
     * @param DiscontinuedAt <p>Cessation of purchase time</p>
     */
    public void setDiscontinuedAt(String DiscontinuedAt) {
        this.DiscontinuedAt = DiscontinuedAt;
    }

    public Model() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Model(Model source) {
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.ExtraModelIds != null) {
            this.ExtraModelIds = new String[source.ExtraModelIds.length];
            for (int i = 0; i < source.ExtraModelIds.length; i++) {
                this.ExtraModelIds[i] = new String(source.ExtraModelIds[i]);
            }
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Summary != null) {
            this.Summary = new String(source.Summary);
        }
        if (source.ModelType != null) {
            this.ModelType = new String(source.ModelType);
        }
        if (source.Brand != null) {
            this.Brand = new String(source.Brand);
        }
        if (source.ModelImage != null) {
            this.ModelImage = new ModelImage(source.ModelImage);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.ProviderIntroduction != null) {
            this.ProviderIntroduction = new String(source.ProviderIntroduction);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Tags != null) {
            this.Tags = new String[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new String(source.Tags[i]);
            }
        }
        if (source.ModelChargingInfo != null) {
            this.ModelChargingInfo = new ModelChargingInfo[source.ModelChargingInfo.length];
            for (int i = 0; i < source.ModelChargingInfo.length; i++) {
                this.ModelChargingInfo[i] = new ModelChargingInfo(source.ModelChargingInfo[i]);
            }
        }
        if (source.ModelSpec != null) {
            this.ModelSpec = new ModelSpec(source.ModelSpec);
        }
        if (source.ReleaseAt != null) {
            this.ReleaseAt = new String(source.ReleaseAt);
        }
        if (source.RecommendWeight != null) {
            this.RecommendWeight = new Long(source.RecommendWeight);
        }
        if (source.ModelAccessInfo != null) {
            this.ModelAccessInfo = new ModelAccessInfo(source.ModelAccessInfo);
        }
        if (source.FreeTrialInfo != null) {
            this.FreeTrialInfo = new ModelFreeTrialInfo(source.FreeTrialInfo);
        }
        if (source.OfflineAt != null) {
            this.OfflineAt = new String(source.OfflineAt);
        }
        if (source.DiscontinuedAt != null) {
            this.DiscontinuedAt = new String(source.DiscontinuedAt);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamArraySimple(map, prefix + "ExtraModelIds.", this.ExtraModelIds);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Summary", this.Summary);
        this.setParamSimple(map, prefix + "ModelType", this.ModelType);
        this.setParamSimple(map, prefix + "Brand", this.Brand);
        this.setParamObj(map, prefix + "ModelImage.", this.ModelImage);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "ProviderIntroduction", this.ProviderIntroduction);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArraySimple(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "ModelChargingInfo.", this.ModelChargingInfo);
        this.setParamObj(map, prefix + "ModelSpec.", this.ModelSpec);
        this.setParamSimple(map, prefix + "ReleaseAt", this.ReleaseAt);
        this.setParamSimple(map, prefix + "RecommendWeight", this.RecommendWeight);
        this.setParamObj(map, prefix + "ModelAccessInfo.", this.ModelAccessInfo);
        this.setParamObj(map, prefix + "FreeTrialInfo.", this.FreeTrialInfo);
        this.setParamSimple(map, prefix + "OfflineAt", this.OfflineAt);
        this.setParamSimple(map, prefix + "DiscontinuedAt", this.DiscontinuedAt);

    }
}

