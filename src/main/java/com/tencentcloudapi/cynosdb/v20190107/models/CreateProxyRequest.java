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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateProxyRequest extends AbstractModel {

    /**
    * <p>Cluster ID.</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>Number of cpu cores</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>Memory</p>
    */
    @SerializedName("Mem")
    @Expose
    private Long Mem;

    /**
    * <p>Proxy kernel version. If not specified, the latest stable version is used by default (for allowlist users, the appoint policy prevails). If explicitly specified, the system checks in real time whether the version is in the set of proxy versions supported by the current cluster. If not, an error is returned. If the cluster has read-only instances with columnar indexes enabled, the selected version must not be lower than the minimum version required for columnar forwarding (for example, 1.4.7).</p>
    */
    @SerializedName("ProxyVersion")
    @Expose
    private String ProxyVersion;

    /**
    * <p>VPC ID. By default, it is the same as the cluster VPC ID.</p>
    */
    @SerializedName("UniqueVpcId")
    @Expose
    private String UniqueVpcId;

    /**
    * <p>VPC subnet ID. By default, it is the same as the cluster subnet ID.</p>
    */
    @SerializedName("UniqueSubnetId")
    @Expose
    private String UniqueSubnetId;

    /**
    * <p>Number of database proxy group nodes. This parameter is no longer recommended. Use ProxyZones instead.</p>
    */
    @SerializedName("ProxyCount")
    @Expose
    private Long ProxyCount;

    /**
    * <p>Connection pool type: SessionConnectionPool (session-level connection pool)</p>
    */
    @SerializedName("ConnectionPoolType")
    @Expose
    private String ConnectionPoolType;

    /**
    * <p>Whether to enable the connection pool. yes: enable; no: disable.</p>
    */
    @SerializedName("OpenConnectionPool")
    @Expose
    private String OpenConnectionPool;

    /**
    * <p>Connection pool threshold, in seconds.</p>
    */
    @SerializedName("ConnectionPoolTimeOut")
    @Expose
    private Long ConnectionPoolTimeOut;

    /**
    * <p>Array of security group IDs.</p>
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Database node information. Either this parameter or ProxyCount must be specified.</p>
    */
    @SerializedName("ProxyZones")
    @Expose
    private ProxyZone [] ProxyZones;

    /**
     * Get <p>Cluster ID.</p> 
     * @return ClusterId <p>Cluster ID.</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>Cluster ID.</p>
     * @param ClusterId <p>Cluster ID.</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>Number of cpu cores</p> 
     * @return Cpu <p>Number of cpu cores</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>Number of cpu cores</p>
     * @param Cpu <p>Number of cpu cores</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>Memory</p> 
     * @return Mem <p>Memory</p>
     */
    public Long getMem() {
        return this.Mem;
    }

    /**
     * Set <p>Memory</p>
     * @param Mem <p>Memory</p>
     */
    public void setMem(Long Mem) {
        this.Mem = Mem;
    }

    /**
     * Get <p>Proxy kernel version. If not specified, the latest stable version is used by default (for allowlist users, the appoint policy prevails). If explicitly specified, the system checks in real time whether the version is in the set of proxy versions supported by the current cluster. If not, an error is returned. If the cluster has read-only instances with columnar indexes enabled, the selected version must not be lower than the minimum version required for columnar forwarding (for example, 1.4.7).</p> 
     * @return ProxyVersion <p>Proxy kernel version. If not specified, the latest stable version is used by default (for allowlist users, the appoint policy prevails). If explicitly specified, the system checks in real time whether the version is in the set of proxy versions supported by the current cluster. If not, an error is returned. If the cluster has read-only instances with columnar indexes enabled, the selected version must not be lower than the minimum version required for columnar forwarding (for example, 1.4.7).</p>
     */
    public String getProxyVersion() {
        return this.ProxyVersion;
    }

    /**
     * Set <p>Proxy kernel version. If not specified, the latest stable version is used by default (for allowlist users, the appoint policy prevails). If explicitly specified, the system checks in real time whether the version is in the set of proxy versions supported by the current cluster. If not, an error is returned. If the cluster has read-only instances with columnar indexes enabled, the selected version must not be lower than the minimum version required for columnar forwarding (for example, 1.4.7).</p>
     * @param ProxyVersion <p>Proxy kernel version. If not specified, the latest stable version is used by default (for allowlist users, the appoint policy prevails). If explicitly specified, the system checks in real time whether the version is in the set of proxy versions supported by the current cluster. If not, an error is returned. If the cluster has read-only instances with columnar indexes enabled, the selected version must not be lower than the minimum version required for columnar forwarding (for example, 1.4.7).</p>
     */
    public void setProxyVersion(String ProxyVersion) {
        this.ProxyVersion = ProxyVersion;
    }

    /**
     * Get <p>VPC ID. By default, it is the same as the cluster VPC ID.</p> 
     * @return UniqueVpcId <p>VPC ID. By default, it is the same as the cluster VPC ID.</p>
     */
    public String getUniqueVpcId() {
        return this.UniqueVpcId;
    }

    /**
     * Set <p>VPC ID. By default, it is the same as the cluster VPC ID.</p>
     * @param UniqueVpcId <p>VPC ID. By default, it is the same as the cluster VPC ID.</p>
     */
    public void setUniqueVpcId(String UniqueVpcId) {
        this.UniqueVpcId = UniqueVpcId;
    }

    /**
     * Get <p>VPC subnet ID. By default, it is the same as the cluster subnet ID.</p> 
     * @return UniqueSubnetId <p>VPC subnet ID. By default, it is the same as the cluster subnet ID.</p>
     */
    public String getUniqueSubnetId() {
        return this.UniqueSubnetId;
    }

    /**
     * Set <p>VPC subnet ID. By default, it is the same as the cluster subnet ID.</p>
     * @param UniqueSubnetId <p>VPC subnet ID. By default, it is the same as the cluster subnet ID.</p>
     */
    public void setUniqueSubnetId(String UniqueSubnetId) {
        this.UniqueSubnetId = UniqueSubnetId;
    }

    /**
     * Get <p>Number of database proxy group nodes. This parameter is no longer recommended. Use ProxyZones instead.</p> 
     * @return ProxyCount <p>Number of database proxy group nodes. This parameter is no longer recommended. Use ProxyZones instead.</p>
     */
    public Long getProxyCount() {
        return this.ProxyCount;
    }

    /**
     * Set <p>Number of database proxy group nodes. This parameter is no longer recommended. Use ProxyZones instead.</p>
     * @param ProxyCount <p>Number of database proxy group nodes. This parameter is no longer recommended. Use ProxyZones instead.</p>
     */
    public void setProxyCount(Long ProxyCount) {
        this.ProxyCount = ProxyCount;
    }

    /**
     * Get <p>Connection pool type: SessionConnectionPool (session-level connection pool)</p> 
     * @return ConnectionPoolType <p>Connection pool type: SessionConnectionPool (session-level connection pool)</p>
     */
    public String getConnectionPoolType() {
        return this.ConnectionPoolType;
    }

    /**
     * Set <p>Connection pool type: SessionConnectionPool (session-level connection pool)</p>
     * @param ConnectionPoolType <p>Connection pool type: SessionConnectionPool (session-level connection pool)</p>
     */
    public void setConnectionPoolType(String ConnectionPoolType) {
        this.ConnectionPoolType = ConnectionPoolType;
    }

    /**
     * Get <p>Whether to enable the connection pool. yes: enable; no: disable.</p> 
     * @return OpenConnectionPool <p>Whether to enable the connection pool. yes: enable; no: disable.</p>
     */
    public String getOpenConnectionPool() {
        return this.OpenConnectionPool;
    }

    /**
     * Set <p>Whether to enable the connection pool. yes: enable; no: disable.</p>
     * @param OpenConnectionPool <p>Whether to enable the connection pool. yes: enable; no: disable.</p>
     */
    public void setOpenConnectionPool(String OpenConnectionPool) {
        this.OpenConnectionPool = OpenConnectionPool;
    }

    /**
     * Get <p>Connection pool threshold, in seconds.</p> 
     * @return ConnectionPoolTimeOut <p>Connection pool threshold, in seconds.</p>
     */
    public Long getConnectionPoolTimeOut() {
        return this.ConnectionPoolTimeOut;
    }

    /**
     * Set <p>Connection pool threshold, in seconds.</p>
     * @param ConnectionPoolTimeOut <p>Connection pool threshold, in seconds.</p>
     */
    public void setConnectionPoolTimeOut(Long ConnectionPoolTimeOut) {
        this.ConnectionPoolTimeOut = ConnectionPoolTimeOut;
    }

    /**
     * Get <p>Array of security group IDs.</p> 
     * @return SecurityGroupIds <p>Array of security group IDs.</p>
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>Array of security group IDs.</p>
     * @param SecurityGroupIds <p>Array of security group IDs.</p>
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Database node information. Either this parameter or ProxyCount must be specified.</p> 
     * @return ProxyZones <p>Database node information. Either this parameter or ProxyCount must be specified.</p>
     */
    public ProxyZone [] getProxyZones() {
        return this.ProxyZones;
    }

    /**
     * Set <p>Database node information. Either this parameter or ProxyCount must be specified.</p>
     * @param ProxyZones <p>Database node information. Either this parameter or ProxyCount must be specified.</p>
     */
    public void setProxyZones(ProxyZone [] ProxyZones) {
        this.ProxyZones = ProxyZones;
    }

    public CreateProxyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateProxyRequest(CreateProxyRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Mem != null) {
            this.Mem = new Long(source.Mem);
        }
        if (source.ProxyVersion != null) {
            this.ProxyVersion = new String(source.ProxyVersion);
        }
        if (source.UniqueVpcId != null) {
            this.UniqueVpcId = new String(source.UniqueVpcId);
        }
        if (source.UniqueSubnetId != null) {
            this.UniqueSubnetId = new String(source.UniqueSubnetId);
        }
        if (source.ProxyCount != null) {
            this.ProxyCount = new Long(source.ProxyCount);
        }
        if (source.ConnectionPoolType != null) {
            this.ConnectionPoolType = new String(source.ConnectionPoolType);
        }
        if (source.OpenConnectionPool != null) {
            this.OpenConnectionPool = new String(source.OpenConnectionPool);
        }
        if (source.ConnectionPoolTimeOut != null) {
            this.ConnectionPoolTimeOut = new Long(source.ConnectionPoolTimeOut);
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ProxyZones != null) {
            this.ProxyZones = new ProxyZone[source.ProxyZones.length];
            for (int i = 0; i < source.ProxyZones.length; i++) {
                this.ProxyZones[i] = new ProxyZone(source.ProxyZones[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Mem", this.Mem);
        this.setParamSimple(map, prefix + "ProxyVersion", this.ProxyVersion);
        this.setParamSimple(map, prefix + "UniqueVpcId", this.UniqueVpcId);
        this.setParamSimple(map, prefix + "UniqueSubnetId", this.UniqueSubnetId);
        this.setParamSimple(map, prefix + "ProxyCount", this.ProxyCount);
        this.setParamSimple(map, prefix + "ConnectionPoolType", this.ConnectionPoolType);
        this.setParamSimple(map, prefix + "OpenConnectionPool", this.OpenConnectionPool);
        this.setParamSimple(map, prefix + "ConnectionPoolTimeOut", this.ConnectionPoolTimeOut);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "ProxyZones.", this.ProxyZones);

    }
}

