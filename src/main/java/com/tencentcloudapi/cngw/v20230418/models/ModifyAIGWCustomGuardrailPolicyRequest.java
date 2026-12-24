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

public class ModifyAIGWCustomGuardrailPolicyRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Policy ID.</p>
    */
    @SerializedName("PolicyId")
    @Expose
    private String PolicyId;

    /**
    * <p>Policy name, 1 to 64 characters in length.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Policy description, up to 200 characters. Pass an empty string to clear it.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Whether to enable the policy.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>Partial update configuration for the review service.</p>
    */
    @SerializedName("ServiceConfig")
    @Expose
    private CustomGuardrailServiceConfigPatch ServiceConfig;

    /**
    * <p>Partial update configuration for review service authentication.</p>
    */
    @SerializedName("AuthConfig")
    @Expose
    private CustomGuardrailAuthConfigPatch AuthConfig;

    /**
    * <p>Partial update configuration for review response determination.</p>
    */
    @SerializedName("DecisionConfig")
    @Expose
    private CustomGuardrailDecisionConfigPatch DecisionConfig;

    /**
    * <p>Partial update configuration for processing actions.</p>
    */
    @SerializedName("BehaviorConfig")
    @Expose
    private CustomGuardrailBehaviorConfigPatch BehaviorConfig;

    /**
    * <p>Partial update configuration for filtering and sampling.</p>
    */
    @SerializedName("FilterConfig")
    @Expose
    private CustomGuardrailFilterConfigPatch FilterConfig;

    /**
    * <p>Resource binding scope: global or resource. When modifying, pass the new complete scope instead of appending incrementally.</p>
    */
    @SerializedName("Scope")
    @Expose
    private CustomGuardrailScopeInput Scope;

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
     * Get <p>Policy ID.</p> 
     * @return PolicyId <p>Policy ID.</p>
     */
    public String getPolicyId() {
        return this.PolicyId;
    }

    /**
     * Set <p>Policy ID.</p>
     * @param PolicyId <p>Policy ID.</p>
     */
    public void setPolicyId(String PolicyId) {
        this.PolicyId = PolicyId;
    }

    /**
     * Get <p>Policy name, 1 to 64 characters in length.</p> 
     * @return Name <p>Policy name, 1 to 64 characters in length.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Policy name, 1 to 64 characters in length.</p>
     * @param Name <p>Policy name, 1 to 64 characters in length.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Policy description, up to 200 characters. Pass an empty string to clear it.</p> 
     * @return Description <p>Policy description, up to 200 characters. Pass an empty string to clear it.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Policy description, up to 200 characters. Pass an empty string to clear it.</p>
     * @param Description <p>Policy description, up to 200 characters. Pass an empty string to clear it.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Whether to enable the policy.</p> 
     * @return Enabled <p>Whether to enable the policy.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Whether to enable the policy.</p>
     * @param Enabled <p>Whether to enable the policy.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>Partial update configuration for the review service.</p> 
     * @return ServiceConfig <p>Partial update configuration for the review service.</p>
     */
    public CustomGuardrailServiceConfigPatch getServiceConfig() {
        return this.ServiceConfig;
    }

    /**
     * Set <p>Partial update configuration for the review service.</p>
     * @param ServiceConfig <p>Partial update configuration for the review service.</p>
     */
    public void setServiceConfig(CustomGuardrailServiceConfigPatch ServiceConfig) {
        this.ServiceConfig = ServiceConfig;
    }

    /**
     * Get <p>Partial update configuration for review service authentication.</p> 
     * @return AuthConfig <p>Partial update configuration for review service authentication.</p>
     */
    public CustomGuardrailAuthConfigPatch getAuthConfig() {
        return this.AuthConfig;
    }

    /**
     * Set <p>Partial update configuration for review service authentication.</p>
     * @param AuthConfig <p>Partial update configuration for review service authentication.</p>
     */
    public void setAuthConfig(CustomGuardrailAuthConfigPatch AuthConfig) {
        this.AuthConfig = AuthConfig;
    }

    /**
     * Get <p>Partial update configuration for review response determination.</p> 
     * @return DecisionConfig <p>Partial update configuration for review response determination.</p>
     */
    public CustomGuardrailDecisionConfigPatch getDecisionConfig() {
        return this.DecisionConfig;
    }

    /**
     * Set <p>Partial update configuration for review response determination.</p>
     * @param DecisionConfig <p>Partial update configuration for review response determination.</p>
     */
    public void setDecisionConfig(CustomGuardrailDecisionConfigPatch DecisionConfig) {
        this.DecisionConfig = DecisionConfig;
    }

    /**
     * Get <p>Partial update configuration for processing actions.</p> 
     * @return BehaviorConfig <p>Partial update configuration for processing actions.</p>
     */
    public CustomGuardrailBehaviorConfigPatch getBehaviorConfig() {
        return this.BehaviorConfig;
    }

    /**
     * Set <p>Partial update configuration for processing actions.</p>
     * @param BehaviorConfig <p>Partial update configuration for processing actions.</p>
     */
    public void setBehaviorConfig(CustomGuardrailBehaviorConfigPatch BehaviorConfig) {
        this.BehaviorConfig = BehaviorConfig;
    }

    /**
     * Get <p>Partial update configuration for filtering and sampling.</p> 
     * @return FilterConfig <p>Partial update configuration for filtering and sampling.</p>
     */
    public CustomGuardrailFilterConfigPatch getFilterConfig() {
        return this.FilterConfig;
    }

    /**
     * Set <p>Partial update configuration for filtering and sampling.</p>
     * @param FilterConfig <p>Partial update configuration for filtering and sampling.</p>
     */
    public void setFilterConfig(CustomGuardrailFilterConfigPatch FilterConfig) {
        this.FilterConfig = FilterConfig;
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

    public ModifyAIGWCustomGuardrailPolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAIGWCustomGuardrailPolicyRequest(ModifyAIGWCustomGuardrailPolicyRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.PolicyId != null) {
            this.PolicyId = new String(source.PolicyId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.ServiceConfig != null) {
            this.ServiceConfig = new CustomGuardrailServiceConfigPatch(source.ServiceConfig);
        }
        if (source.AuthConfig != null) {
            this.AuthConfig = new CustomGuardrailAuthConfigPatch(source.AuthConfig);
        }
        if (source.DecisionConfig != null) {
            this.DecisionConfig = new CustomGuardrailDecisionConfigPatch(source.DecisionConfig);
        }
        if (source.BehaviorConfig != null) {
            this.BehaviorConfig = new CustomGuardrailBehaviorConfigPatch(source.BehaviorConfig);
        }
        if (source.FilterConfig != null) {
            this.FilterConfig = new CustomGuardrailFilterConfigPatch(source.FilterConfig);
        }
        if (source.Scope != null) {
            this.Scope = new CustomGuardrailScopeInput(source.Scope);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamObj(map, prefix + "ServiceConfig.", this.ServiceConfig);
        this.setParamObj(map, prefix + "AuthConfig.", this.AuthConfig);
        this.setParamObj(map, prefix + "DecisionConfig.", this.DecisionConfig);
        this.setParamObj(map, prefix + "BehaviorConfig.", this.BehaviorConfig);
        this.setParamObj(map, prefix + "FilterConfig.", this.FilterConfig);
        this.setParamObj(map, prefix + "Scope.", this.Scope);

    }
}

