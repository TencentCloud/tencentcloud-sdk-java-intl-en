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

public class AsymmetricRsaDecryptRequest extends AbstractModel {

    /**
    * <p>Unique identifier of the CMK</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>Ciphertext encrypted with PublicKey, Base64-encoded</p>
    */
    @SerializedName("Ciphertext")
    @Expose
    private String Ciphertext;

    /**
    * <p>Algorithm used for public key encryption. Currently supported algorithms: RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256</p>
    */
    @SerializedName("Algorithm")
    @Expose
    private String Algorithm;

    /**
     * Get <p>Unique identifier of the CMK</p> 
     * @return KeyId <p>Unique identifier of the CMK</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>Unique identifier of the CMK</p>
     * @param KeyId <p>Unique identifier of the CMK</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>Ciphertext encrypted with PublicKey, Base64-encoded</p> 
     * @return Ciphertext <p>Ciphertext encrypted with PublicKey, Base64-encoded</p>
     */
    public String getCiphertext() {
        return this.Ciphertext;
    }

    /**
     * Set <p>Ciphertext encrypted with PublicKey, Base64-encoded</p>
     * @param Ciphertext <p>Ciphertext encrypted with PublicKey, Base64-encoded</p>
     */
    public void setCiphertext(String Ciphertext) {
        this.Ciphertext = Ciphertext;
    }

    /**
     * Get <p>Algorithm used for public key encryption. Currently supported algorithms: RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256</p> 
     * @return Algorithm <p>Algorithm used for public key encryption. Currently supported algorithms: RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256</p>
     */
    public String getAlgorithm() {
        return this.Algorithm;
    }

    /**
     * Set <p>Algorithm used for public key encryption. Currently supported algorithms: RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256</p>
     * @param Algorithm <p>Algorithm used for public key encryption. Currently supported algorithms: RSAES_PKCS1_V1_5, RSAES_OAEP_SHA_1, and RSAES_OAEP_SHA_256</p>
     */
    public void setAlgorithm(String Algorithm) {
        this.Algorithm = Algorithm;
    }

    public AsymmetricRsaDecryptRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AsymmetricRsaDecryptRequest(AsymmetricRsaDecryptRequest source) {
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.Ciphertext != null) {
            this.Ciphertext = new String(source.Ciphertext);
        }
        if (source.Algorithm != null) {
            this.Algorithm = new String(source.Algorithm);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "Ciphertext", this.Ciphertext);
        this.setParamSimple(map, prefix + "Algorithm", this.Algorithm);

    }
}

