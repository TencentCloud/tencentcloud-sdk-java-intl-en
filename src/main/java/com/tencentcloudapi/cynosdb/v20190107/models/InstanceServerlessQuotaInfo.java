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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InstanceServerlessQuotaInfo extends AbstractModel {

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>Maximum CCU specification.</p>
    */
    @SerializedName("MaxCcu")
    @Expose
    private Float MaxCcu;

    /**
    * <p>Serverless elastic enablement status of the instance.</p><p>Valid values:</p><ul><li>opening: enabling</li><li>opened: enabled</li><li>closing: disabling</li><li>closed: disabled</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Time when Serverless elasticity is enabled.</p>
    */
    @SerializedName("EnableTime")
    @Expose
    private String EnableTime;

    /**
     * Get <p>Instance ID.</p> 
     * @return InstanceId <p>Instance ID.</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>Instance ID.</p>
     * @param InstanceId <p>Instance ID.</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul> 
     * @return InstanceType <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul>
     * @param InstanceType <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>Maximum CCU specification.</p> 
     * @return MaxCcu <p>Maximum CCU specification.</p>
     */
    public Float getMaxCcu() {
        return this.MaxCcu;
    }

    /**
     * Set <p>Maximum CCU specification.</p>
     * @param MaxCcu <p>Maximum CCU specification.</p>
     */
    public void setMaxCcu(Float MaxCcu) {
        this.MaxCcu = MaxCcu;
    }

    /**
     * Get <p>Serverless elastic enablement status of the instance.</p><p>Valid values:</p><ul><li>opening: enabling</li><li>opened: enabled</li><li>closing: disabling</li><li>closed: disabled</li></ul> 
     * @return Status <p>Serverless elastic enablement status of the instance.</p><p>Valid values:</p><ul><li>opening: enabling</li><li>opened: enabled</li><li>closing: disabling</li><li>closed: disabled</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Serverless elastic enablement status of the instance.</p><p>Valid values:</p><ul><li>opening: enabling</li><li>opened: enabled</li><li>closing: disabling</li><li>closed: disabled</li></ul>
     * @param Status <p>Serverless elastic enablement status of the instance.</p><p>Valid values:</p><ul><li>opening: enabling</li><li>opened: enabled</li><li>closing: disabling</li><li>closed: disabled</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Time when Serverless elasticity is enabled.</p> 
     * @return EnableTime <p>Time when Serverless elasticity is enabled.</p>
     */
    public String getEnableTime() {
        return this.EnableTime;
    }

    /**
     * Set <p>Time when Serverless elasticity is enabled.</p>
     * @param EnableTime <p>Time when Serverless elasticity is enabled.</p>
     */
    public void setEnableTime(String EnableTime) {
        this.EnableTime = EnableTime;
    }

    public InstanceServerlessQuotaInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InstanceServerlessQuotaInfo(InstanceServerlessQuotaInfo source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.MaxCcu != null) {
            this.MaxCcu = new Float(source.MaxCcu);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.EnableTime != null) {
            this.EnableTime = new String(source.EnableTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "MaxCcu", this.MaxCcu);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "EnableTime", this.EnableTime);

    }
}

