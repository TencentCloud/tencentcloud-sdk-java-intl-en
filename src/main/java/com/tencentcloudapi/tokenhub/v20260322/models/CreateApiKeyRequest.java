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

public class CreateApiKeyRequest extends AbstractModel {

    /**
    * <p>API key name. It cannot be modified after creation.</p>
    */
    @SerializedName("ApiKeyName")
    @Expose
    private String ApiKeyName;

    /**
    * <p>Platform type. Value: maas</p>
    */
    @SerializedName("Platform")
    @Expose
    private String Platform;

    /**
    * <p>Binding type. Value: all (all models and access points), model_custom_endpoint_custom (custom model + custom access point).</p><p>Enumeration values:</p><ul><li>all: All models and access points</li><li>model_custom_endpoint_custom: Custom model + custom access point</li></ul>
    */
    @SerializedName("BindType")
    @Expose
    private String BindType;

    /**
    * <p>Remark information.</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>Initial status. Valid values: enable, disable. Default if not passed: enable.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Resource bound list (mix of model and endpoint). Each item requires explicitly specifying ResourceType. Leave it empty when BindType is all; required when BindType is model_custom_endpoint_custom.</p>
    */
    @SerializedName("Bindings")
    @Expose
    private BindingItem [] Bindings;

    /**
    * <p>IP allowlist. Supports IPv4 (for example, 1.2.3.4) and CIDR (for example, 10.0.0.0/24) formats. IPv6 is not currently supported. Up to 50 entries, duplicates not supported. Passing no value or an empty array indicates no IP restriction.</p>
    */
    @SerializedName("IpWhitelist")
    @Expose
    private String [] IpWhitelist;

    /**
    * <p>Token quota configuration dimension list. Optional. If not passed, quota is disabled.</p>
    */
    @SerializedName("Quotas")
    @Expose
    private QuotaCreateItem [] Quotas;

    /**
     * Get <p>API key name. It cannot be modified after creation.</p> 
     * @return ApiKeyName <p>API key name. It cannot be modified after creation.</p>
     */
    public String getApiKeyName() {
        return this.ApiKeyName;
    }

    /**
     * Set <p>API key name. It cannot be modified after creation.</p>
     * @param ApiKeyName <p>API key name. It cannot be modified after creation.</p>
     */
    public void setApiKeyName(String ApiKeyName) {
        this.ApiKeyName = ApiKeyName;
    }

    /**
     * Get <p>Platform type. Value: maas</p> 
     * @return Platform <p>Platform type. Value: maas</p>
     */
    public String getPlatform() {
        return this.Platform;
    }

    /**
     * Set <p>Platform type. Value: maas</p>
     * @param Platform <p>Platform type. Value: maas</p>
     */
    public void setPlatform(String Platform) {
        this.Platform = Platform;
    }

    /**
     * Get <p>Binding type. Value: all (all models and access points), model_custom_endpoint_custom (custom model + custom access point).</p><p>Enumeration values:</p><ul><li>all: All models and access points</li><li>model_custom_endpoint_custom: Custom model + custom access point</li></ul> 
     * @return BindType <p>Binding type. Value: all (all models and access points), model_custom_endpoint_custom (custom model + custom access point).</p><p>Enumeration values:</p><ul><li>all: All models and access points</li><li>model_custom_endpoint_custom: Custom model + custom access point</li></ul>
     */
    public String getBindType() {
        return this.BindType;
    }

    /**
     * Set <p>Binding type. Value: all (all models and access points), model_custom_endpoint_custom (custom model + custom access point).</p><p>Enumeration values:</p><ul><li>all: All models and access points</li><li>model_custom_endpoint_custom: Custom model + custom access point</li></ul>
     * @param BindType <p>Binding type. Value: all (all models and access points), model_custom_endpoint_custom (custom model + custom access point).</p><p>Enumeration values:</p><ul><li>all: All models and access points</li><li>model_custom_endpoint_custom: Custom model + custom access point</li></ul>
     */
    public void setBindType(String BindType) {
        this.BindType = BindType;
    }

    /**
     * Get <p>Remark information.</p> 
     * @return Remark <p>Remark information.</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>Remark information.</p>
     * @param Remark <p>Remark information.</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>Initial status. Valid values: enable, disable. Default if not passed: enable.</p> 
     * @return Status <p>Initial status. Valid values: enable, disable. Default if not passed: enable.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Initial status. Valid values: enable, disable. Default if not passed: enable.</p>
     * @param Status <p>Initial status. Valid values: enable, disable. Default if not passed: enable.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Resource bound list (mix of model and endpoint). Each item requires explicitly specifying ResourceType. Leave it empty when BindType is all; required when BindType is model_custom_endpoint_custom.</p> 
     * @return Bindings <p>Resource bound list (mix of model and endpoint). Each item requires explicitly specifying ResourceType. Leave it empty when BindType is all; required when BindType is model_custom_endpoint_custom.</p>
     */
    public BindingItem [] getBindings() {
        return this.Bindings;
    }

