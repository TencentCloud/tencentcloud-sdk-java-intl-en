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

public class AIAgentHost extends AbstractModel {

    /**
    * <p>Host UUID.</p>
    */
    @SerializedName("UUID")
    @Expose
    private String UUID;

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("InstanceID")
    @Expose
    private String InstanceID;

    /**
    * <p>Instance name.</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>List of AI Agents on the host.</p>
    */
    @SerializedName("AgentList")
    @Expose
    private AIAgentAgentInfo [] AgentList;

    /**
    * <p>List of host metadata risks. A risk is counted if any Agent on the host is hit.</p><p>Valid values:</p><ul><li>AK_TMP: Temporary keys can be obtained from metadata.</li><li>USER_DATA: User data can be obtained from metadata.</li></ul>
    */
    @SerializedName("MetadataRiskList")
    @Expose
    private String [] MetadataRiskList;

    /**
    * <p>First detection time.</p>
    */
    @SerializedName("IdentityTimeFirst")
    @Expose
    private String IdentityTimeFirst;

    /**
    * <p>Last detection time.</p>
    */
    @SerializedName("IdentityTimeLast")
    @Expose
    private String IdentityTimeLast;

    /**
    * <p>Asset identification method.</p><p>Valid values:</p><ul><li>ASSET: Asset identification</li><li>NETWORK: Network identification</li></ul>
    */
    @SerializedName("IdentityMethod")
    @Expose
    private String IdentityMethod;

    /**
    * <p>Sandbox information of the host: Traffic/command sandbox plugin status and statistics of each module.</p>
    */
    @SerializedName("SandboxStat")
    @Expose
    private AIAgentHostSandbox SandboxStat;

    /**
    * <p>Skill scan statistics of the host.</p>
    */
    @SerializedName("SkillStat")
    @Expose
    private SkillHostStat SkillStat;

    /**
    * <p>Host paid edition.</p><p>Valid values:</p><ul><li>Empty (unknown paid edition: CVM information missing)</li><li>BASIC: Basic</li><li>PRO: Pro</li><li>ULTIMATE: Ultimate</li><li>CHEAP_PRO: Inclusive Pro</li></ul>
    */
    @SerializedName("PayStatus")
    @Expose
    private String PayStatus;

    /**
    * <p>Basic host information, including machine type, IP, tags, unique host ID, and region.</p>
    */
    @SerializedName("MachineInfo")
    @Expose
    private AIAgentMachineInfo MachineInfo;

    /**
     * Get <p>Host UUID.</p> 
     * @return UUID <p>Host UUID.</p>
     */
    public String getUUID() {
        return this.UUID;
    }

    /**
     * Set <p>Host UUID.</p>
     * @param UUID <p>Host UUID.</p>
     */
    public void setUUID(String UUID) {
        this.UUID = UUID;
    }

    /**
     * Get <p>Instance ID.</p> 
     * @return InstanceID <p>Instance ID.</p>
     */
    public String getInstanceID() {
        return this.InstanceID;
    }

    /**
     * Set <p>Instance ID.</p>
     * @param InstanceID <p>Instance ID.</p>
     */
    public void setInstanceID(String InstanceID) {
        this.InstanceID = InstanceID;
    }

    /**
     * Get <p>Instance name.</p> 
     * @return InstanceName <p>Instance name.</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>Instance name.</p>
     * @param InstanceName <p>Instance name.</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>List of AI Agents on the host.</p> 
     * @return AgentList <p>List of AI Agents on the host.</p>
     */
    public AIAgentAgentInfo [] getAgentList() {
        return this.AgentList;
    }

    /**
     * Set <p>List of AI Agents on the host.</p>
     * @param AgentList <p>List of AI Agents on the host.</p>
     */
    public void setAgentList(AIAgentAgentInfo [] AgentList) {
        this.AgentList = AgentList;
    }

    /**
     * Get <p>List of host metadata risks. A risk is counted if any Agent on the host is hit.</p><p>Valid values:</p><ul><li>AK_TMP: Temporary keys can be obtained from metadata.</li><li>USER_DATA: User data can be obtained from metadata.</li></ul> 
     * @return MetadataRiskList <p>List of host metadata risks. A risk is counted if any Agent on the host is hit.</p><p>Valid values:</p><ul><li>AK_TMP: Temporary keys can be obtained from metadata.</li><li>USER_DATA: User data can be obtained from metadata.</li></ul>
     */
    public String [] getMetadataRiskList() {
        return this.MetadataRiskList;
    }

