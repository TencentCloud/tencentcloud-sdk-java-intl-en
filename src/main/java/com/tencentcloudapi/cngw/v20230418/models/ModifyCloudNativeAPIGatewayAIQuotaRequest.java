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

public class ModifyCloudNativeAPIGatewayAIQuotaRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Quota id.</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: number of tokens</li><li>Cost: cost</li></ul>
    */
    @SerializedName("QuotaType")
    @Expose
    private String QuotaType;

    /**
    * <p>Quota period unit.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li></ul>
    */
    @SerializedName("PeriodUnit")
    @Expose
    private String PeriodUnit;

    /**
    * <p>Quota.</p>
    */
    @SerializedName("QuotaLimit")
    @Expose
    private Long QuotaLimit;

    /**
    * <p>Enable.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>Quota exceeded behavior.</p><p>Enumeration values:</p><ul><li>Reject: rejects requests</li><li>AllowOverage: allows requests to exceed the quota</li></ul>
    */
    @SerializedName("ExceedAction")
    @Expose
    private String ExceedAction;

    /**
    * <p>Whether cache is counted.</p>
    */
    @SerializedName("CacheHitStat")
    @Expose
    private String CacheHitStat;

    /**
    * <p>Sub-resource scope of a resource.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a resource</li><li>Specified: specified sub-resources of a resource</li></ul><p>Default value: All</p><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>Resource name.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul>
    */
    @SerializedName("SubResourceType")
    @Expose
    private String SubResourceType;

    /**
    * <p>Sub-resource information.</p>
    */
    @SerializedName("SubResources")
    @Expose
    private AIGWQuotaSubItem [] SubResources;

    /**
    * <p>Whether to set the overage percentage. This parameter is available only in the AllowOverage scenario for consumers. It must be set to false for Consumer groups.</p>
    */
    @SerializedName("SetExceedPercentage")
    @Expose
    private Boolean SetExceedPercentage;

    /**
    * <p>Overage percentage. This parameter is set only when SetExceedPercentage is enabled for consumers. Value range: 1–100. Consumer groups do not support overage percentage.</p>
    */
    @SerializedName("ExceedPercentage")
    @Expose
    private Long ExceedPercentage;

    /**
    * <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p>
    */
    @SerializedName("QuotaCarryOverEnabled")
    @Expose
    private Boolean QuotaCarryOverEnabled;

    /**
    * <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p>
    */
    @SerializedName("QuotaCarryOverLimit")
    @Expose
    private Long QuotaCarryOverLimit;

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
     * Get <p>Quota id.</p> 
     * @return Id <p>Quota id.</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Quota id.</p>
     * @param Id <p>Quota id.</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: number of tokens</li><li>Cost: cost</li></ul> 
     * @return QuotaType <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: number of tokens</li><li>Cost: cost</li></ul>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: number of tokens</li><li>Cost: cost</li></ul>
     * @param QuotaType <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: number of tokens</li><li>Cost: cost</li></ul>
     */
    public void setQuotaType(String QuotaType) {
        this.QuotaType = QuotaType;
    }

    /**
     * Get <p>Quota period unit.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li></ul> 
     * @return PeriodUnit <p>Quota period unit.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li></ul>
     */
    public String getPeriodUnit() {
        return this.PeriodUnit;
    }

    /**
     * Set <p>Quota period unit.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li></ul>
     * @param PeriodUnit <p>Quota period unit.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li></ul>
     */
    public void setPeriodUnit(String PeriodUnit) {
        this.PeriodUnit = PeriodUnit;
    }

    /**
     * Get <p>Quota.</p> 
     * @return QuotaLimit <p>Quota.</p>
     */
    public Long getQuotaLimit() {
        return this.QuotaLimit;
    }

    /**
     * Set <p>Quota.</p>
     * @param QuotaLimit <p>Quota.</p>
     */
    public void setQuotaLimit(Long QuotaLimit) {
        this.QuotaLimit = QuotaLimit;
    }

    /**
     * Get <p>Enable.</p> 
     * @return Enabled <p>Enable.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Enable.</p>
     * @param Enabled <p>Enable.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>Quota exceeded behavior.</p><p>Enumeration values:</p><ul><li>Reject: rejects requests</li><li>AllowOverage: allows requests to exceed the quota</li></ul> 
     * @return ExceedAction <p>Quota exceeded behavior.</p><p>Enumeration values:</p><ul><li>Reject: rejects requests</li><li>AllowOverage: allows requests to exceed the quota</li></ul>
     */
    public String getExceedAction() {
        return this.ExceedAction;
    }

    /**
     * Set <p>Quota exceeded behavior.</p><p>Enumeration values:</p><ul><li>Reject: rejects requests</li><li>AllowOverage: allows requests to exceed the quota</li></ul>
     * @param ExceedAction <p>Quota exceeded behavior.</p><p>Enumeration values:</p><ul><li>Reject: rejects requests</li><li>AllowOverage: allows requests to exceed the quota</li></ul>
     */
    public void setExceedAction(String ExceedAction) {
        this.ExceedAction = ExceedAction;
    }

    /**
     * Get <p>Whether cache is counted.</p> 
     * @return CacheHitStat <p>Whether cache is counted.</p>
     */
    public String getCacheHitStat() {
        return this.CacheHitStat;
    }

    /**
     * Set <p>Whether cache is counted.</p>
     * @param CacheHitStat <p>Whether cache is counted.</p>
     */
    public void setCacheHitStat(String CacheHitStat) {
        this.CacheHitStat = CacheHitStat;
    }

    /**
     * Get <p>Sub-resource scope of a resource.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a resource</li><li>Specified: specified sub-resources of a resource</li></ul><p>Default value: All</p><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p> 
     * @return Scope <p>Sub-resource scope of a resource.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a resource</li><li>Specified: specified sub-resources of a resource</li></ul><p>Default value: All</p><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Sub-resource scope of a resource.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a resource</li><li>Specified: specified sub-resources of a resource</li></ul><p>Default value: All</p><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p>
     * @param Scope <p>Sub-resource scope of a resource.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a resource</li><li>Specified: specified sub-resources of a resource</li></ul><p>Default value: All</p><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>Resource name.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul> 
     * @return SubResourceType <p>Resource name.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul>
     */
    public String getSubResourceType() {
        return this.SubResourceType;
    }

    /**
     * Set <p>Resource name.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul>
     * @param SubResourceType <p>Resource name.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul>
     */
    public void setSubResourceType(String SubResourceType) {
        this.SubResourceType = SubResourceType;
    }

    /**
     * Get <p>Sub-resource information.</p> 
     * @return SubResources <p>Sub-resource information.</p>
     */
    public AIGWQuotaSubItem [] getSubResources() {
        return this.SubResources;
    }

    /**
     * Set <p>Sub-resource information.</p>
     * @param SubResources <p>Sub-resource information.</p>
     */
    public void setSubResources(AIGWQuotaSubItem [] SubResources) {
        this.SubResources = SubResources;
    }

    /**
     * Get <p>Whether to set the overage percentage. This parameter is available only in the AllowOverage scenario for consumers. It must be set to false for Consumer groups.</p> 
     * @return SetExceedPercentage <p>Whether to set the overage percentage. This parameter is available only in the AllowOverage scenario for consumers. It must be set to false for Consumer groups.</p>
     */
    public Boolean getSetExceedPercentage() {
        return this.SetExceedPercentage;
    }

    /**
     * Set <p>Whether to set the overage percentage. This parameter is available only in the AllowOverage scenario for consumers. It must be set to false for Consumer groups.</p>
     * @param SetExceedPercentage <p>Whether to set the overage percentage. This parameter is available only in the AllowOverage scenario for consumers. It must be set to false for Consumer groups.</p>
     */
    public void setSetExceedPercentage(Boolean SetExceedPercentage) {
        this.SetExceedPercentage = SetExceedPercentage;
    }

    /**
     * Get <p>Overage percentage. This parameter is set only when SetExceedPercentage is enabled for consumers. Value range: 1–100. Consumer groups do not support overage percentage.</p> 
     * @return ExceedPercentage <p>Overage percentage. This parameter is set only when SetExceedPercentage is enabled for consumers. Value range: 1–100. Consumer groups do not support overage percentage.</p>
     */
    public Long getExceedPercentage() {
        return this.ExceedPercentage;
    }

    /**
     * Set <p>Overage percentage. This parameter is set only when SetExceedPercentage is enabled for consumers. Value range: 1–100. Consumer groups do not support overage percentage.</p>
     * @param ExceedPercentage <p>Overage percentage. This parameter is set only when SetExceedPercentage is enabled for consumers. Value range: 1–100. Consumer groups do not support overage percentage.</p>
     */
    public void setExceedPercentage(Long ExceedPercentage) {
        this.ExceedPercentage = ExceedPercentage;
    }

    /**
     * Get <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p> 
     * @return QuotaCarryOverEnabled <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p>
     */
    public Boolean getQuotaCarryOverEnabled() {
        return this.QuotaCarryOverEnabled;
    }

    /**
     * Set <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p>
     * @param QuotaCarryOverEnabled <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p>
     */
    public void setQuotaCarryOverEnabled(Boolean QuotaCarryOverEnabled) {
        this.QuotaCarryOverEnabled = QuotaCarryOverEnabled;
    }

    /**
     * Get <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p> 
     * @return QuotaCarryOverLimit <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p>
     */
    public Long getQuotaCarryOverLimit() {
        return this.QuotaCarryOverLimit;
    }

    /**
     * Set <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p>
     * @param QuotaCarryOverLimit <p>Monthly carryover switch. Default value: false. It can be set to true only when PeriodUnit is Month, ResourceType is Consumer, SubResourceType is ModelService, and Scope is All.</p>
     */
    public void setQuotaCarryOverLimit(Long QuotaCarryOverLimit) {
        this.QuotaCarryOverLimit = QuotaCarryOverLimit;
    }

    public ModifyCloudNativeAPIGatewayAIQuotaRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewayAIQuotaRequest(ModifyCloudNativeAPIGatewayAIQuotaRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.QuotaType != null) {
            this.QuotaType = new String(source.QuotaType);
        }
        if (source.PeriodUnit != null) {
            this.PeriodUnit = new String(source.PeriodUnit);
        }
        if (source.QuotaLimit != null) {
            this.QuotaLimit = new Long(source.QuotaLimit);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.ExceedAction != null) {
            this.ExceedAction = new String(source.ExceedAction);
        }
        if (source.CacheHitStat != null) {
            this.CacheHitStat = new String(source.CacheHitStat);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.SubResourceType != null) {
            this.SubResourceType = new String(source.SubResourceType);
        }
        if (source.SubResources != null) {
            this.SubResources = new AIGWQuotaSubItem[source.SubResources.length];
            for (int i = 0; i < source.SubResources.length; i++) {
                this.SubResources[i] = new AIGWQuotaSubItem(source.SubResources[i]);
            }
        }
        if (source.SetExceedPercentage != null) {
            this.SetExceedPercentage = new Boolean(source.SetExceedPercentage);
        }
        if (source.ExceedPercentage != null) {
            this.ExceedPercentage = new Long(source.ExceedPercentage);
        }
        if (source.QuotaCarryOverEnabled != null) {
            this.QuotaCarryOverEnabled = new Boolean(source.QuotaCarryOverEnabled);
        }
        if (source.QuotaCarryOverLimit != null) {
            this.QuotaCarryOverLimit = new Long(source.QuotaCarryOverLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "PeriodUnit", this.PeriodUnit);
        this.setParamSimple(map, prefix + "QuotaLimit", this.QuotaLimit);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "ExceedAction", this.ExceedAction);
        this.setParamSimple(map, prefix + "CacheHitStat", this.CacheHitStat);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "SubResourceType", this.SubResourceType);
        this.setParamArrayObj(map, prefix + "SubResources.", this.SubResources);
        this.setParamSimple(map, prefix + "SetExceedPercentage", this.SetExceedPercentage);
        this.setParamSimple(map, prefix + "ExceedPercentage", this.ExceedPercentage);
        this.setParamSimple(map, prefix + "QuotaCarryOverEnabled", this.QuotaCarryOverEnabled);
        this.setParamSimple(map, prefix + "QuotaCarryOverLimit", this.QuotaCarryOverLimit);

    }
}

