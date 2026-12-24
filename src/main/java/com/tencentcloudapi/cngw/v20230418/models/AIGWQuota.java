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

public class AIGWQuota extends AbstractModel {

    /**
    * <p>Id</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Resource id.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Resource name.</p><p>For example, the consumer name.</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total tokens</li><li>Cost: cost</li></ul>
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
    * <p>Creation time.</p><p>Format: YYYY-MM-DD hh:mm:ss.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Update time.</p><p>Parameter format: YYYY-MM-DD hh:mm:ss</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>Quota type: Manual quota or default quota.</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>Quota exceeded behavior.</p><p>Enumeration values:</p><ul><li>Reject: rejects requests</li><li>AllowOverage: allows requests to exceed the quota</li></ul>
    */
    @SerializedName("ExceedAction")
    @Expose
    private String ExceedAction;

    /**
    * <p>Whether cache is counted into the quota.</p><p>Enumeration values:</p><ul><li>Full: Fully counted</li><li>Exclude: Cache hits at the gateway are not counted</li></ul>
    */
    @SerializedName("CacheHitStat")
    @Expose
    private String CacheHitStat;

    /**
    * <p>Overage ratio.</p>
    */
    @SerializedName("ExceedPercentage")
    @Expose
    private Long ExceedPercentage;

    /**
    * <p>Set overage.</p>
    */
    @SerializedName("SetExceedPercentage")
    @Expose
    private Boolean SetExceedPercentage;

    /**
    * <p>Quota scope of a resource object at the Consumer granularity. Valid values: all model services (All) or specified model services (Specified).</p><p>Enumeration values:</p><ul><li>All: all</li><li>Specified: specified</li></ul><p>Default value: All</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>Resource type of the quota at the Consumer granularity, such as "model service".</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p>
    */
    @SerializedName("SubResourceType")
    @Expose
    private String SubResourceType;

    /**
    * <p>If the Consumer granularity quota supports specified sub-resource quotas, this item is the number of sub-resource quotas.</p>
    */
    @SerializedName("SubResourceCount")
    @Expose
    private Long SubResourceCount;

    /**
    * <p>Full hierarchical path of the Consumer group. This parameter is returned only when ResourceType is ConsumerGroup. If the path is unknown, an empty string is returned. This parameter is omitted for consumers.</p>
    */
    @SerializedName("ConsumerGroupPath")
    @Expose
    private String ConsumerGroupPath;

    /**
    * <p>Whether the Consumer group is valid. This parameter is returned only when ResourceType is ConsumerGroup. If the group does not exist or is not active, the value is false. This parameter is different from the quota rule Enabled field. An omitted field and a false value have different meanings.</p>
    */
    @SerializedName("ConsumerGroupActive")
    @Expose
    private Boolean ConsumerGroupActive;

    /**
    * <p>Compatible usage field. For Cost, the value is rounded down to the nearest integer yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. For precise display, use UsedExact first.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
    */
    @SerializedName("Used")
    @Expose
    private Long Used;

    /**
    * <p>Precise usage. For Cost, the unit is yuan, with a precision of 1e-7 yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. This field is omitted if the legacy plugin does not provide a precise value, and the caller can fall back to Used. This value is already converted to the business unit, so do not divide it by ValueScale.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
    */
    @SerializedName("UsedExact")
    @Expose
    private Float UsedExact;

    /**
    * <p>Utilization.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
    */
    @SerializedName("UsageRate")
    @Expose
    private Float UsageRate;

    /**
    * <p>Alert level.</p><p>Enumeration values:</p><ul><li>Normal: normal</li><li>Warning: warning</li><li>NearLimit: near limit</li><li>Exceeded: limit exceeded</li></ul> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
    */
    @SerializedName("AlarmLevel")
    @Expose
    private String AlarmLevel;

