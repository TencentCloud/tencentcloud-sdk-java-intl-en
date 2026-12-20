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

public class CreateTokenPlanApiKeysRequest extends AbstractModel {

    /**
    * <p>Package ID. You can obtain it through the DescribeTokenPlanList API.</p>
    */
    @SerializedName("TeamId")
    @Expose
    private String TeamId;

    /**
    * <p>API key name, up to 128 characters. If the number of API keys created exceeds 1, the actual name format is {ApiKeyName}-{serial number} (for example, mykey-1, mykey-2).</p>
    */
    @SerializedName("ApiKeyName")
    @Expose
    private String ApiKeyName;

    /**
    * <p>Number of creations. Value range: 1–10.</p>
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
    * <p>List of available models. If the package type is the enterprise edition professional package, this field is required. You can specify a Model or pass in "all". "all" means all models supported by the package are available for use. To specify specific models, pass in Model IDs. "all" and specific Model IDs cannot be specified at the same time. If the package type is the enterprise edition lite package, this field will be force overwritten to ["auto"] regardless of whether it is provided and what value is passed in.</p>
    */
    @SerializedName("AllowedModels")
    @Expose
    private String [] AllowedModels;

    /**
    * <p>Exclusive reserved quota. If not passed in, the value is `0`, which means no exclusive reserved quota is assigned to the API Key. Measurement units are as follows:</p><ul><li>If the package type is professional, the unit is point;</li><li>If the package type is lite, the unit is token.</li></ul>
    */
    @SerializedName("ExclusiveQuota")
    @Expose
    private Long ExclusiveQuota;

    /**
    * <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no upper limit is set. The units are as follows:</p><ul><li>For the professional package type, the unit is points;</li><li>For the lite package type, the unit is tokens.</li></ul>
    */
    @SerializedName("TotalQuota")
    @Expose
    private Long TotalQuota;

    /**
    * <p>TPM (Tokens Per Minute) limit. If not passed, the plan-level TPM is used. Must be >= 0 and <= the package TPM.</p>
    */
    @SerializedName("TPM")
    @Expose
    private Long TPM;

    /**
    * <p>IP allowlist. Supports IPv4 single address (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats. Up to 50 entries, duplicates not allowed; IPv6 and IP range are not supported. If not passed or an empty array is passed, no restriction is applied. During batch creation, all APIKeys share the same allowlist.</p>
    */
    @SerializedName("IpWhitelist")
    @Expose
    private String [] IpWhitelist;

    /**
    * <p>Whether to enable excess pay-as-you-go billing. The default value is false. Once enabled, if the APIKey usage reaches the total credit limit and the used model has pay-as-you-go billing enabled, it will automatically switch to pay-as-you-go billing mode. This part will be billed additionally based on the pay-as-you-go price of the used model. If not enabled, calls will report an error after the usage reaches the limit.</p>
    */
    @SerializedName("OverageEnabled")
    @Expose
    private Boolean OverageEnabled;

    /**
     * Get <p>Package ID. You can obtain it through the DescribeTokenPlanList API.</p> 
     * @return TeamId <p>Package ID. You can obtain it through the DescribeTokenPlanList API.</p>
     */
    public String getTeamId() {
        return this.TeamId;
    }

    /**
     * Set <p>Package ID. You can obtain it through the DescribeTokenPlanList API.</p>
     * @param TeamId <p>Package ID. You can obtain it through the DescribeTokenPlanList API.</p>
     */
    public void setTeamId(String TeamId) {
        this.TeamId = TeamId;
    }

    /**
     * Get <p>API key name, up to 128 characters. If the number of API keys created exceeds 1, the actual name format is {ApiKeyName}-{serial number} (for example, mykey-1, mykey-2).</p> 
     * @return ApiKeyName <p>API key name, up to 128 characters. If the number of API keys created exceeds 1, the actual name format is {ApiKeyName}-{serial number} (for example, mykey-1, mykey-2).</p>
     */
    public String getApiKeyName() {
        return this.ApiKeyName;
    }

    /**
     * Set <p>API key name, up to 128 characters. If the number of API keys created exceeds 1, the actual name format is {ApiKeyName}-{serial number} (for example, mykey-1, mykey-2).</p>
     * @param ApiKeyName <p>API key name, up to 128 characters. If the number of API keys created exceeds 1, the actual name format is {ApiKeyName}-{serial number} (for example, mykey-1, mykey-2).</p>
     */
    public void setApiKeyName(String ApiKeyName) {
        this.ApiKeyName = ApiKeyName;
    }

