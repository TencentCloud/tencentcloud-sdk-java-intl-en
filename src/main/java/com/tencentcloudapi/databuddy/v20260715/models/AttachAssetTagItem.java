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

public class AttachAssetTagItem extends AbstractModel {

    /**
    * Asset type (required), such as TABLE and VIEW. Source: Items[].AssetType returned by SearchAsset.
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
    * Asset global ID (required). Source: Items[].AssetGuid returned by SearchAsset.
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * List of asset-level tags (optional). A single asset can have up to 50 tags.
    */
    @SerializedName("Tags")
    @Expose
    private AttachTagInfo [] Tags;

    /**
    * List of field-level tags (optional). If TagId=-1, the tag is considered a clearing marker.
    */
    @SerializedName("FieldTags")
    @Expose
    private AssetFieldTagInfo [] FieldTags;

    /**
     * Get Asset type (required), such as TABLE and VIEW. Source: Items[].AssetType returned by SearchAsset. 
     * @return AssetType Asset type (required), such as TABLE and VIEW. Source: Items[].AssetType returned by SearchAsset.
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set Asset type (required), such as TABLE and VIEW. Source: Items[].AssetType returned by SearchAsset.
     * @param AssetType Asset type (required), such as TABLE and VIEW. Source: Items[].AssetType returned by SearchAsset.
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
    }

    /**
     * Get Asset global ID (required). Source: Items[].AssetGuid returned by SearchAsset. 
     * @return AssetGuid Asset global ID (required). Source: Items[].AssetGuid returned by SearchAsset.
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set Asset global ID (required). Source: Items[].AssetGuid returned by SearchAsset.
     * @param AssetGuid Asset global ID (required). Source: Items[].AssetGuid returned by SearchAsset.
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    /**
     * Get List of asset-level tags (optional). A single asset can have up to 50 tags. 
     * @return Tags List of asset-level tags (optional). A single asset can have up to 50 tags.
     */
    public AttachTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set List of asset-level tags (optional). A single asset can have up to 50 tags.
     * @param Tags List of asset-level tags (optional). A single asset can have up to 50 tags.
     */
    public void setTags(AttachTagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get List of field-level tags (optional). If TagId=-1, the tag is considered a clearing marker. 
     * @return FieldTags List of field-level tags (optional). If TagId=-1, the tag is considered a clearing marker.
     */
    public AssetFieldTagInfo [] getFieldTags() {
        return this.FieldTags;
    }

    /**
     * Set List of field-level tags (optional). If TagId=-1, the tag is considered a clearing marker.
     * @param FieldTags List of field-level tags (optional). If TagId=-1, the tag is considered a clearing marker.
     */
    public void setFieldTags(AssetFieldTagInfo [] FieldTags) {
        this.FieldTags = FieldTags;
    }

    public AttachAssetTagItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AttachAssetTagItem(AttachAssetTagItem source) {
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
        if (source.Tags != null) {
            this.Tags = new AttachTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new AttachTagInfo(source.Tags[i]);
            }
        }
        if (source.FieldTags != null) {
            this.FieldTags = new AssetFieldTagInfo[source.FieldTags.length];
            for (int i = 0; i < source.FieldTags.length; i++) {
                this.FieldTags[i] = new AssetFieldTagInfo(source.FieldTags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AssetType", this.AssetType);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "FieldTags.", this.FieldTags);

    }
}

