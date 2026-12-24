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

public class DescribeAIGWCustomGuardrailPolicyResult extends AbstractModel {

    /**
    * <p>Policy ID.</p>
    */
    @SerializedName("PolicyId")
    @Expose
    private String PolicyId;

    /**
    * <p>Policy name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Policy description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Expected enablement status of the policy. To check whether it actually takes effect, check EffectiveEnabled and SyncStatus.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>Current control plane calculated value. It is true when Enabled=true and SyncStatus=synced. It does not mean that a real service request has passed review, nor does it replace DP synchronization/link verification.</p>
    */
    @SerializedName("EffectiveEnabled")
    @Expose
    private Boolean EffectiveEnabled;

    /**
    * <p>Review service configuration.</p>
    */
    @SerializedName("ServiceConfig")
    @Expose
    private CustomGuardrailServiceConfig ServiceConfig;

    /**
    * <p>Desensitized view for review engine authentication. Only the authentication type, Header name, and key existence status are returned. ApiKey is not returned.</p>
    */
    @SerializedName("AuthConfig")
    @Expose
    private CustomGuardrailAuthConfig AuthConfig;

    /**
    * <p>Review response determination configuration.</p>
    */
    @SerializedName("DecisionConfig")
    @Expose
    private CustomGuardrailDecisionConfig DecisionConfig;

    /**
    * <p>Processing action configuration.</p>
    */
    @SerializedName("BehaviorConfig")
    @Expose
    private CustomGuardrailBehaviorConfig BehaviorConfig;

    /**
    * <p>Filtering and sampling configuration.</p>
    */
    @SerializedName("FilterConfig")
    @Expose
    private CustomGuardrailFilterConfig FilterConfig;

    /**
    * <p>Effective scope.</p>
    */
    @SerializedName("Scope")
    @Expose
    private CustomGuardrailScope Scope;

    /**
    * <p>Binding and plugin projection information from the business resource to Kong Route. One business resource may correspond to multiple Routes.</p>
    */
    @SerializedName("Bindings")
    @Expose
    private CustomGuardrailPolicyBinding [] Bindings;

    /**
    * <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
    */
    @SerializedName("SyncStatus")
    @Expose
    private String SyncStatus;

    /**
    * <p>Summary of configuration synchronization errors. This field may be omitted if there are no errors.</p>
    */
    @SerializedName("SyncError")
    @Expose
    private String SyncError;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Last modification time.</p>
    */
    @SerializedName("ModificationTime")
    @Expose
    private String ModificationTime;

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
     * Get <p>Policy name.</p> 
     * @return Name <p>Policy name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Policy name.</p>
     * @param Name <p>Policy name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Policy description.</p> 
     * @return Description <p>Policy description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Policy description.</p>
     * @param Description <p>Policy description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Expected enablement status of the policy. To check whether it actually takes effect, check EffectiveEnabled and SyncStatus.</p> 
     * @return Enabled <p>Expected enablement status of the policy. To check whether it actually takes effect, check EffectiveEnabled and SyncStatus.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Expected enablement status of the policy. To check whether it actually takes effect, check EffectiveEnabled and SyncStatus.</p>
     * @param Enabled <p>Expected enablement status of the policy. To check whether it actually takes effect, check EffectiveEnabled and SyncStatus.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>Current control plane calculated value. It is true when Enabled=true and SyncStatus=synced. It does not mean that a real service request has passed review, nor does it replace DP synchronization/link verification.</p> 
     * @return EffectiveEnabled <p>Current control plane calculated value. It is true when Enabled=true and SyncStatus=synced. It does not mean that a real service request has passed review, nor does it replace DP synchronization/link verification.</p>
     */
    public Boolean getEffectiveEnabled() {
        return this.EffectiveEnabled;
    }

    /**
     * Set <p>Current control plane calculated value. It is true when Enabled=true and SyncStatus=synced. It does not mean that a real service request has passed review, nor does it replace DP synchronization/link verification.</p>
     * @param EffectiveEnabled <p>Current control plane calculated value. It is true when Enabled=true and SyncStatus=synced. It does not mean that a real service request has passed review, nor does it replace DP synchronization/link verification.</p>
     */
    public void setEffectiveEnabled(Boolean EffectiveEnabled) {
        this.EffectiveEnabled = EffectiveEnabled;
    }

