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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EndpointDetail extends AbstractModel {

    /**
    * <p>Inference service ID.</p>
    */
    @SerializedName("EndpointId")
    @Expose
    private String EndpointId;

    /**
    * <p>Affiliated enterprise Space ID.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Original inference service ID when unfolded across spaces; same as EndpointId when not unfolded.</p>
    */
    @SerializedName("OriginEndpointId")
    @Expose
    private String OriginEndpointId;

    /**
    * <p>Service name.</p>
    */
    @SerializedName("EndpointName")
    @Expose
    private String EndpointName;

    /**
    * <p>Model name.</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>Model ID.</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>Status. Valid values: ACTIVE (in use), INACTIVE (stopping).</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Service type. Parameter Value: TEXT_GENERATION (text generation), IMAGE_GENERATION (image generation), VIDEO_GENERATION (video generation).</p>
    */
    @SerializedName("ServiceType")
    @Expose
    private String ServiceType;

    /**
    * <p>Billing mode. Value: FREE (FREE trial), TOKEN (billing by TOKEN)</p><p>Enumeration values:</p><ul><li>FREE: FREE trial</li><li>TOKEN: billing by TOKEN</li></ul>
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * <p>Whether paid billing is enabled. true means the paid resource package is enabled, and false means use only the free quota.</p>
    */
    @SerializedName("PaymentEnabled")
    @Expose
    private Boolean PaymentEnabled;

    /**
    * <p>Billing detail info, JSON format string. Different ChargeType corresponds to different JSON structures:</p><ul><li>Free quota info (may be included in all types): {&quot;FreeQuota&quot;: {&quot;TotalQuota&quot;: 200, &quot;UsedQuota&quot;: 56, &quot;UsagePercent&quot;: 28, &quot;ExpireTime&quot;: &quot;2026-06-15T00:00:00Z&quot;}}</li><li>TPM type additionally includes: {&quot;Tpm&quot;: {&quot;TpmInputLimit&quot;: 1000, &quot;TpmOutputLimit&quot;: 1000}}</li><li>Other types: reserved for expansion.</li></ul>
    */
    @SerializedName("ChargeDetail")
    @Expose
    private String ChargeDetail;

    /**
    * <p>Stop reason. It is returned when the status is INACTIVE. Value: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance, format: INSUFFICIENT_BALANCE:&lt;resource ID to be paid&gt;), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error). When the value is INSUFFICIENT_BALANCE, the TPM package resource ID to be paid is attached after the colon. The frontend can guide users to go to the corresponding order page to complete payment.</p>
    */
    @SerializedName("StopReason")
    @Expose
    private String StopReason;

    /**
    * <p>TPM (tokens per minute traffic throttling). If not set individually for the inference service, falls back to the default TPM value of the associated model.</p>
    */
    @SerializedName("TPM")
    @Expose
    private Long TPM;

    /**
    * <p>Automatic quota adjustment</p>
    */
    @SerializedName("AutoAdjustQuota")
    @Expose
    private Long AutoAdjustQuota;

    /**
    * <p>RPM (traffic throttling by request count per minute). If no individual setting is configured for the inference service, the default RPM value of the associated model is used.</p>
    */
    @SerializedName("RPM")
    @Expose
    private Long RPM;

    /**
    * <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintenance</li><li>offline: offline</li></ul>
    */
    @SerializedName("ModelStatus")
    @Expose
    private String ModelStatus;

    /**
    * <p>Whether to participate in nighttime discounts. true means the access point participates in nighttime period discount pricing, and false means it does not.</p>
    */
    @SerializedName("NightDiscountEnabled")
    @Expose
    private Boolean NightDiscountEnabled;

    /**
     * Get <p>Inference service ID.</p> 
     * @return EndpointId <p>Inference service ID.</p>
     */
    public String getEndpointId() {
        return this.EndpointId;
    }

    /**
     * Set <p>Inference service ID.</p>
     * @param EndpointId <p>Inference service ID.</p>
     */
    public void setEndpointId(String EndpointId) {
        this.EndpointId = EndpointId;
    }

    /**
     * Get <p>Affiliated enterprise Space ID.</p> 
     * @return WorkspaceId <p>Affiliated enterprise Space ID.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Affiliated enterprise Space ID.</p>
     * @param WorkspaceId <p>Affiliated enterprise Space ID.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Original inference service ID when unfolded across spaces; same as EndpointId when not unfolded.</p> 
     * @return OriginEndpointId <p>Original inference service ID when unfolded across spaces; same as EndpointId when not unfolded.</p>
     */
    public String getOriginEndpointId() {
        return this.OriginEndpointId;
    }

    /**
     * Set <p>Original inference service ID when unfolded across spaces; same as EndpointId when not unfolded.</p>
     * @param OriginEndpointId <p>Original inference service ID when unfolded across spaces; same as EndpointId when not unfolded.</p>
     */
    public void setOriginEndpointId(String OriginEndpointId) {
        this.OriginEndpointId = OriginEndpointId;
    }

    /**
     * Get <p>Service name.</p> 
     * @return EndpointName <p>Service name.</p>
     */
    public String getEndpointName() {
        return this.EndpointName;
    }

    /**
     * Set <p>Service name.</p>
     * @param EndpointName <p>Service name.</p>
     */
    public void setEndpointName(String EndpointName) {
        this.EndpointName = EndpointName;
    }

    /**
     * Get <p>Model name.</p> 
     * @return ModelName <p>Model name.</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>Model name.</p>
     * @param ModelName <p>Model name.</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>Model ID.</p> 
     * @return ModelId <p>Model ID.</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>Model ID.</p>
     * @param ModelId <p>Model ID.</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>Status. Valid values: ACTIVE (in use), INACTIVE (stopping).</p> 
     * @return Status <p>Status. Valid values: ACTIVE (in use), INACTIVE (stopping).</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status. Valid values: ACTIVE (in use), INACTIVE (stopping).</p>
     * @param Status <p>Status. Valid values: ACTIVE (in use), INACTIVE (stopping).</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Service type. Parameter Value: TEXT_GENERATION (text generation), IMAGE_GENERATION (image generation), VIDEO_GENERATION (video generation).</p> 
     * @return ServiceType <p>Service type. Parameter Value: TEXT_GENERATION (text generation), IMAGE_GENERATION (image generation), VIDEO_GENERATION (video generation).</p>
     */
    public String getServiceType() {
        return this.ServiceType;
    }

    /**
     * Set <p>Service type. Parameter Value: TEXT_GENERATION (text generation), IMAGE_GENERATION (image generation), VIDEO_GENERATION (video generation).</p>
     * @param ServiceType <p>Service type. Parameter Value: TEXT_GENERATION (text generation), IMAGE_GENERATION (image generation), VIDEO_GENERATION (video generation).</p>
     */
    public void setServiceType(String ServiceType) {
        this.ServiceType = ServiceType;
    }

    /**
     * Get <p>Billing mode. Value: FREE (FREE trial), TOKEN (billing by TOKEN)</p><p>Enumeration values:</p><ul><li>FREE: FREE trial</li><li>TOKEN: billing by TOKEN</li></ul> 
     * @return ChargeType <p>Billing mode. Value: FREE (FREE trial), TOKEN (billing by TOKEN)</p><p>Enumeration values:</p><ul><li>FREE: FREE trial</li><li>TOKEN: billing by TOKEN</li></ul>
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set <p>Billing mode. Value: FREE (FREE trial), TOKEN (billing by TOKEN)</p><p>Enumeration values:</p><ul><li>FREE: FREE trial</li><li>TOKEN: billing by TOKEN</li></ul>
     * @param ChargeType <p>Billing mode. Value: FREE (FREE trial), TOKEN (billing by TOKEN)</p><p>Enumeration values:</p><ul><li>FREE: FREE trial</li><li>TOKEN: billing by TOKEN</li></ul>
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get <p>Whether paid billing is enabled. true means the paid resource package is enabled, and false means use only the free quota.</p> 
     * @return PaymentEnabled <p>Whether paid billing is enabled. true means the paid resource package is enabled, and false means use only the free quota.</p>
     */
    public Boolean getPaymentEnabled() {
        return this.PaymentEnabled;
    }

    /**
     * Set <p>Whether paid billing is enabled. true means the paid resource package is enabled, and false means use only the free quota.</p>
     * @param PaymentEnabled <p>Whether paid billing is enabled. true means the paid resource package is enabled, and false means use only the free quota.</p>
     */
    public void setPaymentEnabled(Boolean PaymentEnabled) {
        this.PaymentEnabled = PaymentEnabled;
    }

    /**
     * Get <p>Billing detail info, JSON format string. Different ChargeType corresponds to different JSON structures:</p><ul><li>Free quota info (may be included in all types): {&quot;FreeQuota&quot;: {&quot;TotalQuota&quot;: 200, &quot;UsedQuota&quot;: 56, &quot;UsagePercent&quot;: 28, &quot;ExpireTime&quot;: &quot;2026-06-15T00:00:00Z&quot;}}</li><li>TPM type additionally includes: {&quot;Tpm&quot;: {&quot;TpmInputLimit&quot;: 1000, &quot;TpmOutputLimit&quot;: 1000}}</li><li>Other types: reserved for expansion.</li></ul> 
     * @return ChargeDetail <p>Billing detail info, JSON format string. Different ChargeType corresponds to different JSON structures:</p><ul><li>Free quota info (may be included in all types): {&quot;FreeQuota&quot;: {&quot;TotalQuota&quot;: 200, &quot;UsedQuota&quot;: 56, &quot;UsagePercent&quot;: 28, &quot;ExpireTime&quot;: &quot;2026-06-15T00:00:00Z&quot;}}</li><li>TPM type additionally includes: {&quot;Tpm&quot;: {&quot;TpmInputLimit&quot;: 1000, &quot;TpmOutputLimit&quot;: 1000}}</li><li>Other types: reserved for expansion.</li></ul>
     */
    public String getChargeDetail() {
        return this.ChargeDetail;
    }

    /**
     * Set <p>Billing detail info, JSON format string. Different ChargeType corresponds to different JSON structures:</p><ul><li>Free quota info (may be included in all types): {&quot;FreeQuota&quot;: {&quot;TotalQuota&quot;: 200, &quot;UsedQuota&quot;: 56, &quot;UsagePercent&quot;: 28, &quot;ExpireTime&quot;: &quot;2026-06-15T00:00:00Z&quot;}}</li><li>TPM type additionally includes: {&quot;Tpm&quot;: {&quot;TpmInputLimit&quot;: 1000, &quot;TpmOutputLimit&quot;: 1000}}</li><li>Other types: reserved for expansion.</li></ul>
     * @param ChargeDetail <p>Billing detail info, JSON format string. Different ChargeType corresponds to different JSON structures:</p><ul><li>Free quota info (may be included in all types): {&quot;FreeQuota&quot;: {&quot;TotalQuota&quot;: 200, &quot;UsedQuota&quot;: 56, &quot;UsagePercent&quot;: 28, &quot;ExpireTime&quot;: &quot;2026-06-15T00:00:00Z&quot;}}</li><li>TPM type additionally includes: {&quot;Tpm&quot;: {&quot;TpmInputLimit&quot;: 1000, &quot;TpmOutputLimit&quot;: 1000}}</li><li>Other types: reserved for expansion.</li></ul>
     */
    public void setChargeDetail(String ChargeDetail) {
        this.ChargeDetail = ChargeDetail;
    }

    /**
     * Get <p>Stop reason. It is returned when the status is INACTIVE. Value: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance, format: INSUFFICIENT_BALANCE:&lt;resource ID to be paid&gt;), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error). When the value is INSUFFICIENT_BALANCE, the TPM package resource ID to be paid is attached after the colon. The frontend can guide users to go to the corresponding order page to complete payment.</p> 
     * @return StopReason <p>Stop reason. It is returned when the status is INACTIVE. Value: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance, format: INSUFFICIENT_BALANCE:&lt;resource ID to be paid&gt;), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error). When the value is INSUFFICIENT_BALANCE, the TPM package resource ID to be paid is attached after the colon. The frontend can guide users to go to the corresponding order page to complete payment.</p>
     */
    public String getStopReason() {
        return this.StopReason;
    }

    /**
     * Set <p>Stop reason. It is returned when the status is INACTIVE. Value: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance, format: INSUFFICIENT_BALANCE:&lt;resource ID to be paid&gt;), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error). When the value is INSUFFICIENT_BALANCE, the TPM package resource ID to be paid is attached after the colon. The frontend can guide users to go to the corresponding order page to complete payment.</p>
     * @param StopReason <p>Stop reason. It is returned when the status is INACTIVE. Value: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance, format: INSUFFICIENT_BALANCE:&lt;resource ID to be paid&gt;), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error). When the value is INSUFFICIENT_BALANCE, the TPM package resource ID to be paid is attached after the colon. The frontend can guide users to go to the corresponding order page to complete payment.</p>
     */
    public void setStopReason(String StopReason) {
        this.StopReason = StopReason;
    }

    /**
     * Get <p>TPM (tokens per minute traffic throttling). If not set individually for the inference service, falls back to the default TPM value of the associated model.</p> 
     * @return TPM <p>TPM (tokens per minute traffic throttling). If not set individually for the inference service, falls back to the default TPM value of the associated model.</p>
     */
    public Long getTPM() {
        return this.TPM;
    }

    /**
     * Set <p>TPM (tokens per minute traffic throttling). If not set individually for the inference service, falls back to the default TPM value of the associated model.</p>
     * @param TPM <p>TPM (tokens per minute traffic throttling). If not set individually for the inference service, falls back to the default TPM value of the associated model.</p>
     */
    public void setTPM(Long TPM) {
        this.TPM = TPM;
    }

    /**
     * Get <p>Automatic quota adjustment</p> 
     * @return AutoAdjustQuota <p>Automatic quota adjustment</p>
     */
    public Long getAutoAdjustQuota() {
        return this.AutoAdjustQuota;
    }

    /**
     * Set <p>Automatic quota adjustment</p>
     * @param AutoAdjustQuota <p>Automatic quota adjustment</p>
     */
    public void setAutoAdjustQuota(Long AutoAdjustQuota) {
        this.AutoAdjustQuota = AutoAdjustQuota;
    }

    /**
     * Get <p>RPM (traffic throttling by request count per minute). If no individual setting is configured for the inference service, the default RPM value of the associated model is used.</p> 
     * @return RPM <p>RPM (traffic throttling by request count per minute). If no individual setting is configured for the inference service, the default RPM value of the associated model is used.</p>
     */
    public Long getRPM() {
        return this.RPM;
    }

    /**
     * Set <p>RPM (traffic throttling by request count per minute). If no individual setting is configured for the inference service, the default RPM value of the associated model is used.</p>
     * @param RPM <p>RPM (traffic throttling by request count per minute). If no individual setting is configured for the inference service, the default RPM value of the associated model is used.</p>
     */
    public void setRPM(Long RPM) {
        this.RPM = RPM;
    }

    /**
     * Get <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintenance</li><li>offline: offline</li></ul> 
     * @return ModelStatus <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintenance</li><li>offline: offline</li></ul>
     */
    public String getModelStatus() {
        return this.ModelStatus;
    }

    /**
     * Set <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintenance</li><li>offline: offline</li></ul>
     * @param ModelStatus <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintenance</li><li>offline: offline</li></ul>
     */
    public void setModelStatus(String ModelStatus) {
        this.ModelStatus = ModelStatus;
    }

    /**
     * Get <p>Whether to participate in nighttime discounts. true means the access point participates in nighttime period discount pricing, and false means it does not.</p> 
     * @return NightDiscountEnabled <p>Whether to participate in nighttime discounts. true means the access point participates in nighttime period discount pricing, and false means it does not.</p>
     */
    public Boolean getNightDiscountEnabled() {
        return this.NightDiscountEnabled;
    }

    /**
     * Set <p>Whether to participate in nighttime discounts. true means the access point participates in nighttime period discount pricing, and false means it does not.</p>
     * @param NightDiscountEnabled <p>Whether to participate in nighttime discounts. true means the access point participates in nighttime period discount pricing, and false means it does not.</p>
     */
    public void setNightDiscountEnabled(Boolean NightDiscountEnabled) {
        this.NightDiscountEnabled = NightDiscountEnabled;
    }

    public EndpointDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EndpointDetail(EndpointDetail source) {
        if (source.EndpointId != null) {
            this.EndpointId = new String(source.EndpointId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.OriginEndpointId != null) {
            this.OriginEndpointId = new String(source.OriginEndpointId);
        }
        if (source.EndpointName != null) {
            this.EndpointName = new String(source.EndpointName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ServiceType != null) {
            this.ServiceType = new String(source.ServiceType);
        }
        if (source.ChargeType != null) {
            this.ChargeType = new String(source.ChargeType);
        }
        if (source.PaymentEnabled != null) {
            this.PaymentEnabled = new Boolean(source.PaymentEnabled);
        }
        if (source.ChargeDetail != null) {
            this.ChargeDetail = new String(source.ChargeDetail);
        }
        if (source.StopReason != null) {
            this.StopReason = new String(source.StopReason);
        }
        if (source.TPM != null) {
            this.TPM = new Long(source.TPM);
        }
        if (source.AutoAdjustQuota != null) {
            this.AutoAdjustQuota = new Long(source.AutoAdjustQuota);
        }
        if (source.RPM != null) {
            this.RPM = new Long(source.RPM);
        }
        if (source.ModelStatus != null) {
            this.ModelStatus = new String(source.ModelStatus);
        }
        if (source.NightDiscountEnabled != null) {
            this.NightDiscountEnabled = new Boolean(source.NightDiscountEnabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EndpointId", this.EndpointId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "OriginEndpointId", this.OriginEndpointId);
        this.setParamSimple(map, prefix + "EndpointName", this.EndpointName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ServiceType", this.ServiceType);
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamSimple(map, prefix + "PaymentEnabled", this.PaymentEnabled);
        this.setParamSimple(map, prefix + "ChargeDetail", this.ChargeDetail);
        this.setParamSimple(map, prefix + "StopReason", this.StopReason);
        this.setParamSimple(map, prefix + "TPM", this.TPM);
        this.setParamSimple(map, prefix + "AutoAdjustQuota", this.AutoAdjustQuota);
        this.setParamSimple(map, prefix + "RPM", this.RPM);
        this.setParamSimple(map, prefix + "ModelStatus", this.ModelStatus);
        this.setParamSimple(map, prefix + "NightDiscountEnabled", this.NightDiscountEnabled);

    }
}

