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

public class ProxyEndPointItem extends AbstractModel {

    /**
    * <p>vpc id</p>
    */
    @SerializedName("UniqueVpcId")
    @Expose
    private String UniqueVpcId;

    /**
    * <p>Subnet ID.</p>
    */
    @SerializedName("UniqueSubnetId")
    @Expose
    private String UniqueSubnetId;

    /**
    * <p>Security group list.</p>
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
    * <p>Weight mode.</p><p>Valid values:</p><ul><li>system: system allocation</li><li>custom: custom</li></ul>
    */
    @SerializedName("WeightMode")
    @Expose
    private String WeightMode;

    /**
    * <p>Whether to automatically add read-only instances.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul>
    */
    @SerializedName("AutoAddRo")
    @Expose
    private String AutoAddRo;

    /**
    * <p>Read/write type.</p><p>Valid values:</p><ul><li>READWRITE: read/write</li><li>READONLY: read-only</li></ul>
    */
    @SerializedName("RwType")
    @Expose
    private String RwType;

    /**
    * <p>Whether to enable failover.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul>
    */
    @SerializedName("FailOver")
    @Expose
    private String FailOver;

    /**
    * <p>Consistency timeout period.</p>
    */
    @SerializedName("ConsistencyTimeOut")
    @Expose
    private Long ConsistencyTimeOut;

    /**
    * <p>Consistency type.</p><p>Valid values:</p><ul><li>eventual: eventual consistency</li><li>global: global consistency</li><li>session: session consistency</li></ul><p>This parameter can be set only when the value of RwType is READWRITE.</p>
    */
    @SerializedName("ConsistencyType")
    @Expose
    private String ConsistencyType;

    /**
    * <p>Whether to enable transaction splitting.</p><p>After it is enabled, reads and writes in a transaction are split to different instances for execution.</p>
    */
    @SerializedName("TransSplit")
    @Expose
    private Boolean TransSplit;

    /**
    * <p>Access mode.</p><p>Valid values:</p><ul><li>nearby: Nearby access</li><li>balance: Balanced allocation</li></ul>
    */
    @SerializedName("AccessMode")
    @Expose
    private String AccessMode;

    /**
    * <p>Instances and weights.</p>
    */
    @SerializedName("InstanceWeights")
    @Expose
    private ProxyInstanceWeight [] InstanceWeights;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Automatic load mode.</p><p>Valid values:</p><ul><li>static: Static</li><li>dynamic: Adaptive</li></ul>
    */
    @SerializedName("LoadBalanceMode")
    @Expose
    private String LoadBalanceMode;

    /**
    * <p>Whether to enable connection pool.</p><p>Valid values:</p><ul><li>yes: Enable</li><li>no: Disable</li></ul>
    */
    @SerializedName("OpenConnectionPool")
    @Expose
    private String OpenConnectionPool;

    /**
    * <p>Connection pool type.</p><p>Valid values:</p><ul><li>SessionConnectionPool: Session-level connection pool</li><li>TransactionConnectionPool: Transaction-level connection pool</li></ul>
    */
    @SerializedName("ConnectionPoolType")
    @Expose
    private String ConnectionPoolType;

    /**
    * <p>Connection pool threshold.</p>
    */
    @SerializedName("ConnectionPoolTimeOut")
    @Expose
    private Long ConnectionPoolTimeOut;

    /**
     * Get <p>vpc id</p> 
     * @return UniqueVpcId <p>vpc id</p>
     */
    public String getUniqueVpcId() {
        return this.UniqueVpcId;
    }

    /**
     * Set <p>vpc id</p>
     * @param UniqueVpcId <p>vpc id</p>
     */
    public void setUniqueVpcId(String UniqueVpcId) {
        this.UniqueVpcId = UniqueVpcId;
    }

    /**
     * Get <p>Subnet ID.</p> 
     * @return UniqueSubnetId <p>Subnet ID.</p>
     */
    public String getUniqueSubnetId() {
        return this.UniqueSubnetId;
    }

    /**
     * Set <p>Subnet ID.</p>
     * @param UniqueSubnetId <p>Subnet ID.</p>
     */
    public void setUniqueSubnetId(String UniqueSubnetId) {
        this.UniqueSubnetId = UniqueSubnetId;
    }