    /**
    * <p>Number of associated consumer keys. This value is fixed at 0 for Consumer group rules.</p>
    */
    @SerializedName("SecretKeyCount")
    @Expose
    private Long SecretKeyCount;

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
    * <p>Quota carried over to the current period. The value is 0 if carryover is not enabled, no quota is carried over in the current period, or the dimension does not support carryover.</p>
    */
    @SerializedName("QuotaCarryInAmount")
    @Expose
    private Long QuotaCarryInAmount;

    /**
    * <p>Effective quota for the current period, = QuotaLimit + QuotaCarryInAmount (in the AllowOverage scenario, the overage percentage is also applied). When carryover is not enabled, EffectiveLimit degrades to the effective hard limit under the current logic and is not affected.</p>
    */
    @SerializedName("EffectiveLimit")
    @Expose
    private Long EffectiveLimit;

    /**
    * <p>Usage status of the user quota. Available indicates that the usage of the specified user can be read. Unavailable indicates that the usage cannot be read temporarily. NotApplicable indicates that a per-user template does not have a single usage value. Returned only for user quotas.</p>
    */
    @SerializedName("UsageStatus")
    @Expose
    private String UsageStatus;

    /**
    * <p>User scope. Each indicates that each user is metered independently. Specified indicates a specified user. Returned only for user quotas.</p>
    */
    @SerializedName("UserScope")
    @Expose
    private String UserScope;

    /**
    * <p>Normalized user ID, which is case-sensitive. Returned only for quotas of specified users.</p>
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
     * Get <p>Id</p> 
     * @return Id <p>Id</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Id</p>
     * @param Id <p>Id</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li></ul> 
     * @return ResourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li></ul>
     * @param ResourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Resource id.</p> 
     * @return ResourceId <p>Resource id.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Resource id.</p>
     * @param ResourceId <p>Resource id.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Resource name.</p><p>For example, the consumer name.</p> 
     * @return ResourceName <p>Resource name.</p><p>For example, the consumer name.</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>Resource name.</p><p>For example, the consumer name.</p>
     * @param ResourceName <p>Resource name.</p><p>For example, the consumer name.</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total tokens</li><li>Cost: cost</li></ul> 
     * @return QuotaType <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total tokens</li><li>Cost: cost</li></ul>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total tokens</li><li>Cost: cost</li></ul>
     * @param QuotaType <p>Quota type.</p><p>Enumeration values:</p><ul><li>RequestCount: number of requests</li><li>TotalToken: total tokens</li><li>Cost: cost</li></ul>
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
     * Get <p>Creation time.</p><p>Format: YYYY-MM-DD hh:mm:ss.</p> 
     * @return CreateTime <p>Creation time.</p><p>Format: YYYY-MM-DD hh:mm:ss.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p><p>Format: YYYY-MM-DD hh:mm:ss.</p>
     * @param CreateTime <p>Creation time.</p><p>Format: YYYY-MM-DD hh:mm:ss.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Update time.</p><p>Parameter format: YYYY-MM-DD hh:mm:ss</p> 
     * @return ModifyTime <p>Update time.</p><p>Parameter format: YYYY-MM-DD hh:mm:ss</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>Update time.</p><p>Parameter format: YYYY-MM-DD hh:mm:ss</p>
     * @param ModifyTime <p>Update time.</p><p>Parameter format: YYYY-MM-DD hh:mm:ss</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>Quota type: Manual quota or default quota.</p> 
     * @return Source <p>Quota type: Manual quota or default quota.</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>Quota type: Manual quota or default quota.</p>
     * @param Source <p>Quota type: Manual quota or default quota.</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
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
     * Get <p>Whether cache is counted into the quota.</p><p>Enumeration values:</p><ul><li>Full: Fully counted</li><li>Exclude: Cache hits at the gateway are not counted</li></ul> 
     * @return CacheHitStat <p>Whether cache is counted into the quota.</p><p>Enumeration values:</p><ul><li>Full: Fully counted</li><li>Exclude: Cache hits at the gateway are not counted</li></ul>
     */
    public String getCacheHitStat() {
        return this.CacheHitStat;
    }

