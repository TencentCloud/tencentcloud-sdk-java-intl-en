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

public class CreateSecretRequest extends AbstractModel {

    /**
    * <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and the first character must be a letter or digit. Once created, it cannot be modified.</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>Credential version, which is used together with SecretName to query credential information. It can contain up to 64 bytes and can contain only letters, digits, hyphens (-), underscores (_), and periods (.), and must start with a letter or digit. If it is empty, the default initial credential version is used. This parameter is optional. If it is empty or the credential is a cloud product credential, the version defaults to SSM_Current.</p>
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
    * <p>Description, which is used to describe the purpose in detail. It can contain up to 2048 bytes.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Specifies the KMS CMK used to encrypt the credential. If it is empty, the CMK created by Secrets Manager by default is used for encryption. You can also specify a KMS CMK created by yourself in the same region for encryption.</p>
    */
    @SerializedName("KmsKeyId")
    @Expose
    private String KmsKeyId;

    /**
    * <p>Credential type. The default value is 0, which indicates a custom credential.</p>
    */
    @SerializedName("SecretType")
    @Expose
    private Long SecretType;

    /**
    * <p>Plaintext of the binary credential after base64 encoding. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p>
    */
    @SerializedName("SecretBinary")
    @Expose
    private String SecretBinary;

    /**
    * <p>Plaintext of the text credential, which does not need to be base64 encoded. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p>
    */
    @SerializedName("SecretString")
    @Expose
    private String SecretString;

    /**
    * <p>JSON string used to specify additional configuration for a specific credential type.</p>
    */
    @SerializedName("AdditionalConfig")
    @Expose
    private String AdditionalConfig;

    /**
    * <p>Tag list.</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and the user's KMS has a valid HsmClusterId.</p>
    */
    @SerializedName("KmsHsmClusterId")
    @Expose
    private String KmsHsmClusterId;

    /**
    * <p>Credential encryption type.</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Software key encryption</li></ul>
    */
    @SerializedName("EncryptType")
    @Expose
    private Long EncryptType;

    /**
     * Get <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and the first character must be a letter or digit. Once created, it cannot be modified.</p> 
     * @return SecretName <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and the first character must be a letter or digit. Once created, it cannot be modified.</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and the first character must be a letter or digit. Once created, it cannot be modified.</p>
     * @param SecretName <p>Credential name, which must be unique within the same region and can contain up to 128 bytes. It can contain only letters, digits, hyphens (-), and underscores (_), and the first character must be a letter or digit. Once created, it cannot be modified.</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>Credential version, which is used together with SecretName to query credential information. It can contain up to 64 bytes and can contain only letters, digits, hyphens (-), underscores (_), and periods (.), and must start with a letter or digit. If it is empty, the default initial credential version is used. This parameter is optional. If it is empty or the credential is a cloud product credential, the version defaults to SSM_Current.</p> 
     * @return VersionId <p>Credential version, which is used together with SecretName to query credential information. It can contain up to 64 bytes and can contain only letters, digits, hyphens (-), underscores (_), and periods (.), and must start with a letter or digit. If it is empty, the default initial credential version is used. This parameter is optional. If it is empty or the credential is a cloud product credential, the version defaults to SSM_Current.</p>
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set <p>Credential version, which is used together with SecretName to query credential information. It can contain up to 64 bytes and can contain only letters, digits, hyphens (-), underscores (_), and periods (.), and must start with a letter or digit. If it is empty, the default initial credential version is used. This parameter is optional. If it is empty or the credential is a cloud product credential, the version defaults to SSM_Current.</p>
     * @param VersionId <p>Credential version, which is used together with SecretName to query credential information. It can contain up to 64 bytes and can contain only letters, digits, hyphens (-), underscores (_), and periods (.), and must start with a letter or digit. If it is empty, the default initial credential version is used. This parameter is optional. If it is empty or the credential is a cloud product credential, the version defaults to SSM_Current.</p>
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    /**
     * Get <p>Description, which is used to describe the purpose in detail. It can contain up to 2048 bytes.</p> 
     * @return Description <p>Description, which is used to describe the purpose in detail. It can contain up to 2048 bytes.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description, which is used to describe the purpose in detail. It can contain up to 2048 bytes.</p>
     * @param Description <p>Description, which is used to describe the purpose in detail. It can contain up to 2048 bytes.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Specifies the KMS CMK used to encrypt the credential. If it is empty, the CMK created by Secrets Manager by default is used for encryption. You can also specify a KMS CMK created by yourself in the same region for encryption.</p> 
     * @return KmsKeyId <p>Specifies the KMS CMK used to encrypt the credential. If it is empty, the CMK created by Secrets Manager by default is used for encryption. You can also specify a KMS CMK created by yourself in the same region for encryption.</p>
     */
    public String getKmsKeyId() {
        return this.KmsKeyId;
    }

