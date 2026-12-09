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

public class VulFixRecommendItem extends AbstractModel {

    /**
    * Vulnerability ID
    */
    @SerializedName("VulId")
    @Expose
    private Long VulId;

    /**
    * Vulnerability name
    */
    @SerializedName("VulName")
    @Expose
    private String VulName;

    /**
    * CVE ID
    */
    @SerializedName("CveId")
    @Expose
    private String CveId;

    /**
    * Indicates whether it is the current vulnerability to be fixed.
When true, the frontend displays the "current vulnerability" label, and this row cannot be deselected
    */
    @SerializedName("IsCurrent")
    @Expose
    private Boolean IsCurrent;

    /**
    * Number of affected hosts, intersected with the request parameter InstanceIds
    */
    @SerializedName("AffectedHostCount")
    @Expose
    private Long AffectedHostCount;

    /**
    * Number of affected components, limited to the component scope of the current vulnerability
    */
    @SerializedName("AffectedComponentCount")
    @Expose
    private Long AffectedComponentCount;

    /**
    * List of affected host instance IDs, intersected with the request parameter InstanceIds. It can be directly used as the fix asset scope for this vulnerability when calling CreateVulFixTask
    */
    @SerializedName("InstanceIds")
    @Expose
    private String [] InstanceIds;

    /**
    * List of affected component names, limited to the component scope of the current vulnerability
    */
    @SerializedName("Components")
    @Expose
    private String [] Components;

    /**
    * Indicates whether a system restart is required after the fix
    */
    @SerializedName("NeedReboot")
    @Expose
    private Boolean NeedReboot;

    /**
     * Get Vulnerability ID 
     * @return VulId Vulnerability ID
     */
    public Long getVulId() {
        return this.VulId;
    }

    /**
     * Set Vulnerability ID
     * @param VulId Vulnerability ID
     */
    public void setVulId(Long VulId) {
        this.VulId = VulId;
    }

    /**
     * Get Vulnerability name 
     * @return VulName Vulnerability name
     */
    public String getVulName() {
        return this.VulName;
    }

    /**
     * Set Vulnerability name
     * @param VulName Vulnerability name
     */
    public void setVulName(String VulName) {
        this.VulName = VulName;
    }

    /**
     * Get CVE ID 
     * @return CveId CVE ID
     */
    public String getCveId() {
        return this.CveId;
    }

    /**
     * Set CVE ID
     * @param CveId CVE ID
     */
    public void setCveId(String CveId) {
        this.CveId = CveId;
    }

    /**
     * Get Indicates whether it is the current vulnerability to be fixed.
When true, the frontend displays the "current vulnerability" label, and this row cannot be deselected 
     * @return IsCurrent Indicates whether it is the current vulnerability to be fixed.
When true, the frontend displays the "current vulnerability" label, and this row cannot be deselected
     */
    public Boolean getIsCurrent() {
        return this.IsCurrent;
    }

    /**
     * Set Indicates whether it is the current vulnerability to be fixed.
When true, the frontend displays the "current vulnerability" label, and this row cannot be deselected
     * @param IsCurrent Indicates whether it is the current vulnerability to be fixed.
When true, the frontend displays the "current vulnerability" label, and this row cannot be deselected
     */
    public void setIsCurrent(Boolean IsCurrent) {
        this.IsCurrent = IsCurrent;
    }

    /**
     * Get Number of affected hosts, intersected with the request parameter InstanceIds 
     * @return AffectedHostCount Number of affected hosts, intersected with the request parameter InstanceIds
     */
    public Long getAffectedHostCount() {
        return this.AffectedHostCount;
    }

    /**
     * Set Number of affected hosts, intersected with the request parameter InstanceIds
     * @param AffectedHostCount Number of affected hosts, intersected with the request parameter InstanceIds
     */
    public void setAffectedHostCount(Long AffectedHostCount) {
        this.AffectedHostCount = AffectedHostCount;
    }

    /**
     * Get Number of affected components, limited to the component scope of the current vulnerability 
     * @return AffectedComponentCount Number of affected components, limited to the component scope of the current vulnerability
     */
    public Long getAffectedComponentCount() {
        return this.AffectedComponentCount;
    }

