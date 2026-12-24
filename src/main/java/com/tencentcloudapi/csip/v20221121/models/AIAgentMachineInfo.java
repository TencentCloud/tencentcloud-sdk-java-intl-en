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

public class AIAgentMachineInfo extends AbstractModel {

    /**
    * <p>Type of the zone to which the machine belongs.</p><p>Valid values:</p><ul><li>CVM: CVM</li><li>BM: BM</li><li>ECM: ECM</li><li>LH: LH</li><li>EKS-NATIVE: TKE native node</li><li>Other: Hybrid cloud zone</li></ul>
    */
    @SerializedName("MachineType")
    @Expose
    private String MachineType;

    /**
    * <p>Host agent status.</p><p>Valid values:</p><ul><li>ONLINE: Online</li><li>OFFLINE: Offline</li><li>UNINSTALL: Not installed</li></ul>
    */
    @SerializedName("AgentStatus")
    @Expose
    private String AgentStatus;

    /**
    * <p>Public IP.</p>
    */
    @SerializedName("WanIP")
    @Expose
    private String WanIP;

    /**
    * <p>Private IP.</p>
    */
    @SerializedName("PrivateIP")
    @Expose
    private String PrivateIP;

    /**
    * <p>List of asset tags, including tag ID, key-value pair, Chinese and English names, and color.</p>
    */
    @SerializedName("TagItems")
    @Expose
    private MiniTagItem [] TagItems;

    /**
    * <p>Unique CVM ID.</p>
    */
    @SerializedName("Quuid")
    @Expose
    private String Quuid;

    /**
    * <p>Region ID.</p>
    */
    @SerializedName("RegionId")
    @Expose
    private Long RegionId;

    /**
     * Get <p>Type of the zone to which the machine belongs.</p><p>Valid values:</p><ul><li>CVM: CVM</li><li>BM: BM</li><li>ECM: ECM</li><li>LH: LH</li><li>EKS-NATIVE: TKE native node</li><li>Other: Hybrid cloud zone</li></ul> 
     * @return MachineType <p>Type of the zone to which the machine belongs.</p><p>Valid values:</p><ul><li>CVM: CVM</li><li>BM: BM</li><li>ECM: ECM</li><li>LH: LH</li><li>EKS-NATIVE: TKE native node</li><li>Other: Hybrid cloud zone</li></ul>
     */
    public String getMachineType() {
        return this.MachineType;
    }

    /**
     * Set <p>Type of the zone to which the machine belongs.</p><p>Valid values:</p><ul><li>CVM: CVM</li><li>BM: BM</li><li>ECM: ECM</li><li>LH: LH</li><li>EKS-NATIVE: TKE native node</li><li>Other: Hybrid cloud zone</li></ul>
     * @param MachineType <p>Type of the zone to which the machine belongs.</p><p>Valid values:</p><ul><li>CVM: CVM</li><li>BM: BM</li><li>ECM: ECM</li><li>LH: LH</li><li>EKS-NATIVE: TKE native node</li><li>Other: Hybrid cloud zone</li></ul>
     */
    public void setMachineType(String MachineType) {
        this.MachineType = MachineType;
    }

    /**
     * Get <p>Host agent status.</p><p>Valid values:</p><ul><li>ONLINE: Online</li><li>OFFLINE: Offline</li><li>UNINSTALL: Not installed</li></ul> 
     * @return AgentStatus <p>Host agent status.</p><p>Valid values:</p><ul><li>ONLINE: Online</li><li>OFFLINE: Offline</li><li>UNINSTALL: Not installed</li></ul>
     */
    public String getAgentStatus() {
        return this.AgentStatus;
    }

    /**
     * Set <p>Host agent status.</p><p>Valid values:</p><ul><li>ONLINE: Online</li><li>OFFLINE: Offline</li><li>UNINSTALL: Not installed</li></ul>
     * @param AgentStatus <p>Host agent status.</p><p>Valid values:</p><ul><li>ONLINE: Online</li><li>OFFLINE: Offline</li><li>UNINSTALL: Not installed</li></ul>
     */
    public void setAgentStatus(String AgentStatus) {
        this.AgentStatus = AgentStatus;
    }

