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

public class TagInfoResult extends AbstractModel {

    /**
    * Tag ID; Corresponds to Items[].TagId returned by ListTags.
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * Tag name; Corresponds to Items[].TagName returned by ListTags.
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * List of tag value results under this tag; If TagValueIds is passed in the request, only the corresponding values are returned. If not, an empty list is returned.
    */
    @SerializedName("TagValues")
    @Expose
    private TagValueResultItem [] TagValues;

    /**
     * Get Tag ID; Corresponds to Items[].TagId returned by ListTags. 
     * @return TagId Tag ID; Corresponds to Items[].TagId returned by ListTags.
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set Tag ID; Corresponds to Items[].TagId returned by ListTags.
     * @param TagId Tag ID; Corresponds to Items[].TagId returned by ListTags.
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get Tag name; Corresponds to Items[].TagName returned by ListTags. 
     * @return TagName Tag name; Corresponds to Items[].TagName returned by ListTags.
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set Tag name; Corresponds to Items[].TagName returned by ListTags.
     * @param TagName Tag name; Corresponds to Items[].TagName returned by ListTags.
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get List of tag value results under this tag; If TagValueIds is passed in the request, only the corresponding values are returned. If not, an empty list is returned. 
     * @return TagValues List of tag value results under this tag; If TagValueIds is passed in the request, only the corresponding values are returned. If not, an empty list is returned.
     */
    public TagValueResultItem [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set List of tag value results under this tag; If TagValueIds is passed in the request, only the corresponding values are returned. If not, an empty list is returned.
     * @param TagValues List of tag value results under this tag; If TagValueIds is passed in the request, only the corresponding values are returned. If not, an empty list is returned.
     */
    public void setTagValues(TagValueResultItem [] TagValues) {
        this.TagValues = TagValues;
    }

    public TagInfoResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagInfoResult(TagInfoResult source) {
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.TagValues != null) {
            this.TagValues = new TagValueResultItem[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new TagValueResultItem(source.TagValues[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);

    }
}