    /**
     * Set Number of affected components, limited to the component scope of the current vulnerability
     * @param AffectedComponentCount Number of affected components, limited to the component scope of the current vulnerability
     */
    public void setAffectedComponentCount(Long AffectedComponentCount) {
        this.AffectedComponentCount = AffectedComponentCount;
    }

    /**
     * Get List of affected host instance IDs, intersected with the request parameter InstanceIds. It can be directly used as the fix asset scope for this vulnerability when calling CreateVulFixTask 
     * @return InstanceIds List of affected host instance IDs, intersected with the request parameter InstanceIds. It can be directly used as the fix asset scope for this vulnerability when calling CreateVulFixTask
     */
    public String [] getInstanceIds() {
        return this.InstanceIds;
    }

    /**
     * Set List of affected host instance IDs, intersected with the request parameter InstanceIds. It can be directly used as the fix asset scope for this vulnerability when calling CreateVulFixTask
     * @param InstanceIds List of affected host instance IDs, intersected with the request parameter InstanceIds. It can be directly used as the fix asset scope for this vulnerability when calling CreateVulFixTask
     */
    public void setInstanceIds(String [] InstanceIds) {
        this.InstanceIds = InstanceIds;
    }

    /**
     * Get List of affected component names, limited to the component scope of the current vulnerability 
     * @return Components List of affected component names, limited to the component scope of the current vulnerability
     */
    public String [] getComponents() {
        return this.Components;
    }

    /**
     * Set List of affected component names, limited to the component scope of the current vulnerability
     * @param Components List of affected component names, limited to the component scope of the current vulnerability
     */
    public void setComponents(String [] Components) {
        this.Components = Components;
    }

    /**
     * Get Indicates whether a system restart is required after the fix 
     * @return NeedReboot Indicates whether a system restart is required after the fix
     */
    public Boolean getNeedReboot() {
        return this.NeedReboot;
    }

    /**
     * Set Indicates whether a system restart is required after the fix
     * @param NeedReboot Indicates whether a system restart is required after the fix
     */
    public void setNeedReboot(Boolean NeedReboot) {
        this.NeedReboot = NeedReboot;
    }

    public VulFixRecommendItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VulFixRecommendItem(VulFixRecommendItem source) {
        if (source.VulId != null) {
            this.VulId = new Long(source.VulId);
        }
        if (source.VulName != null) {
            this.VulName = new String(source.VulName);
        }
        if (source.CveId != null) {
            this.CveId = new String(source.CveId);
        }
        if (source.IsCurrent != null) {
            this.IsCurrent = new Boolean(source.IsCurrent);
        }
        if (source.AffectedHostCount != null) {
            this.AffectedHostCount = new Long(source.AffectedHostCount);
        }
        if (source.AffectedComponentCount != null) {
            this.AffectedComponentCount = new Long(source.AffectedComponentCount);
        }
        if (source.InstanceIds != null) {
            this.InstanceIds = new String[source.InstanceIds.length];
            for (int i = 0; i < source.InstanceIds.length; i++) {
                this.InstanceIds[i] = new String(source.InstanceIds[i]);
            }
        }
        if (source.Components != null) {
            this.Components = new String[source.Components.length];
            for (int i = 0; i < source.Components.length; i++) {
                this.Components[i] = new String(source.Components[i]);
            }
        }
        if (source.NeedReboot != null) {
            this.NeedReboot = new Boolean(source.NeedReboot);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VulId", this.VulId);
        this.setParamSimple(map, prefix + "VulName", this.VulName);
        this.setParamSimple(map, prefix + "CveId", this.CveId);
        this.setParamSimple(map, prefix + "IsCurrent", this.IsCurrent);
        this.setParamSimple(map, prefix + "AffectedHostCount", this.AffectedHostCount);
        this.setParamSimple(map, prefix + "AffectedComponentCount", this.AffectedComponentCount);
        this.setParamArraySimple(map, prefix + "InstanceIds.", this.InstanceIds);
        this.setParamArraySimple(map, prefix + "Components.", this.Components);
        this.setParamSimple(map, prefix + "NeedReboot", this.NeedReboot);

    }
}

