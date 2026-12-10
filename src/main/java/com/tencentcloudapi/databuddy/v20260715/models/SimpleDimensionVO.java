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

public class SimpleDimensionVO extends AbstractModel {

    /**
    * <p>Dimension ID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Dimension identifier</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Dimension label</p>
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * <p>Dimension type: 0-common dimension, 1-time dimension, 2-dictionary dimension</p>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>Dimension description</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Dimension field name</p>
    */
    @SerializedName("ColName")
    @Expose
    private String ColName;

    /**
    * <p>Dimension parameter JSON</p>
    */
    @SerializedName("TypeParam")
    @Expose
    private DimensionTypeParamVO TypeParam;

    /**
    * <p>Dictionary code ID</p>
    */
    @SerializedName("DictCodeId")
    @Expose
    private String DictCodeId;

    /**
    * <p>Source ID</p>
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * <p>Source table information</p>
    */
    @SerializedName("Source")
    @Expose
    private SourceVO Source;

    /**
    * <p>Owner ID</p>
    */
    @SerializedName("OwnerId")
    @Expose
    private String OwnerId;

    /**
    * <p>Owner name</p>
    */
    @SerializedName("Owner")
    @Expose
    private String Owner;

    /**
    * <p>Update time (timestamp in milliseconds)</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>Logical view ID</p>
    */
    @SerializedName("LogicalViewId")
    @Expose
    private String LogicalViewId;

    /**
    * <p>Logical view name</p>
    */
    @SerializedName("LogicalViewName")
    @Expose
    private String LogicalViewName;

    /**
    * <p>Source type: 0 - data table, 1 - logical view</p>
    */
    @SerializedName("SourceCategory")
    @Expose
    private Long SourceCategory;

    /**
    * <p>Indicates whether the user has query permission for this dimension.</p>
    */
    @SerializedName("HasColumnPermission")
    @Expose
    private Boolean HasColumnPermission;

    /**
    * All source fields associated with the dimension (for dimension display in metric details/model details). Both physical tables and logical views support multiple fields and can be mixed.
    */
    @SerializedName("SourceList")
    @Expose
    private DimensionSourceVO [] SourceList;

    /**
    * Number of associated sources (= length of SourceList; 1 for a single-source dimension)
    */
    @SerializedName("SourceCount")
    @Expose
    private Long SourceCount;

    /**
     * Get <p>Dimension ID</p> 
     * @return Id <p>Dimension ID</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Dimension ID</p>
     * @param Id <p>Dimension ID</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Dimension identifier</p> 
     * @return Name <p>Dimension identifier</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Dimension identifier</p>
     * @param Name <p>Dimension identifier</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Dimension label</p> 
     * @return Label <p>Dimension label</p>
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>Dimension label</p>
     * @param Label <p>Dimension label</p>
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get <p>Dimension type: 0-common dimension, 1-time dimension, 2-dictionary dimension</p> 
     * @return Type <p>Dimension type: 0-common dimension, 1-time dimension, 2-dictionary dimension</p>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>Dimension type: 0-common dimension, 1-time dimension, 2-dictionary dimension</p>
     * @param Type <p>Dimension type: 0-common dimension, 1-time dimension, 2-dictionary dimension</p>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Dimension description</p> 
     * @return Description <p>Dimension description</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Dimension description</p>
     * @param Description <p>Dimension description</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Dimension field name</p> 
     * @return ColName <p>Dimension field name</p>
     */
    public String getColName() {
        return this.ColName;
    }

    /**
     * Set <p>Dimension field name</p>
     * @param ColName <p>Dimension field name</p>
     */
    public void setColName(String ColName) {
        this.ColName = ColName;
    }

    /**
     * Get <p>Dimension parameter JSON</p> 
     * @return TypeParam <p>Dimension parameter JSON</p>
     */
    public DimensionTypeParamVO getTypeParam() {
        return this.TypeParam;
    }

