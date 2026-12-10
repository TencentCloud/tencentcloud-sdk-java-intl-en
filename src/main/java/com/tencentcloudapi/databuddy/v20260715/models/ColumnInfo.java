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

public class ColumnInfo extends AbstractModel {

    /**
    * Field name.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Field type
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * Field description.
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * Field setting.
    */
    @SerializedName("FieldSetting")
    @Expose
    private String FieldSetting;

    /**
    * Indicates whether it is a primary key.
    */
    @SerializedName("IsPrimaryKey")
    @Expose
    private Boolean IsPrimaryKey;

    /**
    * Field policy.
    */
    @SerializedName("DataMaskStrategyInfo")
    @Expose
    private DataMaskStrategyInfo DataMaskStrategyInfo;

    /**
    * List of field-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default.
    */
    @SerializedName("Tags")
    @Expose
    private CommonTagInfo [] Tags;

    /**
    * Dictionary dimension information associated with the field. Returned only when `FetchOption.FetchDictDimensions=true` in the request. Not returned by default. Empty if the field is not associated with any dictionary dimension.
    */
    @SerializedName("DictDimension")
    @Expose
    private DictDimensionInfo DictDimension;

    /**
     * Get Field name. 
     * @return Name Field name.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Field name.
     * @param Name Field name.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Field type 
     * @return Type Field type
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set Field type
     * @param Type Field type
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get Field description. 
     * @return Comment Field description.
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Field description.
     * @param Comment Field description.
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get Field setting. 
     * @return FieldSetting Field setting.
     */
    public String getFieldSetting() {
        return this.FieldSetting;
    }

    /**
     * Set Field setting.
     * @param FieldSetting Field setting.
     */
    public void setFieldSetting(String FieldSetting) {
        this.FieldSetting = FieldSetting;
    }

    /**
     * Get Indicates whether it is a primary key. 
     * @return IsPrimaryKey Indicates whether it is a primary key.
     */
    public Boolean getIsPrimaryKey() {
        return this.IsPrimaryKey;
    }

    /**
     * Set Indicates whether it is a primary key.
     * @param IsPrimaryKey Indicates whether it is a primary key.
     */
    public void setIsPrimaryKey(Boolean IsPrimaryKey) {
        this.IsPrimaryKey = IsPrimaryKey;
    }

    /**
     * Get Field policy. 
     * @return DataMaskStrategyInfo Field policy.
     */
    public DataMaskStrategyInfo getDataMaskStrategyInfo() {
        return this.DataMaskStrategyInfo;
    }

    /**
     * Set Field policy.
     * @param DataMaskStrategyInfo Field policy.
     */
    public void setDataMaskStrategyInfo(DataMaskStrategyInfo DataMaskStrategyInfo) {
        this.DataMaskStrategyInfo = DataMaskStrategyInfo;
    }

    /**
     * Get List of field-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default. 
     * @return Tags List of field-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default.
     */
    public CommonTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set List of field-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default.
     * @param Tags List of field-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default.
     */
    public void setTags(CommonTagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get Dictionary dimension information associated with the field. Returned only when `FetchOption.FetchDictDimensions=true` in the request. Not returned by default. Empty if the field is not associated with any dictionary dimension. 
     * @return DictDimension Dictionary dimension information associated with the field. Returned only when `FetchOption.FetchDictDimensions=true` in the request. Not returned by default. Empty if the field is not associated with any dictionary dimension.
     */
    public DictDimensionInfo getDictDimension() {
        return this.DictDimension;
    }

    /**
     * Set Dictionary dimension information associated with the field. Returned only when `FetchOption.FetchDictDimensions=true` in the request. Not returned by default. Empty if the field is not associated with any dictionary dimension.
     * @param DictDimension Dictionary dimension information associated with the field. Returned only when `FetchOption.FetchDictDimensions=true` in the request. Not returned by default. Empty if the field is not associated with any dictionary dimension.
     */
    public void setDictDimension(DictDimensionInfo DictDimension) {
        this.DictDimension = DictDimension;
    }

    public ColumnInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ColumnInfo(ColumnInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.FieldSetting != null) {
            this.FieldSetting = new String(source.FieldSetting);
        }
        if (source.IsPrimaryKey != null) {
            this.IsPrimaryKey = new Boolean(source.IsPrimaryKey);
        }
        if (source.DataMaskStrategyInfo != null) {
            this.DataMaskStrategyInfo = new DataMaskStrategyInfo(source.DataMaskStrategyInfo);
        }
        if (source.Tags != null) {
            this.Tags = new CommonTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new CommonTagInfo(source.Tags[i]);
            }
        }
        if (source.DictDimension != null) {
            this.DictDimension = new DictDimensionInfo(source.DictDimension);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "FieldSetting", this.FieldSetting);
        this.setParamSimple(map, prefix + "IsPrimaryKey", this.IsPrimaryKey);
        this.setParamObj(map, prefix + "DataMaskStrategyInfo.", this.DataMaskStrategyInfo);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "DictDimension.", this.DictDimension);

    }
}