    /**
     * Set <p>Whether cache is counted into the quota.</p><p>Enumeration values:</p><ul><li>Full: Fully counted</li><li>Exclude: Cache hits at the gateway are not counted</li></ul>
     * @param CacheHitStat <p>Whether cache is counted into the quota.</p><p>Enumeration values:</p><ul><li>Full: Fully counted</li><li>Exclude: Cache hits at the gateway are not counted</li></ul>
     */
    public void setCacheHitStat(String CacheHitStat) {
        this.CacheHitStat = CacheHitStat;
    }

    /**
     * Get <p>Overage ratio.</p> 
     * @return ExceedPercentage <p>Overage ratio.</p>
     */
    public Long getExceedPercentage() {
        return this.ExceedPercentage;
    }

    /**
     * Set <p>Overage ratio.</p>
     * @param ExceedPercentage <p>Overage ratio.</p>
     */
    public void setExceedPercentage(Long ExceedPercentage) {
        this.ExceedPercentage = ExceedPercentage;
    }

    /**
     * Get <p>Set overage.</p> 
     * @return SetExceedPercentage <p>Set overage.</p>
     */
    public Boolean getSetExceedPercentage() {
        return this.SetExceedPercentage;
    }

    /**
     * Set <p>Set overage.</p>
     * @param SetExceedPercentage <p>Set overage.</p>
     */
    public void setSetExceedPercentage(Boolean SetExceedPercentage) {
        this.SetExceedPercentage = SetExceedPercentage;
    }

    /**
     * Get <p>Quota scope of a resource object at the Consumer granularity. Valid values: all model services (All) or specified model services (Specified).</p><p>Enumeration values:</p><ul><li>All: all</li><li>Specified: specified</li></ul><p>Default value: All</p> 
     * @return Scope <p>Quota scope of a resource object at the Consumer granularity. Valid values: all model services (All) or specified model services (Specified).</p><p>Enumeration values:</p><ul><li>All: all</li><li>Specified: specified</li></ul><p>Default value: All</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Quota scope of a resource object at the Consumer granularity. Valid values: all model services (All) or specified model services (Specified).</p><p>Enumeration values:</p><ul><li>All: all</li><li>Specified: specified</li></ul><p>Default value: All</p>
     * @param Scope <p>Quota scope of a resource object at the Consumer granularity. Valid values: all model services (All) or specified model services (Specified).</p><p>Enumeration values:</p><ul><li>All: all</li><li>Specified: specified</li></ul><p>Default value: All</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>Resource type of the quota at the Consumer granularity, such as "model service".</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p> 
     * @return SubResourceType <p>Resource type of the quota at the Consumer granularity, such as "model service".</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p>
     */
    public String getSubResourceType() {
        return this.SubResourceType;
    }

    /**
     * Set <p>Resource type of the quota at the Consumer granularity, such as "model service".</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p>
     * @param SubResourceType <p>Resource type of the quota at the Consumer granularity, such as "model service".</p><p>Enumeration values:</p><ul><li>ModelService: model service</li></ul><p>Default value: ModelService</p>
     */
    public void setSubResourceType(String SubResourceType) {
        this.SubResourceType = SubResourceType;
    }

    /**
     * Get <p>If the Consumer granularity quota supports specified sub-resource quotas, this item is the number of sub-resource quotas.</p> 
     * @return SubResourceCount <p>If the Consumer granularity quota supports specified sub-resource quotas, this item is the number of sub-resource quotas.</p>
     */
    public Long getSubResourceCount() {
        return this.SubResourceCount;
    }

    /**
     * Set <p>If the Consumer granularity quota supports specified sub-resource quotas, this item is the number of sub-resource quotas.</p>
     * @param SubResourceCount <p>If the Consumer granularity quota supports specified sub-resource quotas, this item is the number of sub-resource quotas.</p>
     */
    public void setSubResourceCount(Long SubResourceCount) {
        this.SubResourceCount = SubResourceCount;
    }

