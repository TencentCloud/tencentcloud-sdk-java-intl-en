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
package com.tencentcloudapi.vod.v20240718.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateStorageRequest extends AbstractModel {

    /**
    * <b>Video-on-demand (VOD) Professional Edition [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * Storage region must be a region supported by the system.
You can query ALL storage regions and regions of the storage bucket that have already been enabled via the [DescribeStorageRegions](https://www.tencentcloud.com/document/product/266/72480?from_cn_redirect=1) API.
    */
    @SerializedName("StorageRegion")
    @Expose
    private String StorageRegion;

    /**
    * Storage name.
<li>Only lowercase letters, digits, hyphens "-" and their combinations are supported;</li>
<li>Storage naming cannot begin or end with "-".</li>
<li>The maximum length of a storage name is 64 characters.</li>
    */
    @SerializedName("StorageName")
    @Expose
    private String StorageName;

    /**
     * Get <b>Video-on-demand (VOD) Professional Edition [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b> 
     * @return SubAppId <b>Video-on-demand (VOD) Professional Edition [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <b>Video-on-demand (VOD) Professional Edition [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     * @param SubAppId <b>Video-on-demand (VOD) Professional Edition [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get Storage region must be a region supported by the system.
You can query ALL storage regions and regions of the storage bucket that have already been enabled via the [DescribeStorageRegions](https://www.tencentcloud.com/document/product/266/72480?from_cn_redirect=1) API. 
     * @return StorageRegion Storage region must be a region supported by the system.
You can query ALL storage regions and regions of the storage bucket that have already been enabled via the [DescribeStorageRegions](https://www.tencentcloud.com/document/product/266/72480?from_cn_redirect=1) API.
     */
    public String getStorageRegion() {
        return this.StorageRegion;
    }

    /**
     * Set Storage region must be a region supported by the system.
You can query ALL storage regions and regions of the storage bucket that have already been enabled via the [DescribeStorageRegions](https://www.tencentcloud.com/document/product/266/72480?from_cn_redirect=1) API.
     * @param StorageRegion Storage region must be a region supported by the system.
You can query ALL storage regions and regions of the storage bucket that have already been enabled via the [DescribeStorageRegions](https://www.tencentcloud.com/document/product/266/72480?from_cn_redirect=1) API.
     */
    public void setStorageRegion(String StorageRegion) {
        this.StorageRegion = StorageRegion;
    }

    /**
     * Get Storage name.
<li>Only lowercase letters, digits, hyphens "-" and their combinations are supported;</li>
<li>Storage naming cannot begin or end with "-".</li>
<li>The maximum length of a storage name is 64 characters.</li> 
     * @return StorageName Storage name.
<li>Only lowercase letters, digits, hyphens "-" and their combinations are supported;</li>
<li>Storage naming cannot begin or end with "-".</li>
<li>The maximum length of a storage name is 64 characters.</li>
     */
    public String getStorageName() {
        return this.StorageName;
    }

    /**
     * Set Storage name.
<li>Only lowercase letters, digits, hyphens "-" and their combinations are supported;</li>
<li>Storage naming cannot begin or end with "-".</li>
<li>The maximum length of a storage name is 64 characters.</li>
     * @param StorageName Storage name.
<li>Only lowercase letters, digits, hyphens "-" and their combinations are supported;</li>
<li>Storage naming cannot begin or end with "-".</li>
<li>The maximum length of a storage name is 64 characters.</li>
     */
    public void setStorageName(String StorageName) {
        this.StorageName = StorageName;
    }

    public CreateStorageRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateStorageRequest(CreateStorageRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.StorageRegion != null) {
            this.StorageRegion = new String(source.StorageRegion);
        }
        if (source.StorageName != null) {
            this.StorageName = new String(source.StorageName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamSimple(map, prefix + "StorageRegion", this.StorageRegion);
        this.setParamSimple(map, prefix + "StorageName", this.StorageName);

    }
}

