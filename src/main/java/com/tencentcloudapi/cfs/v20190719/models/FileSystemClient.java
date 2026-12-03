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

public class FileSystemClient extends AbstractModel {

    /**
    * File System IP Address
    */
    @SerializedName("CfsVip")
    @Expose
    private String CfsVip;

    /**
    * Client IP Address
    */
    @SerializedName("ClientIp")
    @Expose
    private String ClientIp;

    /**
    * VPCID That File System Belongs to
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * AZ name, for example, ap-beijing-1. For more information, see [Overview](https://www.tencentcloud.com/document/api/582/38144?from_cn_redirect=1).
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * AZ Chinese name.
    */
    @SerializedName("ZoneName")
    @Expose
    private String ZoneName;

    /**
    * Path Information About File System Mounted to the Client
    */
    @SerializedName("MountDirectory")
    @Expose
    private String MountDirectory;

    /**
     * Get File System IP Address 
     * @return CfsVip File System IP Address
     */
    public String getCfsVip() {
        return this.CfsVip;
    }

    /**
     * Set File System IP Address
     * @param CfsVip File System IP Address
     */
    public void setCfsVip(String CfsVip) {
        this.CfsVip = CfsVip;
    }

    /**
     * Get Client IP Address 
     * @return ClientIp Client IP Address
     */
    public String getClientIp() {
        return this.ClientIp;
    }

    /**
     * Set Client IP Address
     * @param ClientIp Client IP Address
     */
    public void setClientIp(String ClientIp) {
        this.ClientIp = ClientIp;
    }

    /**
     * Get VPCID That File System Belongs to 
     * @return VpcId VPCID That File System Belongs to
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set VPCID That File System Belongs to
     * @param VpcId VPCID That File System Belongs to
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get AZ name, for example, ap-beijing-1. For more information, see [Overview](https://www.tencentcloud.com/document/api/582/38144?from_cn_redirect=1). 
     * @return Zone AZ name, for example, ap-beijing-1. For more information, see [Overview](https://www.tencentcloud.com/document/api/582/38144?from_cn_redirect=1).
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set AZ name, for example, ap-beijing-1. For more information, see [Overview](https://www.tencentcloud.com/document/api/582/38144?from_cn_redirect=1).
     * @param Zone AZ name, for example, ap-beijing-1. For more information, see [Overview](https://www.tencentcloud.com/document/api/582/38144?from_cn_redirect=1).
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get AZ Chinese name. 
     * @return ZoneName AZ Chinese name.
     */
    public String getZoneName() {
        return this.ZoneName;
    }

    /**
     * Set AZ Chinese name.
     * @param ZoneName AZ Chinese name.
     */
    public void setZoneName(String ZoneName) {
        this.ZoneName = ZoneName;
    }

    /**
     * Get Path Information About File System Mounted to the Client 
     * @return MountDirectory Path Information About File System Mounted to the Client
     */
    public String getMountDirectory() {
        return this.MountDirectory;
    }

    /**
     * Set Path Information About File System Mounted to the Client
     * @param MountDirectory Path Information About File System Mounted to the Client
     */
    public void setMountDirectory(String MountDirectory) {
        this.MountDirectory = MountDirectory;
    }

    public FileSystemClient() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FileSystemClient(FileSystemClient source) {
        if (source.CfsVip != null) {
            this.CfsVip = new String(source.CfsVip);
        }
        if (source.ClientIp != null) {
            this.ClientIp = new String(source.ClientIp);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.ZoneName != null) {
            this.ZoneName = new String(source.ZoneName);
        }
        if (source.MountDirectory != null) {
            this.MountDirectory = new String(source.MountDirectory);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CfsVip", this.CfsVip);
        this.setParamSimple(map, prefix + "ClientIp", this.ClientIp);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamSimple(map, prefix + "ZoneName", this.ZoneName);
        this.setParamSimple(map, prefix + "MountDirectory", this.MountDirectory);

    }
}

