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

public class VulFixSnapshotPreCheckItem extends AbstractModel {

    /**
    * Host instance ID
Parameter format: lhins-xxxxxxxx.
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * Host name
    */
    @SerializedName("MachineName")
    @Expose
    private String MachineName;

    /**
    * Host region
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * Snapshot exception reason code
Valid values:
SNAPSHOT_QUOTA_EXHAUSTED: Snapshot quota exhausted
SNAPSHOT_QUOTA_INSUFFICIENT: Remaining quota is insufficient to cover this task
SNAPSHOT_BUNDLE_NOT_SUPPORTED: The current instance bundle does not support snapshot creation
SNAPSHOT_CHECK_FAILED: Snapshot availability check failed.
    */
    @SerializedName("ReasonCode")
    @Expose
    private String ReasonCode;

    /**
    * Snapshot exception reason description
    */
    @SerializedName("ReasonMessage")
    @Expose
    private String ReasonMessage;

    /**
     * Get Host instance ID
Parameter format: lhins-xxxxxxxx. 
     * @return InstanceId Host instance ID
Parameter format: lhins-xxxxxxxx.
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set Host instance ID
Parameter format: lhins-xxxxxxxx.
     * @param InstanceId Host instance ID
Parameter format: lhins-xxxxxxxx.
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get Host name 
     * @return MachineName Host name
     */
    public String getMachineName() {
        return this.MachineName;
    }

    /**
     * Set Host name
     * @param MachineName Host name
     */
    public void setMachineName(String MachineName) {
        this.MachineName = MachineName;
    }

    /**
     * Get Host region 
     * @return Region Host region
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set Host region
     * @param Region Host region
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get Snapshot exception reason code
Valid values:
SNAPSHOT_QUOTA_EXHAUSTED: Snapshot quota exhausted
SNAPSHOT_QUOTA_INSUFFICIENT: Remaining quota is insufficient to cover this task
SNAPSHOT_BUNDLE_NOT_SUPPORTED: The current instance bundle does not support snapshot creation
SNAPSHOT_CHECK_FAILED: Snapshot availability check failed. 
     * @return ReasonCode Snapshot exception reason code
Valid values:
SNAPSHOT_QUOTA_EXHAUSTED: Snapshot quota exhausted
SNAPSHOT_QUOTA_INSUFFICIENT: Remaining quota is insufficient to cover this task
SNAPSHOT_BUNDLE_NOT_SUPPORTED: The current instance bundle does not support snapshot creation
SNAPSHOT_CHECK_FAILED: Snapshot availability check failed.
     */
    public String getReasonCode() {
        return this.ReasonCode;
    }

    /**
     * Set Snapshot exception reason code
Valid values:
SNAPSHOT_QUOTA_EXHAUSTED: Snapshot quota exhausted
SNAPSHOT_QUOTA_INSUFFICIENT: Remaining quota is insufficient to cover this task
SNAPSHOT_BUNDLE_NOT_SUPPORTED: The current instance bundle does not support snapshot creation
SNAPSHOT_CHECK_FAILED: Snapshot availability check failed.
     * @param ReasonCode Snapshot exception reason code
Valid values:
SNAPSHOT_QUOTA_EXHAUSTED: Snapshot quota exhausted
SNAPSHOT_QUOTA_INSUFFICIENT: Remaining quota is insufficient to cover this task
SNAPSHOT_BUNDLE_NOT_SUPPORTED: The current instance bundle does not support snapshot creation
SNAPSHOT_CHECK_FAILED: Snapshot availability check failed.
     */
    public void setReasonCode(String ReasonCode) {
        this.ReasonCode = ReasonCode;
    }

    /**
     * Get Snapshot exception reason description 
     * @return ReasonMessage Snapshot exception reason description
     */
    public String getReasonMessage() {
        return this.ReasonMessage;
    }

    /**
     * Set Snapshot exception reason description
     * @param ReasonMessage Snapshot exception reason description
     */
    public void setReasonMessage(String ReasonMessage) {
        this.ReasonMessage = ReasonMessage;
    }

    public VulFixSnapshotPreCheckItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VulFixSnapshotPreCheckItem(VulFixSnapshotPreCheckItem source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.MachineName != null) {
            this.MachineName = new String(source.MachineName);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.ReasonCode != null) {
            this.ReasonCode = new String(source.ReasonCode);
        }
        if (source.ReasonMessage != null) {
            this.ReasonMessage = new String(source.ReasonMessage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "MachineName", this.MachineName);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "ReasonCode", this.ReasonCode);
        this.setParamSimple(map, prefix + "ReasonMessage", this.ReasonMessage);

    }
}

