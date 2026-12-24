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

public class AIGWMAGInfo extends AbstractModel {

    /**
    * <p>MAG ID</p>
    */
    @SerializedName("MagId")
    @Expose
    private String MagId;

    /**
    * <p>MAG name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>MAG description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Model list.</p>
    */
    @SerializedName("ModelNames")
    @Expose
    private String [] ModelNames;

    /**
    * <p>Number of included models.</p>
    */
    @SerializedName("ModelCount")
    @Expose
    private Long ModelCount;

    /**
    * <p>Number of referenced authorization records.</p>
    */
    @SerializedName("ReferencedByCount")
    @Expose
    private Long ReferencedByCount;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>Modification time.</p>
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
    * <p>Model + provider details.</p>
    */
    @SerializedName("AllowedModels")
    @Expose
    private AIGWAllowedModel [] AllowedModels;

    /**
     * Get <p>MAG ID</p> 
     * @return MagId <p>MAG ID</p>
     */
    public String getMagId() {
        return this.MagId;
    }

    /**
     * Set <p>MAG ID</p>
     * @param MagId <p>MAG ID</p>
     */
    public void setMagId(String MagId) {
        this.MagId = MagId;
    }

    /**
     * Get <p>MAG name.</p> 
     * @return Name <p>MAG name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>MAG name.</p>
     * @param Name <p>MAG name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>MAG description.</p> 
     * @return Description <p>MAG description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>MAG description.</p>
     * @param Description <p>MAG description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Model list.</p> 
     * @return ModelNames <p>Model list.</p>
     */
    public String [] getModelNames() {
        return this.ModelNames;
    }

    /**
     * Set <p>Model list.</p>
     * @param ModelNames <p>Model list.</p>
     */
    public void setModelNames(String [] ModelNames) {
        this.ModelNames = ModelNames;
    }

    /**
     * Get <p>Number of included models.</p> 
     * @return ModelCount <p>Number of included models.</p>
     */
    public Long getModelCount() {
        return this.ModelCount;
    }

    /**
     * Set <p>Number of included models.</p>
     * @param ModelCount <p>Number of included models.</p>
     */
    public void setModelCount(Long ModelCount) {
        this.ModelCount = ModelCount;
    }

    /**
     * Get <p>Number of referenced authorization records.</p> 
     * @return ReferencedByCount <p>Number of referenced authorization records.</p>
     */
    public Long getReferencedByCount() {
        return this.ReferencedByCount;
    }

    /**
     * Set <p>Number of referenced authorization records.</p>
     * @param ReferencedByCount <p>Number of referenced authorization records.</p>
     */
    public void setReferencedByCount(Long ReferencedByCount) {
        this.ReferencedByCount = ReferencedByCount;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreatedAt <p>Creation time.</p>
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreatedAt <p>Creation time.</p>
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>Modification time.</p> 
     * @return UpdatedAt <p>Modification time.</p>
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>Modification time.</p>
     * @param UpdatedAt <p>Modification time.</p>
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    /**
     * Get <p>Model + provider details.</p> 
     * @return AllowedModels <p>Model + provider details.</p>
     */
    public AIGWAllowedModel [] getAllowedModels() {
        return this.AllowedModels;
    }

    /**
     * Set <p>Model + provider details.</p>
     * @param AllowedModels <p>Model + provider details.</p>
     */
    public void setAllowedModels(AIGWAllowedModel [] AllowedModels) {
        this.AllowedModels = AllowedModels;
    }

    public AIGWMAGInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMAGInfo(AIGWMAGInfo source) {
        if (source.MagId != null) {
            this.MagId = new String(source.MagId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ModelNames != null) {
            this.ModelNames = new String[source.ModelNames.length];
            for (int i = 0; i < source.ModelNames.length; i++) {
                this.ModelNames[i] = new String(source.ModelNames[i]);
            }
        }
        if (source.ModelCount != null) {
            this.ModelCount = new Long(source.ModelCount);
        }
        if (source.ReferencedByCount != null) {
            this.ReferencedByCount = new Long(source.ReferencedByCount);
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
        if (source.AllowedModels != null) {
            this.AllowedModels = new AIGWAllowedModel[source.AllowedModels.length];
            for (int i = 0; i < source.AllowedModels.length; i++) {
                this.AllowedModels[i] = new AIGWAllowedModel(source.AllowedModels[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MagId", this.MagId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArraySimple(map, prefix + "ModelNames.", this.ModelNames);
        this.setParamSimple(map, prefix + "ModelCount", this.ModelCount);
        this.setParamSimple(map, prefix + "ReferencedByCount", this.ReferencedByCount);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);
        this.setParamArrayObj(map, prefix + "AllowedModels.", this.AllowedModels);

    }
}