    /**
     * Get <p>Security group list.</p> 
     * @return SecurityGroupIds <p>Security group list.</p>
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>Security group list.</p>
     * @param SecurityGroupIds <p>Security group list.</p>
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
    }

    /**
     * Get <p>Weight mode.</p><p>Valid values:</p><ul><li>system: system allocation</li><li>custom: custom</li></ul> 
     * @return WeightMode <p>Weight mode.</p><p>Valid values:</p><ul><li>system: system allocation</li><li>custom: custom</li></ul>
     */
    public String getWeightMode() {
        return this.WeightMode;
    }

    /**
     * Set <p>Weight mode.</p><p>Valid values:</p><ul><li>system: system allocation</li><li>custom: custom</li></ul>
     * @param WeightMode <p>Weight mode.</p><p>Valid values:</p><ul><li>system: system allocation</li><li>custom: custom</li></ul>
     */
    public void setWeightMode(String WeightMode) {
        this.WeightMode = WeightMode;
    }

    /**
     * Get <p>Whether to automatically add read-only instances.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul> 
     * @return AutoAddRo <p>Whether to automatically add read-only instances.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul>
     */
    public String getAutoAddRo() {
        return this.AutoAddRo;
    }

    /**
     * Set <p>Whether to automatically add read-only instances.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul>
     * @param AutoAddRo <p>Whether to automatically add read-only instances.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul>
     */
    public void setAutoAddRo(String AutoAddRo) {
        this.AutoAddRo = AutoAddRo;
    }

    /**
     * Get <p>Read/write type.</p><p>Valid values:</p><ul><li>READWRITE: read/write</li><li>READONLY: read-only</li></ul> 
     * @return RwType <p>Read/write type.</p><p>Valid values:</p><ul><li>READWRITE: read/write</li><li>READONLY: read-only</li></ul>
     */
    public String getRwType() {
        return this.RwType;
    }

    /**
     * Set <p>Read/write type.</p><p>Valid values:</p><ul><li>READWRITE: read/write</li><li>READONLY: read-only</li></ul>
     * @param RwType <p>Read/write type.</p><p>Valid values:</p><ul><li>READWRITE: read/write</li><li>READONLY: read-only</li></ul>
     */
    public void setRwType(String RwType) {
        this.RwType = RwType;
    }

    /**
     * Get <p>Whether to enable failover.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul> 
     * @return FailOver <p>Whether to enable failover.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul>
     */
    public String getFailOver() {
        return this.FailOver;
    }

    /**
     * Set <p>Whether to enable failover.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul>
     * @param FailOver <p>Whether to enable failover.</p><p>Valid values:</p><ul><li>yes: yes</li><li>no: no</li></ul>
     */
    public void setFailOver(String FailOver) {
        this.FailOver = FailOver;
    }

    /**
     * Get <p>Consistency timeout period.</p> 
     * @return ConsistencyTimeOut <p>Consistency timeout period.</p>
     */
    public Long getConsistencyTimeOut() {
        return this.ConsistencyTimeOut;
    }

    /**
     * Set <p>Consistency timeout period.</p>
     * @param ConsistencyTimeOut <p>Consistency timeout period.</p>
     */
    public void setConsistencyTimeOut(Long ConsistencyTimeOut) {
        this.ConsistencyTimeOut = ConsistencyTimeOut;
    }

    /**
     * Get <p>Consistency type.</p><p>Valid values:</p><ul><li>eventual: eventual consistency</li><li>global: global consistency</li><li>session: session consistency</li></ul><p>This parameter can be set only when the value of RwType is READWRITE.</p> 
     * @return ConsistencyType <p>Consistency type.</p><p>Valid values:</p><ul><li>eventual: eventual consistency</li><li>global: global consistency</li><li>session: session consistency</li></ul><p>This parameter can be set only when the value of RwType is READWRITE.</p>
     */
    public String getConsistencyType() {
        return this.ConsistencyType;
    }

    /**
     * Set <p>Consistency type.</p><p>Valid values:</p><ul><li>eventual: eventual consistency</li><li>global: global consistency</li><li>session: session consistency</li></ul><p>This parameter can be set only when the value of RwType is READWRITE.</p>
     * @param ConsistencyType <p>Consistency type.</p><p>Valid values:</p><ul><li>eventual: eventual consistency</li><li>global: global consistency</li><li>session: session consistency</li></ul><p>This parameter can be set only when the value of RwType is READWRITE.</p>
     */
    public void setConsistencyType(String ConsistencyType) {
        this.ConsistencyType = ConsistencyType;
    }