    /**
     * Get <p>Number of creations. Value range: 1–10.</p> 
     * @return Count <p>Number of creations. Value range: 1–10.</p>
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set <p>Number of creations. Value range: 1–10.</p>
     * @param Count <p>Number of creations. Value range: 1–10.</p>
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    /**
     * Get <p>List of available models. If the package type is the enterprise edition professional package, this field is required. You can specify a Model or pass in "all". "all" means all models supported by the package are available for use. To specify specific models, pass in Model IDs. "all" and specific Model IDs cannot be specified at the same time. If the package type is the enterprise edition lite package, this field will be force overwritten to ["auto"] regardless of whether it is provided and what value is passed in.</p> 
     * @return AllowedModels <p>List of available models. If the package type is the enterprise edition professional package, this field is required. You can specify a Model or pass in "all". "all" means all models supported by the package are available for use. To specify specific models, pass in Model IDs. "all" and specific Model IDs cannot be specified at the same time. If the package type is the enterprise edition lite package, this field will be force overwritten to ["auto"] regardless of whether it is provided and what value is passed in.</p>
     */
    public String [] getAllowedModels() {
        return this.AllowedModels;
    }

    /**
     * Set <p>List of available models. If the package type is the enterprise edition professional package, this field is required. You can specify a Model or pass in "all". "all" means all models supported by the package are available for use. To specify specific models, pass in Model IDs. "all" and specific Model IDs cannot be specified at the same time. If the package type is the enterprise edition lite package, this field will be force overwritten to ["auto"] regardless of whether it is provided and what value is passed in.</p>
     * @param AllowedModels <p>List of available models. If the package type is the enterprise edition professional package, this field is required. You can specify a Model or pass in "all". "all" means all models supported by the package are available for use. To specify specific models, pass in Model IDs. "all" and specific Model IDs cannot be specified at the same time. If the package type is the enterprise edition lite package, this field will be force overwritten to ["auto"] regardless of whether it is provided and what value is passed in.</p>
     */
    public void setAllowedModels(String [] AllowedModels) {
        this.AllowedModels = AllowedModels;
    }

    /**
     * Get <p>Exclusive reserved quota. If not passed in, the value is `0`, which means no exclusive reserved quota is assigned to the API Key. Measurement units are as follows:</p><ul><li>If the package type is professional, the unit is point;</li><li>If the package type is lite, the unit is token.</li></ul> 
     * @return ExclusiveQuota <p>Exclusive reserved quota. If not passed in, the value is `0`, which means no exclusive reserved quota is assigned to the API Key. Measurement units are as follows:</p><ul><li>If the package type is professional, the unit is point;</li><li>If the package type is lite, the unit is token.</li></ul>
     */
    public Long getExclusiveQuota() {
        return this.ExclusiveQuota;
    }

    /**
     * Set <p>Exclusive reserved quota. If not passed in, the value is `0`, which means no exclusive reserved quota is assigned to the API Key. Measurement units are as follows:</p><ul><li>If the package type is professional, the unit is point;</li><li>If the package type is lite, the unit is token.</li></ul>
     * @param ExclusiveQuota <p>Exclusive reserved quota. If not passed in, the value is `0`, which means no exclusive reserved quota is assigned to the API Key. Measurement units are as follows:</p><ul><li>If the package type is professional, the unit is point;</li><li>If the package type is lite, the unit is token.</li></ul>
     */
    public void setExclusiveQuota(Long ExclusiveQuota) {
        this.ExclusiveQuota = ExclusiveQuota;
    }

    /**
     * Get <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no upper limit is set. The units are as follows:</p><ul><li>For the professional package type, the unit is points;</li><li>For the lite package type, the unit is tokens.</li></ul> 
     * @return TotalQuota <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no upper limit is set. The units are as follows:</p><ul><li>For the professional package type, the unit is points;</li><li>For the lite package type, the unit is tokens.</li></ul>
     */
    public Long getTotalQuota() {
        return this.TotalQuota;
    }

    /**
     * Set <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no upper limit is set. The units are as follows:</p><ul><li>For the professional package type, the unit is points;</li><li>For the lite package type, the unit is tokens.</li></ul>
     * @param TotalQuota <p>Total credit limit. -1 means unlimited. It must be -1 or greater than or equal to the current ExclusiveQuota of the API Key. If not passed, no upper limit is set. The units are as follows:</p><ul><li>For the professional package type, the unit is points;</li><li>For the lite package type, the unit is tokens.</li></ul>
     */
    public void setTotalQuota(Long TotalQuota) {
        this.TotalQuota = TotalQuota;
    }

    /**
     * Get <p>TPM (Tokens Per Minute) limit. If not passed, the plan-level TPM is used. Must be >= 0 and <= the package TPM.</p> 
     * @return TPM <p>TPM (Tokens Per Minute) limit. If not passed, the plan-level TPM is used. Must be >= 0 and <= the package TPM.</p>
     */
    public Long getTPM() {
        return this.TPM;
    }

    /**
     * Set <p>TPM (Tokens Per Minute) limit. If not passed, the plan-level TPM is used. Must be >= 0 and <= the package TPM.</p>
     * @param TPM <p>TPM (Tokens Per Minute) limit. If not passed, the plan-level TPM is used. Must be >= 0 and <= the package TPM.</p>
     */
    public void setTPM(Long TPM) {
        this.TPM = TPM;
    }

