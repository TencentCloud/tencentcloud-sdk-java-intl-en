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

public class CustomGuardrailHit extends AbstractModel {

    /**
    * <p>Business gateway request ID. This is not the RequestId of the current TencentCloud API response. Multiple moderation records may be generated for the same streaming business request.</p>
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
    * <p>Unix timestamp of the moderation record in milliseconds. Note that the StartTime/EndTime query parameters are in seconds.</p>
    */
    @SerializedName("Timestamp")
    @Expose
    private Long Timestamp;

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
    * <p>Policy name.</p>
    */
    @SerializedName("PolicyName")
    @Expose
    private String PolicyName;

    /**
    * <p>Business resource type.</p>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Business resource ID.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Kong Route ID</p>
    */
    @SerializedName("RouteId")
    @Expose
    private String RouteId;

    /**
    * <p>Business protocol.</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>Moderation direction: request or response.</p>
    */
    @SerializedName("Direction")
    @Expose
    private String Direction;

    /**
    * <p>Indicates whether it is streaming review.</p>
    */
    @SerializedName("Streaming")
    @Expose
    private Boolean Streaming;

    /**
    * <p>Indicates whether this moderation unit is marked as the final unit. It is not the basis for determining whether a match occurs or whether the connection ends normally.</p>
    */
    @SerializedName("Final")
    @Expose
    private Boolean Final;

    /**
    * <p>Normalized moderation decision, which can be allow, block, replace, or error. It is not an arbitrary value of the original custom field. In observe mode, hit decisions can still be recorded.</p>
    */
    @SerializedName("Decision")
    @Expose
    private String Decision;

    /**
    * <p>Policy configuration action.</p>
    */
    @SerializedName("ConfiguredAction")
    @Expose
    private String ConfiguredAction;

    /**
    * <p>Policy processing result of this moderation record, such as allow, block, replace, or error. It must be analyzed together with Decision, ConfiguredAction, and ErrorCode. The record does not mean that the client has successfully received all responses.</p>
    */
    @SerializedName("EffectiveAction")
    @Expose
    private String EffectiveAction;

    /**
    * <p>Whether the content is rewritten.</p>
    */
    @SerializedName("Rewritten")
    @Expose
    private Boolean Rewritten;

    /**
    * <p>Whether the request or response is blocked.</p>
    */
    @SerializedName("Blocked")
    @Expose
    private Boolean Blocked;

    /**
    * <p>Indicates whether this moderation record is degraded due to fail-open. If true, the content cannot be considered as having passed moderation.</p>
    */
    @SerializedName("Downgraded")
    @Expose
    private Boolean Downgraded;

    /**
    * <p>HTTP status code of the review service.</p>
    */
    @SerializedName("ProviderStatusCode")
    @Expose
    private Long ProviderStatusCode;

    /**
    * <p>Duration of this review call, in milliseconds, which can include decimals. It is not the total model request duration or the client's time to first token.</p>
    */
    @SerializedName("LatencyMs")
    @Expose
    private Float LatencyMs;

    /**
    * <p>Stable error code.</p>
    */
    @SerializedName("ErrorCode")
    @Expose
    private String ErrorCode;

    /**
    * <p>Review reason or error summary.</p>
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
     * Get <p>Business gateway request ID. This is not the RequestId of the current TencentCloud API response. Multiple moderation records may be generated for the same streaming business request.</p> 
     * @return RequestId <p>Business gateway request ID. This is not the RequestId of the current TencentCloud API response. Multiple moderation records may be generated for the same streaming business request.</p>
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set <p>Business gateway request ID. This is not the RequestId of the current TencentCloud API response. Multiple moderation records may be generated for the same streaming business request.</p>
     * @param RequestId <p>Business gateway request ID. This is not the RequestId of the current TencentCloud API response. Multiple moderation records may be generated for the same streaming business request.</p>
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    /**
     * Get <p>Unix timestamp of the moderation record in milliseconds. Note that the StartTime/EndTime query parameters are in seconds.</p> 
     * @return Timestamp <p>Unix timestamp of the moderation record in milliseconds. Note that the StartTime/EndTime query parameters are in seconds.</p>
     */
    public Long getTimestamp() {
        return this.Timestamp;
    }

