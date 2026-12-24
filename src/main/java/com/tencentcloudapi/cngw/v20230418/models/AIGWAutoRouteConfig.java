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

public class AIGWAutoRouteConfig extends AbstractModel {

    /**
    * <p>Default ModelService ID that belongs to this instance. Requests are forwarded to this service when no intent is matched, the confidence is below the threshold, or recognition fails.</p>
    */
    @SerializedName("DefaultModelServiceId")
    @Expose
    private String DefaultModelServiceId;

    /**
    * <p>ModelService ID used for intent recognition at runtime. It must belong to the current gateway.</p>
    */
    @SerializedName("IntentModelServiceId")
    @Expose
    private String IntentModelServiceId;

    /**
    * <p>At least 2 rules are required. Intents cannot be duplicated, and targets must cover at least 2 different model services. The maximum number of rules is validated against the AutoRouteRuleCount quota of the gateway instance.</p>
    */
    @SerializedName("Rules")
    @Expose
    private AIGWAutoRouteRule [] Rules;

    /**
    * <p>Required for creation and modification. Valid range: 0–1.</p>
    */
    @SerializedName("ConfidenceThreshold")
    @Expose
    private Float ConfidenceThreshold;

    /**
    * <p>Name of the default model service. Returned only in query responses and ignored during saving.</p>
    */
    @SerializedName("DefaultModelServiceName")
    @Expose
    private String DefaultModelServiceName;

    /**
    * <p>Name of the intent recognition model service. Returned only in query responses and ignored during saving.</p>
    */
    @SerializedName("IntentModelServiceName")
    @Expose
    private String IntentModelServiceName;

    /**
    * <p>Whether to enable intelligent compression. Defaults to false. When enabled, the platform compresses tool result content based on built-in configurations and automatically selects a compressor based on the content type. CCR can retrieve the original text. The instance must be eligible for context compression. Otherwise, OperationDenied.OperationDenied is returned. When modifying the model API, full replacement is used. If this field is not passed, it is equivalent to disabling. When the routing policy is changed to a non-AUTO policy, this feature is automatically disabled. Query returns the current switch. For the effective progress, see CompressionStatus.</p>
    */
    @SerializedName("CompressionEnabled")
    @Expose
    private Boolean CompressionEnabled;

    /**
    * <p>Intelligent compression status. Read-only. Returned only in query responses and ignored during submission. Valid values: Disabled: Not enabled. Enabling: Being enabled (resource preparation and configuration delivery are in progress). Enabled: Effective. Disabling: Being disabled. Failed: Failed (see CompressionError for the reason).</p>
    */
    @SerializedName("CompressionStatus")
    @Expose
    private String CompressionStatus;

    /**
    * <p>Reason for intelligent compression failure. Read-only. Returned only in query responses and ignored during submission. When CompressionStatus is Failed, this field contains the desensitized failure reason, up to 256 characters. Otherwise, it is an empty string.</p>
    */
    @SerializedName("CompressionError")
    @Expose
    private String CompressionError;

    /**
     * Get <p>Default ModelService ID that belongs to this instance. Requests are forwarded to this service when no intent is matched, the confidence is below the threshold, or recognition fails.</p> 
     * @return DefaultModelServiceId <p>Default ModelService ID that belongs to this instance. Requests are forwarded to this service when no intent is matched, the confidence is below the threshold, or recognition fails.</p>
     */
    public String getDefaultModelServiceId() {
        return this.DefaultModelServiceId;
    }

    /**
     * Set <p>Default ModelService ID that belongs to this instance. Requests are forwarded to this service when no intent is matched, the confidence is below the threshold, or recognition fails.</p>
     * @param DefaultModelServiceId <p>Default ModelService ID that belongs to this instance. Requests are forwarded to this service when no intent is matched, the confidence is below the threshold, or recognition fails.</p>
     */
    public void setDefaultModelServiceId(String DefaultModelServiceId) {
        this.DefaultModelServiceId = DefaultModelServiceId;
    }

    /**
     * Get <p>ModelService ID used for intent recognition at runtime. It must belong to the current gateway.</p> 
     * @return IntentModelServiceId <p>ModelService ID used for intent recognition at runtime. It must belong to the current gateway.</p>
     */
    public String getIntentModelServiceId() {
        return this.IntentModelServiceId;
    }

    /**
     * Set <p>ModelService ID used for intent recognition at runtime. It must belong to the current gateway.</p>
     * @param IntentModelServiceId <p>ModelService ID used for intent recognition at runtime. It must belong to the current gateway.</p>
     */
    public void setIntentModelServiceId(String IntentModelServiceId) {
        this.IntentModelServiceId = IntentModelServiceId;
    }

