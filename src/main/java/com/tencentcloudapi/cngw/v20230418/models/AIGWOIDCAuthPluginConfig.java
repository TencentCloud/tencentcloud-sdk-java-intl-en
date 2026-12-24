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

public class AIGWOIDCAuthPluginConfig extends AbstractModel {

    /**
    * <p>Target audience.</p>
    */
    @SerializedName("Audience")
    @Expose
    private String Audience;

    /**
    * <p>Whether it is BearerOnly.</p><p>Currently, it can only be true.</p>
    */
    @SerializedName("BearerOnly")
    @Expose
    private Boolean BearerOnly;

    /**
    * <p>Authorization scope.</p>
    */
    @SerializedName("Scopes")
    @Expose
    private String [] Scopes;

    /**
    * <p>Consumer identifier.</p>
    */
    @SerializedName("ConsumerClaim")
    @Expose
    private String ConsumerClaim;

    /**
    * <p>Authentication realm.</p>
    */
    @SerializedName("Realm")
    @Expose
    private String Realm;

    /**
    * <p>Timeout period.</p>
    */
    @SerializedName("Timeout")
    @Expose
    private Long Timeout;

    /**
    * <p>Token endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_post: client_secret_post</li><li>client_secret_basic: client_secret_basic</li><li>private_key_jwt: private_key_jwt</li></ul>
    */
    @SerializedName("TokenEndpointAuthMethod")
    @Expose
    private String TokenEndpointAuthMethod;

    /**
    * <p>Token introspection endpoint.</p>
    */
    @SerializedName("IntrospectionEndpoint")
    @Expose
    private String IntrospectionEndpoint;

    /**
    * <p>Token introspection endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_basic: client_secret_basic</li><li>client_secret_post: client_secret_post</li></ul>
    */
    @SerializedName("IntrospectionEndpointAuthMethod")
    @Expose
    private String IntrospectionEndpointAuthMethod;

    /**
    * <p>Issuer URL.</p>
    */
    @SerializedName("IssuerURL")
    @Expose
    private String IssuerURL;

    /**
    * <p>Client ID.</p>
    */
    @SerializedName("ClientId")
    @Expose
    private String ClientId;

    /**
    * <p>Client secret.</p>
    */
    @SerializedName("ClientSecret")
    @Expose
    private String ClientSecret;

    /**
     * Get <p>Target audience.</p> 
     * @return Audience <p>Target audience.</p>
     */
    public String getAudience() {
        return this.Audience;
    }

    /**
     * Set <p>Target audience.</p>
     * @param Audience <p>Target audience.</p>
     */
    public void setAudience(String Audience) {
        this.Audience = Audience;
    }

    /**
     * Get <p>Whether it is BearerOnly.</p><p>Currently, it can only be true.</p> 
     * @return BearerOnly <p>Whether it is BearerOnly.</p><p>Currently, it can only be true.</p>
     */
    public Boolean getBearerOnly() {
        return this.BearerOnly;
    }

    /**
     * Set <p>Whether it is BearerOnly.</p><p>Currently, it can only be true.</p>
     * @param BearerOnly <p>Whether it is BearerOnly.</p><p>Currently, it can only be true.</p>
     */
    public void setBearerOnly(Boolean BearerOnly) {
        this.BearerOnly = BearerOnly;
    }

    /**
     * Get <p>Authorization scope.</p> 
     * @return Scopes <p>Authorization scope.</p>
     */
    public String [] getScopes() {
        return this.Scopes;
    }

    /**
     * Set <p>Authorization scope.</p>
     * @param Scopes <p>Authorization scope.</p>
     */
    public void setScopes(String [] Scopes) {
        this.Scopes = Scopes;
    }

    /**
     * Get <p>Consumer identifier.</p> 
     * @return ConsumerClaim <p>Consumer identifier.</p>
     */
    public String getConsumerClaim() {
        return this.ConsumerClaim;
    }

    /**
     * Set <p>Consumer identifier.</p>
     * @param ConsumerClaim <p>Consumer identifier.</p>
     */
    public void setConsumerClaim(String ConsumerClaim) {
        this.ConsumerClaim = ConsumerClaim;
    }

    /**
     * Get <p>Authentication realm.</p> 
     * @return Realm <p>Authentication realm.</p>
     */
    public String getRealm() {
        return this.Realm;
    }

    /**
     * Set <p>Authentication realm.</p>
     * @param Realm <p>Authentication realm.</p>
     */
    public void setRealm(String Realm) {
        this.Realm = Realm;
    }

    /**
     * Get <p>Timeout period.</p> 
     * @return Timeout <p>Timeout period.</p>
     */
    public Long getTimeout() {
        return this.Timeout;
    }

    /**
     * Set <p>Timeout period.</p>
     * @param Timeout <p>Timeout period.</p>
     */
    public void setTimeout(Long Timeout) {
        this.Timeout = Timeout;
    }

    /**
     * Get <p>Token endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_post: client_secret_post</li><li>client_secret_basic: client_secret_basic</li><li>private_key_jwt: private_key_jwt</li></ul> 
     * @return TokenEndpointAuthMethod <p>Token endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_post: client_secret_post</li><li>client_secret_basic: client_secret_basic</li><li>private_key_jwt: private_key_jwt</li></ul>
     */
    public String getTokenEndpointAuthMethod() {
        return this.TokenEndpointAuthMethod;
    }

    /**
     * Set <p>Token endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_post: client_secret_post</li><li>client_secret_basic: client_secret_basic</li><li>private_key_jwt: private_key_jwt</li></ul>
     * @param TokenEndpointAuthMethod <p>Token endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_post: client_secret_post</li><li>client_secret_basic: client_secret_basic</li><li>private_key_jwt: private_key_jwt</li></ul>
     */
    public void setTokenEndpointAuthMethod(String TokenEndpointAuthMethod) {
        this.TokenEndpointAuthMethod = TokenEndpointAuthMethod;
    }

