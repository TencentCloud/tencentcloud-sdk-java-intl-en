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

public class ModifyOrganizationAutoShareConfigRequest extends AbstractModel {

    /**
    * <p>Auto-share switch. true indicates enabling or modifying the auto-share configuration, and false indicates disabling auto-share.<br>Note: When disabling, only Enabled=false can be passed in. Passing in other fields returns a parameter error. Disabling only stops subsequent auto-sharing and does not revoke existing shares.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>AppID of the order account that serves as the sharing source.<br>Note: This parameter is required when Enabled is true. It must be the administrator or delegated administrator account of the current organization, and it must be able to manage all organization members (a delegated administrator that can manage only some members cannot be selected). You can obtain this value through the DescribeOrganizationAutoShareConfig API.</p>
    */
    @SerializedName("OwnerAppID")
    @Expose
    private Long OwnerAppID;

    /**
    * <p>Account scope for auto-sharing. Valid values:<br>ALL: All organization accounts<br>ADMIN: Administrator and delegated administrators<br>Note: This parameter is required when Enabled is true.</p>
    */
    @SerializedName("AccountScope")
    @Expose
    private String AccountScope;

    /**
    * <p>List of billing modules for which auto-sharing is enabled.<br>Valid values:<br>AKSK: Cloud API anomaly monitoring<br>DNS: DNS threat monitoring<br>SDL: Log analysis<br>DSPM: Data security posture management<br>CSPM: Cloud security posture management<br>CWP: Host security<br>IMAGE_SCAN: Container image scanning<br>CONTAINER: Container security<br>NET_SCAN: Network vulnerability scanning<br>RASP: Application protection<br>Note: This parameter is required when Enabled is true. Pass in at least one item, up to 9 items, and duplicates are not supported. Modules of the same order table cannot be passed in at the same time. COS audit does not support organization auto-sharing. Use the ModifyCosAuditMonitorAccount API to maintain sharing.</p>
    */
    @SerializedName("ModuleList")
    @Expose
    private String [] ModuleList;

    /**
     * Get <p>Auto-share switch. true indicates enabling or modifying the auto-share configuration, and false indicates disabling auto-share.<br>Note: When disabling, only Enabled=false can be passed in. Passing in other fields returns a parameter error. Disabling only stops subsequent auto-sharing and does not revoke existing shares.</p> 
     * @return Enabled <p>Auto-share switch. true indicates enabling or modifying the auto-share configuration, and false indicates disabling auto-share.<br>Note: When disabling, only Enabled=false can be passed in. Passing in other fields returns a parameter error. Disabling only stops subsequent auto-sharing and does not revoke existing shares.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Auto-share switch. true indicates enabling or modifying the auto-share configuration, and false indicates disabling auto-share.<br>Note: When disabling, only Enabled=false can be passed in. Passing in other fields returns a parameter error. Disabling only stops subsequent auto-sharing and does not revoke existing shares.</p>
     * @param Enabled <p>Auto-share switch. true indicates enabling or modifying the auto-share configuration, and false indicates disabling auto-share.<br>Note: When disabling, only Enabled=false can be passed in. Passing in other fields returns a parameter error. Disabling only stops subsequent auto-sharing and does not revoke existing shares.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>AppID of the order account that serves as the sharing source.<br>Note: This parameter is required when Enabled is true. It must be the administrator or delegated administrator account of the current organization, and it must be able to manage all organization members (a delegated administrator that can manage only some members cannot be selected). You can obtain this value through the DescribeOrganizationAutoShareConfig API.</p> 
     * @return OwnerAppID <p>AppID of the order account that serves as the sharing source.<br>Note: This parameter is required when Enabled is true. It must be the administrator or delegated administrator account of the current organization, and it must be able to manage all organization members (a delegated administrator that can manage only some members cannot be selected). You can obtain this value through the DescribeOrganizationAutoShareConfig API.</p>
     */
    public Long getOwnerAppID() {
        return this.OwnerAppID;
    }

    /**
     * Set <p>AppID of the order account that serves as the sharing source.<br>Note: This parameter is required when Enabled is true. It must be the administrator or delegated administrator account of the current organization, and it must be able to manage all organization members (a delegated administrator that can manage only some members cannot be selected). You can obtain this value through the DescribeOrganizationAutoShareConfig API.</p>
     * @param OwnerAppID <p>AppID of the order account that serves as the sharing source.<br>Note: This parameter is required when Enabled is true. It must be the administrator or delegated administrator account of the current organization, and it must be able to manage all organization members (a delegated administrator that can manage only some members cannot be selected). You can obtain this value through the DescribeOrganizationAutoShareConfig API.</p>
     */
    public void setOwnerAppID(Long OwnerAppID) {
        this.OwnerAppID = OwnerAppID;
    }

