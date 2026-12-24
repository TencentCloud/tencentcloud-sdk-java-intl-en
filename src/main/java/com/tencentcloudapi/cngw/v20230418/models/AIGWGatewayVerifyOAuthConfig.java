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

public class AIGWGatewayVerifyOAuthConfig extends AbstractModel {

    /**
    * <p>Token verification method.</p><p>Valid values:</p><ul><li>JWTJWKS: JWTJWKS</li><li>Introspection: Introspection</li></ul><p>After switching the method, fields specific to the other method do not take effect.</p>
    */
    @SerializedName("VerifyMethod")
    @Expose
    private String VerifyMethod;

    /**
    * <p>Token issuer, used to verify iss. Required when VerifyMethod=JWTJWKS.</p>
    */
    @SerializedName("Issuer")
    @Expose
    private String Issuer;

    /**
    * <p>JWKS URL.</p><p>Input restrictions: required when VerifyMethod=JWTJWKS.</p>
    */
    @SerializedName("JwksUri")
    @Expose
    private String JwksUri;

    /**
    * <p>Verifies aud.</p>
    */
    @SerializedName("Audience")
    @Expose
    private String Audience;

    /**
    * <p>JWKS cache duration in seconds. Default value: 3600. Must be greater than 0.</p><p>Default value: 3600</p>
    */
    @SerializedName("JwksCacheTtl")
    @Expose
    private Long JwksCacheTtl;

    /**
    * <p>Token introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p>
    */
    @SerializedName("IntrospectionEndpoint")
    @Expose
    private String IntrospectionEndpoint;

    /**
    * <p>Client ID used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p>
    */
    @SerializedName("IntrospectionClientId")
    @Expose
    private String IntrospectionClientId;

    /**
    * <p>Client Secret used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p><p>Encrypted for storage. Masked in queries regardless of the Enable status.</p>
    */
    @SerializedName("IntrospectionClientSecret")
    @Expose
    private String IntrospectionClientSecret;

    /**
    * <p>Introspection result cache duration in seconds.</p><p>Default value: 60</p><p>0 indicates no caching.</p>
    */
    @SerializedName("IntrospectionCacheTtl")
    @Expose
    private Long IntrospectionCacheTtl;

    /**
    * <p>Comma-separated scope allowlist. The token must match one of the scopes; otherwise, 401 is returned.</p>
    */
    @SerializedName("ScopeWhitelist")
    @Expose
    private String ScopeWhitelist;

    /**
    * <p>Header name from which the caller token is read.</p><p>Default value: Authorization</p>
    */
    @SerializedName("TokenHeader")
    @Expose
    private String TokenHeader;

    /**
     * Get <p>Token verification method.</p><p>Valid values:</p><ul><li>JWTJWKS: JWTJWKS</li><li>Introspection: Introspection</li></ul><p>After switching the method, fields specific to the other method do not take effect.</p> 
     * @return VerifyMethod <p>Token verification method.</p><p>Valid values:</p><ul><li>JWTJWKS: JWTJWKS</li><li>Introspection: Introspection</li></ul><p>After switching the method, fields specific to the other method do not take effect.</p>
     */
    public String getVerifyMethod() {
        return this.VerifyMethod;
    }

    /**
     * Set <p>Token verification method.</p><p>Valid values:</p><ul><li>JWTJWKS: JWTJWKS</li><li>Introspection: Introspection</li></ul><p>After switching the method, fields specific to the other method do not take effect.</p>
     * @param VerifyMethod <p>Token verification method.</p><p>Valid values:</p><ul><li>JWTJWKS: JWTJWKS</li><li>Introspection: Introspection</li></ul><p>After switching the method, fields specific to the other method do not take effect.</p>
     */
    public void setVerifyMethod(String VerifyMethod) {
        this.VerifyMethod = VerifyMethod;
    }

    /**
     * Get <p>Token issuer, used to verify iss. Required when VerifyMethod=JWTJWKS.</p> 
     * @return Issuer <p>Token issuer, used to verify iss. Required when VerifyMethod=JWTJWKS.</p>
     */
    public String getIssuer() {
        return this.Issuer;
    }

    /**
     * Set <p>Token issuer, used to verify iss. Required when VerifyMethod=JWTJWKS.</p>
     * @param Issuer <p>Token issuer, used to verify iss. Required when VerifyMethod=JWTJWKS.</p>
     */
    public void setIssuer(String Issuer) {
        this.Issuer = Issuer;
    }

