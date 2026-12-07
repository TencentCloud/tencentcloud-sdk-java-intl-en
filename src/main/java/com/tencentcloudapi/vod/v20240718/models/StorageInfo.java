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

public class StorageInfo extends AbstractModel {

    /**
    * Bucket ID.
    */
    @SerializedName("BucketId")
    @Expose
    private String BucketId;

    /**
    * Storage name.
    */
    @SerializedName("StorageName")
    @Expose
    private String StorageName;

    /**
    * Storage region.
    */
    @SerializedName("StorageRegion")
    @Expose
    private String StorageRegion;

    /**
    * Storage state of the public network origin server access domain. Valid values:
<li>ONLINE: in effect;</li>
<li>DEPLOYING: Deployment in progress.</li>
    */
    @SerializedName("InternetAccessDomainStatus")
    @Expose
    private String InternetAccessDomainStatus;

    /**
    * Access domain of the public network origin server.
    */
    @SerializedName("InternetAccessDomain")
    @Expose
    private String InternetAccessDomain;

    /**
    * Creation time of the storage.
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
     * Get Bucket ID. 
     * @return BucketId Bucket ID.
     */
    public String getBucketId() {
        return this.BucketId;
    }

    /**
     * Set Bucket ID.
     * @param BucketId Bucket ID.
     */
    public void setBucketId(String BucketId) {
        this.BucketId = BucketId;
    }

    /**
     * Get Storage name. 
     * @return StorageName Storage name.
     */
    public String getStorageName() {
        return this.StorageName;
    }

    /**
     * Set Storage name.
     * @param StorageName Storage name.
     */
    public void setStorageName(String StorageName) {
        this.StorageName = StorageName;
    }

    /**
     * Get Storage region. 
     * @return StorageRegion Storage region.
     */
    public String getStorageRegion() {
        return this.StorageRegion;
    }

    /**
     * Set Storage region.
     * @param StorageRegion Storage region.
     */
    public void setStorageRegion(String StorageRegion) {
        this.StorageRegion = StorageRegion;
    }

    /**
     * Get Storage state of the public network origin server access domain. Valid values:
<li>ONLINE: in effect;</li>
<li>DEPLOYING: Deployment in progress.</li> 
     * @return InternetAccessDomainStatus Storage state of the public network origin server access domain. Valid values:
<li>ONLINE: in effect;</li>
<li>DEPLOYING: Deployment in progress.</li>
     */
    public String getInternetAccessDomainStatus() {
        return this.InternetAccessDomainStatus;
    }

    /**
     * Set Storage state of the public network origin server access domain. Valid values:
<li>ONLINE: in effect;</li>
<li>DEPLOYING: Deployment in progress.</li>
     * @param InternetAccessDomainStatus Storage state of the public network origin server access domain. Valid values:
<li>ONLINE: in effect;</li>
<li>DEPLOYING: Deployment in progress.</li>
     */
    public void setInternetAccessDomainStatus(String InternetAccessDomainStatus) {
        this.InternetAccessDomainStatus = InternetAccessDomainStatus;
    }

    /**
     * Get Access domain of the public network origin server. 
     * @return InternetAccessDomain Access domain of the public network origin server.
     */
    public String getInternetAccessDomain() {
        return this.InternetAccessDomain;
    }

    /**
     * Set Access domain of the public network origin server.
     * @param InternetAccessDomain Access domain of the public network origin server.
     */
    public void setInternetAccessDomain(String InternetAccessDomain) {
        this.InternetAccessDomain = InternetAccessDomain;
    }

    /**
     * Get Creation time of the storage. 
     * @return CreateTime Creation time of the storage.
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set Creation time of the storage.
     * @param CreateTime Creation time of the storage.
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    public StorageInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StorageInfo(StorageInfo source) {
        if (source.BucketId != null) {
            this.BucketId = new String(source.BucketId);
        }
        if (source.StorageName != null) {
            this.StorageName = new String(source.StorageName);
        }
        if (source.StorageRegion != null) {
            this.StorageRegion = new String(source.StorageRegion);
        }
        if (source.InternetAccessDomainStatus != null) {
            this.InternetAccessDomainStatus = new String(source.InternetAccessDomainStatus);
        }
        if (source.InternetAccessDomain != null) {
            this.InternetAccessDomain = new String(source.InternetAccessDomain);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BucketId", this.BucketId);
        this.setParamSimple(map, prefix + "StorageName", this.StorageName);
        this.setParamSimple(map, prefix + "StorageRegion", this.StorageRegion);
        this.setParamSimple(map, prefix + "InternetAccessDomainStatus", this.InternetAccessDomainStatus);
        this.setParamSimple(map, prefix + "InternetAccessDomain", this.InternetAccessDomain);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);

    }
}

