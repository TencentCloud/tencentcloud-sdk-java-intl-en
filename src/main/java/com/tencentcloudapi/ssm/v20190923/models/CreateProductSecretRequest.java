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

public class CreateProductSecretRequest extends AbstractModel {

    /**
    * <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>Prefix of the user account name, specified by the user. It can contain up to 8 characters.<br>Valid characters:<br>Digits: [0, 9]<br>Lowercase letters: [a, z]<br>Uppercase letters: [A, Z]<br>Special characters (English symbols): Underscore (_)<br>The prefix must start with an uppercase or lowercase letter.</p>
    */
    @SerializedName("UserNamePrefix")
    @Expose
    private String UserNamePrefix;

    /**
    * <p>Name of the cloud service bound to the credential, such as Mysql. You can call the DescribeSupportedProducts API to obtain the supported cloud service names.</p>
    */
    @SerializedName("ProductName")
    @Expose
    private String ProductName;

    /**
    * <p>Cloud service instance ID.</p>
    */
    @SerializedName("InstanceID")
    @Expose
    private String InstanceID;

    /**
    * <p>Domain name of the account, in IP format. % is supported.</p>
    */
    @SerializedName("Domains")
    @Expose
    private String [] Domains;

    /**
    * <p>List of permissions to grant when binding the credential to a cloud service instance.</p>
    */
    @SerializedName("PrivilegesList")
    @Expose
    private ProductPrivilegeUnit [] PrivilegesList;

    /**
    * <p>Description used to describe the purpose in detail, up to 2048 bytes.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Specifies the KMS CMK used to encrypt the credential.<br>If this parameter is empty, the CMK created by Secrets Manager by default is used for encryption.<br>You can also specify a KMS CMK created in the same region for encryption.</p>
    */
    @SerializedName("KmsKeyId")
    @Expose
    private String KmsKeyId;

    /**
    * <p>Tag list.</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>User-defined rotation start time in the format of 2006-01-02 15:04:05.<br>This parameter is required when EnableRotation is True.</p>
    */
    @SerializedName("RotationBeginTime")
    @Expose
    private String RotationBeginTime;

    /**
    * <p>Specifies whether to enable rotation.<br>True: Enable<br>False: Disable<br>If this parameter is not specified, False is used by default.</p>
    */
    @SerializedName("EnableRotation")
    @Expose
    private Boolean EnableRotation;

    /**
    * <p>Rotation period in days. Default value: 1.</p>
    */
    @SerializedName("RotationFrequency")
    @Expose
    private Long RotationFrequency;

    /**
    * <p>ID of the dedicated KMS cluster. This parameter is valid when KmsKeyId is empty and a valid HsmClusterId exists in the user's KMS.</p>
    */
    @SerializedName("KmsHsmClusterId")
    @Expose
    private String KmsHsmClusterId;

    /**
    * <p>Account remarks</p>
    */
    @SerializedName("AccountRemark")
    @Expose
    private String AccountRemark;

    /**
    * <p>Database account type. This parameter is used only when creating SQL Server credentials. Only L3 is supported.</p><p>Valid values:</p><ul><li>L3: Account with regular permissions</li></ul>
    */
    @SerializedName("AccountType")
    @Expose
    private String AccountType;

    /**
    * <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key</li><li>1: Software key</li></ul><p>Default value: 0</p>
    */
    @SerializedName("EncryptType")
    @Expose
    private Long EncryptType;

    /**
     * Get <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p> 
     * @return SecretName <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p>
     * @param SecretName <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>Prefix of the user account name, specified by the user. It can contain up to 8 characters.<br>Valid characters:<br>Digits: [0, 9]<br>Lowercase letters: [a, z]<br>Uppercase letters: [A, Z]<br>Special characters (English symbols): Underscore (_)<br>The prefix must start with an uppercase or lowercase letter.</p> 
     * @return UserNamePrefix <p>Prefix of the user account name, specified by the user. It can contain up to 8 characters.<br>Valid characters:<br>Digits: [0, 9]<br>Lowercase letters: [a, z]<br>Uppercase letters: [A, Z]<br>Special characters (English symbols): Underscore (_)<br>The prefix must start with an uppercase or lowercase letter.</p>
     */
    public String getUserNamePrefix() {
        return this.UserNamePrefix;
    }

