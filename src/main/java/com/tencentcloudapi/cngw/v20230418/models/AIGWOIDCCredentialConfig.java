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

public class AIGWOIDCCredentialConfig extends AbstractModel {

    /**
    * <p>client_id registered with the IdP.</p>
    */
    @SerializedName("ClientId")
    @Expose
    private String ClientId;

    /**
    * <p>client_secret registered with the IdP.</p>
    */
    @SerializedName("ClientSecret")
    @Expose
    private String ClientSecret;

    /**
    * <p>IdP Issuer URL</p>
    */
    @SerializedName("IssuerURL")
    @Expose
    private String IssuerURL;

    /**
    * <p>claim value of the user in the IdP.</p>
    */
    @SerializedName("ConsumerClaimValue")
    @Expose
    private String ConsumerClaimValue;

    /**
     * Get <p>client_id registered with the IdP.</p> 
     * @return ClientId <p>client_id registered with the IdP.</p>
     */
    public String getClientId() {
        return this.ClientId;
    }

    /**
     * Set <p>client_id registered with the IdP.</p>
     * @param ClientId <p>client_id registered with the IdP.</p>
     */
    public void setClientId(String ClientId) {
        this.ClientId = ClientId;
    }

    /**
     * Get <p>client_secret registered with the IdP.</p> 
     * @return ClientSecret <p>client_secret registered with the IdP.</p>
     */
    public String getClientSecret() {
        return this.ClientSecret;
    }

    /**
     * Set <p>client_secret registered with the IdP.</p>
     * @param ClientSecret <p>client_secret registered with the IdP.</p>
     */
    public void setClientSecret(String ClientSecret) {
        this.ClientSecret = ClientSecret;
    }

    /**
     * Get <p>IdP Issuer URL</p> 
     * @return IssuerURL <p>IdP Issuer URL</p>
     */
    public String getIssuerURL() {
        return this.IssuerURL;
    }

    /**
     * Set <p>IdP Issuer URL</p>
     * @param IssuerURL <p>IdP Issuer URL</p>
     */
    public void setIssuerURL(String IssuerURL) {
        this.IssuerURL = IssuerURL;
    }

    /**
     * Get <p>claim value of the user in the IdP.</p> 
     * @return ConsumerClaimValue <p>claim value of the user in the IdP.</p>
     */
    public String getConsumerClaimValue() {
        return this.ConsumerClaimValue;
    }

    /**
     * Set <p>claim value of the user in the IdP.</p>
     * @param ConsumerClaimValue <p>claim value of the user in the IdP.</p>
     */
    public void setConsumerClaimValue(String ConsumerClaimValue) {
        this.ConsumerClaimValue = ConsumerClaimValue;
    }

    public AIGWOIDCCredentialConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWOIDCCredentialConfig(AIGWOIDCCredentialConfig source) {
        if (source.ClientId != null) {
            this.ClientId = new String(source.ClientId);
        }
        if (source.ClientSecret != null) {
            this.ClientSecret = new String(source.ClientSecret);
        }
        if (source.IssuerURL != null) {
            this.IssuerURL = new String(source.IssuerURL);
        }
        if (source.ConsumerClaimValue != null) {
            this.ConsumerClaimValue = new String(source.ConsumerClaimValue);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClientId", this.ClientId);
        this.setParamSimple(map, prefix + "ClientSecret", this.ClientSecret);
        this.setParamSimple(map, prefix + "IssuerURL", this.IssuerURL);
        this.setParamSimple(map, prefix + "ConsumerClaimValue", this.ConsumerClaimValue);

    }
}

