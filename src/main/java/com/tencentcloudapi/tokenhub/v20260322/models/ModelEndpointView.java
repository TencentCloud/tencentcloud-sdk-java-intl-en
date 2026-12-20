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

public class ModelEndpointView extends AbstractModel {

    /**
    * <p>Inference service ID. The default gateway creation ID is identical to the model ID; console custom inference services start with ep-.</p>
    */
    @SerializedName("EndpointId")
    @Expose
    private String EndpointId;

    /**
    * <p>Inference service name. It is the same as ModelId when inactive.</p>
    */
    @SerializedName("EndpointName")
    @Expose
    private String EndpointName;

    /**
    * <p>Model ID.</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>Model id alias list</p>
    */
    @SerializedName("ExtraModelIds")
    @Expose
    private String [] ExtraModelIds;

    /**
    * <p>Model name.</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>Status. Valid values: ACTIVE (running), INACTIVE (stopped).</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li><li>offline: offline</li></ul>
    */
    @SerializedName("ModelStatus")
    @Expose
    private String ModelStatus;

    /**
    * <p>Model billing unit (model dimension attribute, different from billing mode ChargeType). Values: TOKEN, COUNT, CREDIT, PICTURE. Empty when inactive.</p>
    */
    @SerializedName("ModelChargeUnit")
    @Expose
    private String ModelChargeUnit;

    /**
    * <p>Service type. Fixed as TEXT_GENERATION (text generation).</p>
    */
    @SerializedName("ServiceType")
    @Expose
    private String ServiceType;

    /**
    * <p>Billing mode. Parameter Value: FREE (FREE trial), TOKEN (billing by TOKEN). Empty when inactive.</p>
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * <p>Whether postpaid mode is enabled. true means enabled, and false means not enabled. false when inactive.</p>
    */
    @SerializedName("PaymentEnabled")
    @Expose
    private Boolean PaymentEnabled;

    /**
    * <p>Billing detailed information, JSON format string, including free quota amount and other information. Empty when inactive.</p>
    */
    @SerializedName("ChargeDetail")
    @Expose
    private String ChargeDetail;

    /**
    * <p>Stop reason. Returned when the status is INACTIVE. Values: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error).</p>
    */
    @SerializedName("StopReason")
    @Expose
    private String StopReason;

    /**
    * <p>rpm limit of the inference service. If not set, it is shown based on the model-dimensional rpm limit.</p>
    */
    @SerializedName("RPM")
    @Expose
    private Long RPM;

    /**
    * <p>tpm limit of the inference service. If not set, it is shown based on the model dimension tpm limit.</p>
    */
    @SerializedName("TPM")
    @Expose
    private Long TPM;

    /**
    * <p>Model icon.</p>
    */
    @SerializedName("ModelImage")
    @Expose
    private ModelImage ModelImage;

    /**
    * <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p>
    */
    @SerializedName("OfflineAt")
    @Expose
    private String OfflineAt;

    /**
    * <p>Cessation of purchase time</p>
    */
    @SerializedName("DiscontinuedAt")
    @Expose
    private String DiscontinuedAt;

    /**
    * <p>Whether to participate in nighttime discounts. true means the access point participates in nighttime period discount pricing, and false means it does not.</p>
    */
    @SerializedName("NightDiscountEnabled")
    @Expose
    private Boolean NightDiscountEnabled;

    /**
     * Get <p>Inference service ID. The default gateway creation ID is identical to the model ID; console custom inference services start with ep-.</p> 
     * @return EndpointId <p>Inference service ID. The default gateway creation ID is identical to the model ID; console custom inference services start with ep-.</p>
     */
    public String getEndpointId() {
        return this.EndpointId;
    }

    /**
     * Set <p>Inference service ID. The default gateway creation ID is identical to the model ID; console custom inference services start with ep-.</p>
     * @param EndpointId <p>Inference service ID. The default gateway creation ID is identical to the model ID; console custom inference services start with ep-.</p>
     */
    public void setEndpointId(String EndpointId) {
        this.EndpointId = EndpointId;
    }

