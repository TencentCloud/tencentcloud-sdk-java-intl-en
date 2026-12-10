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

public class TagValueQueryItem extends AbstractModel {

    /**
    * Tag ID (required). Source: Items[].TagId returned by ListTags.
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * List of tag value IDs to query under this tag (optional. If not passed, an empty list of TagValues is returned). Source: Items[].TagValues[].TagValueId returned by ListTags.
    */
    @SerializedName("TagValueIds")
    @Expose
    private String [] TagValueIds;

    /**
     * Get Tag ID (required). Source: Items[].TagId returned by ListTags. 
     * @return TagId Tag ID (required). Source: Items[].TagId returned by ListTags.
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set Tag ID (required). Source: Items[].TagId returned by ListTags.
     * @param TagId Tag ID (required). Source: Items[].TagId returned by ListTags.
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get List of tag value IDs to query under this tag (optional. If not passed, an empty list of TagValues is returned). Source: Items[].TagValues[].TagValueId returned by ListTags. 
     * @return TagValueIds List of tag value IDs to query under this tag (optional. If not passed, an empty list of TagValues is returned). Source: Items[].TagValues[].TagValueId returned by ListTags.
     */
    public String [] getTagValueIds() {
        return this.TagValueIds;
    }

    /**
     * Set List of tag value IDs to query under this tag (optional. If not passed, an empty list of TagValues is returned). Source: Items[].TagValues[].TagValueId returned by ListTags.
     * @param TagValueIds List of tag value IDs to query under this tag (optional. If not passed, an empty list of TagValues is returned). Source: Items[].TagValues[].TagValueId returned by ListTags.
     */
    public void setTagValueIds(String [] TagValueIds) {
        this.TagValueIds = TagValueIds;
    }

    public TagValueQueryItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagValueQueryItem(TagValueQueryItem source) {
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagValueIds != null) {
            this.TagValueIds = new String[source.TagValueIds.length];
            for (int i = 0; i < source.TagValueIds.length; i++) {
                this.TagValueIds[i] = new String(source.TagValueIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamArraySimple(map, prefix + "TagValueIds.", this.TagValueIds);

    }
}

