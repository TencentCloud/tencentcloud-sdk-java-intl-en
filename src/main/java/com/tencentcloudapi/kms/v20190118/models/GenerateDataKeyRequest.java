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
package com.tencentcloudapi.kms.v20190118.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GenerateDataKeyRequest extends AbstractModel {

    /**
    * <p>Globally unique identifier of the CMK</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>Specifies the encryption algorithm and size for generating the data key. Valid values: AES_128 and AES_256. Either KeySpec or NumberOfBytes must be specified.</p>
    */
    @SerializedName("KeySpec")
    @Expose
    private String KeySpec;

    /**
    * <p>Length of the generated data key. If both NumberOfBytes and KeySpec are specified, NumberOfBytes prevails. The minimum value is 1, and the maximum value is 1024. Either KeySpec or NumberOfBytes must be specified.</p>
    */
    @SerializedName("NumberOfBytes")
    @Expose
    private Long NumberOfBytes;

    /**
    * <p>json string of key/value pairs. If this field is used, the same string must be provided when decrypting the returned DataKey.</p>
    */
    @SerializedName("EncryptionContext")
    @Expose
    private String EncryptionContext;

    /**
    * <p>Public key string in PEM format. RSA2048, RSA3072, RSA4096, and SM2 public keys are supported. It is used to encrypt the Plaintext value in the returned data. If this parameter is left empty, the Plaintext value will not be encrypted.</p>
    */
    @SerializedName("EncryptionPublicKey")
    @Expose
    private String EncryptionPublicKey;

    /**
    * <p>Asymmetric encryption algorithm, used together with EncryptionPublicKey to encrypt the returned data. Currently supported algorithms: SM2 (returns ciphertext in C1C3C2 format), SM2_C1C3C2_ASN1 (returns ciphertext in C1C3C2 ASN1 format), RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256. If this parameter is left empty, SM2 is used by default.</p>
    */
    @SerializedName("EncryptionAlgorithm")
    @Expose
    private String EncryptionAlgorithm;

    /**
    * <p>Indicates whether the generated data key is hosted by KMS. 1: Hosted by KMS. 0: Not hosted by KMS.</p>
    */
    @SerializedName("IsHostedByKms")
    @Expose
    private Long IsHostedByKms;

    /**
    * <p>Name of the data key. This parameter is required when IsHostedByKms is set to 1. When IsHostedByKms is set to 0, this parameter is optional and KMS does not host the key.</p>
    */
    @SerializedName("DataKeyName")
    @Expose
    private String DataKeyName;

    /**
    * <p>Description of the data key, up to 100 bytes</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>HSM cluster ID corresponding to KMS Exclusive Edition. If HsmClusterId is specified, it indicates that the root key is in this cluster, and the system will verify whether KeyId corresponds to HsmClusterId.</p>
    */
    @SerializedName("HsmClusterId")
    @Expose
    private String HsmClusterId;

    /**
    * <p>List of tags. This parameter is valid only when IsHostedByKms=1 and the data key is hosted by kms.</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
     * Get <p>Globally unique identifier of the CMK</p> 
     * @return KeyId <p>Globally unique identifier of the CMK</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>Globally unique identifier of the CMK</p>
     * @param KeyId <p>Globally unique identifier of the CMK</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>Specifies the encryption algorithm and size for generating the data key. Valid values: AES_128 and AES_256. Either KeySpec or NumberOfBytes must be specified.</p> 
     * @return KeySpec <p>Specifies the encryption algorithm and size for generating the data key. Valid values: AES_128 and AES_256. Either KeySpec or NumberOfBytes must be specified.</p>
     */
    public String getKeySpec() {
        return this.KeySpec;
    }

    /**
     * Set <p>Specifies the encryption algorithm and size for generating the data key. Valid values: AES_128 and AES_256. Either KeySpec or NumberOfBytes must be specified.</p>
     * @param KeySpec <p>Specifies the encryption algorithm and size for generating the data key. Valid values: AES_128 and AES_256. Either KeySpec or NumberOfBytes must be specified.</p>
     */
    public void setKeySpec(String KeySpec) {
        this.KeySpec = KeySpec;
    }

    /**
     * Get <p>Length of the generated data key. If both NumberOfBytes and KeySpec are specified, NumberOfBytes prevails. The minimum value is 1, and the maximum value is 1024. Either KeySpec or NumberOfBytes must be specified.</p> 
     * @return NumberOfBytes <p>Length of the generated data key. If both NumberOfBytes and KeySpec are specified, NumberOfBytes prevails. The minimum value is 1, and the maximum value is 1024. Either KeySpec or NumberOfBytes must be specified.</p>
     */
    public Long getNumberOfBytes() {
        return this.NumberOfBytes;
    }

    /**
     * Set <p>Length of the generated data key. If both NumberOfBytes and KeySpec are specified, NumberOfBytes prevails. The minimum value is 1, and the maximum value is 1024. Either KeySpec or NumberOfBytes must be specified.</p>
     * @param NumberOfBytes <p>Length of the generated data key. If both NumberOfBytes and KeySpec are specified, NumberOfBytes prevails. The minimum value is 1, and the maximum value is 1024. Either KeySpec or NumberOfBytes must be specified.</p>
     */
    public void setNumberOfBytes(Long NumberOfBytes) {
        this.NumberOfBytes = NumberOfBytes;
    }

    /**
     * Get <p>json string of key/value pairs. If this field is used, the same string must be provided when decrypting the returned DataKey.</p> 
     * @return EncryptionContext <p>json string of key/value pairs. If this field is used, the same string must be provided when decrypting the returned DataKey.</p>
     */
    public String getEncryptionContext() {
        return this.EncryptionContext;
    }

    /**
     * Set <p>json string of key/value pairs. If this field is used, the same string must be provided when decrypting the returned DataKey.</p>
     * @param EncryptionContext <p>json string of key/value pairs. If this field is used, the same string must be provided when decrypting the returned DataKey.</p>
     */
    public void setEncryptionContext(String EncryptionContext) {
        this.EncryptionContext = EncryptionContext;
    }

    /**
     * Get <p>Public key string in PEM format. RSA2048, RSA3072, RSA4096, and SM2 public keys are supported. It is used to encrypt the Plaintext value in the returned data. If this parameter is left empty, the Plaintext value will not be encrypted.</p> 
     * @return EncryptionPublicKey <p>Public key string in PEM format. RSA2048, RSA3072, RSA4096, and SM2 public keys are supported. It is used to encrypt the Plaintext value in the returned data. If this parameter is left empty, the Plaintext value will not be encrypted.</p>
     */
    public String getEncryptionPublicKey() {
        return this.EncryptionPublicKey;
    }

    /**
     * Set <p>Public key string in PEM format. RSA2048, RSA3072, RSA4096, and SM2 public keys are supported. It is used to encrypt the Plaintext value in the returned data. If this parameter is left empty, the Plaintext value will not be encrypted.</p>
     * @param EncryptionPublicKey <p>Public key string in PEM format. RSA2048, RSA3072, RSA4096, and SM2 public keys are supported. It is used to encrypt the Plaintext value in the returned data. If this parameter is left empty, the Plaintext value will not be encrypted.</p>
     */
    public void setEncryptionPublicKey(String EncryptionPublicKey) {
        this.EncryptionPublicKey = EncryptionPublicKey;
    }

    /**
     * Get <p>Asymmetric encryption algorithm, used together with EncryptionPublicKey to encrypt the returned data. Currently supported algorithms: SM2 (returns ciphertext in C1C3C2 format), SM2_C1C3C2_ASN1 (returns ciphertext in C1C3C2 ASN1 format), RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256. If this parameter is left empty, SM2 is used by default.</p> 
     * @return EncryptionAlgorithm <p>Asymmetric encryption algorithm, used together with EncryptionPublicKey to encrypt the returned data. Currently supported algorithms: SM2 (returns ciphertext in C1C3C2 format), SM2_C1C3C2_ASN1 (returns ciphertext in C1C3C2 ASN1 format), RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256. If this parameter is left empty, SM2 is used by default.</p>
     */
    public String getEncryptionAlgorithm() {
        return this.EncryptionAlgorithm;
    }

    /**
     * Set <p>Asymmetric encryption algorithm, used together with EncryptionPublicKey to encrypt the returned data. Currently supported algorithms: SM2 (returns ciphertext in C1C3C2 format), SM2_C1C3C2_ASN1 (returns ciphertext in C1C3C2 ASN1 format), RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256. If this parameter is left empty, SM2 is used by default.</p>
     * @param EncryptionAlgorithm <p>Asymmetric encryption algorithm, used together with EncryptionPublicKey to encrypt the returned data. Currently supported algorithms: SM2 (returns ciphertext in C1C3C2 format), SM2_C1C3C2_ASN1 (returns ciphertext in C1C3C2 ASN1 format), RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256. If this parameter is left empty, SM2 is used by default.</p>
     */
    public void setEncryptionAlgorithm(String EncryptionAlgorithm) {
        this.EncryptionAlgorithm = EncryptionAlgorithm;
    }

    /**
     * Get <p>Indicates whether the generated data key is hosted by KMS. 1: Hosted by KMS. 0: Not hosted by KMS.</p> 
     * @return IsHostedByKms <p>Indicates whether the generated data key is hosted by KMS. 1: Hosted by KMS. 0: Not hosted by KMS.</p>
     */
    public Long getIsHostedByKms() {
        return this.IsHostedByKms;
    }

    /**
     * Set <p>Indicates whether the generated data key is hosted by KMS. 1: Hosted by KMS. 0: Not hosted by KMS.</p>
     * @param IsHostedByKms <p>Indicates whether the generated data key is hosted by KMS. 1: Hosted by KMS. 0: Not hosted by KMS.</p>
     */
    public void setIsHostedByKms(Long IsHostedByKms) {
        this.IsHostedByKms = IsHostedByKms;
    }

    /**
     * Get <p>Name of the data key. This parameter is required when IsHostedByKms is set to 1. When IsHostedByKms is set to 0, this parameter is optional and KMS does not host the key.</p> 
     * @return DataKeyName <p>Name of the data key. This parameter is required when IsHostedByKms is set to 1. When IsHostedByKms is set to 0, this parameter is optional and KMS does not host the key.</p>
     */
    public String getDataKeyName() {
        return this.DataKeyName;
    }

    /**
     * Set <p>Name of the data key. This parameter is required when IsHostedByKms is set to 1. When IsHostedByKms is set to 0, this parameter is optional and KMS does not host the key.</p>
     * @param DataKeyName <p>Name of the data key. This parameter is required when IsHostedByKms is set to 1. When IsHostedByKms is set to 0, this parameter is optional and KMS does not host the key.</p>
     */
    public void setDataKeyName(String DataKeyName) {
        this.DataKeyName = DataKeyName;
    }

    /**
     * Get <p>Description of the data key, up to 100 bytes</p> 
     * @return Description <p>Description of the data key, up to 100 bytes</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description of the data key, up to 100 bytes</p>
     * @param Description <p>Description of the data key, up to 100 bytes</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>HSM cluster ID corresponding to KMS Exclusive Edition. If HsmClusterId is specified, it indicates that the root key is in this cluster, and the system will verify whether KeyId corresponds to HsmClusterId.</p> 
     * @return HsmClusterId <p>HSM cluster ID corresponding to KMS Exclusive Edition. If HsmClusterId is specified, it indicates that the root key is in this cluster, and the system will verify whether KeyId corresponds to HsmClusterId.</p>
     */
    public String getHsmClusterId() {
        return this.HsmClusterId;
    }

    /**
     * Set <p>HSM cluster ID corresponding to KMS Exclusive Edition. If HsmClusterId is specified, it indicates that the root key is in this cluster, and the system will verify whether KeyId corresponds to HsmClusterId.</p>
     * @param HsmClusterId <p>HSM cluster ID corresponding to KMS Exclusive Edition. If HsmClusterId is specified, it indicates that the root key is in this cluster, and the system will verify whether KeyId corresponds to HsmClusterId.</p>
     */
    public void setHsmClusterId(String HsmClusterId) {
        this.HsmClusterId = HsmClusterId;
    }

    /**
     * Get <p>List of tags. This parameter is valid only when IsHostedByKms=1 and the data key is hosted by kms.</p> 
     * @return Tags <p>List of tags. This parameter is valid only when IsHostedByKms=1 and the data key is hosted by kms.</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>List of tags. This parameter is valid only when IsHostedByKms=1 and the data key is hosted by kms.</p>
     * @param Tags <p>List of tags. This parameter is valid only when IsHostedByKms=1 and the data key is hosted by kms.</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    public GenerateDataKeyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GenerateDataKeyRequest(GenerateDataKeyRequest source) {
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.KeySpec != null) {
            this.KeySpec = new String(source.KeySpec);
        }
        if (source.NumberOfBytes != null) {
            this.NumberOfBytes = new Long(source.NumberOfBytes);
        }
        if (source.EncryptionContext != null) {
            this.EncryptionContext = new String(source.EncryptionContext);
        }
        if (source.EncryptionPublicKey != null) {
            this.EncryptionPublicKey = new String(source.EncryptionPublicKey);
        }
        if (source.EncryptionAlgorithm != null) {
            this.EncryptionAlgorithm = new String(source.EncryptionAlgorithm);
        }
        if (source.IsHostedByKms != null) {
            this.IsHostedByKms = new Long(source.IsHostedByKms);
        }
        if (source.DataKeyName != null) {
            this.DataKeyName = new String(source.DataKeyName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.HsmClusterId != null) {
            this.HsmClusterId = new String(source.HsmClusterId);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "KeySpec", this.KeySpec);
        this.setParamSimple(map, prefix + "NumberOfBytes", this.NumberOfBytes);
        this.setParamSimple(map, prefix + "EncryptionContext", this.EncryptionContext);
        this.setParamSimple(map, prefix + "EncryptionPublicKey", this.EncryptionPublicKey);
        this.setParamSimple(map, prefix + "EncryptionAlgorithm", this.EncryptionAlgorithm);
        this.setParamSimple(map, prefix + "IsHostedByKms", this.IsHostedByKms);
        this.setParamSimple(map, prefix + "DataKeyName", this.DataKeyName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "HsmClusterId", this.HsmClusterId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

