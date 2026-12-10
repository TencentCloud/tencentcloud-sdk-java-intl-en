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

public class AttachTagInfo extends AbstractModel {

    /**
    * <p>Tag ID (required). Source: Items[].TagId returned by ListTags. When Type=2 (custom tag) and CreateCustomTag=true, you can pass 0, and the server will automatically create a tag based on TagName.</p>
    */
    @SerializedName("TagId")
    @Expose
    private Long TagId;

    /**
    * <p>Tag name. Required when Type=2 and CreateCustomTag=true. The server will find or create a tag by this name. For other types, this parameter is optional and is used only for logging/display.</p>
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * <p>Tag value ID. Source: Items[].TagValues[].TagValueId returned by ListTags. For Type=1, it must already exist. For Type=2, you can pass 0 (a tag value is automatically created based on TagValue, and only one is created at a time). For Type=3, it can be 0. For Type=4, pass 0.</p>
    */
    @SerializedName("TagValueId")
    @Expose
    private Long TagValueId;

    /**
    * <p>Tag value content. For Type=1, it must already exist. For Type=2, if it is not empty, the corresponding tag value is automatically created. For Type=3, it can be empty. For Type=4, leave it empty.</p>
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * <p>Tag type (required). Valid values: 1 - Governance tag (both the tag and tag value must already exist), 2 - Custom tag (automatically created when CreateCustomTag=true), 3 - Attribute tag (only the tag is verified to exist), 4 - Masking tag (only the tag is verified to exist, with no tag value).</p>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>Whether to automatically create a custom tag (only valid when Type=2). true: If TagName does not exist, it is automatically created; if TagValue is not empty, the tag value is automatically created. false: No automatic creation is performed, and TagId must already exist.</p>
    */
    @SerializedName("CreateCustomTag")
    @Expose
    private Boolean CreateCustomTag;

    /**
     * Get <p>Tag ID (required). Source: Items[].TagId returned by ListTags. When Type=2 (custom tag) and CreateCustomTag=true, you can pass 0, and the server will automatically create a tag based on TagName.</p> 
     * @return TagId <p>Tag ID (required). Source: Items[].TagId returned by ListTags. When Type=2 (custom tag) and CreateCustomTag=true, you can pass 0, and the server will automatically create a tag based on TagName.</p>
     */
    public Long getTagId() {
        return this.TagId;
    }

    /**
     * Set <p>Tag ID (required). Source: Items[].TagId returned by ListTags. When Type=2 (custom tag) and CreateCustomTag=true, you can pass 0, and the server will automatically create a tag based on TagName.</p>
     * @param TagId <p>Tag ID (required). Source: Items[].TagId returned by ListTags. When Type=2 (custom tag) and CreateCustomTag=true, you can pass 0, and the server will automatically create a tag based on TagName.</p>
     */
    public void setTagId(Long TagId) {
        this.TagId = TagId;
    }

