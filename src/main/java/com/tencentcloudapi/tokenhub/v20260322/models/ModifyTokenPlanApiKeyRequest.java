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

public class ModifyTokenPlanApiKeyRequest extends AbstractModel {

    /**
    * <p>API Key ID.</p>
    */
    @SerializedName("ApiKeyId")
    @Expose
    private String ApiKeyId;

    /**
    * <p>List of available models. If not provided, no modification is made.</p><ul><li><p>If the package type is the enterprise edition professional package:<br>1) Pass in "all": use all models supported by the package.<br>2) Pass in a Model ID: specify a specific model. "all" and specific Model IDs cannot be specified at the same time.</p></li><li><p>If the package type is the enterprise edition lite package, this parameter is not allowed.</p></li></ul>
    */
    @SerializedName("AllowedModels")
    @Expose
    private String [] AllowedModels;

    /**
    * <p>Exclusive limit. If not passed, no modification will be made. Measurement units:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul>
    */
    @SerializedName("ExclusiveQuota")
    @Expose
    private Long ExclusiveQuota;

    /**
    * <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no modification is made. Measurement units are as follows:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul>
    */
    @SerializedName("TotalQuota")
    @Expose
    private Long TotalQuota;

    /**
    * <p>Whether to enable the API Key. Values: enable (enable), disable (disable). If not passed, no modification is made.</p>
    */
    @SerializedName("UseStatus")
    @Expose
    private String UseStatus;

    /**
    * <p>TPM (Tokens Per Minute) limit. If not passed, no modification will be made. Must be >= 0 and <= the package TPM.</p>
    */
    @SerializedName("TPM")
    @Expose
    private Long TPM;

    /**
    * <p>IP allowlist. If not passed, no modification is made. An empty array means clearing (no IP restriction). A non-empty array means overwriting. IPv4 single addresses (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats are supported, with up to 50 entries. The name must be unique. IPv6 and IP ranges are not supported.</p>
    */
    @SerializedName("IpWhitelist")
    @Expose
    private String [] IpWhitelist;

    /**
     * Get <p>API Key ID.</p> 
     * @return ApiKeyId <p>API Key ID.</p>
     */
    public String getApiKeyId() {
        return this.ApiKeyId;
    }

    /**
     * Set <p>API Key ID.</p>
     * @param ApiKeyId <p>API Key ID.</p>
     */
    public void setApiKeyId(String ApiKeyId) {
        this.ApiKeyId = ApiKeyId;
    }

    /**
     * Get <p>List of available models. If not provided, no modification is made.</p><ul><li><p>If the package type is the enterprise edition professional package:<br>1) Pass in "all": use all models supported by the package.<br>2) Pass in a Model ID: specify a specific model. "all" and specific Model IDs cannot be specified at the same time.</p></li><li><p>If the package type is the enterprise edition lite package, this parameter is not allowed.</p></li></ul> 
     * @return AllowedModels <p>List of available models. If not provided, no modification is made.</p><ul><li><p>If the package type is the enterprise edition professional package:<br>1) Pass in "all": use all models supported by the package.<br>2) Pass in a Model ID: specify a specific model. "all" and specific Model IDs cannot be specified at the same time.</p></li><li><p>If the package type is the enterprise edition lite package, this parameter is not allowed.</p></li></ul>
     */
    public String [] getAllowedModels() {
        return this.AllowedModels;
    }

    /**
     * Set <p>List of available models. If not provided, no modification is made.</p><ul><li><p>If the package type is the enterprise edition professional package:<br>1) Pass in "all": use all models supported by the package.<br>2) Pass in a Model ID: specify a specific model. "all" and specific Model IDs cannot be specified at the same time.</p></li><li><p>If the package type is the enterprise edition lite package, this parameter is not allowed.</p></li></ul>
     * @param AllowedModels <p>List of available models. If not provided, no modification is made.</p><ul><li><p>If the package type is the enterprise edition professional package:<br>1) Pass in "all": use all models supported by the package.<br>2) Pass in a Model ID: specify a specific model. "all" and specific Model IDs cannot be specified at the same time.</p></li><li><p>If the package type is the enterprise edition lite package, this parameter is not allowed.</p></li></ul>
     */
    public void setAllowedModels(String [] AllowedModels) {
        this.AllowedModels = AllowedModels;
    }

    /**
     * Get <p>Exclusive limit. If not passed, no modification will be made. Measurement units:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul> 
     * @return ExclusiveQuota <p>Exclusive limit. If not passed, no modification will be made. Measurement units:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul>
     */
    public Long getExclusiveQuota() {
        return this.ExclusiveQuota;
    }

    /**
     * Set <p>Exclusive limit. If not passed, no modification will be made. Measurement units:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul>
     * @param ExclusiveQuota <p>Exclusive limit. If not passed, no modification will be made. Measurement units:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul>
     */
    public void setExclusiveQuota(Long ExclusiveQuota) {
        this.ExclusiveQuota = ExclusiveQuota;
    }

