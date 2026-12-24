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

public class AIAgentHostSandbox extends AbstractModel {

    /**
    * <p>Traffic sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul>
    */
    @SerializedName("TrafficPluginInstallStatus")
    @Expose
    private String TrafficPluginInstallStatus;

    /**
    * <p>Last active time of the traffic sandbox plugin</p>
    */
    @SerializedName("TrafficPluginActivityTime")
    @Expose
    private String TrafficPluginActivityTime;

    /**
    * <p>Detailed status of the traffic sandbox plugin. The specific reason is provided when installation fails.</p><p>Valid values:</p><ul><li>SUCCESS: Succeeded</li><li>NOT_SUPPORT: cgroup/netns/kernel not supported</li><li>CONTAINER_NOT_FOUND: Container not found</li><li>REQUIRE_RESTART: Target process restart required</li><li>CA_FAILED: Failed to install the CA certificate</li><li>EBPF_FAILED: Failed to mount eBPF</li><li>IPTABLE_FAILED: Failed to install iptables rules</li><li>REDIRECT_FAILED: Redirector invalid</li></ul>
    */
    @SerializedName("TrafficPluginStatus")
    @Expose
    private String TrafficPluginStatus;

    /**
    * <p>Status message of the traffic sandbox plugin (generated from the detailed status in the requested language)</p>
    */
    @SerializedName("TrafficPluginMessage")
    @Expose
    private String TrafficPluginMessage;

    /**
    * <p>Command sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul>
    */
    @SerializedName("CommandPluginInstallStatus")
    @Expose
    private String CommandPluginInstallStatus;

    /**
    * <p>Automatic hook switch of the traffic sandbox. true: enabled; false: disabled</p>
    */
    @SerializedName("AutoHookEnable")
    @Expose
    private Boolean AutoHookEnable;

    /**
    * <p>Statistics of each sandbox module (ACL/DLP/LLM_AUDIT)</p>
    */
    @SerializedName("ModuleStat")
    @Expose
    private SandboxHostStat [] ModuleStat;

    /**
     * Get <p>Traffic sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul> 
     * @return TrafficPluginInstallStatus <p>Traffic sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul>
     */
    public String getTrafficPluginInstallStatus() {
        return this.TrafficPluginInstallStatus;
    }

    /**
     * Set <p>Traffic sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul>
     * @param TrafficPluginInstallStatus <p>Traffic sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul>
     */
    public void setTrafficPluginInstallStatus(String TrafficPluginInstallStatus) {
        this.TrafficPluginInstallStatus = TrafficPluginInstallStatus;
    }

    /**
     * Get <p>Last active time of the traffic sandbox plugin</p> 
     * @return TrafficPluginActivityTime <p>Last active time of the traffic sandbox plugin</p>
     */
    public String getTrafficPluginActivityTime() {
        return this.TrafficPluginActivityTime;
    }

    /**
     * Set <p>Last active time of the traffic sandbox plugin</p>
     * @param TrafficPluginActivityTime <p>Last active time of the traffic sandbox plugin</p>
     */
    public void setTrafficPluginActivityTime(String TrafficPluginActivityTime) {
        this.TrafficPluginActivityTime = TrafficPluginActivityTime;
    }

    /**
     * Get <p>Detailed status of the traffic sandbox plugin. The specific reason is provided when installation fails.</p><p>Valid values:</p><ul><li>SUCCESS: Succeeded</li><li>NOT_SUPPORT: cgroup/netns/kernel not supported</li><li>CONTAINER_NOT_FOUND: Container not found</li><li>REQUIRE_RESTART: Target process restart required</li><li>CA_FAILED: Failed to install the CA certificate</li><li>EBPF_FAILED: Failed to mount eBPF</li><li>IPTABLE_FAILED: Failed to install iptables rules</li><li>REDIRECT_FAILED: Redirector invalid</li></ul> 
     * @return TrafficPluginStatus <p>Detailed status of the traffic sandbox plugin. The specific reason is provided when installation fails.</p><p>Valid values:</p><ul><li>SUCCESS: Succeeded</li><li>NOT_SUPPORT: cgroup/netns/kernel not supported</li><li>CONTAINER_NOT_FOUND: Container not found</li><li>REQUIRE_RESTART: Target process restart required</li><li>CA_FAILED: Failed to install the CA certificate</li><li>EBPF_FAILED: Failed to mount eBPF</li><li>IPTABLE_FAILED: Failed to install iptables rules</li><li>REDIRECT_FAILED: Redirector invalid</li></ul>
     */
    public String getTrafficPluginStatus() {
        return this.TrafficPluginStatus;
    }

    /**
     * Set <p>Detailed status of the traffic sandbox plugin. The specific reason is provided when installation fails.</p><p>Valid values:</p><ul><li>SUCCESS: Succeeded</li><li>NOT_SUPPORT: cgroup/netns/kernel not supported</li><li>CONTAINER_NOT_FOUND: Container not found</li><li>REQUIRE_RESTART: Target process restart required</li><li>CA_FAILED: Failed to install the CA certificate</li><li>EBPF_FAILED: Failed to mount eBPF</li><li>IPTABLE_FAILED: Failed to install iptables rules</li><li>REDIRECT_FAILED: Redirector invalid</li></ul>
     * @param TrafficPluginStatus <p>Detailed status of the traffic sandbox plugin. The specific reason is provided when installation fails.</p><p>Valid values:</p><ul><li>SUCCESS: Succeeded</li><li>NOT_SUPPORT: cgroup/netns/kernel not supported</li><li>CONTAINER_NOT_FOUND: Container not found</li><li>REQUIRE_RESTART: Target process restart required</li><li>CA_FAILED: Failed to install the CA certificate</li><li>EBPF_FAILED: Failed to mount eBPF</li><li>IPTABLE_FAILED: Failed to install iptables rules</li><li>REDIRECT_FAILED: Redirector invalid</li></ul>
     */
    public void setTrafficPluginStatus(String TrafficPluginStatus) {
        this.TrafficPluginStatus = TrafficPluginStatus;
    }