    /**
     * Get <p>Review service configuration.</p> 
     * @return ServiceConfig <p>Review service configuration.</p>
     */
    public CustomGuardrailServiceConfig getServiceConfig() {
        return this.ServiceConfig;
    }

    /**
     * Set <p>Review service configuration.</p>
     * @param ServiceConfig <p>Review service configuration.</p>
     */
    public void setServiceConfig(CustomGuardrailServiceConfig ServiceConfig) {
        this.ServiceConfig = ServiceConfig;
    }

    /**
     * Get <p>Desensitized view for review engine authentication. Only the authentication type, Header name, and key existence status are returned. ApiKey is not returned.</p> 
     * @return AuthConfig <p>Desensitized view for review engine authentication. Only the authentication type, Header name, and key existence status are returned. ApiKey is not returned.</p>
     */
    public CustomGuardrailAuthConfig getAuthConfig() {
        return this.AuthConfig;
    }

    /**
     * Set <p>Desensitized view for review engine authentication. Only the authentication type, Header name, and key existence status are returned. ApiKey is not returned.</p>
     * @param AuthConfig <p>Desensitized view for review engine authentication. Only the authentication type, Header name, and key existence status are returned. ApiKey is not returned.</p>
     */
    public void setAuthConfig(CustomGuardrailAuthConfig AuthConfig) {
        this.AuthConfig = AuthConfig;
    }

    /**
     * Get <p>Review response determination configuration.</p> 
     * @return DecisionConfig <p>Review response determination configuration.</p>
     */
    public CustomGuardrailDecisionConfig getDecisionConfig() {
        return this.DecisionConfig;
    }

    /**
     * Set <p>Review response determination configuration.</p>
     * @param DecisionConfig <p>Review response determination configuration.</p>
     */
    public void setDecisionConfig(CustomGuardrailDecisionConfig DecisionConfig) {
        this.DecisionConfig = DecisionConfig;
    }

    /**
     * Get <p>Processing action configuration.</p> 
     * @return BehaviorConfig <p>Processing action configuration.</p>
     */
    public CustomGuardrailBehaviorConfig getBehaviorConfig() {
        return this.BehaviorConfig;
    }

    /**
     * Set <p>Processing action configuration.</p>
     * @param BehaviorConfig <p>Processing action configuration.</p>
     */
    public void setBehaviorConfig(CustomGuardrailBehaviorConfig BehaviorConfig) {
        this.BehaviorConfig = BehaviorConfig;
    }

    /**
     * Get <p>Filtering and sampling configuration.</p> 
     * @return FilterConfig <p>Filtering and sampling configuration.</p>
     */
    public CustomGuardrailFilterConfig getFilterConfig() {
        return this.FilterConfig;
    }

    /**
     * Set <p>Filtering and sampling configuration.</p>
     * @param FilterConfig <p>Filtering and sampling configuration.</p>
     */
    public void setFilterConfig(CustomGuardrailFilterConfig FilterConfig) {
        this.FilterConfig = FilterConfig;
    }