    /**
     * Get <p>Inference service name. It is the same as ModelId when inactive.</p> 
     * @return EndpointName <p>Inference service name. It is the same as ModelId when inactive.</p>
     */
    public String getEndpointName() {
        return this.EndpointName;
    }

    /**
     * Set <p>Inference service name. It is the same as ModelId when inactive.</p>
     * @param EndpointName <p>Inference service name. It is the same as ModelId when inactive.</p>
     */
    public void setEndpointName(String EndpointName) {
        this.EndpointName = EndpointName;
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
     * Get <p>Model id alias list</p> 
     * @return ExtraModelIds <p>Model id alias list</p>
     */
    public String [] getExtraModelIds() {
        return this.ExtraModelIds;
    }

    /**
     * Set <p>Model id alias list</p>
     * @param ExtraModelIds <p>Model id alias list</p>
     */
    public void setExtraModelIds(String [] ExtraModelIds) {
        this.ExtraModelIds = ExtraModelIds;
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
     * Get <p>Status. Valid values: ACTIVE (running), INACTIVE (stopped).</p> 
     * @return Status <p>Status. Valid values: ACTIVE (running), INACTIVE (stopped).</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status. Valid values: ACTIVE (running), INACTIVE (stopped).</p>
     * @param Status <p>Status. Valid values: ACTIVE (running), INACTIVE (stopped).</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li><li>offline: offline</li></ul> 
     * @return ModelStatus <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li><li>offline: offline</li></ul>
     */
    public String getModelStatus() {
        return this.ModelStatus;
    }

    /**
     * Set <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li><li>offline: offline</li></ul>
     * @param ModelStatus <p>Model status</p><p>Enumeration values:</p><ul><li>online: online</li><li>pre-offline: pre-offline</li><li>discontinued: stop new purchases</li><li>maintenance: maintaining</li><li>offline: offline</li></ul>
     */
    public void setModelStatus(String ModelStatus) {
        this.ModelStatus = ModelStatus;
    }

    /**
     * Get <p>Model billing unit (model dimension attribute, different from billing mode ChargeType). Values: TOKEN, COUNT, CREDIT, PICTURE. Empty when inactive.</p> 
     * @return ModelChargeUnit <p>Model billing unit (model dimension attribute, different from billing mode ChargeType). Values: TOKEN, COUNT, CREDIT, PICTURE. Empty when inactive.</p>
     */
    public String getModelChargeUnit() {
        return this.ModelChargeUnit;
    }

    /**
     * Set <p>Model billing unit (model dimension attribute, different from billing mode ChargeType). Values: TOKEN, COUNT, CREDIT, PICTURE. Empty when inactive.</p>
     * @param ModelChargeUnit <p>Model billing unit (model dimension attribute, different from billing mode ChargeType). Values: TOKEN, COUNT, CREDIT, PICTURE. Empty when inactive.</p>
     */
    public void setModelChargeUnit(String ModelChargeUnit) {
        this.ModelChargeUnit = ModelChargeUnit;
    }

    /**
     * Get <p>Service type. Fixed as TEXT_GENERATION (text generation).</p> 
     * @return ServiceType <p>Service type. Fixed as TEXT_GENERATION (text generation).</p>
     */
    public String getServiceType() {
        return this.ServiceType;
    }

    /**
     * Set <p>Service type. Fixed as TEXT_GENERATION (text generation).</p>
     * @param ServiceType <p>Service type. Fixed as TEXT_GENERATION (text generation).</p>
     */
    public void setServiceType(String ServiceType) {
        this.ServiceType = ServiceType;
    }

    /**
     * Get <p>Billing mode. Parameter Value: FREE (FREE trial), TOKEN (billing by TOKEN). Empty when inactive.</p> 
     * @return ChargeType <p>Billing mode. Parameter Value: FREE (FREE trial), TOKEN (billing by TOKEN). Empty when inactive.</p>
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set <p>Billing mode. Parameter Value: FREE (FREE trial), TOKEN (billing by TOKEN). Empty when inactive.</p>
     * @param ChargeType <p>Billing mode. Parameter Value: FREE (FREE trial), TOKEN (billing by TOKEN). Empty when inactive.</p>
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get <p>Whether postpaid mode is enabled. true means enabled, and false means not enabled. false when inactive.</p> 
     * @return PaymentEnabled <p>Whether postpaid mode is enabled. true means enabled, and false means not enabled. false when inactive.</p>
     */
    public Boolean getPaymentEnabled() {
        return this.PaymentEnabled;
    }

    /**
     * Set <p>Whether postpaid mode is enabled. true means enabled, and false means not enabled. false when inactive.</p>
     * @param PaymentEnabled <p>Whether postpaid mode is enabled. true means enabled, and false means not enabled. false when inactive.</p>
     */
    public void setPaymentEnabled(Boolean PaymentEnabled) {
        this.PaymentEnabled = PaymentEnabled;
    }

    /**
     * Get <p>Billing detailed information, JSON format string, including free quota amount and other information. Empty when inactive.</p> 
     * @return ChargeDetail <p>Billing detailed information, JSON format string, including free quota amount and other information. Empty when inactive.</p>
     */
    public String getChargeDetail() {
        return this.ChargeDetail;
    }

    /**
     * Set <p>Billing detailed information, JSON format string, including free quota amount and other information. Empty when inactive.</p>
     * @param ChargeDetail <p>Billing detailed information, JSON format string, including free quota amount and other information. Empty when inactive.</p>
     */
    public void setChargeDetail(String ChargeDetail) {
        this.ChargeDetail = ChargeDetail;
    }

    /**
     * Get <p>Stop reason. Returned when the status is INACTIVE. Values: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error).</p> 
     * @return StopReason <p>Stop reason. Returned when the status is INACTIVE. Values: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error).</p>
     */
    public String getStopReason() {
        return this.StopReason;
    }

    /**
     * Set <p>Stop reason. Returned when the status is INACTIVE. Values: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error).</p>
     * @param StopReason <p>Stop reason. Returned when the status is INACTIVE. Values: FREE_QUOTA_EXHAUSTED (free quota exhausted), NO_FREE_PACKAGE (no available free package), INSUFFICIENT_BALANCE (insufficient balance), BILLING_ISOLATED (account arrears isolation), INTERNAL_ERROR (internal error).</p>
     */
    public void setStopReason(String StopReason) {
        this.StopReason = StopReason;
    }

    /**
     * Get <p>rpm limit of the inference service. If not set, it is shown based on the model-dimensional rpm limit.</p> 
     * @return RPM <p>rpm limit of the inference service. If not set, it is shown based on the model-dimensional rpm limit.</p>
     */
    public Long getRPM() {
        return this.RPM;
    }

    /**
     * Set <p>rpm limit of the inference service. If not set, it is shown based on the model-dimensional rpm limit.</p>
     * @param RPM <p>rpm limit of the inference service. If not set, it is shown based on the model-dimensional rpm limit.</p>
     */
    public void setRPM(Long RPM) {
        this.RPM = RPM;
    }

    /**
     * Get <p>tpm limit of the inference service. If not set, it is shown based on the model dimension tpm limit.</p> 
     * @return TPM <p>tpm limit of the inference service. If not set, it is shown based on the model dimension tpm limit.</p>
     */
    public Long getTPM() {
        return this.TPM;
    }

    /**
     * Set <p>tpm limit of the inference service. If not set, it is shown based on the model dimension tpm limit.</p>
     * @param TPM <p>tpm limit of the inference service. If not set, it is shown based on the model dimension tpm limit.</p>
     */
    public void setTPM(Long TPM) {
        this.TPM = TPM;
    }

    /**
     * Get <p>Model icon.</p> 
     * @return ModelImage <p>Model icon.</p>
     */
    public ModelImage getModelImage() {
        return this.ModelImage;
    }

    /**
     * Set <p>Model icon.</p>
     * @param ModelImage <p>Model icon.</p>
     */
    public void setModelImage(ModelImage ModelImage) {
        this.ModelImage = ModelImage;
    }

    /**
     * Get <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p> 
     * @return OfflineAt <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p>
     */
    public String getOfflineAt() {
        return this.OfflineAt;
    }

    /**
     * Set <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p>
     * @param OfflineAt <p>Model decommissioning time. When Status=pre-offline, the model decommissioning time will be configured.</p>
     */
    public void setOfflineAt(String OfflineAt) {
        this.OfflineAt = OfflineAt;
    }

    /**
     * Get <p>Cessation of purchase time</p> 
     * @return DiscontinuedAt <p>Cessation of purchase time</p>
     */
    public String getDiscontinuedAt() {
        return this.DiscontinuedAt;
    }

    /**
     * Set <p>Cessation of purchase time</p>
     * @param DiscontinuedAt <p>Cessation of purchase time</p>
     */
    public void setDiscontinuedAt(String DiscontinuedAt) {
        this.DiscontinuedAt = DiscontinuedAt;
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

    public ModelEndpointView() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelEndpointView(ModelEndpointView source) {
        if (source.EndpointId != null) {
            this.EndpointId = new String(source.EndpointId);
        }
        if (source.EndpointName != null) {
            this.EndpointName = new String(source.EndpointName);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.ExtraModelIds != null) {
            this.ExtraModelIds = new String[source.ExtraModelIds.length];
            for (int i = 0; i < source.ExtraModelIds.length; i++) {
                this.ExtraModelIds[i] = new String(source.ExtraModelIds[i]);
            }
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ModelStatus != null) {
            this.ModelStatus = new String(source.ModelStatus);
        }
        if (source.ModelChargeUnit != null) {
            this.ModelChargeUnit = new String(source.ModelChargeUnit);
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
        if (source.RPM != null) {
            this.RPM = new Long(source.RPM);
        }
        if (source.TPM != null) {
            this.TPM = new Long(source.TPM);
        }
        if (source.ModelImage != null) {
            this.ModelImage = new ModelImage(source.ModelImage);
        }
        if (source.OfflineAt != null) {
            this.OfflineAt = new String(source.OfflineAt);
        }
        if (source.DiscontinuedAt != null) {
            this.DiscontinuedAt = new String(source.DiscontinuedAt);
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
        this.setParamSimple(map, prefix + "EndpointName", this.EndpointName);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamArraySimple(map, prefix + "ExtraModelIds.", this.ExtraModelIds);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ModelStatus", this.ModelStatus);
        this.setParamSimple(map, prefix + "ModelChargeUnit", this.ModelChargeUnit);
        this.setParamSimple(map, prefix + "ServiceType", this.ServiceType);
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamSimple(map, prefix + "PaymentEnabled", this.PaymentEnabled);
        this.setParamSimple(map, prefix + "ChargeDetail", this.ChargeDetail);
        this.setParamSimple(map, prefix + "StopReason", this.StopReason);
        this.setParamSimple(map, prefix + "RPM", this.RPM);
        this.setParamSimple(map, prefix + "TPM", this.TPM);
        this.setParamObj(map, prefix + "ModelImage.", this.ModelImage);
        this.setParamSimple(map, prefix + "OfflineAt", this.OfflineAt);
        this.setParamSimple(map, prefix + "DiscontinuedAt", this.DiscontinuedAt);
        this.setParamSimple(map, prefix + "NightDiscountEnabled", this.NightDiscountEnabled);

    }
}

