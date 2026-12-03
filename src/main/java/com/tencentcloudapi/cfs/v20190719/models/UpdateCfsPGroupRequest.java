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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateCfsPGroupRequest extends AbstractModel {

    /**
    * Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1).
    */
    @SerializedName("PGroupId")
    @Expose
    private String PGroupId;

    /**
    * Permission group name. It supports 1–64 characters and can only include Chinese characters, letters, digits, underscores, or hyphens.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Permission group description information. It supports 1–255 characters. Name and Descinfo cannot be empty at the same time.
    */
    @SerializedName("DescInfo")
    @Expose
    private String DescInfo;

    /**
     * Get Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1). 
     * @return PGroupId Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1).
     */
    public String getPGroupId() {
        return this.PGroupId;
    }

    /**
     * Set Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1).
     * @param PGroupId Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1).
     */
    public void setPGroupId(String PGroupId) {
        this.PGroupId = PGroupId;
    }

    /**
     * Get Permission group name. It supports 1–64 characters and can only include Chinese characters, letters, digits, underscores, or hyphens. 
     * @return Name Permission group name. It supports 1–64 characters and can only include Chinese characters, letters, digits, underscores, or hyphens.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Permission group name. It supports 1–64 characters and can only include Chinese characters, letters, digits, underscores, or hyphens.
     * @param Name Permission group name. It supports 1–64 characters and can only include Chinese characters, letters, digits, underscores, or hyphens.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Permission group description information. It supports 1–255 characters. Name and Descinfo cannot be empty at the same time. 
     * @return DescInfo Permission group description information. It supports 1–255 characters. Name and Descinfo cannot be empty at the same time.
     */
    public String getDescInfo() {
        return this.DescInfo;
    }

    /**
     * Set Permission group description information. It supports 1–255 characters. Name and Descinfo cannot be empty at the same time.
     * @param DescInfo Permission group description information. It supports 1–255 characters. Name and Descinfo cannot be empty at the same time.
     */
    public void setDescInfo(String DescInfo) {
        this.DescInfo = DescInfo;
    }

    public UpdateCfsPGroupRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateCfsPGroupRequest(UpdateCfsPGroupRequest source) {
        if (source.PGroupId != null) {
            this.PGroupId = new String(source.PGroupId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DescInfo != null) {
            this.DescInfo = new String(source.DescInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PGroupId", this.PGroupId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DescInfo", this.DescInfo);

    }
}