    /**
     * Get <p>Full hierarchical path of the Consumer group. This parameter is returned only when ResourceType is ConsumerGroup. If the path is unknown, an empty string is returned. This parameter is omitted for consumers.</p> 
     * @return ConsumerGroupPath <p>Full hierarchical path of the Consumer group. This parameter is returned only when ResourceType is ConsumerGroup. If the path is unknown, an empty string is returned. This parameter is omitted for consumers.</p>
     */
    public String getConsumerGroupPath() {
        return this.ConsumerGroupPath;
    }

    /**
     * Set <p>Full hierarchical path of the Consumer group. This parameter is returned only when ResourceType is ConsumerGroup. If the path is unknown, an empty string is returned. This parameter is omitted for consumers.</p>
     * @param ConsumerGroupPath <p>Full hierarchical path of the Consumer group. This parameter is returned only when ResourceType is ConsumerGroup. If the path is unknown, an empty string is returned. This parameter is omitted for consumers.</p>
     */
    public void setConsumerGroupPath(String ConsumerGroupPath) {
        this.ConsumerGroupPath = ConsumerGroupPath;
    }

    /**
     * Get <p>Whether the Consumer group is valid. This parameter is returned only when ResourceType is ConsumerGroup. If the group does not exist or is not active, the value is false. This parameter is different from the quota rule Enabled field. An omitted field and a false value have different meanings.</p> 
     * @return ConsumerGroupActive <p>Whether the Consumer group is valid. This parameter is returned only when ResourceType is ConsumerGroup. If the group does not exist or is not active, the value is false. This parameter is different from the quota rule Enabled field. An omitted field and a false value have different meanings.</p>
     */
    public Boolean getConsumerGroupActive() {
        return this.ConsumerGroupActive;
    }

    /**
     * Set <p>Whether the Consumer group is valid. This parameter is returned only when ResourceType is ConsumerGroup. If the group does not exist or is not active, the value is false. This parameter is different from the quota rule Enabled field. An omitted field and a false value have different meanings.</p>
     * @param ConsumerGroupActive <p>Whether the Consumer group is valid. This parameter is returned only when ResourceType is ConsumerGroup. If the group does not exist or is not active, the value is false. This parameter is different from the quota rule Enabled field. An omitted field and a false value have different meanings.</p>
     */
    public void setConsumerGroupActive(Boolean ConsumerGroupActive) {
        this.ConsumerGroupActive = ConsumerGroupActive;
    }

    /**
     * Get <p>Compatible usage field. For Cost, the value is rounded down to the nearest integer yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. For precise display, use UsedExact first.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates. 
     * @return Used <p>Compatible usage field. For Cost, the value is rounded down to the nearest integer yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. For precise display, use UsedExact first.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     */
    public Long getUsed() {
        return this.Used;
    }

    /**
     * Set <p>Compatible usage field. For Cost, the value is rounded down to the nearest integer yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. For precise display, use UsedExact first.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     * @param Used <p>Compatible usage field. For Cost, the value is rounded down to the nearest integer yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. For precise display, use UsedExact first.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     */
    public void setUsed(Long Used) {
        this.Used = Used;
    }

    /**
     * Get <p>Precise usage. For Cost, the unit is yuan, with a precision of 1e-7 yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. This field is omitted if the legacy plugin does not provide a precise value, and the caller can fall back to Used. This value is already converted to the business unit, so do not divide it by ValueScale.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates. 
     * @return UsedExact <p>Precise usage. For Cost, the unit is yuan, with a precision of 1e-7 yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. This field is omitted if the legacy plugin does not provide a precise value, and the caller can fall back to Used. This value is already converted to the business unit, so do not divide it by ValueScale.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     */
    public Float getUsedExact() {
        return this.UsedExact;
    }