    /**
     * Set <p>Unix timestamp of the moderation record in milliseconds. Note that the StartTime/EndTime query parameters are in seconds.</p>
     * @param Timestamp <p>Unix timestamp of the moderation record in milliseconds. Note that the StartTime/EndTime query parameters are in seconds.</p>
     */
    public void setTimestamp(Long Timestamp) {
        this.Timestamp = Timestamp;
    }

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
     * Get <p>Policy name.</p> 
     * @return PolicyName <p>Policy name.</p>
     */
    public String getPolicyName() {
        return this.PolicyName;
    }

    /**
     * Set <p>Policy name.</p>
     * @param PolicyName <p>Policy name.</p>
     */
    public void setPolicyName(String PolicyName) {
        this.PolicyName = PolicyName;
    }

    /**
     * Get <p>Business resource type.</p> 
     * @return ResourceType <p>Business resource type.</p>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Business resource type.</p>
     * @param ResourceType <p>Business resource type.</p>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Business resource ID.</p> 
     * @return ResourceId <p>Business resource ID.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Business resource ID.</p>
     * @param ResourceId <p>Business resource ID.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Kong Route ID</p> 
     * @return RouteId <p>Kong Route ID</p>
     */
    public String getRouteId() {
        return this.RouteId;
    }

    /**
     * Set <p>Kong Route ID</p>
     * @param RouteId <p>Kong Route ID</p>
     */
    public void setRouteId(String RouteId) {
        this.RouteId = RouteId;
    }

    /**
     * Get <p>Business protocol.</p> 
     * @return Protocol <p>Business protocol.</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>Business protocol.</p>
     * @param Protocol <p>Business protocol.</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>Moderation direction: request or response.</p> 
     * @return Direction <p>Moderation direction: request or response.</p>
     */
    public String getDirection() {
        return this.Direction;
    }

    /**
     * Set <p>Moderation direction: request or response.</p>
     * @param Direction <p>Moderation direction: request or response.</p>
     */
    public void setDirection(String Direction) {
        this.Direction = Direction;
    }

    /**
     * Get <p>Indicates whether it is streaming review.</p> 
     * @return Streaming <p>Indicates whether it is streaming review.</p>
     */
    public Boolean getStreaming() {
        return this.Streaming;
    }

    /**
     * Set <p>Indicates whether it is streaming review.</p>
     * @param Streaming <p>Indicates whether it is streaming review.</p>
     */
    public void setStreaming(Boolean Streaming) {
        this.Streaming = Streaming;
    }

    /**
     * Get <p>Indicates whether this moderation unit is marked as the final unit. It is not the basis for determining whether a match occurs or whether the connection ends normally.</p> 
     * @return Final <p>Indicates whether this moderation unit is marked as the final unit. It is not the basis for determining whether a match occurs or whether the connection ends normally.</p>
     */
    public Boolean getFinal() {
        return this.Final;
    }

    /**
     * Set <p>Indicates whether this moderation unit is marked as the final unit. It is not the basis for determining whether a match occurs or whether the connection ends normally.</p>
     * @param Final <p>Indicates whether this moderation unit is marked as the final unit. It is not the basis for determining whether a match occurs or whether the connection ends normally.</p>
     */
    public void setFinal(Boolean Final) {
        this.Final = Final;
    }

    /**
     * Get <p>Normalized moderation decision, which can be allow, block, replace, or error. It is not an arbitrary value of the original custom field. In observe mode, hit decisions can still be recorded.</p> 
     * @return Decision <p>Normalized moderation decision, which can be allow, block, replace, or error. It is not an arbitrary value of the original custom field. In observe mode, hit decisions can still be recorded.</p>
     */
    public String getDecision() {
        return this.Decision;
    }

    /**
     * Set <p>Normalized moderation decision, which can be allow, block, replace, or error. It is not an arbitrary value of the original custom field. In observe mode, hit decisions can still be recorded.</p>
     * @param Decision <p>Normalized moderation decision, which can be allow, block, replace, or error. It is not an arbitrary value of the original custom field. In observe mode, hit decisions can still be recorded.</p>
     */
    public void setDecision(String Decision) {
        this.Decision = Decision;
    }