    /**
     * Set <p>Prefix of the user account name, specified by the user. It can contain up to 8 characters.<br>Valid characters:<br>Digits: [0, 9]<br>Lowercase letters: [a, z]<br>Uppercase letters: [A, Z]<br>Special characters (English symbols): Underscore (_)<br>The prefix must start with an uppercase or lowercase letter.</p>
     * @param UserNamePrefix <p>Prefix of the user account name, specified by the user. It can contain up to 8 characters.<br>Valid characters:<br>Digits: [0, 9]<br>Lowercase letters: [a, z]<br>Uppercase letters: [A, Z]<br>Special characters (English symbols): Underscore (_)<br>The prefix must start with an uppercase or lowercase letter.</p>
     */
    public void setUserNamePrefix(String UserNamePrefix) {
        this.UserNamePrefix = UserNamePrefix;
    }

    /**
     * Get <p>Name of the cloud service bound to the credential, such as Mysql. You can call the DescribeSupportedProducts API to obtain the supported cloud service names.</p> 
     * @return ProductName <p>Name of the cloud service bound to the credential, such as Mysql. You can call the DescribeSupportedProducts API to obtain the supported cloud service names.</p>
     */
    public String getProductName() {
        return this.ProductName;
    }

    /**
     * Set <p>Name of the cloud service bound to the credential, such as Mysql. You can call the DescribeSupportedProducts API to obtain the supported cloud service names.</p>
     * @param ProductName <p>Name of the cloud service bound to the credential, such as Mysql. You can call the DescribeSupportedProducts API to obtain the supported cloud service names.</p>
     */
    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    /**
     * Get <p>Cloud service instance ID.</p> 
     * @return InstanceID <p>Cloud service instance ID.</p>
     */
    public String getInstanceID() {
        return this.InstanceID;
    }

    /**
     * Set <p>Cloud service instance ID.</p>
     * @param InstanceID <p>Cloud service instance ID.</p>
     */
    public void setInstanceID(String InstanceID) {
        this.InstanceID = InstanceID;
    }

    /**
     * Get <p>Domain name of the account, in IP format. % is supported.</p> 
     * @return Domains <p>Domain name of the account, in IP format. % is supported.</p>
     */
    public String [] getDomains() {
        return this.Domains;
    }

    /**
     * Set <p>Domain name of the account, in IP format. % is supported.</p>
     * @param Domains <p>Domain name of the account, in IP format. % is supported.</p>
     */
    public void setDomains(String [] Domains) {
        this.Domains = Domains;
    }

    /**
     * Get <p>List of permissions to grant when binding the credential to a cloud service instance.</p> 
     * @return PrivilegesList <p>List of permissions to grant when binding the credential to a cloud service instance.</p>
     */
    public ProductPrivilegeUnit [] getPrivilegesList() {
        return this.PrivilegesList;
    }

    /**
     * Set <p>List of permissions to grant when binding the credential to a cloud service instance.</p>
     * @param PrivilegesList <p>List of permissions to grant when binding the credential to a cloud service instance.</p>
     */
    public void setPrivilegesList(ProductPrivilegeUnit [] PrivilegesList) {
        this.PrivilegesList = PrivilegesList;
    }

    /**
     * Get <p>Description used to describe the purpose in detail, up to 2048 bytes.</p> 
     * @return Description <p>Description used to describe the purpose in detail, up to 2048 bytes.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description used to describe the purpose in detail, up to 2048 bytes.</p>
     * @param Description <p>Description used to describe the purpose in detail, up to 2048 bytes.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Specifies the KMS CMK used to encrypt the credential.<br>If this parameter is empty, the CMK created by Secrets Manager by default is used for encryption.<br>You can also specify a KMS CMK created in the same region for encryption.</p> 
     * @return KmsKeyId <p>Specifies the KMS CMK used to encrypt the credential.<br>If this parameter is empty, the CMK created by Secrets Manager by default is used for encryption.<br>You can also specify a KMS CMK created in the same region for encryption.</p>
     */
    public String getKmsKeyId() {
        return this.KmsKeyId;
    }

