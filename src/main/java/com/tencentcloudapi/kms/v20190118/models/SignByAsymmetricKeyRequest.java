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

public class SignByAsymmetricKeyRequest extends AbstractModel {

    /**
    * <p>Signature algorithm. Supported algorithms: SM2DSA, ECC_P256_R1, ECDSA384_SHA384, RSA_PSS_SHA_256, RSA_PKCS1_SHA_256, RSA_PSS_SHA_384, RSA_PKCS1_SHA_384, RSA_PSS_SHA_512, RSA_PKCS1_SHA_512, ECC_SECG_P256K1, ECC_NIST_P521, ED25519, ML_DSA_SHAKE_256 (signature verification algorithm for ML-DSA), and more. For more supported algorithms, call the ListAlgorithms API.</p>
    */
    @SerializedName("Algorithm")
    @Expose
    private String Algorithm;

    /**
    * <p>Message original text or message digest. If the message original text is provided, its length (before Base64 encoding) cannot exceed 4096 bytes. If the message digest is provided, its length (before Base64 encoding) must be 32 bytes.</p>
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * <p>Unique identifier of the key</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>Message type: RAW, DIGEST, EXTERNAL_MU. EXTERNAL_MU is a 64-byte external μ signature. The calculation method of EXTERNAL_MU is as follows:<br>M′ = 0x00 || 0x00 || M<br>μ = SHAKE256(SHAKE256(pk_raw, 64) || 0x00 || 0x00 || M, 64) </p><p>The two zero bytes represent the domain separator and the length of the empty context respectively. M is the message bytes. pk_raw is the pkEncode(ρ, t1) output of FIPS 204, that is, the complete 32-byte ρ concatenated with the canonical packed encoding of all t1 polynomials. It is the complete raw public key bytes extracted from the SPKI. || represents byte concatenation, and SHAKE256(X, 64) means outputting 64 bytes. If not passed, the default is RAW, indicating the original message.</p>
    */
    @SerializedName("MessageType")
    @Expose
    private String MessageType;

    /**
     * Get <p>Signature algorithm. Supported algorithms: SM2DSA, ECC_P256_R1, ECDSA384_SHA384, RSA_PSS_SHA_256, RSA_PKCS1_SHA_256, RSA_PSS_SHA_384, RSA_PKCS1_SHA_384, RSA_PSS_SHA_512, RSA_PKCS1_SHA_512, ECC_SECG_P256K1, ECC_NIST_P521, ED25519, ML_DSA_SHAKE_256 (signature verification algorithm for ML-DSA), and more. For more supported algorithms, call the ListAlgorithms API.</p> 
     * @return Algorithm <p>Signature algorithm. Supported algorithms: SM2DSA, ECC_P256_R1, ECDSA384_SHA384, RSA_PSS_SHA_256, RSA_PKCS1_SHA_256, RSA_PSS_SHA_384, RSA_PKCS1_SHA_384, RSA_PSS_SHA_512, RSA_PKCS1_SHA_512, ECC_SECG_P256K1, ECC_NIST_P521, ED25519, ML_DSA_SHAKE_256 (signature verification algorithm for ML-DSA), and more. For more supported algorithms, call the ListAlgorithms API.</p>
     */
    public String getAlgorithm() {
        return this.Algorithm;
    }

    /**
     * Set <p>Signature algorithm. Supported algorithms: SM2DSA, ECC_P256_R1, ECDSA384_SHA384, RSA_PSS_SHA_256, RSA_PKCS1_SHA_256, RSA_PSS_SHA_384, RSA_PKCS1_SHA_384, RSA_PSS_SHA_512, RSA_PKCS1_SHA_512, ECC_SECG_P256K1, ECC_NIST_P521, ED25519, ML_DSA_SHAKE_256 (signature verification algorithm for ML-DSA), and more. For more supported algorithms, call the ListAlgorithms API.</p>
     * @param Algorithm <p>Signature algorithm. Supported algorithms: SM2DSA, ECC_P256_R1, ECDSA384_SHA384, RSA_PSS_SHA_256, RSA_PKCS1_SHA_256, RSA_PSS_SHA_384, RSA_PKCS1_SHA_384, RSA_PSS_SHA_512, RSA_PKCS1_SHA_512, ECC_SECG_P256K1, ECC_NIST_P521, ED25519, ML_DSA_SHAKE_256 (signature verification algorithm for ML-DSA), and more. For more supported algorithms, call the ListAlgorithms API.</p>
     */
    public void setAlgorithm(String Algorithm) {
        this.Algorithm = Algorithm;
    }