    /**
     * Set <p>Dimension parameter JSON</p>
     * @param TypeParam <p>Dimension parameter JSON</p>
     */
    public void setTypeParam(DimensionTypeParamVO TypeParam) {
        this.TypeParam = TypeParam;
    }

    /**
     * Get <p>Dictionary code ID</p> 
     * @return DictCodeId <p>Dictionary code ID</p>
     */
    public String getDictCodeId() {
        return this.DictCodeId;
    }

    /**
     * Set <p>Dictionary code ID</p>
     * @param DictCodeId <p>Dictionary code ID</p>
     */
    public void setDictCodeId(String DictCodeId) {
        this.DictCodeId = DictCodeId;
    }

    /**
     * Get <p>Source ID</p> 
     * @return SourceId <p>Source ID</p>
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set <p>Source ID</p>
     * @param SourceId <p>Source ID</p>
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get <p>Source table information</p> 
     * @return Source <p>Source table information</p>
     */
    public SourceVO getSource() {
        return this.Source;
    }

    /**
     * Set <p>Source table information</p>
     * @param Source <p>Source table information</p>
     */
    public void setSource(SourceVO Source) {
        this.Source = Source;
    }

    /**
     * Get <p>Owner ID</p> 
     * @return OwnerId <p>Owner ID</p>
     */
    public String getOwnerId() {
        return this.OwnerId;
    }

    /**
     * Set <p>Owner ID</p>
     * @param OwnerId <p>Owner ID</p>
     */
    public void setOwnerId(String OwnerId) {
        this.OwnerId = OwnerId;
    }

    /**
     * Get <p>Owner name</p> 
     * @return Owner <p>Owner name</p>
     */
    public String getOwner() {
        return this.Owner;
    }

    /**
     * Set <p>Owner name</p>
     * @param Owner <p>Owner name</p>
     */
    public void setOwner(String Owner) {
        this.Owner = Owner;
    }

    /**
     * Get <p>Update time (timestamp in milliseconds)</p> 
     * @return UpdateTime <p>Update time (timestamp in milliseconds)</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update time (timestamp in milliseconds)</p>
     * @param UpdateTime <p>Update time (timestamp in milliseconds)</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>Logical view ID</p> 
     * @return LogicalViewId <p>Logical view ID</p>
     */
    public String getLogicalViewId() {
        return this.LogicalViewId;
    }

    /**
     * Set <p>Logical view ID</p>
     * @param LogicalViewId <p>Logical view ID</p>
     */
    public void setLogicalViewId(String LogicalViewId) {
        this.LogicalViewId = LogicalViewId;
    }

    /**
     * Get <p>Logical view name</p> 
     * @return LogicalViewName <p>Logical view name</p>
     */
    public String getLogicalViewName() {
        return this.LogicalViewName;
    }

    /**
     * Set <p>Logical view name</p>
     * @param LogicalViewName <p>Logical view name</p>
     */
    public void setLogicalViewName(String LogicalViewName) {
        this.LogicalViewName = LogicalViewName;
    }

    /**
     * Get <p>Source type: 0 - data table, 1 - logical view</p> 
     * @return SourceCategory <p>Source type: 0 - data table, 1 - logical view</p>
     */
    public Long getSourceCategory() {
        return this.SourceCategory;
    }

    /**
     * Set <p>Source type: 0 - data table, 1 - logical view</p>
     * @param SourceCategory <p>Source type: 0 - data table, 1 - logical view</p>
     */
    public void setSourceCategory(Long SourceCategory) {
        this.SourceCategory = SourceCategory;
    }

    /**
     * Get <p>Indicates whether the user has query permission for this dimension.</p> 
     * @return HasColumnPermission <p>Indicates whether the user has query permission for this dimension.</p>
     */
    public Boolean getHasColumnPermission() {
        return this.HasColumnPermission;
    }