    /**
     * Get <p>Public IP.</p> 
     * @return WanIP <p>Public IP.</p>
     */
    public String getWanIP() {
        return this.WanIP;
    }

    /**
     * Set <p>Public IP.</p>
     * @param WanIP <p>Public IP.</p>
     */
    public void setWanIP(String WanIP) {
        this.WanIP = WanIP;
    }

    /**
     * Get <p>Private IP.</p> 
     * @return PrivateIP <p>Private IP.</p>
     */
    public String getPrivateIP() {
        return this.PrivateIP;
    }

    /**
     * Set <p>Private IP.</p>
     * @param PrivateIP <p>Private IP.</p>
     */
    public void setPrivateIP(String PrivateIP) {
        this.PrivateIP = PrivateIP;
    }

    /**
     * Get <p>List of asset tags, including tag ID, key-value pair, Chinese and English names, and color.</p> 
     * @return TagItems <p>List of asset tags, including tag ID, key-value pair, Chinese and English names, and color.</p>
     */
    public MiniTagItem [] getTagItems() {
        return this.TagItems;
    }

    /**
     * Set <p>List of asset tags, including tag ID, key-value pair, Chinese and English names, and color.</p>
     * @param TagItems <p>List of asset tags, including tag ID, key-value pair, Chinese and English names, and color.</p>
     */
    public void setTagItems(MiniTagItem [] TagItems) {
        this.TagItems = TagItems;
    }

    /**
     * Get <p>Unique CVM ID.</p> 
     * @return Quuid <p>Unique CVM ID.</p>
     */
    public String getQuuid() {
        return this.Quuid;
    }

    /**
     * Set <p>Unique CVM ID.</p>
     * @param Quuid <p>Unique CVM ID.</p>
     */
    public void setQuuid(String Quuid) {
        this.Quuid = Quuid;
    }

    /**
     * Get <p>Region ID.</p> 
     * @return RegionId <p>Region ID.</p>
     */
    public Long getRegionId() {
        return this.RegionId;
    }

    /**
     * Set <p>Region ID.</p>
     * @param RegionId <p>Region ID.</p>
     */
    public void setRegionId(Long RegionId) {
        this.RegionId = RegionId;
    }

    public AIAgentMachineInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIAgentMachineInfo(AIAgentMachineInfo source) {
        if (source.MachineType != null) {
            this.MachineType = new String(source.MachineType);
        }
        if (source.AgentStatus != null) {
            this.AgentStatus = new String(source.AgentStatus);
        }
        if (source.WanIP != null) {
            this.WanIP = new String(source.WanIP);
        }
        if (source.PrivateIP != null) {
            this.PrivateIP = new String(source.PrivateIP);
        }
        if (source.TagItems != null) {
            this.TagItems = new MiniTagItem[source.TagItems.length];
            for (int i = 0; i < source.TagItems.length; i++) {
                this.TagItems[i] = new MiniTagItem(source.TagItems[i]);
            }
        }
        if (source.Quuid != null) {
            this.Quuid = new String(source.Quuid);
        }
        if (source.RegionId != null) {
            this.RegionId = new Long(source.RegionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MachineType", this.MachineType);
        this.setParamSimple(map, prefix + "AgentStatus", this.AgentStatus);
        this.setParamSimple(map, prefix + "WanIP", this.WanIP);
        this.setParamSimple(map, prefix + "PrivateIP", this.PrivateIP);
        this.setParamArrayObj(map, prefix + "TagItems.", this.TagItems);
        this.setParamSimple(map, prefix + "Quuid", this.Quuid);
        this.setParamSimple(map, prefix + "RegionId", this.RegionId);

    }
}

