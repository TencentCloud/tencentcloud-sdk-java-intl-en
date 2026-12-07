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
package com.tencentcloudapi.vod.v20240718.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Credentials extends AbstractModel {

    /**
    * <p>Access credential ID.</p>
    */
    @SerializedName("AccessKeyId")
    @Expose
    private String AccessKeyId;

    /**
    * <p>Access credential Key.</p>
    */
    @SerializedName("SecretAccessKey")
    @Expose
    private String SecretAccessKey;

    /**
    * <p>Access credential Token. Its length is related to the bound policy, with a maximum of no more than 4096 bytes.</p>
    */
    @SerializedName("SessionToken")
    @Expose
    private String SessionToken;

    /**
    * <p>Expiration time of the access credential.</p>
    */
    @SerializedName("Expiration")
    @Expose
    private String Expiration;

    /**
     * Get <p>Access credential ID.</p> 
     * @return AccessKeyId <p>Access credential ID.</p>
     */
    public String getAccessKeyId() {
        return this.AccessKeyId;
    }

    /**
     * Set <p>Access credential ID.</p>
     * @param AccessKeyId <p>Access credential ID.</p>
     */
    public void setAccessKeyId(String AccessKeyId) {
        this.AccessKeyId = AccessKeyId;
    }

    /**
     * Get <p>Access credential Key.</p> 
     * @return SecretAccessKey <p>Access credential Key.</p>
     */
    public String getSecretAccessKey() {
        return this.SecretAccessKey;
    }

    /**
     * Set <p>Access credential Key.</p>
     * @param SecretAccessKey <p>Access credential Key.</p>
     */
    public void setSecretAccessKey(String SecretAccessKey) {
        this.SecretAccessKey = SecretAccessKey;
    }

    /**
     * Get <p>Access credential Token. Its length is related to the bound policy, with a maximum of no more than 4096 bytes.</p> 
     * @return SessionToken <p>Access credential Token. Its length is related to the bound policy, with a maximum of no more than 4096 bytes.</p>
     */
    public String getSessionToken() {
        return this.SessionToken;
    }

    /**
     * Set <p>Access credential Token. Its length is related to the bound policy, with a maximum of no more than 4096 bytes.</p>
     * @param SessionToken <p>Access credential Token. Its length is related to the bound policy, with a maximum of no more than 4096 bytes.</p>
     */
    public void setSessionToken(String SessionToken) {
        this.SessionToken = SessionToken;
    }

    /**
     * Get <p>Expiration time of the access credential.</p> 
     * @return Expiration <p>Expiration time of the access credential.</p>
     */
    public String getExpiration() {
        return this.Expiration;
    }

    /**
     * Set <p>Expiration time of the access credential.</p>
     * @param Expiration <p>Expiration time of the access credential.</p>
     */
    public void setExpiration(String Expiration) {
        this.Expiration = Expiration;
    }

    public Credentials() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Credentials(Credentials source) {
        if (source.AccessKeyId != null) {
            this.AccessKeyId = new String(source.AccessKeyId);
        }
        if (source.SecretAccessKey != null) {
            this.SecretAccessKey = new String(source.SecretAccessKey);
        }
        if (source.SessionToken != null) {
            this.SessionToken = new String(source.SessionToken);
        }
        if (source.Expiration != null) {
            this.Expiration = new String(source.Expiration);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AccessKeyId", this.AccessKeyId);
        this.setParamSimple(map, prefix + "SecretAccessKey", this.SecretAccessKey);
        this.setParamSimple(map, prefix + "SessionToken", this.SessionToken);
        this.setParamSimple(map, prefix + "Expiration", this.Expiration);

    }
}