    /**
     * Get <p>JWKS URL.</p><p>Input restrictions: required when VerifyMethod=JWTJWKS.</p> 
     * @return JwksUri <p>JWKS URL.</p><p>Input restrictions: required when VerifyMethod=JWTJWKS.</p>
     */
    public String getJwksUri() {
        return this.JwksUri;
    }

    /**
     * Set <p>JWKS URL.</p><p>Input restrictions: required when VerifyMethod=JWTJWKS.</p>
     * @param JwksUri <p>JWKS URL.</p><p>Input restrictions: required when VerifyMethod=JWTJWKS.</p>
     */
    public void setJwksUri(String JwksUri) {
        this.JwksUri = JwksUri;
    }

    /**
     * Get <p>Verifies aud.</p> 
     * @return Audience <p>Verifies aud.</p>
     */
    public String getAudience() {
        return this.Audience;
    }

    /**
     * Set <p>Verifies aud.</p>
     * @param Audience <p>Verifies aud.</p>
     */
    public void setAudience(String Audience) {
        this.Audience = Audience;
    }

    /**
     * Get <p>JWKS cache duration in seconds. Default value: 3600. Must be greater than 0.</p><p>Default value: 3600</p> 
     * @return JwksCacheTtl <p>JWKS cache duration in seconds. Default value: 3600. Must be greater than 0.</p><p>Default value: 3600</p>
     */
    public Long getJwksCacheTtl() {
        return this.JwksCacheTtl;
    }

    /**
     * Set <p>JWKS cache duration in seconds. Default value: 3600. Must be greater than 0.</p><p>Default value: 3600</p>
     * @param JwksCacheTtl <p>JWKS cache duration in seconds. Default value: 3600. Must be greater than 0.</p><p>Default value: 3600</p>
     */
    public void setJwksCacheTtl(Long JwksCacheTtl) {
        this.JwksCacheTtl = JwksCacheTtl;
    }

    /**
     * Get <p>Token introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p> 
     * @return IntrospectionEndpoint <p>Token introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p>
     */
    public String getIntrospectionEndpoint() {
        return this.IntrospectionEndpoint;
    }

    /**
     * Set <p>Token introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p>
     * @param IntrospectionEndpoint <p>Token introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p>
     */
    public void setIntrospectionEndpoint(String IntrospectionEndpoint) {
        this.IntrospectionEndpoint = IntrospectionEndpoint;
    }

    /**
     * Get <p>Client ID used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p> 
     * @return IntrospectionClientId <p>Client ID used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p>
     */
    public String getIntrospectionClientId() {
        return this.IntrospectionClientId;
    }

    /**
     * Set <p>Client ID used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p>
     * @param IntrospectionClientId <p>Client ID used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p>
     */
    public void setIntrospectionClientId(String IntrospectionClientId) {
        this.IntrospectionClientId = IntrospectionClientId;
    }

    /**
     * Get <p>Client Secret used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p><p>Encrypted for storage. Masked in queries regardless of the Enable status.</p> 
     * @return IntrospectionClientSecret <p>Client Secret used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p><p>Encrypted for storage. Masked in queries regardless of the Enable status.</p>
     */
    public String getIntrospectionClientSecret() {
        return this.IntrospectionClientSecret;
    }

    /**
     * Set <p>Client Secret used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p><p>Encrypted for storage. Masked in queries regardless of the Enable status.</p>
     * @param IntrospectionClientSecret <p>Client Secret used to call the introspection endpoint.</p><p>Input restrictions: required when VerifyMethod=Introspection.</p><p>Encrypted for storage. Masked in queries regardless of the Enable status.</p>
     */
    public void setIntrospectionClientSecret(String IntrospectionClientSecret) {
        this.IntrospectionClientSecret = IntrospectionClientSecret;
    }

    /**
     * Get <p>Introspection result cache duration in seconds.</p><p>Default value: 60</p><p>0 indicates no caching.</p> 
     * @return IntrospectionCacheTtl <p>Introspection result cache duration in seconds.</p><p>Default value: 60</p><p>0 indicates no caching.</p>
     */
    public Long getIntrospectionCacheTtl() {
        return this.IntrospectionCacheTtl;
    }