    /**
     * Get <p>Policy configuration action.</p> 
     * @return ConfiguredAction <p>Policy configuration action.</p>
     */
    public String getConfiguredAction() {
        return this.ConfiguredAction;
    }

    /**
     * Set <p>Policy configuration action.</p>
     * @param ConfiguredAction <p>Policy configuration action.</p>
     */
    public void setConfiguredAction(String ConfiguredAction) {
        this.ConfiguredAction = ConfiguredAction;
    }

    /**
     * Get <p>Policy processing result of this moderation record, such as allow, block, replace, or error. It must be analyzed together with Decision, ConfiguredAction, and ErrorCode. The record does not mean that the client has successfully received all responses.</p> 
     * @return EffectiveAction <p>Policy processing result of this moderation record, such as allow, block, replace, or error. It must be analyzed together with Decision, ConfiguredAction, and ErrorCode. The record does not mean that the client has successfully received all responses.</p>
     */
    public String getEffectiveAction() {
        return this.EffectiveAction;
    }

    /**
     * Set <p>Policy processing result of this moderation record, such as allow, block, replace, or error. It must be analyzed together with Decision, ConfiguredAction, and ErrorCode. The record does not mean that the client has successfully received all responses.</p>
     * @param EffectiveAction <p>Policy processing result of this moderation record, such as allow, block, replace, or error. It must be analyzed together with Decision, ConfiguredAction, and ErrorCode. The record does not mean that the client has successfully received all responses.</p>
     */
    public void setEffectiveAction(String EffectiveAction) {
        this.EffectiveAction = EffectiveAction;
    }

    /**
     * Get <p>Whether the content is rewritten.</p> 
     * @return Rewritten <p>Whether the content is rewritten.</p>
     */
    public Boolean getRewritten() {
        return this.Rewritten;
    }

    /**
     * Set <p>Whether the content is rewritten.</p>
     * @param Rewritten <p>Whether the content is rewritten.</p>
     */
    public void setRewritten(Boolean Rewritten) {
        this.Rewritten = Rewritten;
    }

    /**
     * Get <p>Whether the request or response is blocked.</p> 
     * @return Blocked <p>Whether the request or response is blocked.</p>
     */
    public Boolean getBlocked() {
        return this.Blocked;
    }

    /**
     * Set <p>Whether the request or response is blocked.</p>
     * @param Blocked <p>Whether the request or response is blocked.</p>
     */
    public void setBlocked(Boolean Blocked) {
        this.Blocked = Blocked;
    }

    /**
     * Get <p>Indicates whether this moderation record is degraded due to fail-open. If true, the content cannot be considered as having passed moderation.</p> 
     * @return Downgraded <p>Indicates whether this moderation record is degraded due to fail-open. If true, the content cannot be considered as having passed moderation.</p>
     */
    public Boolean getDowngraded() {
        return this.Downgraded;
    }

    /**
     * Set <p>Indicates whether this moderation record is degraded due to fail-open. If true, the content cannot be considered as having passed moderation.</p>
     * @param Downgraded <p>Indicates whether this moderation record is degraded due to fail-open. If true, the content cannot be considered as having passed moderation.</p>
     */
    public void setDowngraded(Boolean Downgraded) {
        this.Downgraded = Downgraded;
    }

    /**
     * Get <p>HTTP status code of the review service.</p> 
     * @return ProviderStatusCode <p>HTTP status code of the review service.</p>
     */
    public Long getProviderStatusCode() {
        return this.ProviderStatusCode;
    }

    /**
     * Set <p>HTTP status code of the review service.</p>
     * @param ProviderStatusCode <p>HTTP status code of the review service.</p>
     */
    public void setProviderStatusCode(Long ProviderStatusCode) {
        this.ProviderStatusCode = ProviderStatusCode;
    }

