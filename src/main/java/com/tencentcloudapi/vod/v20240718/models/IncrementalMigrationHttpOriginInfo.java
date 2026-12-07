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

public class IncrementalMigrationHttpOriginInfo extends AbstractModel {

    /**
    * Incremental migration origin server address info.
    */
    @SerializedName("EndpointInfo")
    @Expose
    private IncrementalMigrationHttpEndpointInfo EndpointInfo;

    /**
    * Incremental migration origin server file info.
    */
    @SerializedName("FileInfo")
    @Expose
    private IncrementalMigrationOriginFileInfo FileInfo;

    /**
     * Get Incremental migration origin server address info. 
     * @return EndpointInfo Incremental migration origin server address info.
     */
    public IncrementalMigrationHttpEndpointInfo getEndpointInfo() {
        return this.EndpointInfo;
    }

    /**
     * Set Incremental migration origin server address info.
     * @param EndpointInfo Incremental migration origin server address info.
     */
    public void setEndpointInfo(IncrementalMigrationHttpEndpointInfo EndpointInfo) {
        this.EndpointInfo = EndpointInfo;
    }

    /**
     * Get Incremental migration origin server file info. 
     * @return FileInfo Incremental migration origin server file info.
     */
    public IncrementalMigrationOriginFileInfo getFileInfo() {
        return this.FileInfo;
    }

    /**
     * Set Incremental migration origin server file info.
     * @param FileInfo Incremental migration origin server file info.
     */
    public void setFileInfo(IncrementalMigrationOriginFileInfo FileInfo) {
        this.FileInfo = FileInfo;
    }

    public IncrementalMigrationHttpOriginInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public IncrementalMigrationHttpOriginInfo(IncrementalMigrationHttpOriginInfo source) {
        if (source.EndpointInfo != null) {
            this.EndpointInfo = new IncrementalMigrationHttpEndpointInfo(source.EndpointInfo);
        }
        if (source.FileInfo != null) {
            this.FileInfo = new IncrementalMigrationOriginFileInfo(source.FileInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "EndpointInfo.", this.EndpointInfo);
        this.setParamObj(map, prefix + "FileInfo.", this.FileInfo);

    }
}

