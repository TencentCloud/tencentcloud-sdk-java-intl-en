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

public class KafkaInstanceItem extends AbstractModel {

    /**
    * CKafka instance ID.
    */
    @SerializedName("Instance")
    @Expose
    private String Instance;

    /**
    * CKafka instance name.
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * Region ID of the CKafka instance, for example, ap-guangzhou
    */
    @SerializedName("RegionId")
    @Expose
    private String RegionId;

    /**
     * Get CKafka instance ID. 
     * @return Instance CKafka instance ID.
     */
    public String getInstance() {
        return this.Instance;
    }

    /**
     * Set CKafka instance ID.
     * @param Instance CKafka instance ID.
     */
    public void setInstance(String Instance) {
        this.Instance = Instance;
    }

    /**
     * Get CKafka instance name. 
     * @return InstanceName CKafka instance name.
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set CKafka instance name.
     * @param InstanceName CKafka instance name.
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get Region ID of the CKafka instance, for example, ap-guangzhou 
     * @return RegionId Region ID of the CKafka instance, for example, ap-guangzhou
     */
    public String getRegionId() {
        return this.RegionId;
    }

    /**
     * Set Region ID of the CKafka instance, for example, ap-guangzhou
     * @param RegionId Region ID of the CKafka instance, for example, ap-guangzhou
     */
    public void setRegionId(String RegionId) {
        this.RegionId = RegionId;
    }

    public KafkaInstanceItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KafkaInstanceItem(KafkaInstanceItem source) {
        if (source.Instance != null) {
            this.Instance = new String(source.Instance);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.RegionId != null) {
            this.RegionId = new String(source.RegionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Instance", this.Instance);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "RegionId", this.RegionId);

    }
}

