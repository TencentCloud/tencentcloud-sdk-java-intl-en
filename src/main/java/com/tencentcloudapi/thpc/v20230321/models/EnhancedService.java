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

public class EnhancedService extends AbstractModel {

    /**
    * Enable Cloud Security Service. If this parameter is not specified, Cloud Security Service is enabled by default.
    */
    @SerializedName("SecurityService")
    @Expose
    private RunSecurityServiceEnabled SecurityService;

    /**
    * Enable Tencent Cloud Observability Platform Service. If this parameter is not specified, Tencent Cloud Observability Platform Service is enabled by default.
    */
    @SerializedName("MonitorService")
    @Expose
    private RunMonitorServiceEnabled MonitorService;

    /**
    * Enable TencentCloud Automation Tools (TAT). If this parameter is not specified, TencentCloud Automation Tools is enabled by default.
    */
    @SerializedName("AutomationService")
    @Expose
    private RunAutomationServiceEnabled AutomationService;

    /**
     * Get Enable Cloud Security Service. If this parameter is not specified, Cloud Security Service is enabled by default. 
     * @return SecurityService Enable Cloud Security Service. If this parameter is not specified, Cloud Security Service is enabled by default.
     */
    public RunSecurityServiceEnabled getSecurityService() {
        return this.SecurityService;
    }

    /**
     * Set Enable Cloud Security Service. If this parameter is not specified, Cloud Security Service is enabled by default.
     * @param SecurityService Enable Cloud Security Service. If this parameter is not specified, Cloud Security Service is enabled by default.
     */
    public void setSecurityService(RunSecurityServiceEnabled SecurityService) {
        this.SecurityService = SecurityService;
    }

    /**
     * Get Enable Tencent Cloud Observability Platform Service. If this parameter is not specified, Tencent Cloud Observability Platform Service is enabled by default. 
     * @return MonitorService Enable Tencent Cloud Observability Platform Service. If this parameter is not specified, Tencent Cloud Observability Platform Service is enabled by default.
     */
    public RunMonitorServiceEnabled getMonitorService() {
        return this.MonitorService;
    }

    /**
     * Set Enable Tencent Cloud Observability Platform Service. If this parameter is not specified, Tencent Cloud Observability Platform Service is enabled by default.
     * @param MonitorService Enable Tencent Cloud Observability Platform Service. If this parameter is not specified, Tencent Cloud Observability Platform Service is enabled by default.
     */
    public void setMonitorService(RunMonitorServiceEnabled MonitorService) {
        this.MonitorService = MonitorService;
    }

    /**
     * Get Enable TencentCloud Automation Tools (TAT). If this parameter is not specified, TencentCloud Automation Tools is enabled by default. 
     * @return AutomationService Enable TencentCloud Automation Tools (TAT). If this parameter is not specified, TencentCloud Automation Tools is enabled by default.
     */
    public RunAutomationServiceEnabled getAutomationService() {
        return this.AutomationService;
    }

    /**
     * Set Enable TencentCloud Automation Tools (TAT). If this parameter is not specified, TencentCloud Automation Tools is enabled by default.
     * @param AutomationService Enable TencentCloud Automation Tools (TAT). If this parameter is not specified, TencentCloud Automation Tools is enabled by default.
     */
    public void setAutomationService(RunAutomationServiceEnabled AutomationService) {
        this.AutomationService = AutomationService;
    }

    public EnhancedService() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EnhancedService(EnhancedService source) {
        if (source.SecurityService != null) {
            this.SecurityService = new RunSecurityServiceEnabled(source.SecurityService);
        }
        if (source.MonitorService != null) {
            this.MonitorService = new RunMonitorServiceEnabled(source.MonitorService);
        }
        if (source.AutomationService != null) {
            this.AutomationService = new RunAutomationServiceEnabled(source.AutomationService);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "SecurityService.", this.SecurityService);
        this.setParamObj(map, prefix + "MonitorService.", this.MonitorService);
        this.setParamObj(map, prefix + "AutomationService.", this.AutomationService);

    }
}