    /**
     * Set <p>Precise usage. For Cost, the unit is yuan, with a precision of 1e-7 yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. This field is omitted if the legacy plugin does not provide a precise value, and the caller can fall back to Used. This value is already converted to the business unit, so do not divide it by ValueScale.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     * @param UsedExact <p>Precise usage. For Cost, the unit is yuan, with a precision of 1e-7 yuan. For TotalToken, the unit is token. For RequestCount, the unit is count. This field is omitted if the legacy plugin does not provide a precise value, and the caller can fall back to Used. This value is already converted to the business unit, so do not divide it by ValueScale.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     */
    public void setUsedExact(Float UsedExact) {
        this.UsedExact = UsedExact;
    }

    /**
     * Get <p>Utilization.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates. 
     * @return UsageRate <p>Utilization.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     */
    public Float getUsageRate() {
        return this.UsageRate;
    }

    /**
     * Set <p>Utilization.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     * @param UsageRate <p>Utilization.</p> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     */
    public void setUsageRate(Float UsageRate) {
        this.UsageRate = UsageRate;
    }

    /**
     * Get <p>Alert level.</p><p>Enumeration values:</p><ul><li>Normal: normal</li><li>Warning: warning</li><li>NearLimit: near limit</li><li>Exceeded: limit exceeded</li></ul> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates. 
     * @return AlarmLevel <p>Alert level.</p><p>Enumeration values:</p><ul><li>Normal: normal</li><li>Warning: warning</li><li>NearLimit: near limit</li><li>Exceeded: limit exceeded</li></ul> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     */
    public String getAlarmLevel() {
        return this.AlarmLevel;
    }

    /**
     * Set <p>Alert level.</p><p>Enumeration values:</p><ul><li>Normal: normal</li><li>Warning: warning</li><li>NearLimit: near limit</li><li>Exceeded: limit exceeded</li></ul> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     * @param AlarmLevel <p>Alert level.</p><p>Enumeration values:</p><ul><li>Normal: normal</li><li>Warning: warning</li><li>NearLimit: near limit</li><li>Exceeded: limit exceeded</li></ul> Returned only for actual rules that support usage query. This field can be omitted for legacy Consumer gateways and DefaultPolicy templates.
     */
    public void setAlarmLevel(String AlarmLevel) {
        this.AlarmLevel = AlarmLevel;
    }

    /**
     * Get <p>Number of associated consumer keys. This value is fixed at 0 for Consumer group rules.</p> 
     * @return SecretKeyCount <p>Number of associated consumer keys. This value is fixed at 0 for Consumer group rules.</p>
     */
    public Long getSecretKeyCount() {
        return this.SecretKeyCount;
    }

