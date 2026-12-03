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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MountInfo extends AbstractModel {

    /**
    * <p>File system ID</p>
    */
    @SerializedName("FileSystemId")
    @Expose
    private String FileSystemId;

    /**
    * <p>Mount target ID</p>
    */
    @SerializedName("MountTargetId")
    @Expose
    private String MountTargetId;

    /**
    * <p>Mount target IP</p>
    */
    @SerializedName("IpAddress")
    @Expose
    private String IpAddress;

    /**
    * <p>Mount root directory</p>
    */
    @SerializedName("FSID")
    @Expose
    private String FSID;

    /**
    * <p>Mount target status. Creating: Creating; available: Running; <br>Deleting: Deleting; <br>create_failed: Failed to create.</p>
    */
    @SerializedName("LifeCycleState")
    @Expose
    private String LifeCycleState;

    /**
    * <p>Network type. Valid values: VPC and CCN.</p>
    */
    @SerializedName("NetworkInterface")
    @Expose
    private String NetworkInterface;

    /**
    * <p>VPC ID</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>VPC name</p>
    */
    @SerializedName("VpcName")
    @Expose
    private String VpcName;

    /**
    * <p>Subnet Id</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>Subnet name.</p>
    */
    @SerializedName("SubnetName")
    @Expose
    private String SubnetName;

    /**
    * <p>CCN ID used by CFS Turbo</p>
    */
    @SerializedName("CcnID")
    @Expose
    private String CcnID;

    /**
    * <p>Subnet used by CFS Turbo in CCN</p>
    */
    @SerializedName("CidrBlock")
    @Expose
    private String CidrBlock;

    /**
    * <p>List of occupied user IPs</p>
    */
    @SerializedName("ServerList")
    @Expose
    private String [] ServerList;

    /**
    * <p>Whether more than 200 IPs are occupied</p>
    */
    @SerializedName("ServerListTruncated")
    @Expose
    private Boolean ServerListTruncated;

    /**
     * Get <p>File system ID</p> 
     * @return FileSystemId <p>File system ID</p>
     */
    public String getFileSystemId() {
        return this.FileSystemId;
    }

    /**
     * Set <p>File system ID</p>
     * @param FileSystemId <p>File system ID</p>
     */
    public void setFileSystemId(String FileSystemId) {
        this.FileSystemId = FileSystemId;
    }

    /**
     * Get <p>Mount target ID</p> 
     * @return MountTargetId <p>Mount target ID</p>
     */
    public String getMountTargetId() {
        return this.MountTargetId;
    }

    /**
     * Set <p>Mount target ID</p>
     * @param MountTargetId <p>Mount target ID</p>
     */
    public void setMountTargetId(String MountTargetId) {
        this.MountTargetId = MountTargetId;
    }

    /**
     * Get <p>Mount target IP</p> 
     * @return IpAddress <p>Mount target IP</p>
     */
    public String getIpAddress() {
        return this.IpAddress;
    }

    /**
     * Set <p>Mount target IP</p>
     * @param IpAddress <p>Mount target IP</p>
     */
    public void setIpAddress(String IpAddress) {
        this.IpAddress = IpAddress;
    }

    /**
     * Get <p>Mount root directory</p> 
     * @return FSID <p>Mount root directory</p>
     */
    public String getFSID() {
        return this.FSID;
    }

    /**
     * Set <p>Mount root directory</p>
     * @param FSID <p>Mount root directory</p>
     */
    public void setFSID(String FSID) {
        this.FSID = FSID;
    }

    /**
     * Get <p>Mount target status. Creating: Creating; available: Running; <br>Deleting: Deleting; <br>create_failed: Failed to create.</p> 
     * @return LifeCycleState <p>Mount target status. Creating: Creating; available: Running; <br>Deleting: Deleting; <br>create_failed: Failed to create.</p>
     */
    public String getLifeCycleState() {
        return this.LifeCycleState;
    }

    /**
     * Set <p>Mount target status. Creating: Creating; available: Running; <br>Deleting: Deleting; <br>create_failed: Failed to create.</p>
     * @param LifeCycleState <p>Mount target status. Creating: Creating; available: Running; <br>Deleting: Deleting; <br>create_failed: Failed to create.</p>
     */
    public void setLifeCycleState(String LifeCycleState) {
        this.LifeCycleState = LifeCycleState;
    }

    /**
     * Get <p>Network type. Valid values: VPC and CCN.</p> 
     * @return NetworkInterface <p>Network type. Valid values: VPC and CCN.</p>
     */
    public String getNetworkInterface() {
        return this.NetworkInterface;
    }

    /**
     * Set <p>Network type. Valid values: VPC and CCN.</p>
     * @param NetworkInterface <p>Network type. Valid values: VPC and CCN.</p>
     */
    public void setNetworkInterface(String NetworkInterface) {
        this.NetworkInterface = NetworkInterface;
    }

    /**
     * Get <p>VPC ID</p> 
     * @return VpcId <p>VPC ID</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VPC ID</p>
     * @param VpcId <p>VPC ID</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>VPC name</p> 
     * @return VpcName <p>VPC name</p>
     */
    public String getVpcName() {
        return this.VpcName;
    }

    /**
     * Set <p>VPC name</p>
     * @param VpcName <p>VPC name</p>
     */
    public void setVpcName(String VpcName) {
        this.VpcName = VpcName;
    }

    /**
     * Get <p>Subnet Id</p> 
     * @return SubnetId <p>Subnet Id</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>Subnet Id</p>
     * @param SubnetId <p>Subnet Id</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>Subnet name.</p> 
     * @return SubnetName <p>Subnet name.</p>
     */
    public String getSubnetName() {
        return this.SubnetName;
    }

    /**
     * Set <p>Subnet name.</p>
     * @param SubnetName <p>Subnet name.</p>
     */
    public void setSubnetName(String SubnetName) {
        this.SubnetName = SubnetName;
    }

    /**
     * Get <p>CCN ID used by CFS Turbo</p> 
     * @return CcnID <p>CCN ID used by CFS Turbo</p>
     */
    public String getCcnID() {
        return this.CcnID;
    }

    /**
     * Set <p>CCN ID used by CFS Turbo</p>
     * @param CcnID <p>CCN ID used by CFS Turbo</p>
     */
    public void setCcnID(String CcnID) {
        this.CcnID = CcnID;
    }

    /**
     * Get <p>Subnet used by CFS Turbo in CCN</p> 
     * @return CidrBlock <p>Subnet used by CFS Turbo in CCN</p>
     */
    public String getCidrBlock() {
        return this.CidrBlock;
    }

    /**
     * Set <p>Subnet used by CFS Turbo in CCN</p>
     * @param CidrBlock <p>Subnet used by CFS Turbo in CCN</p>
     */
    public void setCidrBlock(String CidrBlock) {
        this.CidrBlock = CidrBlock;
    }

    /**
     * Get <p>List of occupied user IPs</p> 
     * @return ServerList <p>List of occupied user IPs</p>
     */
    public String [] getServerList() {
        return this.ServerList;
    }

    /**
     * Set <p>List of occupied user IPs</p>
     * @param ServerList <p>List of occupied user IPs</p>
     */
    public void setServerList(String [] ServerList) {
        this.ServerList = ServerList;
    }

    /**
     * Get <p>Whether more than 200 IPs are occupied</p> 
     * @return ServerListTruncated <p>Whether more than 200 IPs are occupied</p>
     */
    public Boolean getServerListTruncated() {
        return this.ServerListTruncated;
    }

    /**
     * Set <p>Whether more than 200 IPs are occupied</p>
     * @param ServerListTruncated <p>Whether more than 200 IPs are occupied</p>
     */
    public void setServerListTruncated(Boolean ServerListTruncated) {
        this.ServerListTruncated = ServerListTruncated;
    }

    public MountInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MountInfo(MountInfo source) {
        if (source.FileSystemId != null) {
            this.FileSystemId = new String(source.FileSystemId);
        }
        if (source.MountTargetId != null) {
            this.MountTargetId = new String(source.MountTargetId);
        }
        if (source.IpAddress != null) {
            this.IpAddress = new String(source.IpAddress);
        }
        if (source.FSID != null) {
            this.FSID = new String(source.FSID);
        }
        if (source.LifeCycleState != null) {
            this.LifeCycleState = new String(source.LifeCycleState);
        }
        if (source.NetworkInterface != null) {
            this.NetworkInterface = new String(source.NetworkInterface);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.VpcName != null) {
            this.VpcName = new String(source.VpcName);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.SubnetName != null) {
            this.SubnetName = new String(source.SubnetName);
        }
        if (source.CcnID != null) {
            this.CcnID = new String(source.CcnID);
        }
        if (source.CidrBlock != null) {
            this.CidrBlock = new String(source.CidrBlock);
        }
        if (source.ServerList != null) {
            this.ServerList = new String[source.ServerList.length];
            for (int i = 0; i < source.ServerList.length; i++) {
                this.ServerList[i] = new String(source.ServerList[i]);
            }
        }
        if (source.ServerListTruncated != null) {
            this.ServerListTruncated = new Boolean(source.ServerListTruncated);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileSystemId", this.FileSystemId);
        this.setParamSimple(map, prefix + "MountTargetId", this.MountTargetId);
        this.setParamSimple(map, prefix + "IpAddress", this.IpAddress);
        this.setParamSimple(map, prefix + "FSID", this.FSID);
        this.setParamSimple(map, prefix + "LifeCycleState", this.LifeCycleState);
        this.setParamSimple(map, prefix + "NetworkInterface", this.NetworkInterface);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "VpcName", this.VpcName);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "SubnetName", this.SubnetName);
        this.setParamSimple(map, prefix + "CcnID", this.CcnID);
        this.setParamSimple(map, prefix + "CidrBlock", this.CidrBlock);
        this.setParamArraySimple(map, prefix + "ServerList.", this.ServerList);
        this.setParamSimple(map, prefix + "ServerListTruncated", this.ServerListTruncated);

    }
}

