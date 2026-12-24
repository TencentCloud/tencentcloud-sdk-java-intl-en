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

public class LogAnalysisSplunkConfig extends AbstractModel {

    /**
    * <p>Network type. Valid values: 1 (private network) and 2 (public network).</p>
    */
    @SerializedName("NetworkType")
    @Expose
    private Long NetworkType;

    /**
    * <p>Service type. Valid values: 1 (CLB), 2 (CVM), 3 (CCN), and 4 (Direct Connect gateway).</p>
    */
    @SerializedName("ServiceType")
    @Expose
    private Long ServiceType;

    /**
    * <p>clbVip of HEC on the destination account side or public HEC IP.</p>
    */
    @SerializedName("HECIp")
    @Expose
    private String HECIp;

    /**
    * <p>HEC port on the destination account side.</p>
    */
    @SerializedName("HECPort")
    @Expose
    private Long HECPort;

    /**
    * <p>HEC Token</p>
    */
    @SerializedName("HECToken")
    @Expose
    private String HECToken;

    /**
    * <p>Custom URI.</p>
    */
    @SerializedName("CustomUri")
    @Expose
    private String CustomUri;

    /**
    * <p>Source type.</p>
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
    * <p>Index name.</p>
    */
    @SerializedName("IndexName")
    @Expose
    private String IndexName;

    /**
    * <p>Destination account UIN.</p>
    */
    @SerializedName("SPLUNKUin")
    @Expose
    private String SPLUNKUin;

    /**
    * <p>Region.</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>Region.</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>AZ.</p>
    */
    @SerializedName("Az")
    @Expose
    private String Az;

    /**
    * <p>VPC.</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>Delivery status. 1: Healthy, 2: Warning, 3: Abnormal.</p>
    */
    @SerializedName("InstanceStatus")
    @Expose
    private Long InstanceStatus;

    /**
    * <p>Authentication method. 0: None, 1: SSL.</p>
    */
    @SerializedName("AuthType")
    @Expose
    private Long AuthType;

    /**
    * <p>Whether to enable the indexer. 0/1</p>
    */
    @SerializedName("EnableIndexer")
    @Expose
    private Long EnableIndexer;

    /**
    * <p>Data source.</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
     * Get <p>Network type. Valid values: 1 (private network) and 2 (public network).</p> 
     * @return NetworkType <p>Network type. Valid values: 1 (private network) and 2 (public network).</p>
     */
    public Long getNetworkType() {
        return this.NetworkType;
    }

    /**
     * Set <p>Network type. Valid values: 1 (private network) and 2 (public network).</p>
     * @param NetworkType <p>Network type. Valid values: 1 (private network) and 2 (public network).</p>
     */
    public void setNetworkType(Long NetworkType) {
        this.NetworkType = NetworkType;
    }

    /**
     * Get <p>Service type. Valid values: 1 (CLB), 2 (CVM), 3 (CCN), and 4 (Direct Connect gateway).</p> 
     * @return ServiceType <p>Service type. Valid values: 1 (CLB), 2 (CVM), 3 (CCN), and 4 (Direct Connect gateway).</p>
     */
    public Long getServiceType() {
        return this.ServiceType;
    }

    /**
     * Set <p>Service type. Valid values: 1 (CLB), 2 (CVM), 3 (CCN), and 4 (Direct Connect gateway).</p>
     * @param ServiceType <p>Service type. Valid values: 1 (CLB), 2 (CVM), 3 (CCN), and 4 (Direct Connect gateway).</p>
     */
    public void setServiceType(Long ServiceType) {
        this.ServiceType = ServiceType;
    }

    /**
     * Get <p>clbVip of HEC on the destination account side or public HEC IP.</p> 
     * @return HECIp <p>clbVip of HEC on the destination account side or public HEC IP.</p>
     */
    public String getHECIp() {
        return this.HECIp;
    }

    /**
     * Set <p>clbVip of HEC on the destination account side or public HEC IP.</p>
     * @param HECIp <p>clbVip of HEC on the destination account side or public HEC IP.</p>
     */
    public void setHECIp(String HECIp) {
        this.HECIp = HECIp;
    }

    /**
     * Get <p>HEC port on the destination account side.</p> 
     * @return HECPort <p>HEC port on the destination account side.</p>
     */
    public Long getHECPort() {
        return this.HECPort;
    }

    /**
     * Set <p>HEC port on the destination account side.</p>
     * @param HECPort <p>HEC port on the destination account side.</p>
     */
    public void setHECPort(Long HECPort) {
        this.HECPort = HECPort;
    }

    /**
     * Get <p>HEC Token</p> 
     * @return HECToken <p>HEC Token</p>
     */
    public String getHECToken() {
        return this.HECToken;
    }

    /**
     * Set <p>HEC Token</p>
     * @param HECToken <p>HEC Token</p>
     */
    public void setHECToken(String HECToken) {
        this.HECToken = HECToken;
    }

    /**
     * Get <p>Custom URI.</p> 
     * @return CustomUri <p>Custom URI.</p>
     */
    public String getCustomUri() {
        return this.CustomUri;
    }

    /**
     * Set <p>Custom URI.</p>
     * @param CustomUri <p>Custom URI.</p>
     */
    public void setCustomUri(String CustomUri) {
        this.CustomUri = CustomUri;
    }

    /**
     * Get <p>Source type.</p> 
     * @return SourceType <p>Source type.</p>
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>Source type.</p>
     * @param SourceType <p>Source type.</p>
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get <p>Index name.</p> 
     * @return IndexName <p>Index name.</p>
     */
    public String getIndexName() {
        return this.IndexName;
    }

