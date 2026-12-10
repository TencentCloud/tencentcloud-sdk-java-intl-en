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

public class AssetTagsResult extends AbstractModel {

    /**
    * Asset type. It corresponds to Items[].AssetType returned by SearchAsset.
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
    * Asset global ID. It corresponds to Items[].AssetGuid returned by SearchAsset.
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * List of asset-level tags mounted on the asset
    */
    @SerializedName("Tags")
    @Expose
    private AssetTagInfo [] Tags;

    /**
     * Get Asset type. It corresponds to Items[].AssetType returned by SearchAsset. 
     * @return AssetType Asset type. It corresponds to Items[].AssetType returned by SearchAsset.
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set Asset type. It corresponds to Items[].AssetType returned by SearchAsset.
     * @param AssetType Asset type. It corresponds to Items[].AssetType returned by SearchAsset.
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
    }

    /**
     * Get Asset global ID. It corresponds to Items[].AssetGuid returned by SearchAsset. 
     * @return AssetGuid Asset global ID. It corresponds to Items[].AssetGuid returned by SearchAsset.
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set Asset global ID. It corresponds to Items[].AssetGuid returned by SearchAsset.
     * @param AssetGuid Asset global ID. It corresponds to Items[].AssetGuid returned by SearchAsset.
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    /**
     * Get List of asset-level tags mounted on the asset 
     * @return Tags List of asset-level tags mounted on the asset
     */
    public AssetTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set List of asset-level tags mounted on the asset
     * @param Tags List of asset-level tags mounted on the asset
     */
    public void setTags(AssetTagInfo [] Tags) {
        this.Tags = Tags;
    }

    public AssetTagsResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AssetTagsResult(AssetTagsResult source) {
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
        if (source.Tags != null) {
            this.Tags = new AssetTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new AssetTagInfo(source.Tags[i]);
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

    }
}

