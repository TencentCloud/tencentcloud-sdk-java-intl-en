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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SecretMetadata extends AbstractModel {

    /**
    * <p>Credential name</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>Description of the credential</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>KMS KeyId used to encrypt the credential</p>
    */
    @SerializedName("KmsKeyId")
    @Expose
    private String KmsKeyId;

    /**
    * <p>Creator UIN</p>
    */
    @SerializedName("CreateUin")
    @Expose
    private Long CreateUin;

    /**
    * <p>Credential status: Enabled, Disabled, PendingDelete, Creating, Failed</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Deletion date of the credential, valid when the status is PendingDelete, in unix timestamp</p>
    */
    @SerializedName("DeleteTime")
    @Expose
    private Long DeleteTime;

    /**
    * <p>Creation time of the credential, in unix timestamp</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private Long CreateTime;

    /**
    * <p>KMS CMK type used to encrypt the credential. DEFAULT indicates the default key created by SecretsManager, and CUSTOMER indicates a user-specified key</p>
    */
    @SerializedName("KmsKeyType")
    @Expose
    private String KmsKeyType;

    /**
    * <p>1: -- Rotation enabled; 0: -- Rotation disabled</p>
    */
    @SerializedName("RotationStatus")
    @Expose
    private Long RotationStatus;

    /**
    * <p>Start time of the next rotation, in unix timestamp</p>
    */
    @SerializedName("NextRotationTime")
    @Expose
    private Long NextRotationTime;

    /**
    * <p>0: -- User-defined credential; <br>1: -- Cloud product credential; <br>2: -- SSH key pair credential; <br>3: -- Cloud API key pair credential; <br>4: -- Redis credential;</p>
    */
    @SerializedName("SecretType")
    @Expose
    private Long SecretType;

    /**
    * <p>Cloud product name, effective only when SecretType is 1, that is, the credential type is cloud product credential</p>
    */
    @SerializedName("ProductName")
    @Expose
    private String ProductName;

    /**
    * <p>Effective when the credential type is SSH key pair credential, used to indicate the name of the SSH key pair credential.</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * <p>Effective when the credential type is SSH key pair credential, used to indicate the project ID to which the SSH key pair belongs.</p>
    */
    @SerializedName("ProjectID")
    @Expose
    private Long ProjectID;

    /**
    * <p>Effective when the credential type is SSH key pair credential, used to indicate the ID of the CVM instance associated with the SSH key pair.</p>
    */
    @SerializedName("AssociatedInstanceIDs")
    @Expose
    private String [] AssociatedInstanceIDs;

    /**
    * <p>Effective when the credential type is cloud API key pair credential, used to indicate the UIN of the user to which the cloud API key pair belongs.</p>
    */
    @SerializedName("TargetUin")
    @Expose
    private Long TargetUin;

    /**
    * <p>Rotation frequency, in days, effective when rotation is enabled.</p>
    */
    @SerializedName("RotationFrequency")
    @Expose
    private Long RotationFrequency;

    /**
    * <p>ID of the cloud product instance corresponding to the cloud product credential.</p>
    */
    @SerializedName("ResourceID")
    @Expose
    private String ResourceID;

    /**
    * <p>User-specified start time of rotation.</p>
    */
    @SerializedName("RotationBeginTime")
    @Expose
    private String RotationBeginTime;

    /**
    * <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p>
    */
    @SerializedName("EncryptType")
    @Expose
    private Long EncryptType;

    /**
    * <p>Credential key encryption switching in progress</p>
    */
    @SerializedName("EncryptSwitching")
    @Expose
    private Boolean EncryptSwitching;

    /**
    * <p>Creator UIN string</p>
    */
    @SerializedName("CreateUinString")
    @Expose
    private String CreateUinString;

    /**
    * <p>Owner UIN string</p><p>Used for compatibility with uint64 to prevent precision loss</p>
    */
    @SerializedName("TargetUinString")
    @Expose
    private String TargetUinString;

    /**
     * Get <p>Credential name</p> 
     * @return SecretName <p>Credential name</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>Credential name</p>
     * @param SecretName <p>Credential name</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>Description of the credential</p> 
     * @return Description <p>Description of the credential</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description of the credential</p>
     * @param Description <p>Description of the credential</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>KMS KeyId used to encrypt the credential</p> 
     * @return KmsKeyId <p>KMS KeyId used to encrypt the credential</p>
     */
    public String getKmsKeyId() {
        return this.KmsKeyId;
    }

    /**
     * Set <p>KMS KeyId used to encrypt the credential</p>
     * @param KmsKeyId <p>KMS KeyId used to encrypt the credential</p>
     */
    public void setKmsKeyId(String KmsKeyId) {
        this.KmsKeyId = KmsKeyId;
    }

    /**
     * Get <p>Creator UIN</p> 
     * @return CreateUin <p>Creator UIN</p>
     */
    public Long getCreateUin() {
        return this.CreateUin;
    }

    /**
     * Set <p>Creator UIN</p>
     * @param CreateUin <p>Creator UIN</p>
     */
    public void setCreateUin(Long CreateUin) {
        this.CreateUin = CreateUin;
    }

    /**
     * Get <p>Credential status: Enabled, Disabled, PendingDelete, Creating, Failed</p> 
     * @return Status <p>Credential status: Enabled, Disabled, PendingDelete, Creating, Failed</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Credential status: Enabled, Disabled, PendingDelete, Creating, Failed</p>
     * @param Status <p>Credential status: Enabled, Disabled, PendingDelete, Creating, Failed</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Deletion date of the credential, valid when the status is PendingDelete, in unix timestamp</p> 
     * @return DeleteTime <p>Deletion date of the credential, valid when the status is PendingDelete, in unix timestamp</p>
     */
    public Long getDeleteTime() {
        return this.DeleteTime;
    }

    /**
     * Set <p>Deletion date of the credential, valid when the status is PendingDelete, in unix timestamp</p>
     * @param DeleteTime <p>Deletion date of the credential, valid when the status is PendingDelete, in unix timestamp</p>
     */
    public void setDeleteTime(Long DeleteTime) {
        this.DeleteTime = DeleteTime;
    }

    /**
     * Get <p>Creation time of the credential, in unix timestamp</p> 
     * @return CreateTime <p>Creation time of the credential, in unix timestamp</p>
     */
    public Long getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time of the credential, in unix timestamp</p>
     * @param CreateTime <p>Creation time of the credential, in unix timestamp</p>
     */
    public void setCreateTime(Long CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>KMS CMK type used to encrypt the credential. DEFAULT indicates the default key created by SecretsManager, and CUSTOMER indicates a user-specified key</p> 
     * @return KmsKeyType <p>KMS CMK type used to encrypt the credential. DEFAULT indicates the default key created by SecretsManager, and CUSTOMER indicates a user-specified key</p>
     */
    public String getKmsKeyType() {
        return this.KmsKeyType;
    }

    /**
     * Set <p>KMS CMK type used to encrypt the credential. DEFAULT indicates the default key created by SecretsManager, and CUSTOMER indicates a user-specified key</p>
     * @param KmsKeyType <p>KMS CMK type used to encrypt the credential. DEFAULT indicates the default key created by SecretsManager, and CUSTOMER indicates a user-specified key</p>
     */
    public void setKmsKeyType(String KmsKeyType) {
        this.KmsKeyType = KmsKeyType;
    }

    /**
     * Get <p>1: -- Rotation enabled; 0: -- Rotation disabled</p> 
     * @return RotationStatus <p>1: -- Rotation enabled; 0: -- Rotation disabled</p>
     */
    public Long getRotationStatus() {
        return this.RotationStatus;
    }

    /**
     * Set <p>1: -- Rotation enabled; 0: -- Rotation disabled</p>
     * @param RotationStatus <p>1: -- Rotation enabled; 0: -- Rotation disabled</p>
     */
    public void setRotationStatus(Long RotationStatus) {
        this.RotationStatus = RotationStatus;
    }

    /**
     * Get <p>Start time of the next rotation, in unix timestamp</p> 
     * @return NextRotationTime <p>Start time of the next rotation, in unix timestamp</p>
     */
    public Long getNextRotationTime() {
        return this.NextRotationTime;
    }

    /**
     * Set <p>Start time of the next rotation, in unix timestamp</p>
     * @param NextRotationTime <p>Start time of the next rotation, in unix timestamp</p>
     */
    public void setNextRotationTime(Long NextRotationTime) {
        this.NextRotationTime = NextRotationTime;
    }

    /**
     * Get <p>0: -- User-defined credential; <br>1: -- Cloud product credential; <br>2: -- SSH key pair credential; <br>3: -- Cloud API key pair credential; <br>4: -- Redis credential;</p> 
     * @return SecretType <p>0: -- User-defined credential; <br>1: -- Cloud product credential; <br>2: -- SSH key pair credential; <br>3: -- Cloud API key pair credential; <br>4: -- Redis credential;</p>
     */
    public Long getSecretType() {
        return this.SecretType;
    }

    /**
     * Set <p>0: -- User-defined credential; <br>1: -- Cloud product credential; <br>2: -- SSH key pair credential; <br>3: -- Cloud API key pair credential; <br>4: -- Redis credential;</p>
     * @param SecretType <p>0: -- User-defined credential; <br>1: -- Cloud product credential; <br>2: -- SSH key pair credential; <br>3: -- Cloud API key pair credential; <br>4: -- Redis credential;</p>
     */
    public void setSecretType(Long SecretType) {
        this.SecretType = SecretType;
    }

    /**
     * Get <p>Cloud product name, effective only when SecretType is 1, that is, the credential type is cloud product credential</p> 
     * @return ProductName <p>Cloud product name, effective only when SecretType is 1, that is, the credential type is cloud product credential</p>
     */
    public String getProductName() {
        return this.ProductName;
    }

    /**
     * Set <p>Cloud product name, effective only when SecretType is 1, that is, the credential type is cloud product credential</p>
     * @param ProductName <p>Cloud product name, effective only when SecretType is 1, that is, the credential type is cloud product credential</p>
     */
    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    /**
     * Get <p>Effective when the credential type is SSH key pair credential, used to indicate the name of the SSH key pair credential.</p> 
     * @return ResourceName <p>Effective when the credential type is SSH key pair credential, used to indicate the name of the SSH key pair credential.</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>Effective when the credential type is SSH key pair credential, used to indicate the name of the SSH key pair credential.</p>
     * @param ResourceName <p>Effective when the credential type is SSH key pair credential, used to indicate the name of the SSH key pair credential.</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get <p>Effective when the credential type is SSH key pair credential, used to indicate the project ID to which the SSH key pair belongs.</p> 
     * @return ProjectID <p>Effective when the credential type is SSH key pair credential, used to indicate the project ID to which the SSH key pair belongs.</p>
     */
    public Long getProjectID() {
        return this.ProjectID;
    }

    /**
     * Set <p>Effective when the credential type is SSH key pair credential, used to indicate the project ID to which the SSH key pair belongs.</p>
     * @param ProjectID <p>Effective when the credential type is SSH key pair credential, used to indicate the project ID to which the SSH key pair belongs.</p>
     */
    public void setProjectID(Long ProjectID) {
        this.ProjectID = ProjectID;
    }

    /**
     * Get <p>Effective when the credential type is SSH key pair credential, used to indicate the ID of the CVM instance associated with the SSH key pair.</p> 
     * @return AssociatedInstanceIDs <p>Effective when the credential type is SSH key pair credential, used to indicate the ID of the CVM instance associated with the SSH key pair.</p>
     */
    public String [] getAssociatedInstanceIDs() {
        return this.AssociatedInstanceIDs;
    }

    /**
     * Set <p>Effective when the credential type is SSH key pair credential, used to indicate the ID of the CVM instance associated with the SSH key pair.</p>
     * @param AssociatedInstanceIDs <p>Effective when the credential type is SSH key pair credential, used to indicate the ID of the CVM instance associated with the SSH key pair.</p>
     */
    public void setAssociatedInstanceIDs(String [] AssociatedInstanceIDs) {
        this.AssociatedInstanceIDs = AssociatedInstanceIDs;
    }

    /**
     * Get <p>Effective when the credential type is cloud API key pair credential, used to indicate the UIN of the user to which the cloud API key pair belongs.</p> 
     * @return TargetUin <p>Effective when the credential type is cloud API key pair credential, used to indicate the UIN of the user to which the cloud API key pair belongs.</p>
     */
    public Long getTargetUin() {
        return this.TargetUin;
    }

    /**
     * Set <p>Effective when the credential type is cloud API key pair credential, used to indicate the UIN of the user to which the cloud API key pair belongs.</p>
     * @param TargetUin <p>Effective when the credential type is cloud API key pair credential, used to indicate the UIN of the user to which the cloud API key pair belongs.</p>
     */
    public void setTargetUin(Long TargetUin) {
        this.TargetUin = TargetUin;
    }

    /**
     * Get <p>Rotation frequency, in days, effective when rotation is enabled.</p> 
     * @return RotationFrequency <p>Rotation frequency, in days, effective when rotation is enabled.</p>
     */
    public Long getRotationFrequency() {
        return this.RotationFrequency;
    }

    /**
     * Set <p>Rotation frequency, in days, effective when rotation is enabled.</p>
     * @param RotationFrequency <p>Rotation frequency, in days, effective when rotation is enabled.</p>
     */
    public void setRotationFrequency(Long RotationFrequency) {
        this.RotationFrequency = RotationFrequency;
    }

    /**
     * Get <p>ID of the cloud product instance corresponding to the cloud product credential.</p> 
     * @return ResourceID <p>ID of the cloud product instance corresponding to the cloud product credential.</p>
     */
    public String getResourceID() {
        return this.ResourceID;
    }

    /**
     * Set <p>ID of the cloud product instance corresponding to the cloud product credential.</p>
     * @param ResourceID <p>ID of the cloud product instance corresponding to the cloud product credential.</p>
     */
    public void setResourceID(String ResourceID) {
        this.ResourceID = ResourceID;
    }

    /**
     * Get <p>User-specified start time of rotation.</p> 
     * @return RotationBeginTime <p>User-specified start time of rotation.</p>
     */
    public String getRotationBeginTime() {
        return this.RotationBeginTime;
    }

    /**
     * Set <p>User-specified start time of rotation.</p>
     * @param RotationBeginTime <p>User-specified start time of rotation.</p>
     */
    public void setRotationBeginTime(String RotationBeginTime) {
        this.RotationBeginTime = RotationBeginTime;
    }

    /**
     * Get <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p> 
     * @return EncryptType <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p>
     */
    public Long getEncryptType() {
        return this.EncryptType;
    }

    /**
     * Set <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p>
     * @param EncryptType <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Soft key encryption</li></ul><p>Default value: 0</p>
     */
    public void setEncryptType(Long EncryptType) {
        this.EncryptType = EncryptType;
    }

    /**
     * Get <p>Credential key encryption switching in progress</p> 
     * @return EncryptSwitching <p>Credential key encryption switching in progress</p>
     */
    public Boolean getEncryptSwitching() {
        return this.EncryptSwitching;
    }

    /**
     * Set <p>Credential key encryption switching in progress</p>
     * @param EncryptSwitching <p>Credential key encryption switching in progress</p>
     */
    public void setEncryptSwitching(Boolean EncryptSwitching) {
        this.EncryptSwitching = EncryptSwitching;
    }

    /**
     * Get <p>Creator UIN string</p> 
     * @return CreateUinString <p>Creator UIN string</p>
     */
    public String getCreateUinString() {
        return this.CreateUinString;
    }

    /**
     * Set <p>Creator UIN string</p>
     * @param CreateUinString <p>Creator UIN string</p>
     */
    public void setCreateUinString(String CreateUinString) {
        this.CreateUinString = CreateUinString;
    }

    /**
     * Get <p>Owner UIN string</p><p>Used for compatibility with uint64 to prevent precision loss</p> 
     * @return TargetUinString <p>Owner UIN string</p><p>Used for compatibility with uint64 to prevent precision loss</p>
     */
    public String getTargetUinString() {
        return this.TargetUinString;
    }

    /**
     * Set <p>Owner UIN string</p><p>Used for compatibility with uint64 to prevent precision loss</p>
     * @param TargetUinString <p>Owner UIN string</p><p>Used for compatibility with uint64 to prevent precision loss</p>
     */
    public void setTargetUinString(String TargetUinString) {
        this.TargetUinString = TargetUinString;
    }

    public SecretMetadata() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SecretMetadata(SecretMetadata source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.KmsKeyId != null) {
            this.KmsKeyId = new String(source.KmsKeyId);
        }
        if (source.CreateUin != null) {
            this.CreateUin = new Long(source.CreateUin);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.DeleteTime != null) {
            this.DeleteTime = new Long(source.DeleteTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new Long(source.CreateTime);
        }
        if (source.KmsKeyType != null) {
            this.KmsKeyType = new String(source.KmsKeyType);
        }
        if (source.RotationStatus != null) {
            this.RotationStatus = new Long(source.RotationStatus);
        }
        if (source.NextRotationTime != null) {
            this.NextRotationTime = new Long(source.NextRotationTime);
        }
        if (source.SecretType != null) {
            this.SecretType = new Long(source.SecretType);
        }
        if (source.ProductName != null) {
            this.ProductName = new String(source.ProductName);
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
        }
        if (source.ProjectID != null) {
            this.ProjectID = new Long(source.ProjectID);
        }
        if (source.AssociatedInstanceIDs != null) {
            this.AssociatedInstanceIDs = new String[source.AssociatedInstanceIDs.length];
            for (int i = 0; i < source.AssociatedInstanceIDs.length; i++) {
                this.AssociatedInstanceIDs[i] = new String(source.AssociatedInstanceIDs[i]);
            }
        }
        if (source.TargetUin != null) {
            this.TargetUin = new Long(source.TargetUin);
        }
        if (source.RotationFrequency != null) {
            this.RotationFrequency = new Long(source.RotationFrequency);
        }
        if (source.ResourceID != null) {
            this.ResourceID = new String(source.ResourceID);
        }
        if (source.RotationBeginTime != null) {
            this.RotationBeginTime = new String(source.RotationBeginTime);
        }
        if (source.EncryptType != null) {
            this.EncryptType = new Long(source.EncryptType);
        }
        if (source.EncryptSwitching != null) {
            this.EncryptSwitching = new Boolean(source.EncryptSwitching);
        }
        if (source.CreateUinString != null) {
            this.CreateUinString = new String(source.CreateUinString);
        }
        if (source.TargetUinString != null) {
            this.TargetUinString = new String(source.TargetUinString);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecretName", this.SecretName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "KmsKeyId", this.KmsKeyId);
        this.setParamSimple(map, prefix + "CreateUin", this.CreateUin);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "DeleteTime", this.DeleteTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "KmsKeyType", this.KmsKeyType);
        this.setParamSimple(map, prefix + "RotationStatus", this.RotationStatus);
        this.setParamSimple(map, prefix + "NextRotationTime", this.NextRotationTime);
        this.setParamSimple(map, prefix + "SecretType", this.SecretType);
        this.setParamSimple(map, prefix + "ProductName", this.ProductName);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamSimple(map, prefix + "ProjectID", this.ProjectID);
        this.setParamArraySimple(map, prefix + "AssociatedInstanceIDs.", this.AssociatedInstanceIDs);
        this.setParamSimple(map, prefix + "TargetUin", this.TargetUin);
        this.setParamSimple(map, prefix + "RotationFrequency", this.RotationFrequency);
        this.setParamSimple(map, prefix + "ResourceID", this.ResourceID);
        this.setParamSimple(map, prefix + "RotationBeginTime", this.RotationBeginTime);
        this.setParamSimple(map, prefix + "EncryptType", this.EncryptType);
        this.setParamSimple(map, prefix + "EncryptSwitching", this.EncryptSwitching);
        this.setParamSimple(map, prefix + "CreateUinString", this.CreateUinString);
        this.setParamSimple(map, prefix + "TargetUinString", this.TargetUinString);

    }
}

