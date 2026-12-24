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

public class AutoShareModule extends AbstractModel {

    /**
    * Billing module
Valid values:
AKSK: Cloud API anomaly monitoring
DNS: DNS threat monitoring
SDL: Log analysis
DSPM: Data security posture management
CSPM: Cloud security posture management
CWP: Host security
IMAGE_SCAN: Container image scanning
CONTAINER: Container security
NET_SCAN: Network vulnerability scanning.
    */
    @SerializedName("Module")
    @Expose
    private String Module;

    /**
    * Indicates whether the module is enabled in the saved configuration. true indicates that automatic sharing is enabled, and false indicates that it is not enabled.
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
     * Get Billing module
Valid values:
AKSK: Cloud API anomaly monitoring
DNS: DNS threat monitoring
SDL: Log analysis
DSPM: Data security posture management
CSPM: Cloud security posture management
CWP: Host security
IMAGE_SCAN: Container image scanning
CONTAINER: Container security
NET_SCAN: Network vulnerability scanning. 
     * @return Module Billing module
Valid values:
AKSK: Cloud API anomaly monitoring
DNS: DNS threat monitoring
SDL: Log analysis
DSPM: Data security posture management
CSPM: Cloud security posture management
CWP: Host security
IMAGE_SCAN: Container image scanning
CONTAINER: Container security
NET_SCAN: Network vulnerability scanning.
     */
    public String getModule() {
        return this.Module;
    }

    /**
     * Set Billing module
Valid values:
AKSK: Cloud API anomaly monitoring
DNS: DNS threat monitoring
SDL: Log analysis
DSPM: Data security posture management
CSPM: Cloud security posture management
CWP: Host security
IMAGE_SCAN: Container image scanning
CONTAINER: Container security
NET_SCAN: Network vulnerability scanning.
     * @param Module Billing module
Valid values:
AKSK: Cloud API anomaly monitoring
DNS: DNS threat monitoring
SDL: Log analysis
DSPM: Data security posture management
CSPM: Cloud security posture management
CWP: Host security
IMAGE_SCAN: Container image scanning
CONTAINER: Container security
NET_SCAN: Network vulnerability scanning.
     */
    public void setModule(String Module) {
        this.Module = Module;
    }

    /**
     * Get Indicates whether the module is enabled in the saved configuration. true indicates that automatic sharing is enabled, and false indicates that it is not enabled. 
     * @return Enabled Indicates whether the module is enabled in the saved configuration. true indicates that automatic sharing is enabled, and false indicates that it is not enabled.
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set Indicates whether the module is enabled in the saved configuration. true indicates that automatic sharing is enabled, and false indicates that it is not enabled.
     * @param Enabled Indicates whether the module is enabled in the saved configuration. true indicates that automatic sharing is enabled, and false indicates that it is not enabled.
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    public AutoShareModule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AutoShareModule(AutoShareModule source) {
        if (source.Module != null) {
            this.Module = new String(source.Module);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Module", this.Module);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);

    }
}

