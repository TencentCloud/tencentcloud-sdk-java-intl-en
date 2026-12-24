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

public class NetScanVulRiskItem extends AbstractModel {

    /**
    * <p>Asset type</p>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Instance name.</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>First discovery time</p>
    */
    @SerializedName("FirstFindTime")
    @Expose
    private String FirstFindTime;

    /**
    * <p>Last discovery time</p>
    */
    @SerializedName("LastFindTime")
    @Expose
    private String LastFindTime;

    /**
    * <p>Cloud account</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>appid</p>
    */
    @SerializedName("Appid")
    @Expose
    private Long Appid;

    /**
    * <p>Processing status</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>Vulnerability name</p>
    */
    @SerializedName("VulName")
    @Expose
    private String VulName;

    /**
    * <p>Vulnerability URL</p>
    */
    @SerializedName("VulUrl")
    @Expose
    private String VulUrl;

    /**
    * <p>AI analysis</p>
    */
    @SerializedName("AIJudge")
    @Expose
    private String AIJudge;

    /**
    * <p>Vulnerability details</p>
    */
    @SerializedName("VulDetail")
    @Expose
    private String VulDetail;

    /**
    * <p>Risk level.</p>
    */
    @SerializedName("RiskLevel")
    @Expose
    private String RiskLevel;

    /**
    * <p>Risk ID</p>
    */
    @SerializedName("RiskId")
    @Expose
    private String RiskId;

    /**
    * <p>EM risk ID</p>
    */
    @SerializedName("EmRiskId")
    @Expose
    private Long EmRiskId;

    /**
    * <p>Host information, IP or domain name</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>Port</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>Cloud vendor</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>Asset type icon</p>
    */
    @SerializedName("AssetTypeIconURL")
    @Expose
    private String AssetTypeIconURL;

    /**
     * Get <p>Asset type</p> 
     * @return InstanceType <p>Asset type</p>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>Asset type</p>
     * @param InstanceType <p>Asset type</p>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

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
     * Get <p>First discovery time</p> 
     * @return FirstFindTime <p>First discovery time</p>
     */
    public String getFirstFindTime() {
        return this.FirstFindTime;
    }

    /**
     * Set <p>First discovery time</p>
     * @param FirstFindTime <p>First discovery time</p>
     */
    public void setFirstFindTime(String FirstFindTime) {
        this.FirstFindTime = FirstFindTime;
    }

    /**
     * Get <p>Last discovery time</p> 
     * @return LastFindTime <p>Last discovery time</p>
     */
    public String getLastFindTime() {
        return this.LastFindTime;
    }

    /**
     * Set <p>Last discovery time</p>
     * @param LastFindTime <p>Last discovery time</p>
     */
    public void setLastFindTime(String LastFindTime) {
        this.LastFindTime = LastFindTime;
    }

    /**
     * Get <p>Cloud account</p> 
     * @return Uin <p>Cloud account</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>Cloud account</p>
     * @param Uin <p>Cloud account</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>appid</p> 
     * @return Appid <p>appid</p>
     */
    public Long getAppid() {
        return this.Appid;
    }

    /**
     * Set <p>appid</p>
     * @param Appid <p>appid</p>
     */
    public void setAppid(Long Appid) {
        this.Appid = Appid;
    }

    /**
     * Get <p>Processing status</p> 
     * @return Status <p>Processing status</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Processing status</p>
     * @param Status <p>Processing status</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Vulnerability name</p> 
     * @return VulName <p>Vulnerability name</p>
     */
    public String getVulName() {
        return this.VulName;
    }

    /**
     * Set <p>Vulnerability name</p>
     * @param VulName <p>Vulnerability name</p>
     */
    public void setVulName(String VulName) {
        this.VulName = VulName;
    }

    /**
     * Get <p>Vulnerability URL</p> 
     * @return VulUrl <p>Vulnerability URL</p>
     */
    public String getVulUrl() {
        return this.VulUrl;
    }

    /**
     * Set <p>Vulnerability URL</p>
     * @param VulUrl <p>Vulnerability URL</p>
     */
    public void setVulUrl(String VulUrl) {
        this.VulUrl = VulUrl;
    }

    /**
     * Get <p>AI analysis</p> 
     * @return AIJudge <p>AI analysis</p>
     */
    public String getAIJudge() {
        return this.AIJudge;
    }

    /**
     * Set <p>AI analysis</p>
     * @param AIJudge <p>AI analysis</p>
     */
    public void setAIJudge(String AIJudge) {
        this.AIJudge = AIJudge;
    }