    /**
     * Set <p>Specifies the KMS CMK used to encrypt the credential. If it is empty, the CMK created by Secrets Manager by default is used for encryption. You can also specify a KMS CMK created by yourself in the same region for encryption.</p>
     * @param KmsKeyId <p>Specifies the KMS CMK used to encrypt the credential. If it is empty, the CMK created by Secrets Manager by default is used for encryption. You can also specify a KMS CMK created by yourself in the same region for encryption.</p>
     */
    public void setKmsKeyId(String KmsKeyId) {
        this.KmsKeyId = KmsKeyId;
    }

    /**
     * Get <p>Credential type. The default value is 0, which indicates a custom credential.</p> 
     * @return SecretType <p>Credential type. The default value is 0, which indicates a custom credential.</p>
     */
    public Long getSecretType() {
        return this.SecretType;
    }

    /**
     * Set <p>Credential type. The default value is 0, which indicates a custom credential.</p>
     * @param SecretType <p>Credential type. The default value is 0, which indicates a custom credential.</p>
     */
    public void setSecretType(Long SecretType) {
        this.SecretType = SecretType;
    }

    /**
     * Get <p>Plaintext of the binary credential after base64 encoding. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p> 
     * @return SecretBinary <p>Plaintext of the binary credential after base64 encoding. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p>
     */
    public String getSecretBinary() {
        return this.SecretBinary;
    }

    /**
     * Set <p>Plaintext of the binary credential after base64 encoding. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p>
     * @param SecretBinary <p>Plaintext of the binary credential after base64 encoding. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p>
     */
    public void setSecretBinary(String SecretBinary) {
        this.SecretBinary = SecretBinary;
    }

    /**
     * Get <p>Plaintext of the text credential, which does not need to be base64 encoded. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p> 
     * @return SecretString <p>Plaintext of the text credential, which does not need to be base64 encoded. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p>
     */
    public String getSecretString() {
        return this.SecretString;
    }

    /**
     * Set <p>Plaintext of the text credential, which does not need to be base64 encoded. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p>
     * @param SecretString <p>Plaintext of the text credential, which does not need to be base64 encoded. You must set either SecretBinary or SecretString, but not both. The maximum size is 32 KB.</p>
     */
    public void setSecretString(String SecretString) {
        this.SecretString = SecretString;
    }

    /**
     * Get <p>JSON string used to specify additional configuration for a specific credential type.</p> 
     * @return AdditionalConfig <p>JSON string used to specify additional configuration for a specific credential type.</p>
     */
    public String getAdditionalConfig() {
        return this.AdditionalConfig;
    }

    /**
     * Set <p>JSON string used to specify additional configuration for a specific credential type.</p>
     * @param AdditionalConfig <p>JSON string used to specify additional configuration for a specific credential type.</p>
     */
    public void setAdditionalConfig(String AdditionalConfig) {
        this.AdditionalConfig = AdditionalConfig;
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
     * Get <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and the user's KMS has a valid HsmClusterId.</p> 
     * @return KmsHsmClusterId <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and the user's KMS has a valid HsmClusterId.</p>
     */
    public String getKmsHsmClusterId() {
        return this.KmsHsmClusterId;
    }

    /**
     * Set <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and the user's KMS has a valid HsmClusterId.</p>
     * @param KmsHsmClusterId <p>ID of the dedicated KMS cluster. This parameter is valid only when KmsKeyId is empty and the user's KMS has a valid HsmClusterId.</p>
     */
    public void setKmsHsmClusterId(String KmsHsmClusterId) {
        this.KmsHsmClusterId = KmsHsmClusterId;
    }

    /**
     * Get <p>Credential encryption type.</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Software key encryption</li></ul> 
     * @return EncryptType <p>Credential encryption type.</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Software key encryption</li></ul>
     */
    public Long getEncryptType() {
        return this.EncryptType;
    }

    /**
     * Set <p>Credential encryption type.</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Software key encryption</li></ul>
     * @param EncryptType <p>Credential encryption type.</p><p>Valid values:</p><ul><li>0: KMS key encryption</li><li>1: Software key encryption</li></ul>
     */
    public void setEncryptType(Long EncryptType) {
        this.EncryptType = EncryptType;
    }

    public CreateSecretRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateSecretRequest(CreateSecretRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.KmsKeyId != null) {
            this.KmsKeyId = new String(source.KmsKeyId);
        }
        if (source.SecretType != null) {
            this.SecretType = new Long(source.SecretType);
        }
        if (source.SecretBinary != null) {
            this.SecretBinary = new String(source.SecretBinary);
        }
        if (source.SecretString != null) {
            this.SecretString = new String(source.SecretString);
        }
        if (source.AdditionalConfig != null) {
            this.AdditionalConfig = new String(source.AdditionalConfig);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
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
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "KmsKeyId", this.KmsKeyId);
        this.setParamSimple(map, prefix + "SecretType", this.SecretType);
        this.setParamSimple(map, prefix + "SecretBinary", this.SecretBinary);
        this.setParamSimple(map, prefix + "SecretString", this.SecretString);
        this.setParamSimple(map, prefix + "AdditionalConfig", this.AdditionalConfig);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "KmsHsmClusterId", this.KmsHsmClusterId);
        this.setParamSimple(map, prefix + "EncryptType", this.EncryptType);

    }
}