    /**
     * Get <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no modification is made. Measurement units are as follows:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul> 
     * @return TotalQuota <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no modification is made. Measurement units are as follows:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul>
     */
    public Long getTotalQuota() {
        return this.TotalQuota;
    }

    /**
     * Set <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no modification is made. Measurement units are as follows:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul>
     * @param TotalQuota <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no modification is made. Measurement units are as follows:</p><ul><li>If the package type is professional, the measurement unit is point;</li><li>If the package type is enterprise-auto, the measurement unit is token.</li></ul>
     */
    public void setTotalQuota(Long TotalQuota) {
        this.TotalQuota = TotalQuota;
    }

    /**
     * Get <p>Whether to enable the API Key. Values: enable (enable), disable (disable). If not passed, no modification is made.</p> 
     * @return UseStatus <p>Whether to enable the API Key. Values: enable (enable), disable (disable). If not passed, no modification is made.</p>
     */
    public String getUseStatus() {
        return this.UseStatus;
    }

    /**
     * Set <p>Whether to enable the API Key. Values: enable (enable), disable (disable). If not passed, no modification is made.</p>
     * @param UseStatus <p>Whether to enable the API Key. Values: enable (enable), disable (disable). If not passed, no modification is made.</p>
     */
    public void setUseStatus(String UseStatus) {
        this.UseStatus = UseStatus;
    }

    /**
     * Get <p>TPM (Tokens Per Minute) limit. If not passed, no modification will be made. Must be >= 0 and <= the package TPM.</p> 
     * @return TPM <p>TPM (Tokens Per Minute) limit. If not passed, no modification will be made. Must be >= 0 and <= the package TPM.</p>
     */
    public Long getTPM() {
        return this.TPM;
    }

    /**
     * Set <p>TPM (Tokens Per Minute) limit. If not passed, no modification will be made. Must be >= 0 and <= the package TPM.</p>
     * @param TPM <p>TPM (Tokens Per Minute) limit. If not passed, no modification will be made. Must be >= 0 and <= the package TPM.</p>
     */
    public void setTPM(Long TPM) {
        this.TPM = TPM;
    }

    /**
     * Get <p>IP allowlist. If not passed, no modification is made. An empty array means clearing (no IP restriction). A non-empty array means overwriting. IPv4 single addresses (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats are supported, with up to 50 entries. The name must be unique. IPv6 and IP ranges are not supported.</p> 
     * @return IpWhitelist <p>IP allowlist. If not passed, no modification is made. An empty array means clearing (no IP restriction). A non-empty array means overwriting. IPv4 single addresses (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats are supported, with up to 50 entries. The name must be unique. IPv6 and IP ranges are not supported.</p>
     */
    public String [] getIpWhitelist() {
        return this.IpWhitelist;
    }

    /**
     * Set <p>IP allowlist. If not passed, no modification is made. An empty array means clearing (no IP restriction). A non-empty array means overwriting. IPv4 single addresses (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats are supported, with up to 50 entries. The name must be unique. IPv6 and IP ranges are not supported.</p>
     * @param IpWhitelist <p>IP allowlist. If not passed, no modification is made. An empty array means clearing (no IP restriction). A non-empty array means overwriting. IPv4 single addresses (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats are supported, with up to 50 entries. The name must be unique. IPv6 and IP ranges are not supported.</p>
     */
    public void setIpWhitelist(String [] IpWhitelist) {
        this.IpWhitelist = IpWhitelist;
    }

    public ModifyTokenPlanApiKeyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyTokenPlanApiKeyRequest(ModifyTokenPlanApiKeyRequest source) {
        if (source.ApiKeyId != null) {
            this.ApiKeyId = new String(source.ApiKeyId);
        }
        if (source.AllowedModels != null) {
            this.AllowedModels = new String[source.AllowedModels.length];
            for (int i = 0; i < source.AllowedModels.length; i++) {
                this.AllowedModels[i] = new String(source.AllowedModels[i]);
            }
        }
        if (source.ExclusiveQuota != null) {
            this.ExclusiveQuota = new Long(source.ExclusiveQuota);
        }
        if (source.TotalQuota != null) {
            this.TotalQuota = new Long(source.TotalQuota);
        }
        if (source.UseStatus != null) {
            this.UseStatus = new String(source.UseStatus);
        }
        if (source.TPM != null) {
            this.TPM = new Long(source.TPM);
        }
        if (source.IpWhitelist != null) {
            this.IpWhitelist = new String[source.IpWhitelist.length];
            for (int i = 0; i < source.IpWhitelist.length; i++) {
                this.IpWhitelist[i] = new String(source.IpWhitelist[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ApiKeyId", this.ApiKeyId);
        this.setParamArraySimple(map, prefix + "AllowedModels.", this.AllowedModels);
        this.setParamSimple(map, prefix + "ExclusiveQuota", this.ExclusiveQuota);
        this.setParamSimple(map, prefix + "TotalQuota", this.TotalQuota);
        this.setParamSimple(map, prefix + "UseStatus", this.UseStatus);
        this.setParamSimple(map, prefix + "TPM", this.TPM);
        this.setParamArraySimple(map, prefix + "IpWhitelist.", this.IpWhitelist);

    }
}

