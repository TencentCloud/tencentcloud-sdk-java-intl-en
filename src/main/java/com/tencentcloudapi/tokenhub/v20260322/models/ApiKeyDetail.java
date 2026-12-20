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

public class ApiKeyDetail extends AbstractModel {

    /**
    * API Key ID.
    */
    @SerializedName("ApiKeyId")
    @Expose
    private String ApiKeyId;

    /**
    * Name
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * API key value. The API returns a masked value.
    */
    @SerializedName("ApiKey")
    @Expose
    private String ApiKey;

    /**
    * Remarks.
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * Platform type. Currently supported value: maas
    */
    @SerializedName("Platform")
    @Expose
    private String Platform;

    /**
    * Root account.
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * Sub-account.
    */
    @SerializedName("SubUin")
    @Expose
    private String SubUin;

    /**
    * Status. Valid values: enable, disable.
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * Binding type. Valid values: all (all models and services), model_all_endpoint_custom (all models + custom services), model_custom_endpoint_all (custom models + all services), model_custom_endpoint_custom (custom models + custom services).
    */
    @SerializedName("BindType")
    @Expose
    private String BindType;

    /**
    * Creation time. Format: YYYY-MM-DD HH:mm:ss.
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * Update time. Format: YYYY-MM-DD HH:mm:ss.
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * Application ID.
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * Whether it is editable. true means editable, false means non-editable.
    */
    @SerializedName("Editable")
    @Expose
    private Boolean Editable;

    /**
    * List of bound resources. Distinguishes between endpoint and model types.
    */
    @SerializedName("BindingItems")
    @Expose
    private BindingItem [] BindingItems;

    /**
    * IP allowlist. IPv4 and CIDR formats are supported. An empty array indicates no IP restriction.
    */
    @SerializedName("IpWhitelist")
    @Expose
    private String [] IpWhitelist;

    /**
    * When Platform is maas, this field is empty.
    */
    @SerializedName("Creator")
    @Expose
    private String Creator;

    /**
    * Token quota information in multiple dimensions. This field is not returned if no quota is configured.
    */
    @SerializedName("QuotaSet")
    @Expose
    private QuotaInfo [] QuotaSet;

    /**
    * Token quota status. An empty string means no quota package is configured. `active` means configured and currently available. `inactive` means configured but quota exhausted.
    */
    @SerializedName("QuotaStatus")
    @Expose
    private String QuotaStatus;

    /**
     * Get API Key ID. 
     * @return ApiKeyId API Key ID.
     */
    public String getApiKeyId() {
        return this.ApiKeyId;
    }

    /**
     * Set API Key ID.
     * @param ApiKeyId API Key ID.
     */
    public void setApiKeyId(String ApiKeyId) {
        this.ApiKeyId = ApiKeyId;
    }

    /**
     * Get Name 
     * @return Name Name
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Name
     * @param Name Name
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get API key value. The API returns a masked value. 
     * @return ApiKey API key value. The API returns a masked value.
     */
    public String getApiKey() {
        return this.ApiKey;
    }

    /**
     * Set API key value. The API returns a masked value.
     * @param ApiKey API key value. The API returns a masked value.
     */
    public void setApiKey(String ApiKey) {
        this.ApiKey = ApiKey;
    }

    /**
     * Get Remarks. 
     * @return Remark Remarks.
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set Remarks.
     * @param Remark Remarks.
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get Platform type. Currently supported value: maas 
     * @return Platform Platform type. Currently supported value: maas
     */
    public String getPlatform() {
        return this.Platform;
    }

    /**
     * Set Platform type. Currently supported value: maas
     * @param Platform Platform type. Currently supported value: maas
     */
    public void setPlatform(String Platform) {
        this.Platform = Platform;
    }

    /**
     * Get Root account. 
     * @return Uin Root account.
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set Root account.
     * @param Uin Root account.
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get Sub-account. 
     * @return SubUin Sub-account.
     */
    public String getSubUin() {
        return this.SubUin;
    }