    /**
     * Get <p>Tag name. Required when Type=2 and CreateCustomTag=true. The server will find or create a tag by this name. For other types, this parameter is optional and is used only for logging/display.</p> 
     * @return TagName <p>Tag name. Required when Type=2 and CreateCustomTag=true. The server will find or create a tag by this name. For other types, this parameter is optional and is used only for logging/display.</p>
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set <p>Tag name. Required when Type=2 and CreateCustomTag=true. The server will find or create a tag by this name. For other types, this parameter is optional and is used only for logging/display.</p>
     * @param TagName <p>Tag name. Required when Type=2 and CreateCustomTag=true. The server will find or create a tag by this name. For other types, this parameter is optional and is used only for logging/display.</p>
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get <p>Tag value ID. Source: Items[].TagValues[].TagValueId returned by ListTags. For Type=1, it must already exist. For Type=2, you can pass 0 (a tag value is automatically created based on TagValue, and only one is created at a time). For Type=3, it can be 0. For Type=4, pass 0.</p> 
     * @return TagValueId <p>Tag value ID. Source: Items[].TagValues[].TagValueId returned by ListTags. For Type=1, it must already exist. For Type=2, you can pass 0 (a tag value is automatically created based on TagValue, and only one is created at a time). For Type=3, it can be 0. For Type=4, pass 0.</p>
     */
    public Long getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set <p>Tag value ID. Source: Items[].TagValues[].TagValueId returned by ListTags. For Type=1, it must already exist. For Type=2, you can pass 0 (a tag value is automatically created based on TagValue, and only one is created at a time). For Type=3, it can be 0. For Type=4, pass 0.</p>
     * @param TagValueId <p>Tag value ID. Source: Items[].TagValues[].TagValueId returned by ListTags. For Type=1, it must already exist. For Type=2, you can pass 0 (a tag value is automatically created based on TagValue, and only one is created at a time). For Type=3, it can be 0. For Type=4, pass 0.</p>
     */
    public void setTagValueId(Long TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get <p>Tag value content. For Type=1, it must already exist. For Type=2, if it is not empty, the corresponding tag value is automatically created. For Type=3, it can be empty. For Type=4, leave it empty.</p> 
     * @return TagValue <p>Tag value content. For Type=1, it must already exist. For Type=2, if it is not empty, the corresponding tag value is automatically created. For Type=3, it can be empty. For Type=4, leave it empty.</p>
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set <p>Tag value content. For Type=1, it must already exist. For Type=2, if it is not empty, the corresponding tag value is automatically created. For Type=3, it can be empty. For Type=4, leave it empty.</p>
     * @param TagValue <p>Tag value content. For Type=1, it must already exist. For Type=2, if it is not empty, the corresponding tag value is automatically created. For Type=3, it can be empty. For Type=4, leave it empty.</p>
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get <p>Tag type (required). Valid values: 1 - Governance tag (both the tag and tag value must already exist), 2 - Custom tag (automatically created when CreateCustomTag=true), 3 - Attribute tag (only the tag is verified to exist), 4 - Masking tag (only the tag is verified to exist, with no tag value).</p> 
     * @return Type <p>Tag type (required). Valid values: 1 - Governance tag (both the tag and tag value must already exist), 2 - Custom tag (automatically created when CreateCustomTag=true), 3 - Attribute tag (only the tag is verified to exist), 4 - Masking tag (only the tag is verified to exist, with no tag value).</p>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>Tag type (required). Valid values: 1 - Governance tag (both the tag and tag value must already exist), 2 - Custom tag (automatically created when CreateCustomTag=true), 3 - Attribute tag (only the tag is verified to exist), 4 - Masking tag (only the tag is verified to exist, with no tag value).</p>
     * @param Type <p>Tag type (required). Valid values: 1 - Governance tag (both the tag and tag value must already exist), 2 - Custom tag (automatically created when CreateCustomTag=true), 3 - Attribute tag (only the tag is verified to exist), 4 - Masking tag (only the tag is verified to exist, with no tag value).</p>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Whether to automatically create a custom tag (only valid when Type=2). true: If TagName does not exist, it is automatically created; if TagValue is not empty, the tag value is automatically created. false: No automatic creation is performed, and TagId must already exist.</p> 
     * @return CreateCustomTag <p>Whether to automatically create a custom tag (only valid when Type=2). true: If TagName does not exist, it is automatically created; if TagValue is not empty, the tag value is automatically created. false: No automatic creation is performed, and TagId must already exist.</p>
     */
    public Boolean getCreateCustomTag() {
        return this.CreateCustomTag;
    }

    /**
     * Set <p>Whether to automatically create a custom tag (only valid when Type=2). true: If TagName does not exist, it is automatically created; if TagValue is not empty, the tag value is automatically created. false: No automatic creation is performed, and TagId must already exist.</p>
     * @param CreateCustomTag <p>Whether to automatically create a custom tag (only valid when Type=2). true: If TagName does not exist, it is automatically created; if TagValue is not empty, the tag value is automatically created. false: No automatic creation is performed, and TagId must already exist.</p>
     */
    public void setCreateCustomTag(Boolean CreateCustomTag) {
        this.CreateCustomTag = CreateCustomTag;
    }

    public AttachTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AttachTagInfo(AttachTagInfo source) {
        if (source.TagId != null) {
            this.TagId = new Long(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.TagValueId != null) {
            this.TagValueId = new Long(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.CreateCustomTag != null) {
            this.CreateCustomTag = new Boolean(source.CreateCustomTag);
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
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "CreateCustomTag", this.CreateCustomTag);

    }
}