    /**
     * Get <p>Duration of this review call, in milliseconds, which can include decimals. It is not the total model request duration or the client's time to first token.</p> 
     * @return LatencyMs <p>Duration of this review call, in milliseconds, which can include decimals. It is not the total model request duration or the client's time to first token.</p>
     */
    public Float getLatencyMs() {
        return this.LatencyMs;
    }

    /**
     * Set <p>Duration of this review call, in milliseconds, which can include decimals. It is not the total model request duration or the client's time to first token.</p>
     * @param LatencyMs <p>Duration of this review call, in milliseconds, which can include decimals. It is not the total model request duration or the client's time to first token.</p>
     */
    public void setLatencyMs(Float LatencyMs) {
        this.LatencyMs = LatencyMs;
    }

    /**
     * Get <p>Stable error code.</p> 
     * @return ErrorCode <p>Stable error code.</p>
     */
    public String getErrorCode() {
        return this.ErrorCode;
    }

    /**
     * Set <p>Stable error code.</p>
     * @param ErrorCode <p>Stable error code.</p>
     */
    public void setErrorCode(String ErrorCode) {
        this.ErrorCode = ErrorCode;
    }

    /**
     * Get <p>Review reason or error summary.</p> 
     * @return Reason <p>Review reason or error summary.</p>
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set <p>Review reason or error summary.</p>
     * @param Reason <p>Review reason or error summary.</p>
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    public CustomGuardrailHit() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailHit(CustomGuardrailHit source) {
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
        if (source.Timestamp != null) {
            this.Timestamp = new Long(source.Timestamp);
        }
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.PolicyId != null) {
            this.PolicyId = new String(source.PolicyId);
        }
        if (source.PolicyName != null) {
            this.PolicyName = new String(source.PolicyName);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.RouteId != null) {
            this.RouteId = new String(source.RouteId);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.Direction != null) {
            this.Direction = new String(source.Direction);
        }
        if (source.Streaming != null) {
            this.Streaming = new Boolean(source.Streaming);
        }
        if (source.Final != null) {
            this.Final = new Boolean(source.Final);
        }
        if (source.Decision != null) {
            this.Decision = new String(source.Decision);
        }
        if (source.ConfiguredAction != null) {
            this.ConfiguredAction = new String(source.ConfiguredAction);
        }
        if (source.EffectiveAction != null) {
            this.EffectiveAction = new String(source.EffectiveAction);
        }
        if (source.Rewritten != null) {
            this.Rewritten = new Boolean(source.Rewritten);
        }
        if (source.Blocked != null) {
            this.Blocked = new Boolean(source.Blocked);
        }
        if (source.Downgraded != null) {
            this.Downgraded = new Boolean(source.Downgraded);
        }
        if (source.ProviderStatusCode != null) {
            this.ProviderStatusCode = new Long(source.ProviderStatusCode);
        }
        if (source.LatencyMs != null) {
            this.LatencyMs = new Float(source.LatencyMs);
        }
        if (source.ErrorCode != null) {
            this.ErrorCode = new String(source.ErrorCode);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);
        this.setParamSimple(map, prefix + "Timestamp", this.Timestamp);
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "PolicyName", this.PolicyName);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "RouteId", this.RouteId);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "Direction", this.Direction);
        this.setParamSimple(map, prefix + "Streaming", this.Streaming);
        this.setParamSimple(map, prefix + "Final", this.Final);
        this.setParamSimple(map, prefix + "Decision", this.Decision);
        this.setParamSimple(map, prefix + "ConfiguredAction", this.ConfiguredAction);
        this.setParamSimple(map, prefix + "EffectiveAction", this.EffectiveAction);
        this.setParamSimple(map, prefix + "Rewritten", this.Rewritten);
        this.setParamSimple(map, prefix + "Blocked", this.Blocked);
        this.setParamSimple(map, prefix + "Downgraded", this.Downgraded);
        this.setParamSimple(map, prefix + "ProviderStatusCode", this.ProviderStatusCode);
        this.setParamSimple(map, prefix + "LatencyMs", this.LatencyMs);
        this.setParamSimple(map, prefix + "ErrorCode", this.ErrorCode);
        this.setParamSimple(map, prefix + "Reason", this.Reason);

    }
}