    /**
     * Get <p>Token introspection endpoint.</p> 
     * @return IntrospectionEndpoint <p>Token introspection endpoint.</p>
     */
    public String getIntrospectionEndpoint() {
        return this.IntrospectionEndpoint;
    }

    /**
     * Set <p>Token introspection endpoint.</p>
     * @param IntrospectionEndpoint <p>Token introspection endpoint.</p>
     */
    public void setIntrospectionEndpoint(String IntrospectionEndpoint) {
        this.IntrospectionEndpoint = IntrospectionEndpoint;
    }

    /**
     * Get <p>Token introspection endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_basic: client_secret_basic</li><li>client_secret_post: client_secret_post</li></ul> 
     * @return IntrospectionEndpointAuthMethod <p>Token introspection endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_basic: client_secret_basic</li><li>client_secret_post: client_secret_post</li></ul>
     */
    public String getIntrospectionEndpointAuthMethod() {
        return this.IntrospectionEndpointAuthMethod;
    }

    /**
     * Set <p>Token introspection endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_basic: client_secret_basic</li><li>client_secret_post: client_secret_post</li></ul>
     * @param IntrospectionEndpointAuthMethod <p>Token introspection endpoint authentication method.</p><p>Valid values:</p><ul><li>client_secret_basic: client_secret_basic</li><li>client_secret_post: client_secret_post</li></ul>
     */
    public void setIntrospectionEndpointAuthMethod(String IntrospectionEndpointAuthMethod) {
        this.IntrospectionEndpointAuthMethod = IntrospectionEndpointAuthMethod;
    }

    /**
     * Get <p>Issuer URL.</p> 
     * @return IssuerURL <p>Issuer URL.</p>
     */
    public String getIssuerURL() {
        return this.IssuerURL;
    }

    /**
     * Set <p>Issuer URL.</p>
     * @param IssuerURL <p>Issuer URL.</p>
     */
    public void setIssuerURL(String IssuerURL) {
        this.IssuerURL = IssuerURL;
    }

    /**
     * Get <p>Client ID.</p> 
     * @return ClientId <p>Client ID.</p>
     */
    public String getClientId() {
        return this.ClientId;
    }

    /**
     * Set <p>Client ID.</p>
     * @param ClientId <p>Client ID.</p>
     */
    public void setClientId(String ClientId) {
        this.ClientId = ClientId;
    }

    /**
     * Get <p>Client secret.</p> 
     * @return ClientSecret <p>Client secret.</p>
     */
    public String getClientSecret() {
        return this.ClientSecret;
    }

    /**
     * Set <p>Client secret.</p>
     * @param ClientSecret <p>Client secret.</p>
     */
    public void setClientSecret(String ClientSecret) {
        this.ClientSecret = ClientSecret;
    }

    public AIGWOIDCAuthPluginConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWOIDCAuthPluginConfig(AIGWOIDCAuthPluginConfig source) {
        if (source.Audience != null) {
            this.Audience = new String(source.Audience);
        }
        if (source.BearerOnly != null) {
            this.BearerOnly = new Boolean(source.BearerOnly);
        }
        if (source.Scopes != null) {
            this.Scopes = new String[source.Scopes.length];
            for (int i = 0; i < source.Scopes.length; i++) {
                this.Scopes[i] = new String(source.Scopes[i]);
            }
        }
        if (source.ConsumerClaim != null) {
            this.ConsumerClaim = new String(source.ConsumerClaim);
        }
        if (source.Realm != null) {
            this.Realm = new String(source.Realm);
        }
        if (source.Timeout != null) {
            this.Timeout = new Long(source.Timeout);
        }
        if (source.TokenEndpointAuthMethod != null) {
            this.TokenEndpointAuthMethod = new String(source.TokenEndpointAuthMethod);
        }
        if (source.IntrospectionEndpoint != null) {
            this.IntrospectionEndpoint = new String(source.IntrospectionEndpoint);
        }
        if (source.IntrospectionEndpointAuthMethod != null) {
            this.IntrospectionEndpointAuthMethod = new String(source.IntrospectionEndpointAuthMethod);
        }
        if (source.IssuerURL != null) {
            this.IssuerURL = new String(source.IssuerURL);
        }
        if (source.ClientId != null) {
            this.ClientId = new String(source.ClientId);
        }
        if (source.ClientSecret != null) {
            this.ClientSecret = new String(source.ClientSecret);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Audience", this.Audience);
        this.setParamSimple(map, prefix + "BearerOnly", this.BearerOnly);
        this.setParamArraySimple(map, prefix + "Scopes.", this.Scopes);
        this.setParamSimple(map, prefix + "ConsumerClaim", this.ConsumerClaim);
        this.setParamSimple(map, prefix + "Realm", this.Realm);
        this.setParamSimple(map, prefix + "Timeout", this.Timeout);
        this.setParamSimple(map, prefix + "TokenEndpointAuthMethod", this.TokenEndpointAuthMethod);
        this.setParamSimple(map, prefix + "IntrospectionEndpoint", this.IntrospectionEndpoint);
        this.setParamSimple(map, prefix + "IntrospectionEndpointAuthMethod", this.IntrospectionEndpointAuthMethod);
        this.setParamSimple(map, prefix + "IssuerURL", this.IssuerURL);
        this.setParamSimple(map, prefix + "ClientId", this.ClientId);
        this.setParamSimple(map, prefix + "ClientSecret", this.ClientSecret);

    }
}