    /**
     * Set <p>List of host metadata risks. A risk is counted if any Agent on the host is hit.</p><p>Valid values:</p><ul><li>AK_TMP: Temporary keys can be obtained from metadata.</li><li>USER_DATA: User data can be obtained from metadata.</li></ul>
     * @param MetadataRiskList <p>List of host metadata risks. A risk is counted if any Agent on the host is hit.</p><p>Valid values:</p><ul><li>AK_TMP: Temporary keys can be obtained from metadata.</li><li>USER_DATA: User data can be obtained from metadata.</li></ul>
     */
    public void setMetadataRiskList(String [] MetadataRiskList) {
        this.MetadataRiskList = MetadataRiskList;
    }

    /**
     * Get <p>First detection time.</p> 
     * @return IdentityTimeFirst <p>First detection time.</p>
     */
    public String getIdentityTimeFirst() {
        return this.IdentityTimeFirst;
    }

    /**
     * Set <p>First detection time.</p>
     * @param IdentityTimeFirst <p>First detection time.</p>
     */
    public void setIdentityTimeFirst(String IdentityTimeFirst) {
        this.IdentityTimeFirst = IdentityTimeFirst;
    }

    /**
     * Get <p>Last detection time.</p> 
     * @return IdentityTimeLast <p>Last detection time.</p>
     */
    public String getIdentityTimeLast() {
        return this.IdentityTimeLast;
    }

    /**
     * Set <p>Last detection time.</p>
     * @param IdentityTimeLast <p>Last detection time.</p>
     */
    public void setIdentityTimeLast(String IdentityTimeLast) {
        this.IdentityTimeLast = IdentityTimeLast;
    }

    /**
     * Get <p>Asset identification method.</p><p>Valid values:</p><ul><li>ASSET: Asset identification</li><li>NETWORK: Network identification</li></ul> 
     * @return IdentityMethod <p>Asset identification method.</p><p>Valid values:</p><ul><li>ASSET: Asset identification</li><li>NETWORK: Network identification</li></ul>
     */
    public String getIdentityMethod() {
        return this.IdentityMethod;
    }

    /**
     * Set <p>Asset identification method.</p><p>Valid values:</p><ul><li>ASSET: Asset identification</li><li>NETWORK: Network identification</li></ul>
     * @param IdentityMethod <p>Asset identification method.</p><p>Valid values:</p><ul><li>ASSET: Asset identification</li><li>NETWORK: Network identification</li></ul>
     */
    public void setIdentityMethod(String IdentityMethod) {
        this.IdentityMethod = IdentityMethod;
    }

    /**
     * Get <p>Sandbox information of the host: Traffic/command sandbox plugin status and statistics of each module.</p> 
     * @return SandboxStat <p>Sandbox information of the host: Traffic/command sandbox plugin status and statistics of each module.</p>
     */
    public AIAgentHostSandbox getSandboxStat() {
        return this.SandboxStat;
    }

    /**
     * Set <p>Sandbox information of the host: Traffic/command sandbox plugin status and statistics of each module.</p>
     * @param SandboxStat <p>Sandbox information of the host: Traffic/command sandbox plugin status and statistics of each module.</p>
     */
    public void setSandboxStat(AIAgentHostSandbox SandboxStat) {
        this.SandboxStat = SandboxStat;
    }

    /**
     * Get <p>Skill scan statistics of the host.</p> 
     * @return SkillStat <p>Skill scan statistics of the host.</p>
     */
    public SkillHostStat getSkillStat() {
        return this.SkillStat;
    }

    /**
     * Set <p>Skill scan statistics of the host.</p>
     * @param SkillStat <p>Skill scan statistics of the host.</p>
     */
    public void setSkillStat(SkillHostStat SkillStat) {
        this.SkillStat = SkillStat;
    }