    /**
     * Get <p>Effective scope.</p> 
     * @return Scope <p>Effective scope.</p>
     */
    public CustomGuardrailScope getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Effective scope.</p>
     * @param Scope <p>Effective scope.</p>
     */
    public void setScope(CustomGuardrailScope Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>Binding and plugin projection information from the business resource to Kong Route. One business resource may correspond to multiple Routes.</p> 
     * @return Bindings <p>Binding and plugin projection information from the business resource to Kong Route. One business resource may correspond to multiple Routes.</p>
     */
    public CustomGuardrailPolicyBinding [] getBindings() {
        return this.Bindings;
    }

    /**
     * Set <p>Binding and plugin projection information from the business resource to Kong Route. One business resource may correspond to multiple Routes.</p>
     * @param Bindings <p>Binding and plugin projection information from the business resource to Kong Route. One business resource may correspond to multiple Routes.</p>
     */
    public void setBindings(CustomGuardrailPolicyBinding [] Bindings) {
        this.Bindings = Bindings;
    }

    /**
     * Get <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p> 
     * @return SyncStatus <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
     */
    public String getSyncStatus() {
        return this.SyncStatus;
    }

    /**
     * Set <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
     * @param SyncStatus <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
     */
    public void setSyncStatus(String SyncStatus) {
        this.SyncStatus = SyncStatus;
    }

    /**
     * Get <p>Summary of configuration synchronization errors. This field may be omitted if there are no errors.</p> 
     * @return SyncError <p>Summary of configuration synchronization errors. This field may be omitted if there are no errors.</p>
     */
    public String getSyncError() {
        return this.SyncError;
    }

    /**
     * Set <p>Summary of configuration synchronization errors. This field may be omitted if there are no errors.</p>
     * @param SyncError <p>Summary of configuration synchronization errors. This field may be omitted if there are no errors.</p>
     */
    public void setSyncError(String SyncError) {
        this.SyncError = SyncError;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Last modification time.</p> 
     * @return ModificationTime <p>Last modification time.</p>
     */
    public String getModificationTime() {
        return this.ModificationTime;
    }

    /**
     * Set <p>Last modification time.</p>
     * @param ModificationTime <p>Last modification time.</p>
     */
    public void setModificationTime(String ModificationTime) {
        this.ModificationTime = ModificationTime;
    }

    public DescribeAIGWCustomGuardrailPolicyResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWCustomGuardrailPolicyResult(DescribeAIGWCustomGuardrailPolicyResult source) {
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
        if (source.EffectiveEnabled != null) {
            this.EffectiveEnabled = new Boolean(source.EffectiveEnabled);
        }
        if (source.ServiceConfig != null) {
            this.ServiceConfig = new CustomGuardrailServiceConfig(source.ServiceConfig);
        }
        if (source.AuthConfig != null) {
            this.AuthConfig = new CustomGuardrailAuthConfig(source.AuthConfig);
        }
        if (source.DecisionConfig != null) {
            this.DecisionConfig = new CustomGuardrailDecisionConfig(source.DecisionConfig);
        }
        if (source.BehaviorConfig != null) {
            this.BehaviorConfig = new CustomGuardrailBehaviorConfig(source.BehaviorConfig);
        }
        if (source.FilterConfig != null) {
            this.FilterConfig = new CustomGuardrailFilterConfig(source.FilterConfig);
        }
        if (source.Scope != null) {
            this.Scope = new CustomGuardrailScope(source.Scope);
        }
        if (source.Bindings != null) {
            this.Bindings = new CustomGuardrailPolicyBinding[source.Bindings.length];
            for (int i = 0; i < source.Bindings.length; i++) {
                this.Bindings[i] = new CustomGuardrailPolicyBinding(source.Bindings[i]);
            }
        }
        if (source.SyncStatus != null) {
            this.SyncStatus = new String(source.SyncStatus);
        }
        if (source.SyncError != null) {
            this.SyncError = new String(source.SyncError);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModificationTime != null) {
            this.ModificationTime = new String(source.ModificationTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "EffectiveEnabled", this.EffectiveEnabled);
        this.setParamObj(map, prefix + "ServiceConfig.", this.ServiceConfig);
        this.setParamObj(map, prefix + "AuthConfig.", this.AuthConfig);
        this.setParamObj(map, prefix + "DecisionConfig.", this.DecisionConfig);
        this.setParamObj(map, prefix + "BehaviorConfig.", this.BehaviorConfig);
        this.setParamObj(map, prefix + "FilterConfig.", this.FilterConfig);
        this.setParamObj(map, prefix + "Scope.", this.Scope);
        this.setParamArrayObj(map, prefix + "Bindings.", this.Bindings);
        this.setParamSimple(map, prefix + "SyncStatus", this.SyncStatus);
        this.setParamSimple(map, prefix + "SyncError", this.SyncError);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModificationTime", this.ModificationTime);

    }
}