    /**
     * Set <p>Introspection result cache duration in seconds.</p><p>Default value: 60</p><p>0 indicates no caching.</p>
     * @param IntrospectionCacheTtl <p>Introspection result cache duration in seconds.</p><p>Default value: 60</p><p>0 indicates no caching.</p>
     */
    public void setIntrospectionCacheTtl(Long IntrospectionCacheTtl) {
        this.IntrospectionCacheTtl = IntrospectionCacheTtl;
    }

    /**
     * Get <p>Comma-separated scope allowlist. The token must match one of the scopes; otherwise, 401 is returned.</p> 
     * @return ScopeWhitelist <p>Comma-separated scope allowlist. The token must match one of the scopes; otherwise, 401 is returned.</p>
     */
    public String getScopeWhitelist() {
        return this.ScopeWhitelist;
    }

    /**
     * Set <p>Comma-separated scope allowlist. The token must match one of the scopes; otherwise, 401 is returned.</p>
     * @param ScopeWhitelist <p>Comma-separated scope allowlist. The token must match one of the scopes; otherwise, 401 is returned.</p>
     */
    public void setScopeWhitelist(String ScopeWhitelist) {
        this.ScopeWhitelist = ScopeWhitelist;
    }

    /**
     * Get <p>Header name from which the caller token is read.</p><p>Default value: Authorization</p> 
     * @return TokenHeader <p>Header name from which the caller token is read.</p><p>Default value: Authorization</p>
     */
    public String getTokenHeader() {
        return this.TokenHeader;
    }

    /**
     * Set <p>Header name from which the caller token is read.</p><p>Default value: Authorization</p>
     * @param TokenHeader <p>Header name from which the caller token is read.</p><p>Default value: Authorization</p>
     */
    public void setTokenHeader(String TokenHeader) {
        this.TokenHeader = TokenHeader;
    }

    public AIGWGatewayVerifyOAuthConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWGatewayVerifyOAuthConfig(AIGWGatewayVerifyOAuthConfig source) {
        if (source.VerifyMethod != null) {
            this.VerifyMethod = new String(source.VerifyMethod);
        }
        if (source.Issuer != null) {
            this.Issuer = new String(source.Issuer);
        }
        if (source.JwksUri != null) {
            this.JwksUri = new String(source.JwksUri);
        }
        if (source.Audience != null) {
            this.Audience = new String(source.Audience);
        }
        if (source.JwksCacheTtl != null) {
            this.JwksCacheTtl = new Long(source.JwksCacheTtl);
        }
        if (source.IntrospectionEndpoint != null) {
            this.IntrospectionEndpoint = new String(source.IntrospectionEndpoint);
        }
        if (source.IntrospectionClientId != null) {
            this.IntrospectionClientId = new String(source.IntrospectionClientId);
        }
        if (source.IntrospectionClientSecret != null) {
            this.IntrospectionClientSecret = new String(source.IntrospectionClientSecret);
        }
        if (source.IntrospectionCacheTtl != null) {
            this.IntrospectionCacheTtl = new Long(source.IntrospectionCacheTtl);
        }
        if (source.ScopeWhitelist != null) {
            this.ScopeWhitelist = new String(source.ScopeWhitelist);
        }
        if (source.TokenHeader != null) {
            this.TokenHeader = new String(source.TokenHeader);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VerifyMethod", this.VerifyMethod);
        this.setParamSimple(map, prefix + "Issuer", this.Issuer);
        this.setParamSimple(map, prefix + "JwksUri", this.JwksUri);
        this.setParamSimple(map, prefix + "Audience", this.Audience);
        this.setParamSimple(map, prefix + "JwksCacheTtl", this.JwksCacheTtl);
        this.setParamSimple(map, prefix + "IntrospectionEndpoint", this.IntrospectionEndpoint);
        this.setParamSimple(map, prefix + "IntrospectionClientId", this.IntrospectionClientId);
        this.setParamSimple(map, prefix + "IntrospectionClientSecret", this.IntrospectionClientSecret);
        this.setParamSimple(map, prefix + "IntrospectionCacheTtl", this.IntrospectionCacheTtl);
        this.setParamSimple(map, prefix + "ScopeWhitelist", this.ScopeWhitelist);
        this.setParamSimple(map, prefix + "TokenHeader", this.TokenHeader);

    }
}