    /**
     * Get <p>Host paid edition.</p><p>Valid values:</p><ul><li>Empty (unknown paid edition: CVM information missing)</li><li>BASIC: Basic</li><li>PRO: Pro</li><li>ULTIMATE: Ultimate</li><li>CHEAP_PRO: Inclusive Pro</li></ul> 
     * @return PayStatus <p>Host paid edition.</p><p>Valid values:</p><ul><li>Empty (unknown paid edition: CVM information missing)</li><li>BASIC: Basic</li><li>PRO: Pro</li><li>ULTIMATE: Ultimate</li><li>CHEAP_PRO: Inclusive Pro</li></ul>
     */
    public String getPayStatus() {
        return this.PayStatus;
    }

    /**
     * Set <p>Host paid edition.</p><p>Valid values:</p><ul><li>Empty (unknown paid edition: CVM information missing)</li><li>BASIC: Basic</li><li>PRO: Pro</li><li>ULTIMATE: Ultimate</li><li>CHEAP_PRO: Inclusive Pro</li></ul>
     * @param PayStatus <p>Host paid edition.</p><p>Valid values:</p><ul><li>Empty (unknown paid edition: CVM information missing)</li><li>BASIC: Basic</li><li>PRO: Pro</li><li>ULTIMATE: Ultimate</li><li>CHEAP_PRO: Inclusive Pro</li></ul>
     */
    public void setPayStatus(String PayStatus) {
        this.PayStatus = PayStatus;
    }

    /**
     * Get <p>Basic host information, including machine type, IP, tags, unique host ID, and region.</p> 
     * @return MachineInfo <p>Basic host information, including machine type, IP, tags, unique host ID, and region.</p>
     */
    public AIAgentMachineInfo getMachineInfo() {
        return this.MachineInfo;
    }

    /**
     * Set <p>Basic host information, including machine type, IP, tags, unique host ID, and region.</p>
     * @param MachineInfo <p>Basic host information, including machine type, IP, tags, unique host ID, and region.</p>
     */
    public void setMachineInfo(AIAgentMachineInfo MachineInfo) {
        this.MachineInfo = MachineInfo;
    }

    public AIAgentHost() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIAgentHost(AIAgentHost source) {
        if (source.UUID != null) {
            this.UUID = new String(source.UUID);
        }
        if (source.InstanceID != null) {
            this.InstanceID = new String(source.InstanceID);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.AgentList != null) {
            this.AgentList = new AIAgentAgentInfo[source.AgentList.length];
            for (int i = 0; i < source.AgentList.length; i++) {
                this.AgentList[i] = new AIAgentAgentInfo(source.AgentList[i]);
            }
        }
        if (source.MetadataRiskList != null) {
            this.MetadataRiskList = new String[source.MetadataRiskList.length];
            for (int i = 0; i < source.MetadataRiskList.length; i++) {
                this.MetadataRiskList[i] = new String(source.MetadataRiskList[i]);
            }
        }
        if (source.IdentityTimeFirst != null) {
            this.IdentityTimeFirst = new String(source.IdentityTimeFirst);
        }
        if (source.IdentityTimeLast != null) {
            this.IdentityTimeLast = new String(source.IdentityTimeLast);
        }
        if (source.IdentityMethod != null) {
            this.IdentityMethod = new String(source.IdentityMethod);
        }
        if (source.SandboxStat != null) {
            this.SandboxStat = new AIAgentHostSandbox(source.SandboxStat);
        }
        if (source.SkillStat != null) {
            this.SkillStat = new SkillHostStat(source.SkillStat);
        }
        if (source.PayStatus != null) {
            this.PayStatus = new String(source.PayStatus);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new AIAgentMachineInfo(source.MachineInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UUID", this.UUID);
        this.setParamSimple(map, prefix + "InstanceID", this.InstanceID);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamArrayObj(map, prefix + "AgentList.", this.AgentList);
        this.setParamArraySimple(map, prefix + "MetadataRiskList.", this.MetadataRiskList);
        this.setParamSimple(map, prefix + "IdentityTimeFirst", this.IdentityTimeFirst);
        this.setParamSimple(map, prefix + "IdentityTimeLast", this.IdentityTimeLast);
        this.setParamSimple(map, prefix + "IdentityMethod", this.IdentityMethod);
        this.setParamObj(map, prefix + "SandboxStat.", this.SandboxStat);
        this.setParamObj(map, prefix + "SkillStat.", this.SkillStat);
        this.setParamSimple(map, prefix + "PayStatus", this.PayStatus);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);

    }
}

