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

public class TagValueItem extends AbstractModel {

    /**
    * Primary key ID of the tag value.
    */
    @SerializedName("TagValueId")
    @Expose
    private String TagValueId;

    /**
    * ID of the tag to which it belongs.
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * Tag value content.
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * Tag value weight, a positive integer. A smaller value indicates a higher ranking. Default value: 1.
    */
    @SerializedName("Weight")
    @Expose
    private Long Weight;

    /**
    * UIN of the Tencent Cloud sub-account that created the tag value.
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * UIN of the Tencent Cloud sub-account that last modified the tag value.
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * Creation time (a millisecond timestamp).
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * Update time (a millisecond timestamp).
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
     * Get Primary key ID of the tag value. 
     * @return TagValueId Primary key ID of the tag value.
     */
    public String getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set Primary key ID of the tag value.
     * @param TagValueId Primary key ID of the tag value.
     */
    public void setTagValueId(String TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get ID of the tag to which it belongs. 
     * @return TagId ID of the tag to which it belongs.
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set ID of the tag to which it belongs.
     * @param TagId ID of the tag to which it belongs.
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get Tag value content. 
     * @return TagValue Tag value content.
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set Tag value content.
     * @param TagValue Tag value content.
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get Tag value weight, a positive integer. A smaller value indicates a higher ranking. Default value: 1. 
     * @return Weight Tag value weight, a positive integer. A smaller value indicates a higher ranking. Default value: 1.
     */
    public Long getWeight() {
        return this.Weight;
    }

    /**
     * Set Tag value weight, a positive integer. A smaller value indicates a higher ranking. Default value: 1.
     * @param Weight Tag value weight, a positive integer. A smaller value indicates a higher ranking. Default value: 1.
     */
    public void setWeight(Long Weight) {
        this.Weight = Weight;
    }

    /**
     * Get UIN of the Tencent Cloud sub-account that created the tag value. 
     * @return CreateUserUin UIN of the Tencent Cloud sub-account that created the tag value.
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set UIN of the Tencent Cloud sub-account that created the tag value.
     * @param CreateUserUin UIN of the Tencent Cloud sub-account that created the tag value.
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get UIN of the Tencent Cloud sub-account that last modified the tag value. 
     * @return UpdateUserUin UIN of the Tencent Cloud sub-account that last modified the tag value.
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set UIN of the Tencent Cloud sub-account that last modified the tag value.
     * @param UpdateUserUin UIN of the Tencent Cloud sub-account that last modified the tag value.
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get Creation time (a millisecond timestamp). 
     * @return CreateTime Creation time (a millisecond timestamp).
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set Creation time (a millisecond timestamp).
     * @param CreateTime Creation time (a millisecond timestamp).
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get Update time (a millisecond timestamp). 
     * @return ModifyTime Update time (a millisecond timestamp).
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set Update time (a millisecond timestamp).
     * @param ModifyTime Update time (a millisecond timestamp).
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    public TagValueItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagValueItem(TagValueItem source) {
        if (source.TagValueId != null) {
            this.TagValueId = new String(source.TagValueId);
        }
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.Weight != null) {
            this.Weight = new Long(source.Weight);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "Weight", this.Weight);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);

    }
}

