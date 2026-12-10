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

public class AssetTagInfo extends AbstractModel {

    /**
    * Tag ID.
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * Tag name.
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * Tag value ID. It can be 0 for attribute tags. This parameter is optional when TagType=4.
    */
    @SerializedName("TagValueId")
    @Expose
    private String TagValueId;

    /**
    * Tag value. This parameter is optional when TagType=4.
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * Indicates whether the tag has been deleted (true = deleted, and the frontend can display it in gray based on this).
    */
    @SerializedName("IsDeleted")
    @Expose
    private Boolean IsDeleted;

    /**
    * Tag type. Valid values: 1-governance tag, 2-custom tag, 3-attribute tag, 4-desensitization tag.
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
     * Get Tag ID. 
     * @return TagId Tag ID.
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set Tag ID.
     * @param TagId Tag ID.
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get Tag name. 
     * @return TagName Tag name.
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set Tag name.
     * @param TagName Tag name.
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get Tag value ID. It can be 0 for attribute tags. This parameter is optional when TagType=4. 
     * @return TagValueId Tag value ID. It can be 0 for attribute tags. This parameter is optional when TagType=4.
     */
    public String getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set Tag value ID. It can be 0 for attribute tags. This parameter is optional when TagType=4.
     * @param TagValueId Tag value ID. It can be 0 for attribute tags. This parameter is optional when TagType=4.
     */
    public void setTagValueId(String TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get Tag value. This parameter is optional when TagType=4. 
     * @return TagValue Tag value. This parameter is optional when TagType=4.
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set Tag value. This parameter is optional when TagType=4.
     * @param TagValue Tag value. This parameter is optional when TagType=4.
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get Indicates whether the tag has been deleted (true = deleted, and the frontend can display it in gray based on this). 
     * @return IsDeleted Indicates whether the tag has been deleted (true = deleted, and the frontend can display it in gray based on this).
     */
    public Boolean getIsDeleted() {
        return this.IsDeleted;
    }

    /**
     * Set Indicates whether the tag has been deleted (true = deleted, and the frontend can display it in gray based on this).
     * @param IsDeleted Indicates whether the tag has been deleted (true = deleted, and the frontend can display it in gray based on this).
     */
    public void setIsDeleted(Boolean IsDeleted) {
        this.IsDeleted = IsDeleted;
    }

    /**
     * Get Tag type. Valid values: 1-governance tag, 2-custom tag, 3-attribute tag, 4-desensitization tag. 
     * @return Type Tag type. Valid values: 1-governance tag, 2-custom tag, 3-attribute tag, 4-desensitization tag.
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set Tag type. Valid values: 1-governance tag, 2-custom tag, 3-attribute tag, 4-desensitization tag.
     * @param Type Tag type. Valid values: 1-governance tag, 2-custom tag, 3-attribute tag, 4-desensitization tag.
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    public AssetTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AssetTagInfo(AssetTagInfo source) {
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.TagValueId != null) {
            this.TagValueId = new String(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.IsDeleted != null) {
            this.IsDeleted = new Boolean(source.IsDeleted);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "IsDeleted", this.IsDeleted);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

