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

public class DescribeAIGWConsumerGroupAIQuotaAllocationRequest extends AbstractModel {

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
    * <p>Quota type: RequestCount, TotalToken, Cost.</p>
    */
    @SerializedName("QuotaType")
    @Expose
    private String QuotaType;

    /**
    * <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota).</p>
    */
    @SerializedName("PeriodUnit")
    @Expose
    private String PeriodUnit;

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
     * Get <p>Quota type: RequestCount, TotalToken, Cost.</p> 
     * @return QuotaType <p>Quota type: RequestCount, TotalToken, Cost.</p>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>Quota type: RequestCount, TotalToken, Cost.</p>
     * @param QuotaType <p>Quota type: RequestCount, TotalToken, Cost.</p>
     */
    public void setQuotaType(String QuotaType) {
        this.QuotaType = QuotaType;
    }

    /**
     * Get <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota).</p> 
     * @return PeriodUnit <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota).</p>
     */
    public String getPeriodUnit() {
        return this.PeriodUnit;
    }

    /**
     * Set <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota).</p>
     * @param PeriodUnit <p>Quota period: Day, Week, Month, Year, or Unlimit (not reset by period; does not mean unlimited quota).</p>
     */
    public void setPeriodUnit(String PeriodUnit) {
        this.PeriodUnit = PeriodUnit;
    }

    public DescribeAIGWConsumerGroupAIQuotaAllocationRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWConsumerGroupAIQuotaAllocationRequest(DescribeAIGWConsumerGroupAIQuotaAllocationRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ConsumerGroupId != null) {
            this.ConsumerGroupId = new String(source.ConsumerGroupId);
        }
        if (source.QuotaType != null) {
            this.QuotaType = new String(source.QuotaType);
        }
        if (source.PeriodUnit != null) {
            this.PeriodUnit = new String(source.PeriodUnit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ConsumerGroupId", this.ConsumerGroupId);
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "PeriodUnit", this.PeriodUnit);

    }
}

