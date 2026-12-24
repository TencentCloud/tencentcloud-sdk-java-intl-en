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

public class KafkaConfigDetailV2 extends AbstractModel {

    /**
    * <p>Instance name, for example, Cloud Mirror test environment.</p>
    */
    @SerializedName("KafkaName")
    @Expose
    private String KafkaName;

    /**
    * <p>Instance ID, for example, ckafka-ce80kte5.</p>
    */
    @SerializedName("KafkaId")
    @Expose
    private String KafkaId;

    /**
    * <p>Access mode. 1: public domain access; 2: support environment access; 3: other access; 4: vpc access.</p>
    */
    @SerializedName("AccessMethod")
    @Expose
    private Long AccessMethod;

    /**
    * <p>Access address.</p>
    */
    @SerializedName("KafkaAddr")
    @Expose
    private String KafkaAddr;

    /**
    * <p>Username.</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>0: no password; 1: password required.</p>
    */
    @SerializedName("HasPwd")
    @Expose
    private Long HasPwd;

    /**
    * <p>Password.</p>
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * <p>Whether to enable SSL.</p>
    */
    @SerializedName("EnableSSL")
    @Expose
    private Long EnableSSL;

    /**
    * <p>kafka uin</p>
    */
    @SerializedName("CkafkaUin")
    @Expose
    private String CkafkaUin;

    /**
    * <p>Region.</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>Peak bandwidth.</p>
    */
    @SerializedName("BandWidth")
    @Expose
    private Long BandWidth;

    /**
    * <p>Disk capacity.</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>kafka version.</p>
    */
    @SerializedName("KafkaVersion")
    @Expose
    private String KafkaVersion;

    /**
    * <p>vpcid</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>Subnet id.</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>Delivery status. 1: Healthy; 2: Warning; 3: Abnormal.</p>
    */
    @SerializedName("InstanceStatus")
    @Expose
    private Long InstanceStatus;

    /**
    * <p>Password format type. 0: Ciphertext; 1: Plaintext.</p><p>Valid values:</p><ul><li>0: Ciphertext</li><li>1: Plaintext</li></ul>
    */
    @SerializedName("PasswordType")
    @Expose
    private Long PasswordType;

    /**
     * Get <p>Instance name, for example, Cloud Mirror test environment.</p> 
     * @return KafkaName <p>Instance name, for example, Cloud Mirror test environment.</p>
     */
    public String getKafkaName() {
        return this.KafkaName;
    }

    /**
     * Set <p>Instance name, for example, Cloud Mirror test environment.</p>
     * @param KafkaName <p>Instance name, for example, Cloud Mirror test environment.</p>
     */
    public void setKafkaName(String KafkaName) {
        this.KafkaName = KafkaName;
    }

    /**
     * Get <p>Instance ID, for example, ckafka-ce80kte5.</p> 
     * @return KafkaId <p>Instance ID, for example, ckafka-ce80kte5.</p>
     */
    public String getKafkaId() {
        return this.KafkaId;
    }

    /**
     * Set <p>Instance ID, for example, ckafka-ce80kte5.</p>
     * @param KafkaId <p>Instance ID, for example, ckafka-ce80kte5.</p>
     */
    public void setKafkaId(String KafkaId) {
        this.KafkaId = KafkaId;
    }

    /**
     * Get <p>Access mode. 1: public domain access; 2: support environment access; 3: other access; 4: vpc access.</p> 
     * @return AccessMethod <p>Access mode. 1: public domain access; 2: support environment access; 3: other access; 4: vpc access.</p>
     */
    public Long getAccessMethod() {
        return this.AccessMethod;
    }

    /**
     * Set <p>Access mode. 1: public domain access; 2: support environment access; 3: other access; 4: vpc access.</p>
     * @param AccessMethod <p>Access mode. 1: public domain access; 2: support environment access; 3: other access; 4: vpc access.</p>
     */
    public void setAccessMethod(Long AccessMethod) {
        this.AccessMethod = AccessMethod;
    }

    /**
     * Get <p>Access address.</p> 
     * @return KafkaAddr <p>Access address.</p>
     */
    public String getKafkaAddr() {
        return this.KafkaAddr;
    }

    /**
     * Set <p>Access address.</p>
     * @param KafkaAddr <p>Access address.</p>
     */
    public void setKafkaAddr(String KafkaAddr) {
        this.KafkaAddr = KafkaAddr;
    }

    /**
     * Get <p>Username.</p> 
     * @return UserName <p>Username.</p>
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>Username.</p>
     * @param UserName <p>Username.</p>
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>0: no password; 1: password required.</p> 
     * @return HasPwd <p>0: no password; 1: password required.</p>
     */
    public Long getHasPwd() {
        return this.HasPwd;
    }

    /**
     * Set <p>0: no password; 1: password required.</p>
     * @param HasPwd <p>0: no password; 1: password required.</p>
     */
    public void setHasPwd(Long HasPwd) {
        this.HasPwd = HasPwd;
    }

    /**
     * Get <p>Password.</p> 
     * @return Password <p>Password.</p>
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>Password.</p>
     * @param Password <p>Password.</p>
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get <p>Whether to enable SSL.</p> 
     * @return EnableSSL <p>Whether to enable SSL.</p>
     */
    public Long getEnableSSL() {
        return this.EnableSSL;
    }

