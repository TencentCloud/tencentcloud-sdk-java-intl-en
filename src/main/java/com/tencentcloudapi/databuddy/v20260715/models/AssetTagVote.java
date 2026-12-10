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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AssetTagVote extends AbstractModel {

    /**
    * Primary key ID
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * Asset type. For valid values, see the AssetType definition, such as CATALOG, SCHEMA, TABLE, VIEW, MODEL, VOLUME, and FUNCTION.
    */
    @SerializedName("PropertyType")
    @Expose
    private String PropertyType;

    /**
    * Asset ID.
    */
    @SerializedName("PropertyId")
    @Expose
    private String PropertyId;

    /**
    * Tag ID.
    */
    @SerializedName("LabelId")
    @Expose
    private String LabelId;

    /**
    * Tag name.
    */
    @SerializedName("LabelName")
    @Expose
    private String LabelName;

    /**
    * Tag value ID.
    */
    @SerializedName("LabelValueId")
    @Expose
    private String LabelValueId;

    /**
    * Tag value.
    */
    @SerializedName("LabelValue")
    @Expose
    private String LabelValue;

    /**
    * Creator.
    */
    @SerializedName("Creator")
    @Expose
    private String Creator;

    /**
    * Modifier
    */
    @SerializedName("Modifier")
    @Expose
    private String Modifier;

    /**
    * Creation time.
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * Modification time.
    */
    @SerializedName("ModifiedTime")
    @Expose
    private String ModifiedTime;

    /**
    * Owner account.
    */
    @SerializedName("OwnerAccount")
    @Expose
    private String OwnerAccount;

    /**
    * Tag type. Valid values: 0=unknown, 1=governance tag, 2=custom tag, 3=attribute tag, 4=desensitization tag.
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * Delete or not
    */
    @SerializedName("Deleted")
    @Expose
    private Boolean Deleted;

    /**
     * Get Primary key ID 
     * @return Id Primary key ID
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set Primary key ID
     * @param Id Primary key ID
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get Asset type. For valid values, see the AssetType definition, such as CATALOG, SCHEMA, TABLE, VIEW, MODEL, VOLUME, and FUNCTION. 
     * @return PropertyType Asset type. For valid values, see the AssetType definition, such as CATALOG, SCHEMA, TABLE, VIEW, MODEL, VOLUME, and FUNCTION.
     */
    public String getPropertyType() {
        return this.PropertyType;
    }

    /**
     * Set Asset type. For valid values, see the AssetType definition, such as CATALOG, SCHEMA, TABLE, VIEW, MODEL, VOLUME, and FUNCTION.
     * @param PropertyType Asset type. For valid values, see the AssetType definition, such as CATALOG, SCHEMA, TABLE, VIEW, MODEL, VOLUME, and FUNCTION.
     */
    public void setPropertyType(String PropertyType) {
        this.PropertyType = PropertyType;
    }

    /**
     * Get Asset ID. 
     * @return PropertyId Asset ID.
     */
    public String getPropertyId() {
        return this.PropertyId;
    }

    /**
     * Set Asset ID.
     * @param PropertyId Asset ID.
     */
    public void setPropertyId(String PropertyId) {
        this.PropertyId = PropertyId;
    }

    /**
     * Get Tag ID. 
     * @return LabelId Tag ID.
     */
    public String getLabelId() {
        return this.LabelId;
    }

    /**
     * Set Tag ID.
     * @param LabelId Tag ID.
     */
    public void setLabelId(String LabelId) {
        this.LabelId = LabelId;
    }

    /**
     * Get Tag name. 
     * @return LabelName Tag name.
     */
    public String getLabelName() {
        return this.LabelName;
    }

    /**
     * Set Tag name.
     * @param LabelName Tag name.
     */
    public void setLabelName(String LabelName) {
        this.LabelName = LabelName;
    }

    /**
     * Get Tag value ID. 
     * @return LabelValueId Tag value ID.
     */
    public String getLabelValueId() {
        return this.LabelValueId;
    }

    /**
     * Set Tag value ID.
     * @param LabelValueId Tag value ID.
     */
    public void setLabelValueId(String LabelValueId) {
        this.LabelValueId = LabelValueId;
    }

    /**
     * Get Tag value. 
     * @return LabelValue Tag value.
     */
    public String getLabelValue() {
        return this.LabelValue;
    }

    /**
     * Set Tag value.
     * @param LabelValue Tag value.
     */
    public void setLabelValue(String LabelValue) {
        this.LabelValue = LabelValue;
    }

    /**
     * Get Creator. 
     * @return Creator Creator.
     */
    public String getCreator() {
        return this.Creator;
    }

    /**
     * Set Creator.
     * @param Creator Creator.
     */
    public void setCreator(String Creator) {
        this.Creator = Creator;
    }

    /**
     * Get Modifier 
     * @return Modifier Modifier
     */
    public String getModifier() {
        return this.Modifier;
    }

    /**
     * Set Modifier
     * @param Modifier Modifier
     */
    public void setModifier(String Modifier) {
        this.Modifier = Modifier;
    }

    /**
     * Get Creation time. 
     * @return CreateTime Creation time.
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set Creation time.
     * @param CreateTime Creation time.
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get Modification time. 
     * @return ModifiedTime Modification time.
     */
    public String getModifiedTime() {
        return this.ModifiedTime;
    }

    /**
     * Set Modification time.
     * @param ModifiedTime Modification time.
     */
    public void setModifiedTime(String ModifiedTime) {
        this.ModifiedTime = ModifiedTime;
    }

    /**
     * Get Owner account. 
     * @return OwnerAccount Owner account.
     */
    public String getOwnerAccount() {
        return this.OwnerAccount;
    }

    /**
     * Set Owner account.
     * @param OwnerAccount Owner account.
     */
    public void setOwnerAccount(String OwnerAccount) {
        this.OwnerAccount = OwnerAccount;
    }

    /**
     * Get Tag type. Valid values: 0=unknown, 1=governance tag, 2=custom tag, 3=attribute tag, 4=desensitization tag. 
     * @return Type Tag type. Valid values: 0=unknown, 1=governance tag, 2=custom tag, 3=attribute tag, 4=desensitization tag.
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set Tag type. Valid values: 0=unknown, 1=governance tag, 2=custom tag, 3=attribute tag, 4=desensitization tag.
     * @param Type Tag type. Valid values: 0=unknown, 1=governance tag, 2=custom tag, 3=attribute tag, 4=desensitization tag.
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get Delete or not 
     * @return Deleted Delete or not
     */
    public Boolean getDeleted() {
        return this.Deleted;
    }

    /**
     * Set Delete or not
     * @param Deleted Delete or not
     */
    public void setDeleted(Boolean Deleted) {
        this.Deleted = Deleted;
    }

    public AssetTagVote() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AssetTagVote(AssetTagVote source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.PropertyType != null) {
            this.PropertyType = new String(source.PropertyType);
        }
        if (source.PropertyId != null) {
            this.PropertyId = new String(source.PropertyId);
        }
        if (source.LabelId != null) {
            this.LabelId = new String(source.LabelId);
        }
        if (source.LabelName != null) {
            this.LabelName = new String(source.LabelName);
        }
        if (source.LabelValueId != null) {
            this.LabelValueId = new String(source.LabelValueId);
        }
        if (source.LabelValue != null) {
            this.LabelValue = new String(source.LabelValue);
        }
        if (source.Creator != null) {
            this.Creator = new String(source.Creator);
        }
        if (source.Modifier != null) {
            this.Modifier = new String(source.Modifier);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifiedTime != null) {
            this.ModifiedTime = new String(source.ModifiedTime);
        }
        if (source.OwnerAccount != null) {
            this.OwnerAccount = new String(source.OwnerAccount);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.Deleted != null) {
            this.Deleted = new Boolean(source.Deleted);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "PropertyType", this.PropertyType);
        this.setParamSimple(map, prefix + "PropertyId", this.PropertyId);
        this.setParamSimple(map, prefix + "LabelId", this.LabelId);
        this.setParamSimple(map, prefix + "LabelName", this.LabelName);
        this.setParamSimple(map, prefix + "LabelValueId", this.LabelValueId);
        this.setParamSimple(map, prefix + "LabelValue", this.LabelValue);
        this.setParamSimple(map, prefix + "Creator", this.Creator);
        this.setParamSimple(map, prefix + "Modifier", this.Modifier);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifiedTime", this.ModifiedTime);
        this.setParamSimple(map, prefix + "OwnerAccount", this.OwnerAccount);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Deleted", this.Deleted);

    }
}

