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

public class ModifyCloudNativeAPIGatewayMCPServerAuthRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>MCP service ID.</p>
    */
    @SerializedName("ServerId")
    @Expose
    private String ServerId;

    /**
    * <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul>
    */
    @SerializedName("AuthType")
    @Expose
    private String AuthType;

    /**
    * <p>JWT authentication configuration.</p>
    */
    @SerializedName("JWTAuthConfig")
    @Expose
    private AIGWJWTAuthPluginConfig JWTAuthConfig;

    /**
    * <p>OAuth authentication configuration.</p>
    */
    @SerializedName("OAuthAuthConfig")
    @Expose
    private AIGWOAuthAuthPluginConfig OAuthAuthConfig;

    /**
    * <p>OIDC authentication configuration.</p>
    */
    @SerializedName("OIDCAuthConfig")
    @Expose
    private AIGWOIDCAuthPluginConfig OIDCAuthConfig;

    /**
     * Get <p>Gateway instance ID.</p> 
     * @return GatewayId <p>Gateway instance ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance ID.</p>
     * @param GatewayId <p>Gateway instance ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>MCP service ID.</p> 
     * @return ServerId <p>MCP service ID.</p>
     */
    public String getServerId() {
        return this.ServerId;
    }

    /**
     * Set <p>MCP service ID.</p>
     * @param ServerId <p>MCP service ID.</p>
     */
    public void setServerId(String ServerId) {
        this.ServerId = ServerId;
    }

    /**
     * Get <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul> 
     * @return AuthType <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul>
     */
    public String getAuthType() {
        return this.AuthType;
    }

    /**
     * Set <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul>
     * @param AuthType <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul>
     */
    public void setAuthType(String AuthType) {
        this.AuthType = AuthType;
    }

    /**
     * Get <p>JWT authentication configuration.</p> 
     * @return JWTAuthConfig <p>JWT authentication configuration.</p>
     */
    public AIGWJWTAuthPluginConfig getJWTAuthConfig() {
        return this.JWTAuthConfig;
    }

    /**
     * Set <p>JWT authentication configuration.</p>
     * @param JWTAuthConfig <p>JWT authentication configuration.</p>
     */
    public void setJWTAuthConfig(AIGWJWTAuthPluginConfig JWTAuthConfig) {
        this.JWTAuthConfig = JWTAuthConfig;
    }

    /**
     * Get <p>OAuth authentication configuration.</p> 
     * @return OAuthAuthConfig <p>OAuth authentication configuration.</p>
     */
    public AIGWOAuthAuthPluginConfig getOAuthAuthConfig() {
        return this.OAuthAuthConfig;
    }

    /**
     * Set <p>OAuth authentication configuration.</p>
     * @param OAuthAuthConfig <p>OAuth authentication configuration.</p>
     */
    public void setOAuthAuthConfig(AIGWOAuthAuthPluginConfig OAuthAuthConfig) {
        this.OAuthAuthConfig = OAuthAuthConfig;
    }

    /**
     * Get <p>OIDC authentication configuration.</p> 
     * @return OIDCAuthConfig <p>OIDC authentication configuration.</p>
     */
    public AIGWOIDCAuthPluginConfig getOIDCAuthConfig() {
        return this.OIDCAuthConfig;
    }

    /**
     * Set <p>OIDC authentication configuration.</p>
     * @param OIDCAuthConfig <p>OIDC authentication configuration.</p>
     */
    public void setOIDCAuthConfig(AIGWOIDCAuthPluginConfig OIDCAuthConfig) {
        this.OIDCAuthConfig = OIDCAuthConfig;
    }

    public ModifyCloudNativeAPIGatewayMCPServerAuthRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewayMCPServerAuthRequest(ModifyCloudNativeAPIGatewayMCPServerAuthRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ServerId != null) {
            this.ServerId = new String(source.ServerId);
        }
        if (source.AuthType != null) {
            this.AuthType = new String(source.AuthType);
        }
        if (source.JWTAuthConfig != null) {
            this.JWTAuthConfig = new AIGWJWTAuthPluginConfig(source.JWTAuthConfig);
        }
        if (source.OAuthAuthConfig != null) {
            this.OAuthAuthConfig = new AIGWOAuthAuthPluginConfig(source.OAuthAuthConfig);
        }
        if (source.OIDCAuthConfig != null) {
            this.OIDCAuthConfig = new AIGWOIDCAuthPluginConfig(source.OIDCAuthConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ServerId", this.ServerId);
        this.setParamSimple(map, prefix + "AuthType", this.AuthType);
        this.setParamObj(map, prefix + "JWTAuthConfig.", this.JWTAuthConfig);
        this.setParamObj(map, prefix + "OAuthAuthConfig.", this.OAuthAuthConfig);
        this.setParamObj(map, prefix + "OIDCAuthConfig.", this.OIDCAuthConfig);

    }
}

