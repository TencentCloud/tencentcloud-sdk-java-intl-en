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

public class CreateSSHKeyPairSecretRequest extends AbstractModel {

    /**
    * <p>Credential name. It must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>ID of the project to which the SSH key pair belongs after creation.</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private Long ProjectId;

    /**
    * <p>Description used to describe the purpose and other details. It can contain up to 2,048 bytes.</p>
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
    * <p>User-defined name of the SSH key pair. It can contain digits, letters, and underscores (_), must start with a digit or letter, and can contain up to 25 characters.</p>
    */
    @SerializedName("SSHKeyName")
    @Expose
    private String SSHKeyName;

    /**
    * <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and a valid HsmClusterId exists in KMS.</p>
    */
    @SerializedName("KmsHsmClusterId")
    @Expose
    private String KmsHsmClusterId;

    /**
    * <p>Credential encryption type</p><p>Valid values:</p><ul><li>0: KMS key</li><li>1: Software key</li></ul><p>Default value: 0</p>
    */
    @SerializedName("EncryptType")
    @Expose
    private Long EncryptType;

    /**
     * Get <p>Credential name. It must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p> 
     * @return SecretName <p>Credential name. It must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>Credential name. It must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p>
     * @param SecretName <p>Credential name. It must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and must start with a letter or digit.</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>ID of the project to which the SSH key pair belongs after creation.</p> 
     * @return ProjectId <p>ID of the project to which the SSH key pair belongs after creation.</p>
     */
    public Long getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>ID of the project to which the SSH key pair belongs after creation.</p>
     * @param ProjectId <p>ID of the project to which the SSH key pair belongs after creation.</p>
     */
    public void setProjectId(Long ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Description used to describe the purpose and other details. It can contain up to 2,048 bytes.</p> 
     * @return Description <p>Description used to describe the purpose and other details. It can contain up to 2,048 bytes.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description used to describe the purpose and other details. It can contain up to 2,048 bytes.</p>
     * @param Description <p>Description used to describe the purpose and other details. It can contain up to 2,048 bytes.</p>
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
     * Get <p>User-defined name of the SSH key pair. It can contain digits, letters, and underscores (_), must start with a digit or letter, and can contain up to 25 characters.</p> 
     * @return SSHKeyName <p>User-defined name of the SSH key pair. It can contain digits, letters, and underscores (_), must start with a digit or letter, and can contain up to 25 characters.</p>
     */
    public String getSSHKeyName() {
        return this.SSHKeyName;
    }

    /**
     * Set <p>User-defined name of the SSH key pair. It can contain digits, letters, and underscores (_), must start with a digit or letter, and can contain up to 25 characters.</p>
     * @param SSHKeyName <p>User-defined name of the SSH key pair. It can contain digits, letters, and underscores (_), must start with a digit or letter, and can contain up to 25 characters.</p>
     */
    public void setSSHKeyName(String SSHKeyName) {
        this.SSHKeyName = SSHKeyName;
    }

    /**
     * Get <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and a valid HsmClusterId exists in KMS.</p> 
     * @return KmsHsmClusterId <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and a valid HsmClusterId exists in KMS.</p>
     */
    public String getKmsHsmClusterId() {
        return this.KmsHsmClusterId;
    }

    /**
     * Set <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and a valid HsmClusterId exists in KMS.</p>
     * @param KmsHsmClusterId <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and a valid HsmClusterId exists in KMS.</p>
     */
    public void setKmsHsmClusterId(String KmsHsmClusterId) {
        this.KmsHsmClusterId = KmsHsmClusterId;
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

    public CreateSSHKeyPairSecretRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateSSHKeyPairSecretRequest(CreateSSHKeyPairSecretRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new Long(source.ProjectId);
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
        if (source.SSHKeyName != null) {
            this.SSHKeyName = new String(source.SSHKeyName);
        }
        if (source.KmsHsmClusterId != null) {
            this.KmsHsmClusterId = new String(source.KmsHsmClusterId);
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
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "KmsKeyId", this.KmsKeyId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "SSHKeyName", this.SSHKeyName);
        this.setParamSimple(map, prefix + "KmsHsmClusterId", this.KmsHsmClusterId);
        this.setParamSimple(map, prefix + "EncryptType", this.EncryptType);

    }
}

