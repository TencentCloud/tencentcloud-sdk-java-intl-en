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
package com.tencentcloudapi.thpc.v20230321.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SpaceSystemDisk extends AbstractModel {

    /**
    * System disk type. For restrictions on system disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <ul><li>LOCAL_BASIC: local disk</li><li>LOCAL_SSD: local SSD disk</li><li>CLOUD_BASIC: basic cloud disk</li><li>CLOUD_SSD: SSD cloud disk</li><li>CLOUD_PREMIUM: premium cloud disk</li><li>CLOUD_BSSD: general-purpose SSD cloud disk</li><li>CLOUD_HSSD: enhanced SSD cloud disk</li><li>CLOUD_TSSD: ultra-fast SSD cloud disk</li></ul>Default value: the disk type currently in stock.
    */
    @SerializedName("DiskType")
    @Expose
    private String DiskType;

    /**
    * System disk size, in GB. Default value: 50.
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
     * Get System disk type. For restrictions on system disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <ul><li>LOCAL_BASIC: local disk</li><li>LOCAL_SSD: local SSD disk</li><li>CLOUD_BASIC: basic cloud disk</li><li>CLOUD_SSD: SSD cloud disk</li><li>CLOUD_PREMIUM: premium cloud disk</li><li>CLOUD_BSSD: general-purpose SSD cloud disk</li><li>CLOUD_HSSD: enhanced SSD cloud disk</li><li>CLOUD_TSSD: ultra-fast SSD cloud disk</li></ul>Default value: the disk type currently in stock. 
     * @return DiskType System disk type. For restrictions on system disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <ul><li>LOCAL_BASIC: local disk</li><li>LOCAL_SSD: local SSD disk</li><li>CLOUD_BASIC: basic cloud disk</li><li>CLOUD_SSD: SSD cloud disk</li><li>CLOUD_PREMIUM: premium cloud disk</li><li>CLOUD_BSSD: general-purpose SSD cloud disk</li><li>CLOUD_HSSD: enhanced SSD cloud disk</li><li>CLOUD_TSSD: ultra-fast SSD cloud disk</li></ul>Default value: the disk type currently in stock.
     */
    public String getDiskType() {
        return this.DiskType;
    }

    /**
     * Set System disk type. For restrictions on system disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <ul><li>LOCAL_BASIC: local disk</li><li>LOCAL_SSD: local SSD disk</li><li>CLOUD_BASIC: basic cloud disk</li><li>CLOUD_SSD: SSD cloud disk</li><li>CLOUD_PREMIUM: premium cloud disk</li><li>CLOUD_BSSD: general-purpose SSD cloud disk</li><li>CLOUD_HSSD: enhanced SSD cloud disk</li><li>CLOUD_TSSD: ultra-fast SSD cloud disk</li></ul>Default value: the disk type currently in stock.
     * @param DiskType System disk type. For restrictions on system disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <ul><li>LOCAL_BASIC: local disk</li><li>LOCAL_SSD: local SSD disk</li><li>CLOUD_BASIC: basic cloud disk</li><li>CLOUD_SSD: SSD cloud disk</li><li>CLOUD_PREMIUM: premium cloud disk</li><li>CLOUD_BSSD: general-purpose SSD cloud disk</li><li>CLOUD_HSSD: enhanced SSD cloud disk</li><li>CLOUD_TSSD: ultra-fast SSD cloud disk</li></ul>Default value: the disk type currently in stock.
     */
    public void setDiskType(String DiskType) {
        this.DiskType = DiskType;
    }

    /**
     * Get System disk size, in GB. Default value: 50. 
     * @return DiskSize System disk size, in GB. Default value: 50.
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set System disk size, in GB. Default value: 50.
     * @param DiskSize System disk size, in GB. Default value: 50.
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    public SpaceSystemDisk() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SpaceSystemDisk(SpaceSystemDisk source) {
        if (source.DiskType != null) {
            this.DiskType = new String(source.DiskType);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DiskType", this.DiskType);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);

    }
}

