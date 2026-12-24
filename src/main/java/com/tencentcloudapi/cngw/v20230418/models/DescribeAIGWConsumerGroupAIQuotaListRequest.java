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

public class DescribeAIGWConsumerGroupAIQuotaListRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Organization UUID of the current consumer group, which is the same as ResourceId of the quota with ResourceType=ConsumerGroup.</p>
    */
    @SerializedName("ConsumerGroupId")
    @Expose
    private String ConsumerGroupId;

    /**
    * <p>Relationship scope. CurrentAndAncestors: the current group and all ancestors reachable along parent edges. DescendantsAndDirectConsumers: all descendant groups reachable along child edges, and all direct consumers of the current group that exist and are not soft-deleted, excluding members of descendant groups. Neither custom nor synchronized organizations are filtered by IsPrimary. Duplicate resources are deduplicated by type and UUID.</p>
    */
    @SerializedName("RelationType")
    @Expose
    private String RelationType;

    /**
    * <p>Number of rules per page. This parameter is required. Value range: 1–100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Optional. Valid values: RequestCount, TotalToken, Cost. If omitted, all types are queried.</p>
    */
    @SerializedName("QuotaType")
    @Expose
    private String QuotaType;

    /**
    * <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota). Optional. If omitted, all periods are queried.</p>
    */
    @SerializedName("PeriodUnit")
    @Expose
    private String PeriodUnit;

    /**
    * <p>Filter by alarm level. Optional. Valid values: Normal, Warning, NearLimit, Exceeded. Up to 4 items. This only filters the list and does not affect the full-range AlarmStatistics.</p>
    */
    @SerializedName("AlarmLevels")
    @Expose
    private String [] AlarmLevels;

    /**
    * <p>Pagination offset. Optional. Default value: 0. The value cannot be less than 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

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
     * Get <p>Organization UUID of the current consumer group, which is the same as ResourceId of the quota with ResourceType=ConsumerGroup.</p> 
     * @return ConsumerGroupId <p>Organization UUID of the current consumer group, which is the same as ResourceId of the quota with ResourceType=ConsumerGroup.</p>
     */
    public String getConsumerGroupId() {
        return this.ConsumerGroupId;
    }

    /**
     * Set <p>Organization UUID of the current consumer group, which is the same as ResourceId of the quota with ResourceType=ConsumerGroup.</p>
     * @param ConsumerGroupId <p>Organization UUID of the current consumer group, which is the same as ResourceId of the quota with ResourceType=ConsumerGroup.</p>
     */
    public void setConsumerGroupId(String ConsumerGroupId) {
        this.ConsumerGroupId = ConsumerGroupId;
    }

    /**
     * Get <p>Relationship scope. CurrentAndAncestors: the current group and all ancestors reachable along parent edges. DescendantsAndDirectConsumers: all descendant groups reachable along child edges, and all direct consumers of the current group that exist and are not soft-deleted, excluding members of descendant groups. Neither custom nor synchronized organizations are filtered by IsPrimary. Duplicate resources are deduplicated by type and UUID.</p> 
     * @return RelationType <p>Relationship scope. CurrentAndAncestors: the current group and all ancestors reachable along parent edges. DescendantsAndDirectConsumers: all descendant groups reachable along child edges, and all direct consumers of the current group that exist and are not soft-deleted, excluding members of descendant groups. Neither custom nor synchronized organizations are filtered by IsPrimary. Duplicate resources are deduplicated by type and UUID.</p>
     */
    public String getRelationType() {
        return this.RelationType;
    }

    /**
     * Set <p>Relationship scope. CurrentAndAncestors: the current group and all ancestors reachable along parent edges. DescendantsAndDirectConsumers: all descendant groups reachable along child edges, and all direct consumers of the current group that exist and are not soft-deleted, excluding members of descendant groups. Neither custom nor synchronized organizations are filtered by IsPrimary. Duplicate resources are deduplicated by type and UUID.</p>
     * @param RelationType <p>Relationship scope. CurrentAndAncestors: the current group and all ancestors reachable along parent edges. DescendantsAndDirectConsumers: all descendant groups reachable along child edges, and all direct consumers of the current group that exist and are not soft-deleted, excluding members of descendant groups. Neither custom nor synchronized organizations are filtered by IsPrimary. Duplicate resources are deduplicated by type and UUID.</p>
     */
    public void setRelationType(String RelationType) {
        this.RelationType = RelationType;
    }

    /**
     * Get <p>Number of rules per page. This parameter is required. Value range: 1–100.</p> 
     * @return Limit <p>Number of rules per page. This parameter is required. Value range: 1–100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of rules per page. This parameter is required. Value range: 1–100.</p>
     * @param Limit <p>Number of rules per page. This parameter is required. Value range: 1–100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Optional. Valid values: RequestCount, TotalToken, Cost. If omitted, all types are queried.</p> 
     * @return QuotaType <p>Optional. Valid values: RequestCount, TotalToken, Cost. If omitted, all types are queried.</p>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>Optional. Valid values: RequestCount, TotalToken, Cost. If omitted, all types are queried.</p>
     * @param QuotaType <p>Optional. Valid values: RequestCount, TotalToken, Cost. If omitted, all types are queried.</p>
     */
    public void setQuotaType(String QuotaType) {
        this.QuotaType = QuotaType;
    }

    /**
     * Get <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota). Optional. If omitted, all periods are queried.</p> 
     * @return PeriodUnit <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota). Optional. If omitted, all periods are queried.</p>
     */
    public String getPeriodUnit() {
        return this.PeriodUnit;
    }

    /**
     * Set <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota). Optional. If omitted, all periods are queried.</p>
     * @param PeriodUnit <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota). Optional. If omitted, all periods are queried.</p>
     */
    public void setPeriodUnit(String PeriodUnit) {
        this.PeriodUnit = PeriodUnit;
    }

    /**
     * Get <p>Filter by alarm level. Optional. Valid values: Normal, Warning, NearLimit, Exceeded. Up to 4 items. This only filters the list and does not affect the full-range AlarmStatistics.</p> 
     * @return AlarmLevels <p>Filter by alarm level. Optional. Valid values: Normal, Warning, NearLimit, Exceeded. Up to 4 items. This only filters the list and does not affect the full-range AlarmStatistics.</p>
     */
    public String [] getAlarmLevels() {
        return this.AlarmLevels;
    }

    /**
     * Set <p>Filter by alarm level. Optional. Valid values: Normal, Warning, NearLimit, Exceeded. Up to 4 items. This only filters the list and does not affect the full-range AlarmStatistics.</p>
     * @param AlarmLevels <p>Filter by alarm level. Optional. Valid values: Normal, Warning, NearLimit, Exceeded. Up to 4 items. This only filters the list and does not affect the full-range AlarmStatistics.</p>
     */
    public void setAlarmLevels(String [] AlarmLevels) {
        this.AlarmLevels = AlarmLevels;
    }

    /**
     * Get <p>Pagination offset. Optional. Default value: 0. The value cannot be less than 0.</p> 
     * @return Offset <p>Pagination offset. Optional. Default value: 0. The value cannot be less than 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Pagination offset. Optional. Default value: 0. The value cannot be less than 0.</p>
     * @param Offset <p>Pagination offset. Optional. Default value: 0. The value cannot be less than 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeAIGWConsumerGroupAIQuotaListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWConsumerGroupAIQuotaListRequest(DescribeAIGWConsumerGroupAIQuotaListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ConsumerGroupId != null) {
            this.ConsumerGroupId = new String(source.ConsumerGroupId);
        }
        if (source.RelationType != null) {
            this.RelationType = new String(source.RelationType);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.QuotaType != null) {
            this.QuotaType = new String(source.QuotaType);
        }
        if (source.PeriodUnit != null) {
            this.PeriodUnit = new String(source.PeriodUnit);
        }
        if (source.AlarmLevels != null) {
            this.AlarmLevels = new String[source.AlarmLevels.length];
            for (int i = 0; i < source.AlarmLevels.length; i++) {
                this.AlarmLevels[i] = new String(source.AlarmLevels[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ConsumerGroupId", this.ConsumerGroupId);
        this.setParamSimple(map, prefix + "RelationType", this.RelationType);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "PeriodUnit", this.PeriodUnit);
        this.setParamArraySimple(map, prefix + "AlarmLevels.", this.AlarmLevels);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