    /**
     * Get <p>Message original text or message digest. If the message original text is provided, its length (before Base64 encoding) cannot exceed 4096 bytes. If the message digest is provided, its length (before Base64 encoding) must be 32 bytes.</p> 
     * @return Message <p>Message original text or message digest. If the message original text is provided, its length (before Base64 encoding) cannot exceed 4096 bytes. If the message digest is provided, its length (before Base64 encoding) must be 32 bytes.</p>
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>Message original text or message digest. If the message original text is provided, its length (before Base64 encoding) cannot exceed 4096 bytes. If the message digest is provided, its length (before Base64 encoding) must be 32 bytes.</p>
     * @param Message <p>Message original text or message digest. If the message original text is provided, its length (before Base64 encoding) cannot exceed 4096 bytes. If the message digest is provided, its length (before Base64 encoding) must be 32 bytes.</p>
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get <p>Unique identifier of the key</p> 
     * @return KeyId <p>Unique identifier of the key</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>Unique identifier of the key</p>
     * @param KeyId <p>Unique identifier of the key</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>Message type: RAW, DIGEST, EXTERNAL_MU. EXTERNAL_MU is a 64-byte external μ signature. The calculation method of EXTERNAL_MU is as follows:<br>M′ = 0x00 || 0x00 || M<br>μ = SHAKE256(SHAKE256(pk_raw, 64) || 0x00 || 0x00 || M, 64) </p><p>The two zero bytes represent the domain separator and the length of the empty context respectively. M is the message bytes. pk_raw is the pkEncode(ρ, t1) output of FIPS 204, that is, the complete 32-byte ρ concatenated with the canonical packed encoding of all t1 polynomials. It is the complete raw public key bytes extracted from the SPKI. || represents byte concatenation, and SHAKE256(X, 64) means outputting 64 bytes. If not passed, the default is RAW, indicating the original message.</p> 
     * @return MessageType <p>Message type: RAW, DIGEST, EXTERNAL_MU. EXTERNAL_MU is a 64-byte external μ signature. The calculation method of EXTERNAL_MU is as follows:<br>M′ = 0x00 || 0x00 || M<br>μ = SHAKE256(SHAKE256(pk_raw, 64) || 0x00 || 0x00 || M, 64) </p><p>The two zero bytes represent the domain separator and the length of the empty context respectively. M is the message bytes. pk_raw is the pkEncode(ρ, t1) output of FIPS 204, that is, the complete 32-byte ρ concatenated with the canonical packed encoding of all t1 polynomials. It is the complete raw public key bytes extracted from the SPKI. || represents byte concatenation, and SHAKE256(X, 64) means outputting 64 bytes. If not passed, the default is RAW, indicating the original message.</p>
     */
    public String getMessageType() {
        return this.MessageType;
    }

    /**
     * Set <p>Message type: RAW, DIGEST, EXTERNAL_MU. EXTERNAL_MU is a 64-byte external μ signature. The calculation method of EXTERNAL_MU is as follows:<br>M′ = 0x00 || 0x00 || M<br>μ = SHAKE256(SHAKE256(pk_raw, 64) || 0x00 || 0x00 || M, 64) </p><p>The two zero bytes represent the domain separator and the length of the empty context respectively. M is the message bytes. pk_raw is the pkEncode(ρ, t1) output of FIPS 204, that is, the complete 32-byte ρ concatenated with the canonical packed encoding of all t1 polynomials. It is the complete raw public key bytes extracted from the SPKI. || represents byte concatenation, and SHAKE256(X, 64) means outputting 64 bytes. If not passed, the default is RAW, indicating the original message.</p>
     * @param MessageType <p>Message type: RAW, DIGEST, EXTERNAL_MU. EXTERNAL_MU is a 64-byte external μ signature. The calculation method of EXTERNAL_MU is as follows:<br>M′ = 0x00 || 0x00 || M<br>μ = SHAKE256(SHAKE256(pk_raw, 64) || 0x00 || 0x00 || M, 64) </p><p>The two zero bytes represent the domain separator and the length of the empty context respectively. M is the message bytes. pk_raw is the pkEncode(ρ, t1) output of FIPS 204, that is, the complete 32-byte ρ concatenated with the canonical packed encoding of all t1 polynomials. It is the complete raw public key bytes extracted from the SPKI. || represents byte concatenation, and SHAKE256(X, 64) means outputting 64 bytes. If not passed, the default is RAW, indicating the original message.</p>
     */
    public void setMessageType(String MessageType) {
        this.MessageType = MessageType;
    }

    public SignByAsymmetricKeyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SignByAsymmetricKeyRequest(SignByAsymmetricKeyRequest source) {
        if (source.Algorithm != null) {
            this.Algorithm = new String(source.Algorithm);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.MessageType != null) {
            this.MessageType = new String(source.MessageType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Algorithm", this.Algorithm);
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "MessageType", this.MessageType);

    }
}

