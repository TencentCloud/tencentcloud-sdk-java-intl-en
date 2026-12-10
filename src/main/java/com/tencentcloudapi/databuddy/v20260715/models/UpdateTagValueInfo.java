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

public class UpdateTagValueInfo extends AbstractModel {

    /**
    * Tag value ID (required). 0 indicates a new tag value. Source: TagValueId in Items[].TagValues[] returned by ListTags.
    */
    @SerializedName("TagValueId")
    @Expose
    private Long TagValueId;

    /**
    * Tag value content (optional; if not passed, the original value is retained).
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * Tag value weight (optional; if not passed, the original value is retained).
    */
    @SerializedName("Weight")
    @Expose
    private Long Weight;

    /**
    * Deletion flag: true - Deletes the tag value, false - Retains it.
    */
    @SerializedName("DeleteFlag")
    @Expose
    private Boolean DeleteFlag;

    /**
     * Get Tag value ID (required). 0 indicates a new tag value. Source: TagValueId in Items[].TagValues[] returned by ListTags. 
     * @return TagValueId Tag value ID (required). 0 indicates a new tag value. Source: TagValueId in Items[].TagValues[] returned by ListTags.
     */
    public Long getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set Tag value ID (required). 0 indicates a new tag value. Source: TagValueId in Items[].TagValues[] returned by ListTags.
     * @param TagValueId Tag value ID (required). 0 indicates a new tag value. Source: TagValueId in Items[].TagValues[] returned by ListTags.
     */
    public void setTagValueId(Long TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get Tag value content (optional; if not passed, the original value is retained). 
     * @return TagValue Tag value content (optional; if not passed, the original value is retained).
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set Tag value content (optional; if not passed, the original value is retained).
     * @param TagValue Tag value content (optional; if not passed, the original value is retained).
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get Tag value weight (optional; if not passed, the original value is retained). 
     * @return Weight Tag value weight (optional; if not passed, the original value is retained).
     */
    public Long getWeight() {
        return this.Weight;
    }

    /**
     * Set Tag value weight (optional; if not passed, the original value is retained).
     * @param Weight Tag value weight (optional; if not passed, the original value is retained).
     */
    public void setWeight(Long Weight) {
        this.Weight = Weight;
    }

    /**
     * Get Deletion flag: true - Deletes the tag value, false - Retains it. 
     * @return DeleteFlag Deletion flag: true - Deletes the tag value, false - Retains it.
     */
    public Boolean getDeleteFlag() {
        return this.DeleteFlag;
    }

    /**
     * Set Deletion flag: true - Deletes the tag value, false - Retains it.
     * @param DeleteFlag Deletion flag: true - Deletes the tag value, false - Retains it.
     */
    public void setDeleteFlag(Boolean DeleteFlag) {
        this.DeleteFlag = DeleteFlag;
    }

    public UpdateTagValueInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateTagValueInfo(UpdateTagValueInfo source) {
        if (source.TagValueId != null) {
            this.TagValueId = new Long(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.Weight != null) {
            this.Weight = new Long(source.Weight);
        }
        if (source.DeleteFlag != null) {
            this.DeleteFlag = new Boolean(source.DeleteFlag);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "Weight", this.Weight);
        this.setParamSimple(map, prefix + "DeleteFlag", this.DeleteFlag);

    }
}