    /**
     * Get <p>At least 2 rules are required. Intents cannot be duplicated, and targets must cover at least 2 different model services. The maximum number of rules is validated against the AutoRouteRuleCount quota of the gateway instance.</p> 
     * @return Rules <p>At least 2 rules are required. Intents cannot be duplicated, and targets must cover at least 2 different model services. The maximum number of rules is validated against the AutoRouteRuleCount quota of the gateway instance.</p>
     */
    public AIGWAutoRouteRule [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>At least 2 rules are required. Intents cannot be duplicated, and targets must cover at least 2 different model services. The maximum number of rules is validated against the AutoRouteRuleCount quota of the gateway instance.</p>
     * @param Rules <p>At least 2 rules are required. Intents cannot be duplicated, and targets must cover at least 2 different model services. The maximum number of rules is validated against the AutoRouteRuleCount quota of the gateway instance.</p>
     */
    public void setRules(AIGWAutoRouteRule [] Rules) {
        this.Rules = Rules;
    }

    /**
     * Get <p>Required for creation and modification. Valid range: 0–1.</p> 
     * @return ConfidenceThreshold <p>Required for creation and modification. Valid range: 0–1.</p>
     */
    public Float getConfidenceThreshold() {
        return this.ConfidenceThreshold;
    }

    /**
     * Set <p>Required for creation and modification. Valid range: 0–1.</p>
     * @param ConfidenceThreshold <p>Required for creation and modification. Valid range: 0–1.</p>
     */
    public void setConfidenceThreshold(Float ConfidenceThreshold) {
        this.ConfidenceThreshold = ConfidenceThreshold;
    }

    /**
     * Get <p>Name of the default model service. Returned only in query responses and ignored during saving.</p> 
     * @return DefaultModelServiceName <p>Name of the default model service. Returned only in query responses and ignored during saving.</p>
     */
    public String getDefaultModelServiceName() {
        return this.DefaultModelServiceName;
    }

    /**
     * Set <p>Name of the default model service. Returned only in query responses and ignored during saving.</p>
     * @param DefaultModelServiceName <p>Name of the default model service. Returned only in query responses and ignored during saving.</p>
     */
    public void setDefaultModelServiceName(String DefaultModelServiceName) {
        this.DefaultModelServiceName = DefaultModelServiceName;
    }

    /**
     * Get <p>Name of the intent recognition model service. Returned only in query responses and ignored during saving.</p> 
     * @return IntentModelServiceName <p>Name of the intent recognition model service. Returned only in query responses and ignored during saving.</p>
     */
    public String getIntentModelServiceName() {
        return this.IntentModelServiceName;
    }

    /**
     * Set <p>Name of the intent recognition model service. Returned only in query responses and ignored during saving.</p>
     * @param IntentModelServiceName <p>Name of the intent recognition model service. Returned only in query responses and ignored during saving.</p>
     */
    public void setIntentModelServiceName(String IntentModelServiceName) {
        this.IntentModelServiceName = IntentModelServiceName;
    }

    /**
     * Get <p>Whether to enable intelligent compression. Defaults to false. When enabled, the platform compresses tool result content based on built-in configurations and automatically selects a compressor based on the content type. CCR can retrieve the original text. The instance must be eligible for context compression. Otherwise, OperationDenied.OperationDenied is returned. When modifying the model API, full replacement is used. If this field is not passed, it is equivalent to disabling. When the routing policy is changed to a non-AUTO policy, this feature is automatically disabled. Query returns the current switch. For the effective progress, see CompressionStatus.</p> 
     * @return CompressionEnabled <p>Whether to enable intelligent compression. Defaults to false. When enabled, the platform compresses tool result content based on built-in configurations and automatically selects a compressor based on the content type. CCR can retrieve the original text. The instance must be eligible for context compression. Otherwise, OperationDenied.OperationDenied is returned. When modifying the model API, full replacement is used. If this field is not passed, it is equivalent to disabling. When the routing policy is changed to a non-AUTO policy, this feature is automatically disabled. Query returns the current switch. For the effective progress, see CompressionStatus.</p>
     */
    public Boolean getCompressionEnabled() {
        return this.CompressionEnabled;
    }

    /**
     * Set <p>Whether to enable intelligent compression. Defaults to false. When enabled, the platform compresses tool result content based on built-in configurations and automatically selects a compressor based on the content type. CCR can retrieve the original text. The instance must be eligible for context compression. Otherwise, OperationDenied.OperationDenied is returned. When modifying the model API, full replacement is used. If this field is not passed, it is equivalent to disabling. When the routing policy is changed to a non-AUTO policy, this feature is automatically disabled. Query returns the current switch. For the effective progress, see CompressionStatus.</p>
     * @param CompressionEnabled <p>Whether to enable intelligent compression. Defaults to false. When enabled, the platform compresses tool result content based on built-in configurations and automatically selects a compressor based on the content type. CCR can retrieve the original text. The instance must be eligible for context compression. Otherwise, OperationDenied.OperationDenied is returned. When modifying the model API, full replacement is used. If this field is not passed, it is equivalent to disabling. When the routing policy is changed to a non-AUTO policy, this feature is automatically disabled. Query returns the current switch. For the effective progress, see CompressionStatus.</p>
     */
    public void setCompressionEnabled(Boolean CompressionEnabled) {
        this.CompressionEnabled = CompressionEnabled;
    }

    /**
     * Get <p>Intelligent compression status. Read-only. Returned only in query responses and ignored during submission. Valid values: Disabled: Not enabled. Enabling: Being enabled (resource preparation and configuration delivery are in progress). Enabled: Effective. Disabling: Being disabled. Failed: Failed (see CompressionError for the reason).</p> 
     * @return CompressionStatus <p>Intelligent compression status. Read-only. Returned only in query responses and ignored during submission. Valid values: Disabled: Not enabled. Enabling: Being enabled (resource preparation and configuration delivery are in progress). Enabled: Effective. Disabling: Being disabled. Failed: Failed (see CompressionError for the reason).</p>
     */
    public String getCompressionStatus() {
        return this.CompressionStatus;
    }

    /**
     * Set <p>Intelligent compression status. Read-only. Returned only in query responses and ignored during submission. Valid values: Disabled: Not enabled. Enabling: Being enabled (resource preparation and configuration delivery are in progress). Enabled: Effective. Disabling: Being disabled. Failed: Failed (see CompressionError for the reason).</p>
     * @param CompressionStatus <p>Intelligent compression status. Read-only. Returned only in query responses and ignored during submission. Valid values: Disabled: Not enabled. Enabling: Being enabled (resource preparation and configuration delivery are in progress). Enabled: Effective. Disabling: Being disabled. Failed: Failed (see CompressionError for the reason).</p>
     */
    public void setCompressionStatus(String CompressionStatus) {
        this.CompressionStatus = CompressionStatus;
    }

    /**
     * Get <p>Reason for intelligent compression failure. Read-only. Returned only in query responses and ignored during submission. When CompressionStatus is Failed, this field contains the desensitized failure reason, up to 256 characters. Otherwise, it is an empty string.</p> 
     * @return CompressionError <p>Reason for intelligent compression failure. Read-only. Returned only in query responses and ignored during submission. When CompressionStatus is Failed, this field contains the desensitized failure reason, up to 256 characters. Otherwise, it is an empty string.</p>
     */
    public String getCompressionError() {
        return this.CompressionError;
    }

    /**
     * Set <p>Reason for intelligent compression failure. Read-only. Returned only in query responses and ignored during submission. When CompressionStatus is Failed, this field contains the desensitized failure reason, up to 256 characters. Otherwise, it is an empty string.</p>
     * @param CompressionError <p>Reason for intelligent compression failure. Read-only. Returned only in query responses and ignored during submission. When CompressionStatus is Failed, this field contains the desensitized failure reason, up to 256 characters. Otherwise, it is an empty string.</p>
     */
    public void setCompressionError(String CompressionError) {
        this.CompressionError = CompressionError;
    }

    public AIGWAutoRouteConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWAutoRouteConfig(AIGWAutoRouteConfig source) {
        if (source.DefaultModelServiceId != null) {
            this.DefaultModelServiceId = new String(source.DefaultModelServiceId);
        }
        if (source.IntentModelServiceId != null) {
            this.IntentModelServiceId = new String(source.IntentModelServiceId);
        }
        if (source.Rules != null) {
            this.Rules = new AIGWAutoRouteRule[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new AIGWAutoRouteRule(source.Rules[i]);
            }
        }
        if (source.ConfidenceThreshold != null) {
            this.ConfidenceThreshold = new Float(source.ConfidenceThreshold);
        }
        if (source.DefaultModelServiceName != null) {
            this.DefaultModelServiceName = new String(source.DefaultModelServiceName);
        }
        if (source.IntentModelServiceName != null) {
            this.IntentModelServiceName = new String(source.IntentModelServiceName);
        }
        if (source.CompressionEnabled != null) {
            this.CompressionEnabled = new Boolean(source.CompressionEnabled);
        }
        if (source.CompressionStatus != null) {
            this.CompressionStatus = new String(source.CompressionStatus);
        }
        if (source.CompressionError != null) {
            this.CompressionError = new String(source.CompressionError);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DefaultModelServiceId", this.DefaultModelServiceId);
        this.setParamSimple(map, prefix + "IntentModelServiceId", this.IntentModelServiceId);
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);
        this.setParamSimple(map, prefix + "ConfidenceThreshold", this.ConfidenceThreshold);
        this.setParamSimple(map, prefix + "DefaultModelServiceName", this.DefaultModelServiceName);
        this.setParamSimple(map, prefix + "IntentModelServiceName", this.IntentModelServiceName);
        this.setParamSimple(map, prefix + "CompressionEnabled", this.CompressionEnabled);
        this.setParamSimple(map, prefix + "CompressionStatus", this.CompressionStatus);
        this.setParamSimple(map, prefix + "CompressionError", this.CompressionError);

    }
}