    /**
     * Get <p>Whether to enable transaction splitting.</p><p>After it is enabled, reads and writes in a transaction are split to different instances for execution.</p> 
     * @return TransSplit <p>Whether to enable transaction splitting.</p><p>After it is enabled, reads and writes in a transaction are split to different instances for execution.</p>
     */
    public Boolean getTransSplit() {
        return this.TransSplit;
    }

    /**
     * Set <p>Whether to enable transaction splitting.</p><p>After it is enabled, reads and writes in a transaction are split to different instances for execution.</p>
     * @param TransSplit <p>Whether to enable transaction splitting.</p><p>After it is enabled, reads and writes in a transaction are split to different instances for execution.</p>
     */
    public void setTransSplit(Boolean TransSplit) {
        this.TransSplit = TransSplit;
    }

    /**
     * Get <p>Access mode.</p><p>Valid values:</p><ul><li>nearby: Nearby access</li><li>balance: Balanced allocation</li></ul> 
     * @return AccessMode <p>Access mode.</p><p>Valid values:</p><ul><li>nearby: Nearby access</li><li>balance: Balanced allocation</li></ul>
     */
    public String getAccessMode() {
        return this.AccessMode;
    }

    /**
     * Set <p>Access mode.</p><p>Valid values:</p><ul><li>nearby: Nearby access</li><li>balance: Balanced allocation</li></ul>
     * @param AccessMode <p>Access mode.</p><p>Valid values:</p><ul><li>nearby: Nearby access</li><li>balance: Balanced allocation</li></ul>
     */
    public void setAccessMode(String AccessMode) {
        this.AccessMode = AccessMode;
    }

    /**
     * Get <p>Instances and weights.</p> 
     * @return InstanceWeights <p>Instances and weights.</p>
     */
    public ProxyInstanceWeight [] getInstanceWeights() {
        return this.InstanceWeights;
    }