    /**
     * Get <p>IP allowlist. Supports IPv4 single address (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats. Up to 50 entries, duplicates not allowed; IPv6 and IP range are not supported. If not passed or an empty array is passed, no restriction is applied. During batch creation, all APIKeys share the same allowlist.</p> 
     * @return IpWhitelist <p>IP allowlist. Supports IPv4 single address (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats. Up to 50 entries, duplicates not allowed; IPv6 and IP range are not supported. If not passed or an empty array is passed, no restriction is applied. During batch creation, all APIKeys share the same allowlist.</p>
     */
    public String [] getIpWhitelist() {
        return this.IpWhitelist;
    }

    /**
     * Set <p>IP allowlist. Supports IPv4 single address (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats. Up to 50 entries, duplicates not allowed; IPv6 and IP range are not supported. If not passed or an empty array is passed, no restriction is applied. During batch creation, all APIKeys share the same allowlist.</p>
     * @param IpWhitelist <p>IP allowlist. Supports IPv4 single address (for example, 1.2.3.4) and IPv4 CIDR (for example, 10.0.0.0/24) formats. Up to 50 entries, duplicates not allowed; IPv6 and IP range are not supported. If not passed or an empty array is passed, no restriction is applied. During batch creation, all APIKeys share the same allowlist.</p>
     */
    public void setIpWhitelist(String [] IpWhitelist) {
        this.IpWhitelist = IpWhitelist;
    }

    /**
     * Get <p>Whether to enable excess pay-as-you-go billing. The default value is false. Once enabled, if the APIKey usage reaches the total credit limit and the used model has pay-as-you-go billing enabled, it will automatically switch to pay-as-you-go billing mode. This part will be billed additionally based on the pay-as-you-go price of the used model. If not enabled, calls will report an error after the usage reaches the limit.</p> 
     * @return OverageEnabled <p>Whether to enable excess pay-as-you-go billing. The default value is false. Once enabled, if the APIKey usage reaches the total credit limit and the used model has pay-as-you-go billing enabled, it will automatically switch to pay-as-you-go billing mode. This part will be billed additionally based on the pay-as-you-go price of the used model. If not enabled, calls will report an error after the usage reaches the limit.</p>
     */
    public Boolean getOverageEnabled() {
        return this.OverageEnabled;
    }

    /**
     * Set <p>Whether to enable excess pay-as-you-go billing. The default value is false. Once enabled, if the APIKey usage reaches the total credit limit and the used model has pay-as-you-go billing enabled, it will automatically switch to pay-as-you-go billing mode. This part will be billed additionally based on the pay-as-you-go price of the used model. If not enabled, calls will report an error after the usage reaches the limit.</p>
     * @param OverageEnabled <p>Whether to enable excess pay-as-you-go billing. The default value is false. Once enabled, if the APIKey usage reaches the total credit limit and the used model has pay-as-you-go billing enabled, it will automatically switch to pay-as-you-go billing mode. This part will be billed additionally based on the pay-as-you-go price of the used model. If not enabled, calls will report an error after the usage reaches the limit.</p>
     */
    public void setOverageEnabled(Boolean OverageEnabled) {
        this.OverageEnabled = OverageEnabled;
    }

    public CreateTokenPlanApiKeysRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTokenPlanApiKeysRequest(CreateTokenPlanApiKeysRequest source) {
        if (source.TeamId != null) {
            this.TeamId = new String(source.TeamId);
        }
        if (source.ApiKeyName != null) {
            this.ApiKeyName = new String(source.ApiKeyName);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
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
        if (source.TPM != null) {
            this.TPM = new Long(source.TPM);
        }
        if (source.IpWhitelist != null) {
            this.IpWhitelist = new String[source.IpWhitelist.length];
            for (int i = 0; i < source.IpWhitelist.length; i++) {
                this.IpWhitelist[i] = new String(source.IpWhitelist[i]);
            }
        }
        if (source.OverageEnabled != null) {
            this.OverageEnabled = new Boolean(source.OverageEnabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TeamId", this.TeamId);
        this.setParamSimple(map, prefix + "ApiKeyName", this.ApiKeyName);
        this.setParamSimple(map, prefix + "Count", this.Count);
        this.setParamArraySimple(map, prefix + "AllowedModels.", this.AllowedModels);
        this.setParamSimple(map, prefix + "ExclusiveQuota", this.ExclusiveQuota);
        this.setParamSimple(map, prefix + "TotalQuota", this.TotalQuota);
        this.setParamSimple(map, prefix + "TPM", this.TPM);
        this.setParamArraySimple(map, prefix + "IpWhitelist.", this.IpWhitelist);
        this.setParamSimple(map, prefix + "OverageEnabled", this.OverageEnabled);

    }
}

