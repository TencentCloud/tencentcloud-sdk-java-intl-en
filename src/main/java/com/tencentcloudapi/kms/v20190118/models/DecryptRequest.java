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

public class DecryptRequest extends AbstractModel {

    /**
    * <p>Ciphertext data to be decrypted</p>
    */
    @SerializedName("CiphertextBlob")
    @Expose
    private String CiphertextBlob;

    /**
    * <p>json string of key/value pairs. If this parameter is specified in Encrypt, the same parameter must be provided when calling the Decrypt API. A maximum of 1,024 characters is supported.</p>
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
     * Get <p>Ciphertext data to be decrypted</p> 
     * @return CiphertextBlob <p>Ciphertext data to be decrypted</p>
     */
    public String getCiphertextBlob() {
        return this.CiphertextBlob;
    }

    /**
     * Set <p>Ciphertext data to be decrypted</p>
     * @param CiphertextBlob <p>Ciphertext data to be decrypted</p>
     */
    public void setCiphertextBlob(String CiphertextBlob) {
        this.CiphertextBlob = CiphertextBlob;
    }

    /**
     * Get <p>json string of key/value pairs. If this parameter is specified in Encrypt, the same parameter must be provided when calling the Decrypt API. A maximum of 1,024 characters is supported.</p> 
     * @return EncryptionContext <p>json string of key/value pairs. If this parameter is specified in Encrypt, the same parameter must be provided when calling the Decrypt API. A maximum of 1,024 characters is supported.</p>
     */
    public String getEncryptionContext() {
        return this.EncryptionContext;
    }

    /**
     * Set <p>json string of key/value pairs. If this parameter is specified in Encrypt, the same parameter must be provided when calling the Decrypt API. A maximum of 1,024 characters is supported.</p>
     * @param EncryptionContext <p>json string of key/value pairs. If this parameter is specified in Encrypt, the same parameter must be provided when calling the Decrypt API. A maximum of 1,024 characters is supported.</p>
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

    public DecryptRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DecryptRequest(DecryptRequest source) {
        if (source.CiphertextBlob != null) {
            this.CiphertextBlob = new String(source.CiphertextBlob);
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
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CiphertextBlob", this.CiphertextBlob);
        this.setParamSimple(map, prefix + "EncryptionContext", this.EncryptionContext);
        this.setParamSimple(map, prefix + "EncryptionPublicKey", this.EncryptionPublicKey);
        this.setParamSimple(map, prefix + "EncryptionAlgorithm", this.EncryptionAlgorithm);

    }
}