    /**
     * Set Sub-account.
     * @param SubUin Sub-account.
     */
    public void setSubUin(String SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get Status. Valid values: enable, disable. 
     * @return Status Status. Valid values: enable, disable.
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set Status. Valid values: enable, disable.
     * @param Status Status. Valid values: enable, disable.
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get Binding type. Valid values: all (all models and services), model_all_endpoint_custom (all models + custom services), model_custom_endpoint_all (custom models + all services), model_custom_endpoint_custom (custom models + custom services). 
     * @return BindType Binding type. Valid values: all (all models and services), model_all_endpoint_custom (all models + custom services), model_custom_endpoint_all (custom models + all services), model_custom_endpoint_custom (custom models + custom services).
     */
    public String getBindType() {
        return this.BindType;
    }

    /**
     * Set Binding type. Valid values: all (all models and services), model_all_endpoint_custom (all models + custom services), model_custom_endpoint_all (custom models + all services), model_custom_endpoint_custom (custom models + custom services).
     * @param BindType Binding type. Valid values: all (all models and services), model_all_endpoint_custom (all models + custom services), model_custom_endpoint_all (custom models + all services), model_custom_endpoint_custom (custom models + custom services).
     */
    public void setBindType(String BindType) {
        this.BindType = BindType;
    }

    /**
     * Get Creation time. Format: YYYY-MM-DD HH:mm:ss. 
     * @return CreateTime Creation time. Format: YYYY-MM-DD HH:mm:ss.
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set Creation time. Format: YYYY-MM-DD HH:mm:ss.
     * @param CreateTime Creation time. Format: YYYY-MM-DD HH:mm:ss.
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get Update time. Format: YYYY-MM-DD HH:mm:ss. 
     * @return UpdateTime Update time. Format: YYYY-MM-DD HH:mm:ss.
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set Update time. Format: YYYY-MM-DD HH:mm:ss.
     * @param UpdateTime Update time. Format: YYYY-MM-DD HH:mm:ss.
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get Application ID. 
     * @return AppId Application ID.
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set Application ID.
     * @param AppId Application ID.
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get Whether it is editable. true means editable, false means non-editable. 
     * @return Editable Whether it is editable. true means editable, false means non-editable.
     */
    public Boolean getEditable() {
        return this.Editable;
    }

    /**
     * Set Whether it is editable. true means editable, false means non-editable.
     * @param Editable Whether it is editable. true means editable, false means non-editable.
     */
    public void setEditable(Boolean Editable) {
        this.Editable = Editable;
    }

    /**
     * Get List of bound resources. Distinguishes between endpoint and model types. 
     * @return BindingItems List of bound resources. Distinguishes between endpoint and model types.
     */
    public BindingItem [] getBindingItems() {
        return this.BindingItems;
    }

    /**
     * Set List of bound resources. Distinguishes between endpoint and model types.
     * @param BindingItems List of bound resources. Distinguishes between endpoint and model types.
     */
    public void setBindingItems(BindingItem [] BindingItems) {
        this.BindingItems = BindingItems;
    }

    /**
     * Get IP allowlist. IPv4 and CIDR formats are supported. An empty array indicates no IP restriction. 
     * @return IpWhitelist IP allowlist. IPv4 and CIDR formats are supported. An empty array indicates no IP restriction.
     */
    public String [] getIpWhitelist() {
        return this.IpWhitelist;
    }

    /**
     * Set IP allowlist. IPv4 and CIDR formats are supported. An empty array indicates no IP restriction.
     * @param IpWhitelist IP allowlist. IPv4 and CIDR formats are supported. An empty array indicates no IP restriction.
     */
    public void setIpWhitelist(String [] IpWhitelist) {
        this.IpWhitelist = IpWhitelist;
    }

    /**
     * Get When Platform is maas, this field is empty. 
     * @return Creator When Platform is maas, this field is empty.
     */
    public String getCreator() {
        return this.Creator;
    }

    /**
     * Set When Platform is maas, this field is empty.
     * @param Creator When Platform is maas, this field is empty.
     */
    public void setCreator(String Creator) {
        this.Creator = Creator;
    }

    /**
     * Get Token quota information in multiple dimensions. This field is not returned if no quota is configured. 
     * @return QuotaSet Token quota information in multiple dimensions. This field is not returned if no quota is configured.
     */
    public QuotaInfo [] getQuotaSet() {
        return this.QuotaSet;
    }

    /**
     * Set Token quota information in multiple dimensions. This field is not returned if no quota is configured.
     * @param QuotaSet Token quota information in multiple dimensions. This field is not returned if no quota is configured.
     */
    public void setQuotaSet(QuotaInfo [] QuotaSet) {
        this.QuotaSet = QuotaSet;
    }

    /**
     * Get Token quota status. An empty string means no quota package is configured. `active` means configured and currently available. `inactive` means configured but quota exhausted. 
     * @return QuotaStatus Token quota status. An empty string means no quota package is configured. `active` means configured and currently available. `inactive` means configured but quota exhausted.
     */
    public String getQuotaStatus() {
        return this.QuotaStatus;
    }

    /**
     * Set Token quota status. An empty string means no quota package is configured. `active` means configured and currently available. `inactive` means configured but quota exhausted.
     * @param QuotaStatus Token quota status. An empty string means no quota package is configured. `active` means configured and currently available. `inactive` means configured but quota exhausted.
     */
    public void setQuotaStatus(String QuotaStatus) {
        this.QuotaStatus = QuotaStatus;
    }

    public ApiKeyDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ApiKeyDetail(ApiKeyDetail source) {
        if (source.ApiKeyId != null) {
            this.ApiKeyId = new String(source.ApiKeyId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ApiKey != null) {
            this.ApiKey = new String(source.ApiKey);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.Platform != null) {
            this.Platform = new String(source.Platform);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.SubUin != null) {
            this.SubUin = new String(source.SubUin);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.BindType != null) {
            this.BindType = new String(source.BindType);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.Editable != null) {
            this.Editable = new Boolean(source.Editable);
        }
        if (source.BindingItems != null) {
            this.BindingItems = new BindingItem[source.BindingItems.length];
            for (int i = 0; i < source.BindingItems.length; i++) {
                this.BindingItems[i] = new BindingItem(source.BindingItems[i]);
            }
        }
        if (source.IpWhitelist != null) {
            this.IpWhitelist = new String[source.IpWhitelist.length];
            for (int i = 0; i < source.IpWhitelist.length; i++) {
                this.IpWhitelist[i] = new String(source.IpWhitelist[i]);
            }
        }
        if (source.Creator != null) {
            this.Creator = new String(source.Creator);
        }
        if (source.QuotaSet != null) {
            this.QuotaSet = new QuotaInfo[source.QuotaSet.length];
            for (int i = 0; i < source.QuotaSet.length; i++) {
                this.QuotaSet[i] = new QuotaInfo(source.QuotaSet[i]);
            }
        }
        if (source.QuotaStatus != null) {
            this.QuotaStatus = new String(source.QuotaStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ApiKeyId", this.ApiKeyId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ApiKey", this.ApiKey);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "Platform", this.Platform);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "BindType", this.BindType);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "Editable", this.Editable);
        this.setParamArrayObj(map, prefix + "BindingItems.", this.BindingItems);
        this.setParamArraySimple(map, prefix + "IpWhitelist.", this.IpWhitelist);
        this.setParamSimple(map, prefix + "Creator", this.Creator);
        this.setParamArrayObj(map, prefix + "QuotaSet.", this.QuotaSet);
        this.setParamSimple(map, prefix + "QuotaStatus", this.QuotaStatus);

    }
}