    /**
     * Get <p>Vulnerability details</p> 
     * @return VulDetail <p>Vulnerability details</p>
     */
    public String getVulDetail() {
        return this.VulDetail;
    }

    /**
     * Set <p>Vulnerability details</p>
     * @param VulDetail <p>Vulnerability details</p>
     */
    public void setVulDetail(String VulDetail) {
        this.VulDetail = VulDetail;
    }

    /**
     * Get <p>Risk level.</p> 
     * @return RiskLevel <p>Risk level.</p>
     */
    public String getRiskLevel() {
        return this.RiskLevel;
    }

    /**
     * Set <p>Risk level.</p>
     * @param RiskLevel <p>Risk level.</p>
     */
    public void setRiskLevel(String RiskLevel) {
        this.RiskLevel = RiskLevel;
    }

    /**
     * Get <p>Risk ID</p> 
     * @return RiskId <p>Risk ID</p>
     */
    public String getRiskId() {
        return this.RiskId;
    }

    /**
     * Set <p>Risk ID</p>
     * @param RiskId <p>Risk ID</p>
     */
    public void setRiskId(String RiskId) {
        this.RiskId = RiskId;
    }

    /**
     * Get <p>EM risk ID</p> 
     * @return EmRiskId <p>EM risk ID</p>
     */
    public Long getEmRiskId() {
        return this.EmRiskId;
    }

    /**
     * Set <p>EM risk ID</p>
     * @param EmRiskId <p>EM risk ID</p>
     */
    public void setEmRiskId(Long EmRiskId) {
        this.EmRiskId = EmRiskId;
    }

    /**
     * Get <p>Host information, IP or domain name</p> 
     * @return Host <p>Host information, IP or domain name</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>Host information, IP or domain name</p>
     * @param Host <p>Host information, IP or domain name</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>Port</p> 
     * @return Port <p>Port</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>Port</p>
     * @param Port <p>Port</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>Cloud vendor</p> 
     * @return Provider <p>Cloud vendor</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>Cloud vendor</p>
     * @param Provider <p>Cloud vendor</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>Asset type icon</p> 
     * @return AssetTypeIconURL <p>Asset type icon</p>
     */
    public String getAssetTypeIconURL() {
        return this.AssetTypeIconURL;
    }

    /**
     * Set <p>Asset type icon</p>
     * @param AssetTypeIconURL <p>Asset type icon</p>
     */
    public void setAssetTypeIconURL(String AssetTypeIconURL) {
        this.AssetTypeIconURL = AssetTypeIconURL;
    }

    public NetScanVulRiskItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NetScanVulRiskItem(NetScanVulRiskItem source) {
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.FirstFindTime != null) {
            this.FirstFindTime = new String(source.FirstFindTime);
        }
        if (source.LastFindTime != null) {
            this.LastFindTime = new String(source.LastFindTime);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.Appid != null) {
            this.Appid = new Long(source.Appid);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.VulName != null) {
            this.VulName = new String(source.VulName);
        }
        if (source.VulUrl != null) {
            this.VulUrl = new String(source.VulUrl);
        }
        if (source.AIJudge != null) {
            this.AIJudge = new String(source.AIJudge);
        }
        if (source.VulDetail != null) {
            this.VulDetail = new String(source.VulDetail);
        }
        if (source.RiskLevel != null) {
            this.RiskLevel = new String(source.RiskLevel);
        }
        if (source.RiskId != null) {
            this.RiskId = new String(source.RiskId);
        }
        if (source.EmRiskId != null) {
            this.EmRiskId = new Long(source.EmRiskId);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.AssetTypeIconURL != null) {
            this.AssetTypeIconURL = new String(source.AssetTypeIconURL);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "FirstFindTime", this.FirstFindTime);
        this.setParamSimple(map, prefix + "LastFindTime", this.LastFindTime);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "Appid", this.Appid);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "VulName", this.VulName);
        this.setParamSimple(map, prefix + "VulUrl", this.VulUrl);
        this.setParamSimple(map, prefix + "AIJudge", this.AIJudge);
        this.setParamSimple(map, prefix + "VulDetail", this.VulDetail);
        this.setParamSimple(map, prefix + "RiskLevel", this.RiskLevel);
        this.setParamSimple(map, prefix + "RiskId", this.RiskId);
        this.setParamSimple(map, prefix + "EmRiskId", this.EmRiskId);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "AssetTypeIconURL", this.AssetTypeIconURL);

    }
}

