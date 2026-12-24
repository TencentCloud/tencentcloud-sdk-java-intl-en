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
package com.tencentcloudapi.sqlserver.v20180328.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class StartDBInstanceRequest extends AbstractModel {

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Pause setting. 0: pause immediately; 1: pause within the maintenance time window. Default value: 0.</p><p>Valid values:</p><ul><li>Pause immediately: 0</li><li>Pause within the maintenance time window: 1</li></ul>
    */
    @SerializedName("WaitSwitch")
    @Expose
    private Long WaitSwitch;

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
     * Get <p>Pause setting. 0: pause immediately; 1: pause within the maintenance time window. Default value: 0.</p><p>Valid values:</p><ul><li>Pause immediately: 0</li><li>Pause within the maintenance time window: 1</li></ul> 
     * @return WaitSwitch <p>Pause setting. 0: pause immediately; 1: pause within the maintenance time window. Default value: 0.</p><p>Valid values:</p><ul><li>Pause immediately: 0</li><li>Pause within the maintenance time window: 1</li></ul>
     */
    public Long getWaitSwitch() {
        return this.WaitSwitch;
    }

    /**
     * Set <p>Pause setting. 0: pause immediately; 1: pause within the maintenance time window. Default value: 0.</p><p>Valid values:</p><ul><li>Pause immediately: 0</li><li>Pause within the maintenance time window: 1</li></ul>
     * @param WaitSwitch <p>Pause setting. 0: pause immediately; 1: pause within the maintenance time window. Default value: 0.</p><p>Valid values:</p><ul><li>Pause immediately: 0</li><li>Pause within the maintenance time window: 1</li></ul>
     */
    public void setWaitSwitch(Long WaitSwitch) {
        this.WaitSwitch = WaitSwitch;
    }

    public StartDBInstanceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StartDBInstanceRequest(StartDBInstanceRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.WaitSwitch != null) {
            this.WaitSwitch = new Long(source.WaitSwitch);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "WaitSwitch", this.WaitSwitch);

    }
}

