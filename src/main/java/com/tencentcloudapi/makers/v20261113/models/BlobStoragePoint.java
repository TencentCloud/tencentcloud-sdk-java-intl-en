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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class BlobStoragePoint extends AbstractModel {

    /**
    * <p>Snapshot time</p>
    */
    @SerializedName("SnapshotTime")
    @Expose
    private String SnapshotTime;

    /**
    * <p>Total storage size (in bytes)</p>
    */
    @SerializedName("TotalSizeBytes")
    @Expose
    private Long TotalSizeBytes;

    /**
    * <p>Total number of objects</p>
    */
    @SerializedName("ObjectCount")
    @Expose
    private Long ObjectCount;

    /**
     * Get <p>Snapshot time</p> 
     * @return SnapshotTime <p>Snapshot time</p>
     */
    public String getSnapshotTime() {
        return this.SnapshotTime;
    }

    /**
     * Set <p>Snapshot time</p>
     * @param SnapshotTime <p>Snapshot time</p>
     */
    public void setSnapshotTime(String SnapshotTime) {
        this.SnapshotTime = SnapshotTime;
    }

    /**
     * Get <p>Total storage size (in bytes)</p> 
     * @return TotalSizeBytes <p>Total storage size (in bytes)</p>
     */
    public Long getTotalSizeBytes() {
        return this.TotalSizeBytes;
    }

    /**
     * Set <p>Total storage size (in bytes)</p>
     * @param TotalSizeBytes <p>Total storage size (in bytes)</p>
     */
    public void setTotalSizeBytes(Long TotalSizeBytes) {
        this.TotalSizeBytes = TotalSizeBytes;
    }

    /**
     * Get <p>Total number of objects</p> 
     * @return ObjectCount <p>Total number of objects</p>
     */
    public Long getObjectCount() {
        return this.ObjectCount;
    }

    /**
     * Set <p>Total number of objects</p>
     * @param ObjectCount <p>Total number of objects</p>
     */
    public void setObjectCount(Long ObjectCount) {
        this.ObjectCount = ObjectCount;
    }

    public BlobStoragePoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BlobStoragePoint(BlobStoragePoint source) {
        if (source.SnapshotTime != null) {
            this.SnapshotTime = new String(source.SnapshotTime);
        }
        if (source.TotalSizeBytes != null) {
            this.TotalSizeBytes = new Long(source.TotalSizeBytes);
        }
        if (source.ObjectCount != null) {
            this.ObjectCount = new Long(source.ObjectCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SnapshotTime", this.SnapshotTime);
        this.setParamSimple(map, prefix + "TotalSizeBytes", this.TotalSizeBytes);
        this.setParamSimple(map, prefix + "ObjectCount", this.ObjectCount);

    }
}