    /**
     * Get <p>Status message of the traffic sandbox plugin (generated from the detailed status in the requested language)</p> 
     * @return TrafficPluginMessage <p>Status message of the traffic sandbox plugin (generated from the detailed status in the requested language)</p>
     */
    public String getTrafficPluginMessage() {
        return this.TrafficPluginMessage;
    }

    /**
     * Set <p>Status message of the traffic sandbox plugin (generated from the detailed status in the requested language)</p>
     * @param TrafficPluginMessage <p>Status message of the traffic sandbox plugin (generated from the detailed status in the requested language)</p>
     */
    public void setTrafficPluginMessage(String TrafficPluginMessage) {
        this.TrafficPluginMessage = TrafficPluginMessage;
    }

    /**
     * Get <p>Command sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul> 
     * @return CommandPluginInstallStatus <p>Command sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul>
     */
    public String getCommandPluginInstallStatus() {
        return this.CommandPluginInstallStatus;
    }

    /**
     * Set <p>Command sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul>
     * @param CommandPluginInstallStatus <p>Command sandbox plugin installation status</p><p>Valid values:</p><ul><li>UNINSTALL: Not installed</li><li>INSTALLING: Installing</li><li>INSTALLED: Installed</li><li>INSTALL_FAIL: Installation failed</li></ul>
     */
    public void setCommandPluginInstallStatus(String CommandPluginInstallStatus) {
        this.CommandPluginInstallStatus = CommandPluginInstallStatus;
    }

    /**
     * Get <p>Automatic hook switch of the traffic sandbox. true: enabled; false: disabled</p> 
     * @return AutoHookEnable <p>Automatic hook switch of the traffic sandbox. true: enabled; false: disabled</p>
     */
    public Boolean getAutoHookEnable() {
        return this.AutoHookEnable;
    }

    /**
     * Set <p>Automatic hook switch of the traffic sandbox. true: enabled; false: disabled</p>
     * @param AutoHookEnable <p>Automatic hook switch of the traffic sandbox. true: enabled; false: disabled</p>
     */
    public void setAutoHookEnable(Boolean AutoHookEnable) {
        this.AutoHookEnable = AutoHookEnable;
    }

    /**
     * Get <p>Statistics of each sandbox module (ACL/DLP/LLM_AUDIT)</p> 
     * @return ModuleStat <p>Statistics of each sandbox module (ACL/DLP/LLM_AUDIT)</p>
     */
    public SandboxHostStat [] getModuleStat() {
        return this.ModuleStat;
    }

    /**
     * Set <p>Statistics of each sandbox module (ACL/DLP/LLM_AUDIT)</p>
     * @param ModuleStat <p>Statistics of each sandbox module (ACL/DLP/LLM_AUDIT)</p>
     */
    public void setModuleStat(SandboxHostStat [] ModuleStat) {
        this.ModuleStat = ModuleStat;
    }

    public AIAgentHostSandbox() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIAgentHostSandbox(AIAgentHostSandbox source) {
        if (source.TrafficPluginInstallStatus != null) {
            this.TrafficPluginInstallStatus = new String(source.TrafficPluginInstallStatus);
        }
        if (source.TrafficPluginActivityTime != null) {
            this.TrafficPluginActivityTime = new String(source.TrafficPluginActivityTime);
        }
        if (source.TrafficPluginStatus != null) {
            this.TrafficPluginStatus = new String(source.TrafficPluginStatus);
        }
        if (source.TrafficPluginMessage != null) {
            this.TrafficPluginMessage = new String(source.TrafficPluginMessage);
        }
        if (source.CommandPluginInstallStatus != null) {
            this.CommandPluginInstallStatus = new String(source.CommandPluginInstallStatus);
        }
        if (source.AutoHookEnable != null) {
            this.AutoHookEnable = new Boolean(source.AutoHookEnable);
        }
        if (source.ModuleStat != null) {
            this.ModuleStat = new SandboxHostStat[source.ModuleStat.length];
            for (int i = 0; i < source.ModuleStat.length; i++) {
                this.ModuleStat[i] = new SandboxHostStat(source.ModuleStat[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TrafficPluginInstallStatus", this.TrafficPluginInstallStatus);
        this.setParamSimple(map, prefix + "TrafficPluginActivityTime", this.TrafficPluginActivityTime);
        this.setParamSimple(map, prefix + "TrafficPluginStatus", this.TrafficPluginStatus);
        this.setParamSimple(map, prefix + "TrafficPluginMessage", this.TrafficPluginMessage);
        this.setParamSimple(map, prefix + "CommandPluginInstallStatus", this.CommandPluginInstallStatus);
        this.setParamSimple(map, prefix + "AutoHookEnable", this.AutoHookEnable);
        this.setParamArrayObj(map, prefix + "ModuleStat.", this.ModuleStat);

    }
}

