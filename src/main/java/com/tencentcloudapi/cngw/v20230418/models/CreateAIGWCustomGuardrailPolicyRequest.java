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

public class CreateAIGWCustomGuardrailPolicyRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Policy name, unique within the same gateway, 1 to 64 characters in length.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Review service configuration.</p>
    */
    @SerializedName("ServiceConfig")
    @Expose
    private CustomGuardrailServiceConfigInput ServiceConfig;

    /**
    * <p>Review response determination configuration.</p>
    */
    @SerializedName("DecisionConfig")
    @Expose
    private CustomGuardrailDecisionConfigInput DecisionConfig;

    /**
    * <p>Resource binding scope: global or resource. When modifying, pass the new complete scope instead of appending incrementally.</p>
    */
    @SerializedName("Scope")
    @Expose
    private CustomGuardrailScopeInput Scope;

    /**
    * <p>Required. The authentication type must be explicitly selected. For no authentication, enter {"AuthType":"none"}.</p>
    */
    @SerializedName("AuthConfig")
    @Expose
    private CustomGuardrailAuthConfigInput AuthConfig;

    /**
    * <p>Required. Direction, HandleAction, TimeoutMs, and FailureMode must all be explicitly specified.</p>
    */
    @SerializedName("BehaviorConfig")
    @Expose
    private CustomGuardrailBehaviorConfigInput BehaviorConfig;

    /**
    * <p>Policy description, up to 200 characters.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Whether to enable the policy. Default value: true.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>Filtering and sampling configuration.</p>
    */
    @SerializedName("FilterConfig")
    @Expose
    private CustomGuardrailFilterConfigInput FilterConfig;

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
     * Get <p>Policy name, unique within the same gateway, 1 to 64 characters in length.</p> 
     * @return Name <p>Policy name, unique within the same gateway, 1 to 64 characters in length.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Policy name, unique within the same gateway, 1 to 64 characters in length.</p>
     * @param Name <p>Policy name, unique within the same gateway, 1 to 64 characters in length.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Review service configuration.</p> 
     * @return ServiceConfig <p>Review service configuration.</p>
     */
    public CustomGuardrailServiceConfigInput getServiceConfig() {
        return this.ServiceConfig;
    }

    /**
     * Set <p>Review service configuration.</p>
     * @param ServiceConfig <p>Review service configuration.</p>
     */
    public void setServiceConfig(CustomGuardrailServiceConfigInput ServiceConfig) {
        this.ServiceConfig = ServiceConfig;
    }

    /**
     * Get <p>Review response determination configuration.</p> 
     * @return DecisionConfig <p>Review response determination configuration.</p>
     */
    public CustomGuardrailDecisionConfigInput getDecisionConfig() {
        return this.DecisionConfig;
    }

    /**
     * Set <p>Review response determination configuration.</p>
     * @param DecisionConfig <p>Review response determination configuration.</p>
     */
    public void setDecisionConfig(CustomGuardrailDecisionConfigInput DecisionConfig) {
        this.DecisionConfig = DecisionConfig;
    }

    /**
     * Get <p>Resource binding scope: global or resource. When modifying, pass the new complete scope instead of appending incrementally.</p> 
     * @return Scope <p>Resource binding scope: global or resource. When modifying, pass the new complete scope instead of appending incrementally.</p>
     */
    public CustomGuardrailScopeInput getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Resource binding scope: global or resource. When modifying, pass the new complete scope instead of appending incrementally.</p>
     * @param Scope <p>Resource binding scope: global or resource. When modifying, pass the new complete scope instead of appending incrementally.</p>
     */
    public void setScope(CustomGuardrailScopeInput Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>Required. The authentication type must be explicitly selected. For no authentication, enter {"AuthType":"none"}.</p> 
     * @return AuthConfig <p>Required. The authentication type must be explicitly selected. For no authentication, enter {"AuthType":"none"}.</p>
     */
    public CustomGuardrailAuthConfigInput getAuthConfig() {
        return this.AuthConfig;
    }

    /**
     * Set <p>Required. The authentication type must be explicitly selected. For no authentication, enter {"AuthType":"none"}.</p>
     * @param AuthConfig <p>Required. The authentication type must be explicitly selected. For no authentication, enter {"AuthType":"none"}.</p>
     */
    public void setAuthConfig(CustomGuardrailAuthConfigInput AuthConfig) {
        this.AuthConfig = AuthConfig;
    }

    /**
     * Get <p>Required. Direction, HandleAction, TimeoutMs, and FailureMode must all be explicitly specified.</p> 
     * @return BehaviorConfig <p>Required. Direction, HandleAction, TimeoutMs, and FailureMode must all be explicitly specified.</p>
     */
    public CustomGuardrailBehaviorConfigInput getBehaviorConfig() {
        return this.BehaviorConfig;
    }

    /**
     * Set <p>Required. Direction, HandleAction, TimeoutMs, and FailureMode must all be explicitly specified.</p>
     * @param BehaviorConfig <p>Required. Direction, HandleAction, TimeoutMs, and FailureMode must all be explicitly specified.</p>
     */
    public void setBehaviorConfig(CustomGuardrailBehaviorConfigInput BehaviorConfig) {
        this.BehaviorConfig = BehaviorConfig;
    }

    /**
     * Get <p>Policy description, up to 200 characters.</p> 
     * @return Description <p>Policy description, up to 200 characters.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Policy description, up to 200 characters.</p>
     * @param Description <p>Policy description, up to 200 characters.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Whether to enable the policy. Default value: true.</p> 
     * @return Enabled <p>Whether to enable the policy. Default value: true.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Whether to enable the policy. Default value: true.</p>
     * @param Enabled <p>Whether to enable the policy. Default value: true.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>Filtering and sampling configuration.</p> 
     * @return FilterConfig <p>Filtering and sampling configuration.</p>
     */
    public CustomGuardrailFilterConfigInput getFilterConfig() {
        return this.FilterConfig;
    }

    /**
     * Set <p>Filtering and sampling configuration.</p>
     * @param FilterConfig <p>Filtering and sampling configuration.</p>
     */
    public void setFilterConfig(CustomGuardrailFilterConfigInput FilterConfig) {
        this.FilterConfig = FilterConfig;
    }

    public CreateAIGWCustomGuardrailPolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAIGWCustomGuardrailPolicyRequest(CreateAIGWCustomGuardrailPolicyRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ServiceConfig != null) {
            this.ServiceConfig = new CustomGuardrailServiceConfigInput(source.ServiceConfig);
        }
        if (source.DecisionConfig != null) {
            this.DecisionConfig = new CustomGuardrailDecisionConfigInput(source.DecisionConfig);
        }
        if (source.Scope != null) {
            this.Scope = new CustomGuardrailScopeInput(source.Scope);
        }
        if (source.AuthConfig != null) {
            this.AuthConfig = new CustomGuardrailAuthConfigInput(source.AuthConfig);
        }
        if (source.BehaviorConfig != null) {
            this.BehaviorConfig = new CustomGuardrailBehaviorConfigInput(source.BehaviorConfig);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.FilterConfig != null) {
            this.FilterConfig = new CustomGuardrailFilterConfigInput(source.FilterConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamObj(map, prefix + "ServiceConfig.", this.ServiceConfig);
        this.setParamObj(map, prefix + "DecisionConfig.", this.DecisionConfig);
        this.setParamObj(map, prefix + "Scope.", this.Scope);
        this.setParamObj(map, prefix + "AuthConfig.", this.AuthConfig);
        this.setParamObj(map, prefix + "BehaviorConfig.", this.BehaviorConfig);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamObj(map, prefix + "FilterConfig.", this.FilterConfig);

    }
}

