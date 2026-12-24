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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWJWTAuthPluginConfig extends AbstractModel {

    /**
    * <p>List of signed header names.</p>
    */
    @SerializedName("HeaderNames")
    @Expose
    private String [] HeaderNames;

    /**
    * <p>List of signed cookie names.</p>
    */
    @SerializedName("CookieNames")
    @Expose
    private String [] CookieNames;

    /**
    * <p>List of signed URL parameter names.</p>
    */
    @SerializedName("URIParamNames")
    @Expose
    private String [] URIParamNames;

    /**
    * <p>Consumer identifier.</p>
    */
    @SerializedName("KeyClaimName")
    @Expose
    private String KeyClaimName;

    /**
    * <p>Standard consumer validation.</p><p>Enumeration values:</p><ul><li>exp: exp</li><li>nbf: nbf</li></ul>
    */
    @SerializedName("ClaimsToVerify")
    @Expose
    private String [] ClaimsToVerify;

    /**
    * <p>Maximum validity period.</p>
    */
    @SerializedName("MaximumExpiration")
    @Expose
    private Long MaximumExpiration;

    /**
    * <p>Whether Base64 encoding is used.</p>
    */
    @SerializedName("SecretIsBase64")
    @Expose
    private Boolean SecretIsBase64;

    /**
    * <p>CORS preflight verification.</p>
    */
    @SerializedName("RunOnPreFlight")
    @Expose
    private Boolean RunOnPreFlight;

    /**
     * Get <p>List of signed header names.</p> 
     * @return HeaderNames <p>List of signed header names.</p>
     */
    public String [] getHeaderNames() {
        return this.HeaderNames;
    }

    /**
     * Set <p>List of signed header names.</p>
     * @param HeaderNames <p>List of signed header names.</p>
     */
    public void setHeaderNames(String [] HeaderNames) {
        this.HeaderNames = HeaderNames;
    }

    /**
     * Get <p>List of signed cookie names.</p> 
     * @return CookieNames <p>List of signed cookie names.</p>
     */
    public String [] getCookieNames() {
        return this.CookieNames;
    }

    /**
     * Set <p>List of signed cookie names.</p>
     * @param CookieNames <p>List of signed cookie names.</p>
     */
    public void setCookieNames(String [] CookieNames) {
        this.CookieNames = CookieNames;
    }

    /**
     * Get <p>List of signed URL parameter names.</p> 
     * @return URIParamNames <p>List of signed URL parameter names.</p>
     */
    public String [] getURIParamNames() {
        return this.URIParamNames;
    }

    /**
     * Set <p>List of signed URL parameter names.</p>
     * @param URIParamNames <p>List of signed URL parameter names.</p>
     */
    public void setURIParamNames(String [] URIParamNames) {
        this.URIParamNames = URIParamNames;
    }

    /**
     * Get <p>Consumer identifier.</p> 
     * @return KeyClaimName <p>Consumer identifier.</p>
     */
    public String getKeyClaimName() {
        return this.KeyClaimName;
    }

    /**
     * Set <p>Consumer identifier.</p>
     * @param KeyClaimName <p>Consumer identifier.</p>
     */
    public void setKeyClaimName(String KeyClaimName) {
        this.KeyClaimName = KeyClaimName;
    }

    /**
     * Get <p>Standard consumer validation.</p><p>Enumeration values:</p><ul><li>exp: exp</li><li>nbf: nbf</li></ul> 
     * @return ClaimsToVerify <p>Standard consumer validation.</p><p>Enumeration values:</p><ul><li>exp: exp</li><li>nbf: nbf</li></ul>
     */
    public String [] getClaimsToVerify() {
        return this.ClaimsToVerify;
    }

    /**
     * Set <p>Standard consumer validation.</p><p>Enumeration values:</p><ul><li>exp: exp</li><li>nbf: nbf</li></ul>
     * @param ClaimsToVerify <p>Standard consumer validation.</p><p>Enumeration values:</p><ul><li>exp: exp</li><li>nbf: nbf</li></ul>
     */
    public void setClaimsToVerify(String [] ClaimsToVerify) {
        this.ClaimsToVerify = ClaimsToVerify;
    }

    /**
     * Get <p>Maximum validity period.</p> 
     * @return MaximumExpiration <p>Maximum validity period.</p>
     */
    public Long getMaximumExpiration() {
        return this.MaximumExpiration;
    }

    /**
     * Set <p>Maximum validity period.</p>
     * @param MaximumExpiration <p>Maximum validity period.</p>
     */
    public void setMaximumExpiration(Long MaximumExpiration) {
        this.MaximumExpiration = MaximumExpiration;
    }

    /**
     * Get <p>Whether Base64 encoding is used.</p> 
     * @return SecretIsBase64 <p>Whether Base64 encoding is used.</p>
     */
    public Boolean getSecretIsBase64() {
        return this.SecretIsBase64;
    }

    /**
     * Set <p>Whether Base64 encoding is used.</p>
     * @param SecretIsBase64 <p>Whether Base64 encoding is used.</p>
     */
    public void setSecretIsBase64(Boolean SecretIsBase64) {
        this.SecretIsBase64 = SecretIsBase64;
    }

    /**
     * Get <p>CORS preflight verification.</p> 
     * @return RunOnPreFlight <p>CORS preflight verification.</p>
     */
    public Boolean getRunOnPreFlight() {
        return this.RunOnPreFlight;
    }

    /**
     * Set <p>CORS preflight verification.</p>
     * @param RunOnPreFlight <p>CORS preflight verification.</p>
     */
    public void setRunOnPreFlight(Boolean RunOnPreFlight) {
        this.RunOnPreFlight = RunOnPreFlight;
    }

    public AIGWJWTAuthPluginConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWJWTAuthPluginConfig(AIGWJWTAuthPluginConfig source) {
        if (source.HeaderNames != null) {
            this.HeaderNames = new String[source.HeaderNames.length];
            for (int i = 0; i < source.HeaderNames.length; i++) {
                this.HeaderNames[i] = new String(source.HeaderNames[i]);
            }
        }
        if (source.CookieNames != null) {
            this.CookieNames = new String[source.CookieNames.length];
            for (int i = 0; i < source.CookieNames.length; i++) {
                this.CookieNames[i] = new String(source.CookieNames[i]);
            }
        }
        if (source.URIParamNames != null) {
            this.URIParamNames = new String[source.URIParamNames.length];
            for (int i = 0; i < source.URIParamNames.length; i++) {
                this.URIParamNames[i] = new String(source.URIParamNames[i]);
            }
        }
        if (source.KeyClaimName != null) {
            this.KeyClaimName = new String(source.KeyClaimName);
        }
        if (source.ClaimsToVerify != null) {
            this.ClaimsToVerify = new String[source.ClaimsToVerify.length];
            for (int i = 0; i < source.ClaimsToVerify.length; i++) {
                this.ClaimsToVerify[i] = new String(source.ClaimsToVerify[i]);
            }
        }
        if (source.MaximumExpiration != null) {
            this.MaximumExpiration = new Long(source.MaximumExpiration);
        }
        if (source.SecretIsBase64 != null) {
            this.SecretIsBase64 = new Boolean(source.SecretIsBase64);
        }
        if (source.RunOnPreFlight != null) {
            this.RunOnPreFlight = new Boolean(source.RunOnPreFlight);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "HeaderNames.", this.HeaderNames);
        this.setParamArraySimple(map, prefix + "CookieNames.", this.CookieNames);
        this.setParamArraySimple(map, prefix + "URIParamNames.", this.URIParamNames);
        this.setParamSimple(map, prefix + "KeyClaimName", this.KeyClaimName);
        this.setParamArraySimple(map, prefix + "ClaimsToVerify.", this.ClaimsToVerify);
        this.setParamSimple(map, prefix + "MaximumExpiration", this.MaximumExpiration);
        this.setParamSimple(map, prefix + "SecretIsBase64", this.SecretIsBase64);
        this.setParamSimple(map, prefix + "RunOnPreFlight", this.RunOnPreFlight);

    }
}

