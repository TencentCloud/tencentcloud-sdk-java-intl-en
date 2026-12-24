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

public class CreateCloudNativeAPIGatewayAIQuotaRequest extends AbstractModel {

    /**
    * <p>Gateway instance id.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group / organization node</li><li>ModelService: Model service</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total number of tokens</li><li>Cost: cost</li></ul>
    */
    @SerializedName("QuotaType")
    @Expose
    private String QuotaType;

    /**
    * <p>Quota period.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li><li>Year: year</li></ul>
    */
    @SerializedName("PeriodUnit")
    @Expose
    private String PeriodUnit;

    /**
    * <p>Consumer ID. When ResourceType=ConsumerGroup, enter the organization node UUID.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Start.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>Quota.</p>
    */
    @SerializedName("QuotaLimit")
    @Expose
    private Long QuotaLimit;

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
    * <p>Sub-resource scope of a quota resource at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a quota resource</li><li>Specified: specified sub-resources of a quota resource</li></ul><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>Quota resource type at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p>
    */
    @SerializedName("SubResourceType")
    @Expose
    private String SubResourceType;

    /**
    * <p>List of sub-resource information of the quota resource at the Consumer granularity.</p>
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
    * <p>Maximum carryover quota at the end of the month. This field is required when QuotaCarryOverEnabled=true, and the value must be &gt;0 and ≤ QuotaLimit. This field is ignored when QuotaCarryOverEnabled=false.</p>
    */
    @SerializedName("QuotaCarryOverLimit")
    @Expose
    private Long QuotaCarryOverLimit;

    /**
    * <p>Required only when ResourceType=User. Each configures an independent quota for each user. Specified configures an independent quota for a specified user. For the same sub-resource type, quota type, and period, enabled rules for specified users take precedence.</p>
    */
    @SerializedName("UserScope")
    @Expose
    private String UserScope;

    /**
    * <p>Required when UserScope=Specified. Omit or pass an empty string when UserScope=Each. After removing leading and trailing ASCII whitespace, the length must be 1–128 bytes. The value is case-sensitive and can contain only letters, digits, and the characters _ - . @.</p>
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
     * Get <p>Gateway instance id.</p> 
     * @return GatewayId <p>Gateway instance id.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance id.</p>
     * @param GatewayId <p>Gateway instance id.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group / organization node</li><li>ModelService: Model service</li></ul> 
     * @return ResourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group / organization node</li><li>ModelService: Model service</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group / organization node</li><li>ModelService: Model service</li></ul>
     * @param ResourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group / organization node</li><li>ModelService: Model service</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total number of tokens</li><li>Cost: cost</li></ul> 
     * @return QuotaType <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total number of tokens</li><li>Cost: cost</li></ul>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total number of tokens</li><li>Cost: cost</li></ul>
     * @param QuotaType <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total number of tokens</li><li>Cost: cost</li></ul>
     */
    public void setQuotaType(String QuotaType) {
        this.QuotaType = QuotaType;
    }

    /**
     * Get <p>Quota period.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li><li>Year: year</li></ul> 
     * @return PeriodUnit <p>Quota period.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li><li>Year: year</li></ul>
     */
    public String getPeriodUnit() {
        return this.PeriodUnit;
    }

    /**
     * Set <p>Quota period.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li><li>Year: year</li></ul>
     * @param PeriodUnit <p>Quota period.</p><p>Enumeration values:</p><ul><li>Day: day</li><li>Week: week</li><li>Month: month</li><li>Year: year</li></ul>
     */
    public void setPeriodUnit(String PeriodUnit) {
        this.PeriodUnit = PeriodUnit;
    }

    /**
     * Get <p>Consumer ID. When ResourceType=ConsumerGroup, enter the organization node UUID.</p> 
     * @return ResourceId <p>Consumer ID. When ResourceType=ConsumerGroup, enter the organization node UUID.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Consumer ID. When ResourceType=ConsumerGroup, enter the organization node UUID.</p>
     * @param ResourceId <p>Consumer ID. When ResourceType=ConsumerGroup, enter the organization node UUID.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Start.</p> 
     * @return Enabled <p>Start.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Start.</p>
     * @param Enabled <p>Start.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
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
     * Get <p>Sub-resource scope of a quota resource at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a quota resource</li><li>Specified: specified sub-resources of a quota resource</li></ul><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p> 
     * @return Scope <p>Sub-resource scope of a quota resource at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a quota resource</li><li>Specified: specified sub-resources of a quota resource</li></ul><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Sub-resource scope of a quota resource at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a quota resource</li><li>Specified: specified sub-resources of a quota resource</li></ul><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p>
     * @param Scope <p>Sub-resource scope of a quota resource at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>All: all sub-resources of a quota resource</li><li>Specified: specified sub-resources of a quota resource</li></ul><p>Required when switching the scope (All/Specified). If not passed, the scope is not switched.</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>Quota resource type at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p> 
     * @return SubResourceType <p>Quota resource type at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p>
     */
    public String getSubResourceType() {
        return this.SubResourceType;
    }

    /**
     * Set <p>Quota resource type at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p>
     * @param SubResourceType <p>Quota resource type at the Consumer granularity.</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p>
     */
    public void setSubResourceType(String SubResourceType) {
        this.SubResourceType = SubResourceType;
    }