    /**
     * Set <p>Resource bound list (mix of model and endpoint). Each item requires explicitly specifying ResourceType. Leave it empty when BindType is all; required when BindType is model_custom_endpoint_custom.</p>
     * @param Bindings <p>Resource bound list (mix of model and endpoint). Each item requires explicitly specifying ResourceType. Leave it empty when BindType is all; required when BindType is model_custom_endpoint_custom.</p>
     */
    public void setBindings(BindingItem [] Bindings) {
        this.Bindings = Bindings;
    }

    /**
     * Get <p>IP allowlist. Supports IPv4 (for example, 1.2.3.4) and CIDR (for example, 10.0.0.0/24) formats. IPv6 is not currently supported. Up to 50 entries, duplicates not supported. Passing no value or an empty array indicates no IP restriction.</p> 
     * @return IpWhitelist <p>IP allowlist. Supports IPv4 (for example, 1.2.3.4) and CIDR (for example, 10.0.0.0/24) formats. IPv6 is not currently supported. Up to 50 entries, duplicates not supported. Passing no value or an empty array indicates no IP restriction.</p>
     */
    public String [] getIpWhitelist() {
        return this.IpWhitelist;
    }

    /**
     * Set <p>IP allowlist. Supports IPv4 (for example, 1.2.3.4) and CIDR (for example, 10.0.0.0/24) formats. IPv6 is not currently supported. Up to 50 entries, duplicates not supported. Passing no value or an empty array indicates no IP restriction.</p>
     * @param IpWhitelist <p>IP allowlist. Supports IPv4 (for example, 1.2.3.4) and CIDR (for example, 10.0.0.0/24) formats. IPv6 is not currently supported. Up to 50 entries, duplicates not supported. Passing no value or an empty array indicates no IP restriction.</p>
     */
    public void setIpWhitelist(String [] IpWhitelist) {
        this.IpWhitelist = IpWhitelist;
    }

    /**
     * Get <p>Token quota configuration dimension list. Optional. If not passed, quota is disabled.</p> 
     * @return Quotas <p>Token quota configuration dimension list. Optional. If not passed, quota is disabled.</p>
     */
    public QuotaCreateItem [] getQuotas() {
        return this.Quotas;
    }

    /**
     * Set <p>Token quota configuration dimension list. Optional. If not passed, quota is disabled.</p>
     * @param Quotas <p>Token quota configuration dimension list. Optional. If not passed, quota is disabled.</p>
     */
    public void setQuotas(QuotaCreateItem [] Quotas) {
        this.Quotas = Quotas;
    }

    public CreateApiKeyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateApiKeyRequest(CreateApiKeyRequest source) {
        if (source.ApiKeyName != null) {
            this.ApiKeyName = new String(source.ApiKeyName);
        }
        if (source.Platform != null) {
            this.Platform = new String(source.Platform);
        }
        if (source.BindType != null) {
            this.BindType = new String(source.BindType);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Bindings != null) {
            this.Bindings = new BindingItem[source.Bindings.length];
            for (int i = 0; i < source.Bindings.length; i++) {
                this.Bindings[i] = new BindingItem(source.Bindings[i]);
            }
        }
        if (source.IpWhitelist != null) {
            this.IpWhitelist = new String[source.IpWhitelist.length];
            for (int i = 0; i < source.IpWhitelist.length; i++) {
                this.IpWhitelist[i] = new String(source.IpWhitelist[i]);
            }
        }
        if (source.Quotas != null) {
            this.Quotas = new QuotaCreateItem[source.Quotas.length];
            for (int i = 0; i < source.Quotas.length; i++) {
                this.Quotas[i] = new QuotaCreateItem(source.Quotas[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ApiKeyName", this.ApiKeyName);
        this.setParamSimple(map, prefix + "Platform", this.Platform);
        this.setParamSimple(map, prefix + "BindType", this.BindType);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "Bindings.", this.Bindings);
        this.setParamArraySimple(map, prefix + "IpWhitelist.", this.IpWhitelist);
        this.setParamArrayObj(map, prefix + "Quotas.", this.Quotas);

    }
}