    /**
     * Set <p>Specifies the KMS CMK used to encrypt the credential.<br>If this parameter is empty, the CMK created by Secrets Manager by default is used for encryption.<br>You can also specify a KMS CMK created in the same region for encryption.</p>
     * @param KmsKeyId <p>Specifies the KMS CMK used to encrypt the credential.<br>If this parameter is empty, the CMK created by Secrets Manager by default is used for encryption.<br>You can also specify a KMS CMK created in the same region for encryption.</p>
     */
    public void setKmsKeyId(String KmsKeyId) {
        this.KmsKeyId = KmsKeyId;
    }

    /**
     * Get <p>Tag list.</p> 
     * @return Tags <p>Tag list.</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Tag list.</p>
     * @param Tags <p>Tag list.</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>User-defined rotation start time in the format of 2006-01-02 15:04:05.<br>This parameter is required when EnableRotation is True.</p> 
     * @return RotationBeginTime <p>User-defined rotation start time in the format of 2006-01-02 15:04:05.<br>This parameter is required when EnableRotation is True.</p>
     */
    public String getRotationBeginTime() {
        return this.RotationBeginTime;
    }

    /**
     * Set <p>User-defined rotation start time in the format of 2006-01-02 15:04:05.<br>This parameter is required when EnableRotation is True.</p>
     * @param RotationBeginTime <p>User-defined rotation start time in the format of 2006-01-02 15:04:05.<br>This parameter is required when EnableRotation is True.</p>
     */
    public void setRotationBeginTime(String RotationBeginTime) {
        this.RotationBeginTime = RotationBeginTime;
    }

    /**
     * Get <p>Specifies whether to enable rotation.<br>True: Enable<br>False: Disable<br>If this parameter is not specified, False is used by default.</p> 
     * @return EnableRotation <p>Specifies whether to enable rotation.<br>True: Enable<br>False: Disable<br>If this parameter is not specified, False is used by default.</p>
     */
    public Boolean getEnableRotation() {
        return this.EnableRotation;
    }

    /**
     * Set <p>Specifies whether to enable rotation.<br>True: Enable<br>False: Disable<br>If this parameter is not specified, False is used by default.</p>
     * @param EnableRotation <p>Specifies whether to enable rotation.<br>True: Enable<br>False: Disable<br>If this parameter is not specified, False is used by default.</p>
     */
    public void setEnableRotation(Boolean EnableRotation) {
        this.EnableRotation = EnableRotation;
    }

    /**
     * Get <p>Rotation period in days. Default value: 1.</p> 
     * @return RotationFrequency <p>Rotation period in days. Default value: 1.</p>
     */
    public Long getRotationFrequency() {
        return this.RotationFrequency;
    }

    /**
     * Set <p>Rotation period in days. Default value: 1.</p>
     * @param RotationFrequency <p>Rotation period in days. Default value: 1.</p>
     */
    public void setRotationFrequency(Long RotationFrequency) {
        this.RotationFrequency = RotationFrequency;
    }

    /**
     * Get <p>ID of the dedicated KMS cluster. This parameter is valid when KmsKeyId is empty and a valid HsmClusterId exists in the user's KMS.</p> 
     * @return KmsHsmClusterId <p>ID of the dedicated KMS cluster. This parameter is valid when KmsKeyId is empty and a valid HsmClusterId exists in the user's KMS.</p>
     */
    public String getKmsHsmClusterId() {
        return this.KmsHsmClusterId;
    }

    /**
     * Set <p>ID of the dedicated KMS cluster. This parameter is valid when KmsKeyId is empty and a valid HsmClusterId exists in the user's KMS.</p>
     * @param KmsHsmClusterId <p>ID of the dedicated KMS cluster. This parameter is valid when KmsKeyId is empty and a valid HsmClusterId exists in the user's KMS.</p>
     */
    public void setKmsHsmClusterId(String KmsHsmClusterId) {
        this.KmsHsmClusterId = KmsHsmClusterId;
    }

    /**
     * Get <p>Account remarks</p> 
     * @return AccountRemark <p>Account remarks</p>
     */
    public String getAccountRemark() {
        return this.AccountRemark;
    }

    /**
     * Set <p>Account remarks</p>
     * @param AccountRemark <p>Account remarks</p>
     */
    public void setAccountRemark(String AccountRemark) {
        this.AccountRemark = AccountRemark;
    }