    /**
     * Get <p>List of sub-resource information of the quota resource at the Consumer granularity.</p> 
     * @return SubResources <p>List of sub-resource information of the quota resource at the Consumer granularity.</p>
     */
    public AIGWQuotaSubItem [] getSubResources() {
        return this.SubResources;
    }

    /**
     * Set <p>List of sub-resource information of the quota resource at the Consumer granularity.</p>
     * @param SubResources <p>List of sub-resource information of the quota resource at the Consumer granularity.</p>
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
     * Get <p>Maximum carryover quota at the end of the month. This field is required when QuotaCarryOverEnabled=true, and the value must be &gt;0 and ≤ QuotaLimit. This field is ignored when QuotaCarryOverEnabled=false.</p> 
     * @return QuotaCarryOverLimit <p>Maximum carryover quota at the end of the month. This field is required when QuotaCarryOverEnabled=true, and the value must be &gt;0 and ≤ QuotaLimit. This field is ignored when QuotaCarryOverEnabled=false.</p>
     */
    public Long getQuotaCarryOverLimit() {
        return this.QuotaCarryOverLimit;
    }

    /**
     * Set <p>Maximum carryover quota at the end of the month. This field is required when QuotaCarryOverEnabled=true, and the value must be &gt;0 and ≤ QuotaLimit. This field is ignored when QuotaCarryOverEnabled=false.</p>
     * @param QuotaCarryOverLimit <p>Maximum carryover quota at the end of the month. This field is required when QuotaCarryOverEnabled=true, and the value must be &gt;0 and ≤ QuotaLimit. This field is ignored when QuotaCarryOverEnabled=false.</p>
     */
    public void setQuotaCarryOverLimit(Long QuotaCarryOverLimit) {
        this.QuotaCarryOverLimit = QuotaCarryOverLimit;
    }

    /**
     * Get <p>Required only when ResourceType=User. Each configures an independent quota for each user. Specified configures an independent quota for a specified user. For the same sub-resource type, quota type, and period, enabled rules for specified users take precedence.</p> 
     * @return UserScope <p>Required only when ResourceType=User. Each configures an independent quota for each user. Specified configures an independent quota for a specified user. For the same sub-resource type, quota type, and period, enabled rules for specified users take precedence.</p>
     */
    public String getUserScope() {
        return this.UserScope;
    }

    /**
     * Set <p>Required only when ResourceType=User. Each configures an independent quota for each user. Specified configures an independent quota for a specified user. For the same sub-resource type, quota type, and period, enabled rules for specified users take precedence.</p>
     * @param UserScope <p>Required only when ResourceType=User. Each configures an independent quota for each user. Specified configures an independent quota for a specified user. For the same sub-resource type, quota type, and period, enabled rules for specified users take precedence.</p>
     */
    public void setUserScope(String UserScope) {
        this.UserScope = UserScope;
    }

    /**
     * Get <p>Required when UserScope=Specified. Omit or pass an empty string when UserScope=Each. After removing leading and trailing ASCII whitespace, the length must be 1–128 bytes. The value is case-sensitive and can contain only letters, digits, and the characters _ - . @.</p> 
     * @return UserId <p>Required when UserScope=Specified. Omit or pass an empty string when UserScope=Each. After removing leading and trailing ASCII whitespace, the length must be 1–128 bytes. The value is case-sensitive and can contain only letters, digits, and the characters _ - . @.</p>
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set <p>Required when UserScope=Specified. Omit or pass an empty string when UserScope=Each. After removing leading and trailing ASCII whitespace, the length must be 1–128 bytes. The value is case-sensitive and can contain only letters, digits, and the characters _ - . @.</p>
     * @param UserId <p>Required when UserScope=Specified. Omit or pass an empty string when UserScope=Each. After removing leading and trailing ASCII whitespace, the length must be 1–128 bytes. The value is case-sensitive and can contain only letters, digits, and the characters _ - . @.</p>
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    public CreateCloudNativeAPIGatewayAIQuotaRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayAIQuotaRequest(CreateCloudNativeAPIGatewayAIQuotaRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.QuotaType != null) {
            this.QuotaType = new String(source.QuotaType);
        }
        if (source.PeriodUnit != null) {
            this.PeriodUnit = new String(source.PeriodUnit);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.QuotaLimit != null) {
            this.QuotaLimit = new Long(source.QuotaLimit);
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
        if (source.UserScope != null) {
            this.UserScope = new String(source.UserScope);
        }
        if (source.UserId != null) {
            this.UserId = new String(source.UserId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "PeriodUnit", this.PeriodUnit);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "QuotaLimit", this.QuotaLimit);
        this.setParamSimple(map, prefix + "ExceedAction", this.ExceedAction);
        this.setParamSimple(map, prefix + "CacheHitStat", this.CacheHitStat);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "SubResourceType", this.SubResourceType);
        this.setParamArrayObj(map, prefix + "SubResources.", this.SubResources);
        this.setParamSimple(map, prefix + "SetExceedPercentage", this.SetExceedPercentage);
        this.setParamSimple(map, prefix + "ExceedPercentage", this.ExceedPercentage);
        this.setParamSimple(map, prefix + "QuotaCarryOverEnabled", this.QuotaCarryOverEnabled);
        this.setParamSimple(map, prefix + "QuotaCarryOverLimit", this.QuotaCarryOverLimit);
        this.setParamSimple(map, prefix + "UserScope", this.UserScope);
        this.setParamSimple(map, prefix + "UserId", this.UserId);

    }
}