    /**
     * Get <p>Account scope for auto-sharing. Valid values:<br>ALL: All organization accounts<br>ADMIN: Administrator and delegated administrators<br>Note: This parameter is required when Enabled is true.</p> 
     * @return AccountScope <p>Account scope for auto-sharing. Valid values:<br>ALL: All organization accounts<br>ADMIN: Administrator and delegated administrators<br>Note: This parameter is required when Enabled is true.</p>
     */
    public String getAccountScope() {
        return this.AccountScope;
    }

    /**
     * Set <p>Account scope for auto-sharing. Valid values:<br>ALL: All organization accounts<br>ADMIN: Administrator and delegated administrators<br>Note: This parameter is required when Enabled is true.</p>
     * @param AccountScope <p>Account scope for auto-sharing. Valid values:<br>ALL: All organization accounts<br>ADMIN: Administrator and delegated administrators<br>Note: This parameter is required when Enabled is true.</p>
     */
    public void setAccountScope(String AccountScope) {
        this.AccountScope = AccountScope;
    }

    /**
     * Get <p>List of billing modules for which auto-sharing is enabled.<br>Valid values:<br>AKSK: Cloud API anomaly monitoring<br>DNS: DNS threat monitoring<br>SDL: Log analysis<br>DSPM: Data security posture management<br>CSPM: Cloud security posture management<br>CWP: Host security<br>IMAGE_SCAN: Container image scanning<br>CONTAINER: Container security<br>NET_SCAN: Network vulnerability scanning<br>RASP: Application protection<br>Note: This parameter is required when Enabled is true. Pass in at least one item, up to 9 items, and duplicates are not supported. Modules of the same order table cannot be passed in at the same time. COS audit does not support organization auto-sharing. Use the ModifyCosAuditMonitorAccount API to maintain sharing.</p> 
     * @return ModuleList <p>List of billing modules for which auto-sharing is enabled.<br>Valid values:<br>AKSK: Cloud API anomaly monitoring<br>DNS: DNS threat monitoring<br>SDL: Log analysis<br>DSPM: Data security posture management<br>CSPM: Cloud security posture management<br>CWP: Host security<br>IMAGE_SCAN: Container image scanning<br>CONTAINER: Container security<br>NET_SCAN: Network vulnerability scanning<br>RASP: Application protection<br>Note: This parameter is required when Enabled is true. Pass in at least one item, up to 9 items, and duplicates are not supported. Modules of the same order table cannot be passed in at the same time. COS audit does not support organization auto-sharing. Use the ModifyCosAuditMonitorAccount API to maintain sharing.</p>
     */
    public String [] getModuleList() {
        return this.ModuleList;
    }

    /**
     * Set <p>List of billing modules for which auto-sharing is enabled.<br>Valid values:<br>AKSK: Cloud API anomaly monitoring<br>DNS: DNS threat monitoring<br>SDL: Log analysis<br>DSPM: Data security posture management<br>CSPM: Cloud security posture management<br>CWP: Host security<br>IMAGE_SCAN: Container image scanning<br>CONTAINER: Container security<br>NET_SCAN: Network vulnerability scanning<br>RASP: Application protection<br>Note: This parameter is required when Enabled is true. Pass in at least one item, up to 9 items, and duplicates are not supported. Modules of the same order table cannot be passed in at the same time. COS audit does not support organization auto-sharing. Use the ModifyCosAuditMonitorAccount API to maintain sharing.</p>
     * @param ModuleList <p>List of billing modules for which auto-sharing is enabled.<br>Valid values:<br>AKSK: Cloud API anomaly monitoring<br>DNS: DNS threat monitoring<br>SDL: Log analysis<br>DSPM: Data security posture management<br>CSPM: Cloud security posture management<br>CWP: Host security<br>IMAGE_SCAN: Container image scanning<br>CONTAINER: Container security<br>NET_SCAN: Network vulnerability scanning<br>RASP: Application protection<br>Note: This parameter is required when Enabled is true. Pass in at least one item, up to 9 items, and duplicates are not supported. Modules of the same order table cannot be passed in at the same time. COS audit does not support organization auto-sharing. Use the ModifyCosAuditMonitorAccount API to maintain sharing.</p>
     */
    public void setModuleList(String [] ModuleList) {
        this.ModuleList = ModuleList;
    }

    public ModifyOrganizationAutoShareConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyOrganizationAutoShareConfigRequest(ModifyOrganizationAutoShareConfigRequest source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.OwnerAppID != null) {
            this.OwnerAppID = new Long(source.OwnerAppID);
        }
        if (source.AccountScope != null) {
            this.AccountScope = new String(source.AccountScope);
        }
        if (source.ModuleList != null) {
            this.ModuleList = new String[source.ModuleList.length];
            for (int i = 0; i < source.ModuleList.length; i++) {
                this.ModuleList[i] = new String(source.ModuleList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "OwnerAppID", this.OwnerAppID);
        this.setParamSimple(map, prefix + "AccountScope", this.AccountScope);
        this.setParamArraySimple(map, prefix + "ModuleList.", this.ModuleList);

    }
}