    /**
     * Get <p>Database account type. This parameter is used only when creating SQL Server credentials. Only L3 is supported.</p><p>Valid values:</p><ul><li>L3: Account with regular permissions</li></ul> 
     * @return AccountType <p>Database account type. This parameter is used only when creating SQL Server credentials. Only L3 is supported.</p><p>Valid values:</p><ul><li>L3: Account with regular permissions</li></ul>
     */
    public String getAccountType() {
        return this.AccountType;
    }

    /**
     * Set <p>Database account type. This parameter is used only when creating SQL Server credentials. Only L3 is supported.</p><p>Valid values:</p><ul><li>L3: Account with regular permissions</li></ul>
     * @param AccountType <p>Database account type. This parameter is used only when creating SQL Server credentials. Only L3 is supported.</p><p>Valid values:</p><ul><li>L3: Account with regular permissions</li></ul>
     */
    public void setAccountType(String AccountType) {
        this.AccountType = AccountType;
    }

    /**
     * Get <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key</li><li>1: Software key</li></ul><p>Default value: 0</p> 
     * @return EncryptType <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key</li><li>1: Software key</li></ul><p>Default value: 0</p>
     */
    public Long getEncryptType() {
        return this.EncryptType;
    }

    /**
     * Set <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key</li><li>1: Software key</li></ul><p>Default value: 0</p>
     * @param EncryptType <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key</li><li>1: Software key</li></ul><p>Default value: 0</p>
     */
    public void setEncryptType(Long EncryptType) {
        this.EncryptType = EncryptType;
    }

    public CreateProductSecretRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateProductSecretRequest(CreateProductSecretRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.UserNamePrefix != null) {
            this.UserNamePrefix = new String(source.UserNamePrefix);
        }
        if (source.ProductName != null) {
            this.ProductName = new String(source.ProductName);
        }
        if (source.InstanceID != null) {
            this.InstanceID = new String(source.InstanceID);
        }
        if (source.Domains != null) {
            this.Domains = new String[source.Domains.length];
            for (int i = 0; i < source.Domains.length; i++) {
                this.Domains[i] = new String(source.Domains[i]);
            }
        }
        if (source.PrivilegesList != null) {
            this.PrivilegesList = new ProductPrivilegeUnit[source.PrivilegesList.length];
            for (int i = 0; i < source.PrivilegesList.length; i++) {
                this.PrivilegesList[i] = new ProductPrivilegeUnit(source.PrivilegesList[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.KmsKeyId != null) {
            this.KmsKeyId = new String(source.KmsKeyId);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.RotationBeginTime != null) {
            this.RotationBeginTime = new String(source.RotationBeginTime);
        }
        if (source.EnableRotation != null) {
            this.EnableRotation = new Boolean(source.EnableRotation);
        }
        if (source.RotationFrequency != null) {
            this.RotationFrequency = new Long(source.RotationFrequency);
        }
        if (source.KmsHsmClusterId != null) {
            this.KmsHsmClusterId = new String(source.KmsHsmClusterId);
        }
        if (source.AccountRemark != null) {
            this.AccountRemark = new String(source.AccountRemark);
        }
        if (source.AccountType != null) {
            this.AccountType = new String(source.AccountType);
        }
        if (source.EncryptType != null) {
            this.EncryptType = new Long(source.EncryptType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecretName", this.SecretName);
        this.setParamSimple(map, prefix + "UserNamePrefix", this.UserNamePrefix);
        this.setParamSimple(map, prefix + "ProductName", this.ProductName);
        this.setParamSimple(map, prefix + "InstanceID", this.InstanceID);
        this.setParamArraySimple(map, prefix + "Domains.", this.Domains);
        this.setParamArrayObj(map, prefix + "PrivilegesList.", this.PrivilegesList);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "KmsKeyId", this.KmsKeyId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "RotationBeginTime", this.RotationBeginTime);
        this.setParamSimple(map, prefix + "EnableRotation", this.EnableRotation);
        this.setParamSimple(map, prefix + "RotationFrequency", this.RotationFrequency);
        this.setParamSimple(map, prefix + "KmsHsmClusterId", this.KmsHsmClusterId);
        this.setParamSimple(map, prefix + "AccountRemark", this.AccountRemark);
        this.setParamSimple(map, prefix + "AccountType", this.AccountType);
        this.setParamSimple(map, prefix + "EncryptType", this.EncryptType);

    }
}