    /**
     * Set <p>Index name.</p>
     * @param IndexName <p>Index name.</p>
     */
    public void setIndexName(String IndexName) {
        this.IndexName = IndexName;
    }

    /**
     * Get <p>Destination account UIN.</p> 
     * @return SPLUNKUin <p>Destination account UIN.</p>
     */
    public String getSPLUNKUin() {
        return this.SPLUNKUin;
    }

    /**
     * Set <p>Destination account UIN.</p>
     * @param SPLUNKUin <p>Destination account UIN.</p>
     */
    public void setSPLUNKUin(String SPLUNKUin) {
        this.SPLUNKUin = SPLUNKUin;
    }

    /**
     * Get <p>Region.</p> 
     * @return Region <p>Region.</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>Region.</p>
     * @param Region <p>Region.</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>Region.</p> 
     * @return Zone <p>Region.</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>Region.</p>
     * @param Zone <p>Region.</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>AZ.</p> 
     * @return Az <p>AZ.</p>
     */
    public String getAz() {
        return this.Az;
    }

    /**
     * Set <p>AZ.</p>
     * @param Az <p>AZ.</p>
     */
    public void setAz(String Az) {
        this.Az = Az;
    }

    /**
     * Get <p>VPC.</p> 
     * @return VpcId <p>VPC.</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VPC.</p>
     * @param VpcId <p>VPC.</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>Delivery status. 1: Healthy, 2: Warning, 3: Abnormal.</p> 
     * @return InstanceStatus <p>Delivery status. 1: Healthy, 2: Warning, 3: Abnormal.</p>
     */
    public Long getInstanceStatus() {
        return this.InstanceStatus;
    }

    /**
     * Set <p>Delivery status. 1: Healthy, 2: Warning, 3: Abnormal.</p>
     * @param InstanceStatus <p>Delivery status. 1: Healthy, 2: Warning, 3: Abnormal.</p>
     */
    public void setInstanceStatus(Long InstanceStatus) {
        this.InstanceStatus = InstanceStatus;
    }

    /**
     * Get <p>Authentication method. 0: None, 1: SSL.</p> 
     * @return AuthType <p>Authentication method. 0: None, 1: SSL.</p>
     */
    public Long getAuthType() {
        return this.AuthType;
    }

    /**
     * Set <p>Authentication method. 0: None, 1: SSL.</p>
     * @param AuthType <p>Authentication method. 0: None, 1: SSL.</p>
     */
    public void setAuthType(Long AuthType) {
        this.AuthType = AuthType;
    }

    /**
     * Get <p>Whether to enable the indexer. 0/1</p> 
     * @return EnableIndexer <p>Whether to enable the indexer. 0/1</p>
     */
    public Long getEnableIndexer() {
        return this.EnableIndexer;
    }

    /**
     * Set <p>Whether to enable the indexer. 0/1</p>
     * @param EnableIndexer <p>Whether to enable the indexer. 0/1</p>
     */
    public void setEnableIndexer(Long EnableIndexer) {
        this.EnableIndexer = EnableIndexer;
    }

    /**
     * Get <p>Data source.</p> 
     * @return Source <p>Data source.</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>Data source.</p>
     * @param Source <p>Data source.</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    public LogAnalysisSplunkConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisSplunkConfig(LogAnalysisSplunkConfig source) {
        if (source.NetworkType != null) {
            this.NetworkType = new Long(source.NetworkType);
        }
        if (source.ServiceType != null) {
            this.ServiceType = new Long(source.ServiceType);
        }
        if (source.HECIp != null) {
            this.HECIp = new String(source.HECIp);
        }
        if (source.HECPort != null) {
            this.HECPort = new Long(source.HECPort);
        }
        if (source.HECToken != null) {
            this.HECToken = new String(source.HECToken);
        }
        if (source.CustomUri != null) {
            this.CustomUri = new String(source.CustomUri);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
        if (source.IndexName != null) {
            this.IndexName = new String(source.IndexName);
        }
        if (source.SPLUNKUin != null) {
            this.SPLUNKUin = new String(source.SPLUNKUin);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.Az != null) {
            this.Az = new String(source.Az);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.InstanceStatus != null) {
            this.InstanceStatus = new Long(source.InstanceStatus);
        }
        if (source.AuthType != null) {
            this.AuthType = new Long(source.AuthType);
        }
        if (source.EnableIndexer != null) {
            this.EnableIndexer = new Long(source.EnableIndexer);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NetworkType", this.NetworkType);
        this.setParamSimple(map, prefix + "ServiceType", this.ServiceType);
        this.setParamSimple(map, prefix + "HECIp", this.HECIp);
        this.setParamSimple(map, prefix + "HECPort", this.HECPort);
        this.setParamSimple(map, prefix + "HECToken", this.HECToken);
        this.setParamSimple(map, prefix + "CustomUri", this.CustomUri);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamSimple(map, prefix + "IndexName", this.IndexName);
        this.setParamSimple(map, prefix + "SPLUNKUin", this.SPLUNKUin);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamSimple(map, prefix + "Az", this.Az);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "InstanceStatus", this.InstanceStatus);
        this.setParamSimple(map, prefix + "AuthType", this.AuthType);
        this.setParamSimple(map, prefix + "EnableIndexer", this.EnableIndexer);
        this.setParamSimple(map, prefix + "Source", this.Source);

    }
}

