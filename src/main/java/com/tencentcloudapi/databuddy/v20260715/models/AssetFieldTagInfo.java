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

public class AssetFieldTagInfo extends AbstractModel {

    /**
    * Tag ID. Special value: -1 indicates clearing the tag, and the server clears all field tags under this FieldName.
    */
    @SerializedName("TagId")
    @Expose
    private Long TagId;

    /**
    * Tag name.
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * Tag type. Valid values: 1-governance tag, 2-custom tag, 3-attribute tag, 4-desensitization tag.
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * Field name.
    */
    @SerializedName("FieldName")
    @Expose
    private String FieldName;

    /**
    * Field type, such as string and int.
    */
    @SerializedName("FieldType")
    @Expose
    private String FieldType;

    /**
    * Tag value ID. For attribute tags, it can be 0.
    */
    @SerializedName("TagValueId")
    @Expose
    private Long TagValueId;

    /**
    * Tag value. Required for non-desensitization tags.
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
     * Get Tag ID. Special value: -1 indicates clearing the tag, and the server clears all field tags under this FieldName. 
     * @return TagId Tag ID. Special value: -1 indicates clearing the tag, and the server clears all field tags under this FieldName.
     */
    public Long getTagId() {
        return this.TagId;
    }

    /**
     * Set Tag ID. Special value: -1 indicates clearing the tag, and the server clears all field tags under this FieldName.
     * @param TagId Tag ID. Special value: -1 indicates clearing the tag, and the server clears all field tags under this FieldName.
     */
    public void setTagId(Long TagId) {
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

    /**
     * Get Field name. 
     * @return FieldName Field name.
     */
    public String getFieldName() {
        return this.FieldName;
    }

    /**
     * Set Field name.
     * @param FieldName Field name.
     */
    public void setFieldName(String FieldName) {
        this.FieldName = FieldName;
    }

    /**
     * Get Field type, such as string and int. 
     * @return FieldType Field type, such as string and int.
     */
    public String getFieldType() {
        return this.FieldType;
    }

    /**
     * Set Field type, such as string and int.
     * @param FieldType Field type, such as string and int.
     */
    public void setFieldType(String FieldType) {
        this.FieldType = FieldType;
    }

    /**
     * Get Tag value ID. For attribute tags, it can be 0. 
     * @return TagValueId Tag value ID. For attribute tags, it can be 0.
     */
    public Long getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set Tag value ID. For attribute tags, it can be 0.
     * @param TagValueId Tag value ID. For attribute tags, it can be 0.
     */
    public void setTagValueId(Long TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get Tag value. Required for non-desensitization tags. 
     * @return TagValue Tag value. Required for non-desensitization tags.
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set Tag value. Required for non-desensitization tags.
     * @param TagValue Tag value. Required for non-desensitization tags.
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    public AssetFieldTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AssetFieldTagInfo(AssetFieldTagInfo source) {
        if (source.TagId != null) {
            this.TagId = new Long(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.FieldName != null) {
            this.FieldName = new String(source.FieldName);
        }
        if (source.FieldType != null) {
            this.FieldType = new String(source.FieldType);
        }
        if (source.TagValueId != null) {
            this.TagValueId = new Long(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "FieldName", this.FieldName);
        this.setParamSimple(map, prefix + "FieldType", this.FieldType);
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);

    }
}