    /**
     * Set <p>Instances and weights.</p>
     * @param InstanceWeights <p>Instances and weights.</p>
     */
    public void setInstanceWeights(ProxyInstanceWeight [] InstanceWeights) {
        this.InstanceWeights = InstanceWeights;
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
     * Get <p>Automatic load mode.</p><p>Valid values:</p><ul><li>static: Static</li><li>dynamic: Adaptive</li></ul> 
     * @return LoadBalanceMode <p>Automatic load mode.</p><p>Valid values:</p><ul><li>static: Static</li><li>dynamic: Adaptive</li></ul>
     */
    public String getLoadBalanceMode() {
        return this.LoadBalanceMode;
    }

    /**
     * Set <p>Automatic load mode.</p><p>Valid values:</p><ul><li>static: Static</li><li>dynamic: Adaptive</li></ul>
     * @param LoadBalanceMode <p>Automatic load mode.</p><p>Valid values:</p><ul><li>static: Static</li><li>dynamic: Adaptive</li></ul>
     */
    public void setLoadBalanceMode(String LoadBalanceMode) {
        this.LoadBalanceMode = LoadBalanceMode;
    }

    /**
     * Get <p>Whether to enable connection pool.</p><p>Valid values:</p><ul><li>yes: Enable</li><li>no: Disable</li></ul> 
     * @return OpenConnectionPool <p>Whether to enable connection pool.</p><p>Valid values:</p><ul><li>yes: Enable</li><li>no: Disable</li></ul>
     */
    public String getOpenConnectionPool() {
        return this.OpenConnectionPool;
    }

    /**
     * Set <p>Whether to enable connection pool.</p><p>Valid values:</p><ul><li>yes: Enable</li><li>no: Disable</li></ul>
     * @param OpenConnectionPool <p>Whether to enable connection pool.</p><p>Valid values:</p><ul><li>yes: Enable</li><li>no: Disable</li></ul>
     */
    public void setOpenConnectionPool(String OpenConnectionPool) {
        this.OpenConnectionPool = OpenConnectionPool;
    }

    /**
     * Get <p>Connection pool type.</p><p>Valid values:</p><ul><li>SessionConnectionPool: Session-level connection pool</li><li>TransactionConnectionPool: Transaction-level connection pool</li></ul> 
     * @return ConnectionPoolType <p>Connection pool type.</p><p>Valid values:</p><ul><li>SessionConnectionPool: Session-level connection pool</li><li>TransactionConnectionPool: Transaction-level connection pool</li></ul>
     */
    public String getConnectionPoolType() {
        return this.ConnectionPoolType;
    }

    /**
     * Set <p>Connection pool type.</p><p>Valid values:</p><ul><li>SessionConnectionPool: Session-level connection pool</li><li>TransactionConnectionPool: Transaction-level connection pool</li></ul>
     * @param ConnectionPoolType <p>Connection pool type.</p><p>Valid values:</p><ul><li>SessionConnectionPool: Session-level connection pool</li><li>TransactionConnectionPool: Transaction-level connection pool</li></ul>
     */
    public void setConnectionPoolType(String ConnectionPoolType) {
        this.ConnectionPoolType = ConnectionPoolType;
    }

    /**
     * Get <p>Connection pool threshold.</p> 
     * @return ConnectionPoolTimeOut <p>Connection pool threshold.</p>
     */
    public Long getConnectionPoolTimeOut() {
        return this.ConnectionPoolTimeOut;
    }

    /**
     * Set <p>Connection pool threshold.</p>
     * @param ConnectionPoolTimeOut <p>Connection pool threshold.</p>
     */
    public void setConnectionPoolTimeOut(Long ConnectionPoolTimeOut) {
        this.ConnectionPoolTimeOut = ConnectionPoolTimeOut;
    }

    public ProxyEndPointItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProxyEndPointItem(ProxyEndPointItem source) {
        if (source.UniqueVpcId != null) {
            this.UniqueVpcId = new String(source.UniqueVpcId);
        }
        if (source.UniqueSubnetId != null) {
            this.UniqueSubnetId = new String(source.UniqueSubnetId);
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
        if (source.WeightMode != null) {
            this.WeightMode = new String(source.WeightMode);
        }
        if (source.AutoAddRo != null) {
            this.AutoAddRo = new String(source.AutoAddRo);
        }
        if (source.RwType != null) {
            this.RwType = new String(source.RwType);
        }
        if (source.FailOver != null) {
            this.FailOver = new String(source.FailOver);
        }
        if (source.ConsistencyTimeOut != null) {
            this.ConsistencyTimeOut = new Long(source.ConsistencyTimeOut);
        }
        if (source.ConsistencyType != null) {
            this.ConsistencyType = new String(source.ConsistencyType);
        }
        if (source.TransSplit != null) {
            this.TransSplit = new Boolean(source.TransSplit);
        }
        if (source.AccessMode != null) {
            this.AccessMode = new String(source.AccessMode);
        }
        if (source.InstanceWeights != null) {
            this.InstanceWeights = new ProxyInstanceWeight[source.InstanceWeights.length];
            for (int i = 0; i < source.InstanceWeights.length; i++) {
                this.InstanceWeights[i] = new ProxyInstanceWeight(source.InstanceWeights[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.LoadBalanceMode != null) {
            this.LoadBalanceMode = new String(source.LoadBalanceMode);
        }
        if (source.OpenConnectionPool != null) {
            this.OpenConnectionPool = new String(source.OpenConnectionPool);
        }
        if (source.ConnectionPoolType != null) {
            this.ConnectionPoolType = new String(source.ConnectionPoolType);
        }
        if (source.ConnectionPoolTimeOut != null) {
            this.ConnectionPoolTimeOut = new Long(source.ConnectionPoolTimeOut);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UniqueVpcId", this.UniqueVpcId);
        this.setParamSimple(map, prefix + "UniqueSubnetId", this.UniqueSubnetId);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);
        this.setParamSimple(map, prefix + "WeightMode", this.WeightMode);
        this.setParamSimple(map, prefix + "AutoAddRo", this.AutoAddRo);
        this.setParamSimple(map, prefix + "RwType", this.RwType);
        this.setParamSimple(map, prefix + "FailOver", this.FailOver);
        this.setParamSimple(map, prefix + "ConsistencyTimeOut", this.ConsistencyTimeOut);
        this.setParamSimple(map, prefix + "ConsistencyType", this.ConsistencyType);
        this.setParamSimple(map, prefix + "TransSplit", this.TransSplit);
        this.setParamSimple(map, prefix + "AccessMode", this.AccessMode);
        this.setParamArrayObj(map, prefix + "InstanceWeights.", this.InstanceWeights);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "LoadBalanceMode", this.LoadBalanceMode);
        this.setParamSimple(map, prefix + "OpenConnectionPool", this.OpenConnectionPool);
        this.setParamSimple(map, prefix + "ConnectionPoolType", this.ConnectionPoolType);
        this.setParamSimple(map, prefix + "ConnectionPoolTimeOut", this.ConnectionPoolTimeOut);

    }
}