    /**
     * Set <p>Number of associated consumer keys. This value is fixed at 0 for Consumer group rules.</p>
     * @param SecretKeyCount <p>Number of associated consumer keys. This value is fixed at 0 for Consumer group rules.</p>
     */
    public void setSecretKeyCount(Long SecretKeyCount) {
        this.SecretKeyCount = SecretKeyCount;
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
     * Get <p>Quota carried over to the current period. The value is 0 if carryover is not enabled, no quota is carried over in the current period, or the dimension does not support carryover.</p> 
     * @return QuotaCarryInAmount <p>Quota carried over to the current period. The value is 0 if carryover is not enabled, no quota is carried over in the current period, or the dimension does not support carryover.</p>
     */
    public Long getQuotaCarryInAmount() {
        return this.QuotaCarryInAmount;
    }

    /**
     * Set <p>Quota carried over to the current period. The value is 0 if carryover is not enabled, no quota is carried over in the current period, or the dimension does not support carryover.</p>
     * @param QuotaCarryInAmount <p>Quota carried over to the current period. The value is 0 if carryover is not enabled, no quota is carried over in the current period, or the dimension does not support carryover.</p>
     */
    public void setQuotaCarryInAmount(Long QuotaCarryInAmount) {
        this.QuotaCarryInAmount = QuotaCarryInAmount;
    }

    /**
     * Get <p>Effective quota for the current period, = QuotaLimit + QuotaCarryInAmount (in the AllowOverage scenario, the overage percentage is also applied). When carryover is not enabled, EffectiveLimit degrades to the effective hard limit under the current logic and is not affected.</p> 
     * @return EffectiveLimit <p>Effective quota for the current period, = QuotaLimit + QuotaCarryInAmount (in the AllowOverage scenario, the overage percentage is also applied). When carryover is not enabled, EffectiveLimit degrades to the effective hard limit under the current logic and is not affected.</p>
     */
    public Long getEffectiveLimit() {
        return this.EffectiveLimit;
    }

    /**
     * Set <p>Effective quota for the current period, = QuotaLimit + QuotaCarryInAmount (in the AllowOverage scenario, the overage percentage is also applied). When carryover is not enabled, EffectiveLimit degrades to the effective hard limit under the current logic and is not affected.</p>
     * @param EffectiveLimit <p>Effective quota for the current period, = QuotaLimit + QuotaCarryInAmount (in the AllowOverage scenario, the overage percentage is also applied). When carryover is not enabled, EffectiveLimit degrades to the effective hard limit under the current logic and is not affected.</p>
     */
    public void setEffectiveLimit(Long EffectiveLimit) {
        this.EffectiveLimit = EffectiveLimit;
    }

    /**
     * Get <p>Usage status of the user quota. Available indicates that the usage of the specified user can be read. Unavailable indicates that the usage cannot be read temporarily. NotApplicable indicates that a per-user template does not have a single usage value. Returned only for user quotas.</p> 
     * @return UsageStatus <p>Usage status of the user quota. Available indicates that the usage of the specified user can be read. Unavailable indicates that the usage cannot be read temporarily. NotApplicable indicates that a per-user template does not have a single usage value. Returned only for user quotas.</p>
     */
    public String getUsageStatus() {
        return this.UsageStatus;
    }

    /**
     * Set <p>Usage status of the user quota. Available indicates that the usage of the specified user can be read. Unavailable indicates that the usage cannot be read temporarily. NotApplicable indicates that a per-user template does not have a single usage value. Returned only for user quotas.</p>
     * @param UsageStatus <p>Usage status of the user quota. Available indicates that the usage of the specified user can be read. Unavailable indicates that the usage cannot be read temporarily. NotApplicable indicates that a per-user template does not have a single usage value. Returned only for user quotas.</p>
     */
    public void setUsageStatus(String UsageStatus) {
        this.UsageStatus = UsageStatus;
    }

    /**
     * Get <p>User scope. Each indicates that each user is metered independently. Specified indicates a specified user. Returned only for user quotas.</p> 
     * @return UserScope <p>User scope. Each indicates that each user is metered independently. Specified indicates a specified user. Returned only for user quotas.</p>
     */
    public String getUserScope() {
        return this.UserScope;
    }

    /**
     * Set <p>User scope. Each indicates that each user is metered independently. Specified indicates a specified user. Returned only for user quotas.</p>
     * @param UserScope <p>User scope. Each indicates that each user is metered independently. Specified indicates a specified user. Returned only for user quotas.</p>
     */
    public void setUserScope(String UserScope) {
        this.UserScope = UserScope;
    }

    /**
     * Get <p>Normalized user ID, which is case-sensitive. Returned only for quotas of specified users.</p> 
     * @return UserId <p>Normalized user ID, which is case-sensitive. Returned only for quotas of specified users.</p>
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set <p>Normalized user ID, which is case-sensitive. Returned only for quotas of specified users.</p>
     * @param UserId <p>Normalized user ID, which is case-sensitive. Returned only for quotas of specified users.</p>
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    public AIGWQuota() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWQuota(AIGWQuota source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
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
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.ExceedAction != null) {
            this.ExceedAction = new String(source.ExceedAction);
        }
        if (source.CacheHitStat != null) {
            this.CacheHitStat = new String(source.CacheHitStat);
        }
        if (source.ExceedPercentage != null) {
            this.ExceedPercentage = new Long(source.ExceedPercentage);
        }
        if (source.SetExceedPercentage != null) {
            this.SetExceedPercentage = new Boolean(source.SetExceedPercentage);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.SubResourceType != null) {
            this.SubResourceType = new String(source.SubResourceType);
        }
        if (source.SubResourceCount != null) {
            this.SubResourceCount = new Long(source.SubResourceCount);
        }
        if (source.ConsumerGroupPath != null) {
            this.ConsumerGroupPath = new String(source.ConsumerGroupPath);
        }
        if (source.ConsumerGroupActive != null) {
            this.ConsumerGroupActive = new Boolean(source.ConsumerGroupActive);
        }
        if (source.Used != null) {
            this.Used = new Long(source.Used);
        }
        if (source.UsedExact != null) {
            this.UsedExact = new Float(source.UsedExact);
        }
        if (source.UsageRate != null) {
            this.UsageRate = new Float(source.UsageRate);
        }
        if (source.AlarmLevel != null) {
            this.AlarmLevel = new String(source.AlarmLevel);
        }
        if (source.SecretKeyCount != null) {
            this.SecretKeyCount = new Long(source.SecretKeyCount);
        }
        if (source.QuotaCarryOverEnabled != null) {
            this.QuotaCarryOverEnabled = new Boolean(source.QuotaCarryOverEnabled);
        }
        if (source.QuotaCarryOverLimit != null) {
            this.QuotaCarryOverLimit = new Long(source.QuotaCarryOverLimit);
        }
        if (source.QuotaCarryInAmount != null) {
            this.QuotaCarryInAmount = new Long(source.QuotaCarryInAmount);
        }
        if (source.EffectiveLimit != null) {
            this.EffectiveLimit = new Long(source.EffectiveLimit);
        }
        if (source.UsageStatus != null) {
            this.UsageStatus = new String(source.UsageStatus);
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
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "PeriodUnit", this.PeriodUnit);
        this.setParamSimple(map, prefix + "QuotaLimit", this.QuotaLimit);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "ExceedAction", this.ExceedAction);
        this.setParamSimple(map, prefix + "CacheHitStat", this.CacheHitStat);
        this.setParamSimple(map, prefix + "ExceedPercentage", this.ExceedPercentage);
        this.setParamSimple(map, prefix + "SetExceedPercentage", this.SetExceedPercentage);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "SubResourceType", this.SubResourceType);
        this.setParamSimple(map, prefix + "SubResourceCount", this.SubResourceCount);
        this.setParamSimple(map, prefix + "ConsumerGroupPath", this.ConsumerGroupPath);
        this.setParamSimple(map, prefix + "ConsumerGroupActive", this.ConsumerGroupActive);
        this.setParamSimple(map, prefix + "Used", this.Used);
        this.setParamSimple(map, prefix + "UsedExact", this.UsedExact);
        this.setParamSimple(map, prefix + "UsageRate", this.UsageRate);
        this.setParamSimple(map, prefix + "AlarmLevel", this.AlarmLevel);
        this.setParamSimple(map, prefix + "SecretKeyCount", this.SecretKeyCount);
        this.setParamSimple(map, prefix + "QuotaCarryOverEnabled", this.QuotaCarryOverEnabled);
        this.setParamSimple(map, prefix + "QuotaCarryOverLimit", this.QuotaCarryOverLimit);
        this.setParamSimple(map, prefix + "QuotaCarryInAmount", this.QuotaCarryInAmount);
        this.setParamSimple(map, prefix + "EffectiveLimit", this.EffectiveLimit);
        this.setParamSimple(map, prefix + "UsageStatus", this.UsageStatus);
        this.setParamSimple(map, prefix + "UserScope", this.UserScope);
        this.setParamSimple(map, prefix + "UserId", this.UserId);

    }
}