    /**
     * Set <p>Whether to enable SSL.</p>
     * @param EnableSSL <p>Whether to enable SSL.</p>
     */
    public void setEnableSSL(Long EnableSSL) {
        this.EnableSSL = EnableSSL;
    }

    /**
     * Get <p>kafka uin</p> 
     * @return CkafkaUin <p>kafka uin</p>
     */
    public String getCkafkaUin() {
        return this.CkafkaUin;
    }

    /**
     * Set <p>kafka uin</p>
     * @param CkafkaUin <p>kafka uin</p>
     */
    public void setCkafkaUin(String CkafkaUin) {
        this.CkafkaUin = CkafkaUin;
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
     * Get <p>Peak bandwidth.</p> 
     * @return BandWidth <p>Peak bandwidth.</p>
     */
    public Long getBandWidth() {
        return this.BandWidth;
    }

    /**
     * Set <p>Peak bandwidth.</p>
     * @param BandWidth <p>Peak bandwidth.</p>
     */
    public void setBandWidth(Long BandWidth) {
        this.BandWidth = BandWidth;
    }

    /**
     * Get <p>Disk capacity.</p> 
     * @return DiskSize <p>Disk capacity.</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>Disk capacity.</p>
     * @param DiskSize <p>Disk capacity.</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>kafka version.</p> 
     * @return KafkaVersion <p>kafka version.</p>
     */
    public String getKafkaVersion() {
        return this.KafkaVersion;
    }

    /**
     * Set <p>kafka version.</p>
     * @param KafkaVersion <p>kafka version.</p>
     */
    public void setKafkaVersion(String KafkaVersion) {
        this.KafkaVersion = KafkaVersion;
    }

    /**
     * Get <p>vpcid</p> 
     * @return VpcId <p>vpcid</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>vpcid</p>
     * @param VpcId <p>vpcid</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>Subnet id.</p> 
     * @return SubnetId <p>Subnet id.</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>Subnet id.</p>
     * @param SubnetId <p>Subnet id.</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>Delivery status. 1: Healthy; 2: Warning; 3: Abnormal.</p> 
     * @return InstanceStatus <p>Delivery status. 1: Healthy; 2: Warning; 3: Abnormal.</p>
     */
    public Long getInstanceStatus() {
        return this.InstanceStatus;
    }

    /**
     * Set <p>Delivery status. 1: Healthy; 2: Warning; 3: Abnormal.</p>
     * @param InstanceStatus <p>Delivery status. 1: Healthy; 2: Warning; 3: Abnormal.</p>
     */
    public void setInstanceStatus(Long InstanceStatus) {
        this.InstanceStatus = InstanceStatus;
    }

    /**
     * Get <p>Password format type. 0: Ciphertext; 1: Plaintext.</p><p>Valid values:</p><ul><li>0: Ciphertext</li><li>1: Plaintext</li></ul> 
     * @return PasswordType <p>Password format type. 0: Ciphertext; 1: Plaintext.</p><p>Valid values:</p><ul><li>0: Ciphertext</li><li>1: Plaintext</li></ul>
     */
    public Long getPasswordType() {
        return this.PasswordType;
    }

    /**
     * Set <p>Password format type. 0: Ciphertext; 1: Plaintext.</p><p>Valid values:</p><ul><li>0: Ciphertext</li><li>1: Plaintext</li></ul>
     * @param PasswordType <p>Password format type. 0: Ciphertext; 1: Plaintext.</p><p>Valid values:</p><ul><li>0: Ciphertext</li><li>1: Plaintext</li></ul>
     */
    public void setPasswordType(Long PasswordType) {
        this.PasswordType = PasswordType;
    }

    public KafkaConfigDetailV2() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KafkaConfigDetailV2(KafkaConfigDetailV2 source) {
        if (source.KafkaName != null) {
            this.KafkaName = new String(source.KafkaName);
        }
        if (source.KafkaId != null) {
            this.KafkaId = new String(source.KafkaId);
        }
        if (source.AccessMethod != null) {
            this.AccessMethod = new Long(source.AccessMethod);
        }
        if (source.KafkaAddr != null) {
            this.KafkaAddr = new String(source.KafkaAddr);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.HasPwd != null) {
            this.HasPwd = new Long(source.HasPwd);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.EnableSSL != null) {
            this.EnableSSL = new Long(source.EnableSSL);
        }
        if (source.CkafkaUin != null) {
            this.CkafkaUin = new String(source.CkafkaUin);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.BandWidth != null) {
            this.BandWidth = new Long(source.BandWidth);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.KafkaVersion != null) {
            this.KafkaVersion = new String(source.KafkaVersion);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.InstanceStatus != null) {
            this.InstanceStatus = new Long(source.InstanceStatus);
        }
        if (source.PasswordType != null) {
            this.PasswordType = new Long(source.PasswordType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "KafkaName", this.KafkaName);
        this.setParamSimple(map, prefix + "KafkaId", this.KafkaId);
        this.setParamSimple(map, prefix + "AccessMethod", this.AccessMethod);
        this.setParamSimple(map, prefix + "KafkaAddr", this.KafkaAddr);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "HasPwd", this.HasPwd);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "EnableSSL", this.EnableSSL);
        this.setParamSimple(map, prefix + "CkafkaUin", this.CkafkaUin);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "BandWidth", this.BandWidth);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "KafkaVersion", this.KafkaVersion);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "InstanceStatus", this.InstanceStatus);
        this.setParamSimple(map, prefix + "PasswordType", this.PasswordType);

    }
}

