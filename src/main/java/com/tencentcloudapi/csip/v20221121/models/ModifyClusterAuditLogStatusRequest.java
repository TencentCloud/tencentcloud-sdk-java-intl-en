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

public class ModifyClusterAuditLogStatusRequest extends AbstractModel {

    /**
    * Audit log switch
    */
    @SerializedName("AuditLogSwitch")
    @Expose
    private Boolean AuditLogSwitch;

    /**
    * Cluster asset id
    */
    @SerializedName("ClusterAssetId")
    @Expose
    private String ClusterAssetId;

    /**
    * Group Account Member ID
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * Member ID of the Called Group Account
    */
    @SerializedName("OperatedMemberId")
    @Expose
    private String [] OperatedMemberId;

    /**
    * List of cluster CA certificate MD5 values, which uniquely identify a cluster. Supports modification of one or more clusters at a time.
    */
    @SerializedName("ClusterCaMD5List")
    @Expose
    private String [] ClusterCaMD5List;

    /**
     * Get Audit log switch 
     * @return AuditLogSwitch Audit log switch
     */
    public Boolean getAuditLogSwitch() {
        return this.AuditLogSwitch;
    }

    /**
     * Set Audit log switch
     * @param AuditLogSwitch Audit log switch
     */
    public void setAuditLogSwitch(Boolean AuditLogSwitch) {
        this.AuditLogSwitch = AuditLogSwitch;
    }

    /**
     * Get Cluster asset id 
     * @return ClusterAssetId Cluster asset id
     */
    public String getClusterAssetId() {
        return this.ClusterAssetId;
    }

    /**
     * Set Cluster asset id
     * @param ClusterAssetId Cluster asset id
     */
    public void setClusterAssetId(String ClusterAssetId) {
        this.ClusterAssetId = ClusterAssetId;
    }

    /**
     * Get Group Account Member ID 
     * @return MemberId Group Account Member ID
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set Group Account Member ID
     * @param MemberId Group Account Member ID
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get Member ID of the Called Group Account 
     * @return OperatedMemberId Member ID of the Called Group Account
     */
    public String [] getOperatedMemberId() {
        return this.OperatedMemberId;
    }

    /**
     * Set Member ID of the Called Group Account
     * @param OperatedMemberId Member ID of the Called Group Account
     */
    public void setOperatedMemberId(String [] OperatedMemberId) {
        this.OperatedMemberId = OperatedMemberId;
    }

    /**
     * Get List of cluster CA certificate MD5 values, which uniquely identify a cluster. Supports modification of one or more clusters at a time. 
     * @return ClusterCaMD5List List of cluster CA certificate MD5 values, which uniquely identify a cluster. Supports modification of one or more clusters at a time.
     */
    public String [] getClusterCaMD5List() {
        return this.ClusterCaMD5List;
    }

    /**
     * Set List of cluster CA certificate MD5 values, which uniquely identify a cluster. Supports modification of one or more clusters at a time.
     * @param ClusterCaMD5List List of cluster CA certificate MD5 values, which uniquely identify a cluster. Supports modification of one or more clusters at a time.
     */
    public void setClusterCaMD5List(String [] ClusterCaMD5List) {
        this.ClusterCaMD5List = ClusterCaMD5List;
    }

    public ModifyClusterAuditLogStatusRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyClusterAuditLogStatusRequest(ModifyClusterAuditLogStatusRequest source) {
        if (source.AuditLogSwitch != null) {
            this.AuditLogSwitch = new Boolean(source.AuditLogSwitch);
        }
        if (source.ClusterAssetId != null) {
            this.ClusterAssetId = new String(source.ClusterAssetId);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.OperatedMemberId != null) {
            this.OperatedMemberId = new String[source.OperatedMemberId.length];
            for (int i = 0; i < source.OperatedMemberId.length; i++) {
                this.OperatedMemberId[i] = new String(source.OperatedMemberId[i]);
            }
        }
        if (source.ClusterCaMD5List != null) {
            this.ClusterCaMD5List = new String[source.ClusterCaMD5List.length];
            for (int i = 0; i < source.ClusterCaMD5List.length; i++) {
                this.ClusterCaMD5List[i] = new String(source.ClusterCaMD5List[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AuditLogSwitch", this.AuditLogSwitch);
        this.setParamSimple(map, prefix + "ClusterAssetId", this.ClusterAssetId);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArraySimple(map, prefix + "OperatedMemberId.", this.OperatedMemberId);
        this.setParamArraySimple(map, prefix + "ClusterCaMD5List.", this.ClusterCaMD5List);

    }
}