    /**
     * Set <p>Indicates whether the user has query permission for this dimension.</p>
     * @param HasColumnPermission <p>Indicates whether the user has query permission for this dimension.</p>
     */
    public void setHasColumnPermission(Boolean HasColumnPermission) {
        this.HasColumnPermission = HasColumnPermission;
    }

    /**
     * Get All source fields associated with the dimension (for dimension display in metric details/model details). Both physical tables and logical views support multiple fields and can be mixed. 
     * @return SourceList All source fields associated with the dimension (for dimension display in metric details/model details). Both physical tables and logical views support multiple fields and can be mixed.
     */
    public DimensionSourceVO [] getSourceList() {
        return this.SourceList;
    }

    /**
     * Set All source fields associated with the dimension (for dimension display in metric details/model details). Both physical tables and logical views support multiple fields and can be mixed.
     * @param SourceList All source fields associated with the dimension (for dimension display in metric details/model details). Both physical tables and logical views support multiple fields and can be mixed.
     */
    public void setSourceList(DimensionSourceVO [] SourceList) {
        this.SourceList = SourceList;
    }

    /**
     * Get Number of associated sources (= length of SourceList; 1 for a single-source dimension) 
     * @return SourceCount Number of associated sources (= length of SourceList; 1 for a single-source dimension)
     */
    public Long getSourceCount() {
        return this.SourceCount;
    }

    /**
     * Set Number of associated sources (= length of SourceList; 1 for a single-source dimension)
     * @param SourceCount Number of associated sources (= length of SourceList; 1 for a single-source dimension)
     */
    public void setSourceCount(Long SourceCount) {
        this.SourceCount = SourceCount;
    }

    public SimpleDimensionVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SimpleDimensionVO(SimpleDimensionVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ColName != null) {
            this.ColName = new String(source.ColName);
        }
        if (source.TypeParam != null) {
            this.TypeParam = new DimensionTypeParamVO(source.TypeParam);
        }
        if (source.DictCodeId != null) {
            this.DictCodeId = new String(source.DictCodeId);
        }
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.Source != null) {
            this.Source = new SourceVO(source.Source);
        }
        if (source.OwnerId != null) {
            this.OwnerId = new String(source.OwnerId);
        }
        if (source.Owner != null) {
            this.Owner = new String(source.Owner);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.LogicalViewId != null) {
            this.LogicalViewId = new String(source.LogicalViewId);
        }
        if (source.LogicalViewName != null) {
            this.LogicalViewName = new String(source.LogicalViewName);
        }
        if (source.SourceCategory != null) {
            this.SourceCategory = new Long(source.SourceCategory);
        }
        if (source.HasColumnPermission != null) {
            this.HasColumnPermission = new Boolean(source.HasColumnPermission);
        }
        if (source.SourceList != null) {
            this.SourceList = new DimensionSourceVO[source.SourceList.length];
            for (int i = 0; i < source.SourceList.length; i++) {
                this.SourceList[i] = new DimensionSourceVO(source.SourceList[i]);
            }
        }
        if (source.SourceCount != null) {
            this.SourceCount = new Long(source.SourceCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ColName", this.ColName);
        this.setParamObj(map, prefix + "TypeParam.", this.TypeParam);
        this.setParamSimple(map, prefix + "DictCodeId", this.DictCodeId);
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamObj(map, prefix + "Source.", this.Source);
        this.setParamSimple(map, prefix + "OwnerId", this.OwnerId);
        this.setParamSimple(map, prefix + "Owner", this.Owner);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "LogicalViewId", this.LogicalViewId);
        this.setParamSimple(map, prefix + "LogicalViewName", this.LogicalViewName);
        this.setParamSimple(map, prefix + "SourceCategory", this.SourceCategory);
        this.setParamSimple(map, prefix + "HasColumnPermission", this.HasColumnPermission);
        this.setParamArrayObj(map, prefix + "SourceList.", this.SourceList);
        this.setParamSimple(map, prefix + "SourceCount", this.SourceCount);

    }
}

