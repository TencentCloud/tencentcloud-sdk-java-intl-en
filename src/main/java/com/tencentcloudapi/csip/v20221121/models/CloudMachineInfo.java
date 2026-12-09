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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CloudMachineInfo extends AbstractModel {

    /**
    * <p>Cloud vendor enumeration.</p>
    */
    @SerializedName("CloudFromEnum")
    @Expose
    private String CloudFromEnum;

    /**
    * <p>Number of hosts.</p>
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
     * Get <p>Cloud vendor enumeration.</p> 
     * @return CloudFromEnum <p>Cloud vendor enumeration.</p>
     */
    public String getCloudFromEnum() {
        return this.CloudFromEnum;
    }

    /**
     * Set <p>Cloud vendor enumeration.</p>
     * @param CloudFromEnum <p>Cloud vendor enumeration.</p>
     */
    public void setCloudFromEnum(String CloudFromEnum) {
        this.CloudFromEnum = CloudFromEnum;
    }

    /**
     * Get <p>Number of hosts.</p> 
     * @return Count <p>Number of hosts.</p>
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set <p>Number of hosts.</p>
     * @param Count <p>Number of hosts.</p>
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    public CloudMachineInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudMachineInfo(CloudMachineInfo source) {
        if (source.CloudFromEnum != null) {
            this.CloudFromEnum = new String(source.CloudFromEnum);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CloudFromEnum", this.CloudFromEnum);
        this.setParamSimple(map, prefix + "Count", this.Count);

    }
}

