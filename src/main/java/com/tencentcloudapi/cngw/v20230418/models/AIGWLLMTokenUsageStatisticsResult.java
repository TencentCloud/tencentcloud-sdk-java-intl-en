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

public class AIGWLLMTokenUsageStatisticsResult extends AbstractModel {

    /**
    * <p>Total number of requests within the query time range.</p>
    */
    @SerializedName("TotalRequestCount")
    @Expose
    private Long TotalRequestCount;

    /**
    * <p>Total number of input tokens within the query time range (including cached tokens).</p>
    */
    @SerializedName("TotalInputTokens")
    @Expose
    private Long TotalInputTokens;

    /**
    * <p>Total number of output tokens within the query time range.</p>
    */
    @SerializedName("TotalOutputTokens")
    @Expose
    private Long TotalOutputTokens;

    /**
    * <p>Total number of cached input tokens within the query time range.</p>
    */
    @SerializedName("TotalCachedReadInputTokens")
    @Expose
    private Long TotalCachedReadInputTokens;

    /**
    * <p>Total cost within the query time range.</p>
    */
    @SerializedName("TotalCost")
    @Expose
    private String TotalCost;

    /**
    * <p>Currency unit of the cost.</p>
    */
    @SerializedName("Currency")
    @Expose
    private String Currency;

    /**
    * <p>Consumer with the highest cost within the query time range.</p>
    */
    @SerializedName("TopConsumers")
    @Expose
    private AIGWTopConsumersItem [] TopConsumers;

    /**
    * <p>Cumulative raw total_tokens within the query time range.</p>
    */
    @SerializedName("TotalTokens")
    @Expose
    private Long TotalTokens;

    /**
    * <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p>
    */
    @SerializedName("OrgAttributionIncomplete")
    @Expose
    private Boolean OrgAttributionIncomplete;

    /**
     * Get <p>Total number of requests within the query time range.</p> 
     * @return TotalRequestCount <p>Total number of requests within the query time range.</p>
     */
    public Long getTotalRequestCount() {
        return this.TotalRequestCount;
    }

    /**
     * Set <p>Total number of requests within the query time range.</p>
     * @param TotalRequestCount <p>Total number of requests within the query time range.</p>
     */
    public void setTotalRequestCount(Long TotalRequestCount) {
        this.TotalRequestCount = TotalRequestCount;
    }

    /**
     * Get <p>Total number of input tokens within the query time range (including cached tokens).</p> 
     * @return TotalInputTokens <p>Total number of input tokens within the query time range (including cached tokens).</p>
     */
    public Long getTotalInputTokens() {
        return this.TotalInputTokens;
    }

    /**
     * Set <p>Total number of input tokens within the query time range (including cached tokens).</p>
     * @param TotalInputTokens <p>Total number of input tokens within the query time range (including cached tokens).</p>
     */
    public void setTotalInputTokens(Long TotalInputTokens) {
        this.TotalInputTokens = TotalInputTokens;
    }

    /**
     * Get <p>Total number of output tokens within the query time range.</p> 
     * @return TotalOutputTokens <p>Total number of output tokens within the query time range.</p>
     */
    public Long getTotalOutputTokens() {
        return this.TotalOutputTokens;
    }

    /**
     * Set <p>Total number of output tokens within the query time range.</p>
     * @param TotalOutputTokens <p>Total number of output tokens within the query time range.</p>
     */
    public void setTotalOutputTokens(Long TotalOutputTokens) {
        this.TotalOutputTokens = TotalOutputTokens;
    }

    /**
     * Get <p>Total number of cached input tokens within the query time range.</p> 
     * @return TotalCachedReadInputTokens <p>Total number of cached input tokens within the query time range.</p>
     */
    public Long getTotalCachedReadInputTokens() {
        return this.TotalCachedReadInputTokens;
    }

    /**
     * Set <p>Total number of cached input tokens within the query time range.</p>
     * @param TotalCachedReadInputTokens <p>Total number of cached input tokens within the query time range.</p>
     */
    public void setTotalCachedReadInputTokens(Long TotalCachedReadInputTokens) {
        this.TotalCachedReadInputTokens = TotalCachedReadInputTokens;
    }

    /**
     * Get <p>Total cost within the query time range.</p> 
     * @return TotalCost <p>Total cost within the query time range.</p>
     */
    public String getTotalCost() {
        return this.TotalCost;
    }

    /**
     * Set <p>Total cost within the query time range.</p>
     * @param TotalCost <p>Total cost within the query time range.</p>
     */
    public void setTotalCost(String TotalCost) {
        this.TotalCost = TotalCost;
    }

    /**
     * Get <p>Currency unit of the cost.</p> 
     * @return Currency <p>Currency unit of the cost.</p>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>Currency unit of the cost.</p>
     * @param Currency <p>Currency unit of the cost.</p>
     */
    public void setCurrency(String Currency) {
        this.Currency = Currency;
    }

    /**
     * Get <p>Consumer with the highest cost within the query time range.</p> 
     * @return TopConsumers <p>Consumer with the highest cost within the query time range.</p>
     */
    public AIGWTopConsumersItem [] getTopConsumers() {
        return this.TopConsumers;
    }

    /**
     * Set <p>Consumer with the highest cost within the query time range.</p>
     * @param TopConsumers <p>Consumer with the highest cost within the query time range.</p>
     */
    public void setTopConsumers(AIGWTopConsumersItem [] TopConsumers) {
        this.TopConsumers = TopConsumers;
    }

    /**
     * Get <p>Cumulative raw total_tokens within the query time range.</p> 
     * @return TotalTokens <p>Cumulative raw total_tokens within the query time range.</p>
     */
    public Long getTotalTokens() {
        return this.TotalTokens;
    }

    /**
     * Set <p>Cumulative raw total_tokens within the query time range.</p>
     * @param TotalTokens <p>Cumulative raw total_tokens within the query time range.</p>
     */
    public void setTotalTokens(Long TotalTokens) {
        this.TotalTokens = TotalTokens;
    }

    /**
     * Get <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p> 
     * @return OrgAttributionIncomplete <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p>
     */
    public Boolean getOrgAttributionIncomplete() {
        return this.OrgAttributionIncomplete;
    }

    /**
     * Set <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p>
     * @param OrgAttributionIncomplete <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p>
     */
    public void setOrgAttributionIncomplete(Boolean OrgAttributionIncomplete) {
        this.OrgAttributionIncomplete = OrgAttributionIncomplete;
    }

    public AIGWLLMTokenUsageStatisticsResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMTokenUsageStatisticsResult(AIGWLLMTokenUsageStatisticsResult source) {
        if (source.TotalRequestCount != null) {
            this.TotalRequestCount = new Long(source.TotalRequestCount);
        }
        if (source.TotalInputTokens != null) {
            this.TotalInputTokens = new Long(source.TotalInputTokens);
        }
        if (source.TotalOutputTokens != null) {
            this.TotalOutputTokens = new Long(source.TotalOutputTokens);
        }
        if (source.TotalCachedReadInputTokens != null) {
            this.TotalCachedReadInputTokens = new Long(source.TotalCachedReadInputTokens);
        }
        if (source.TotalCost != null) {
            this.TotalCost = new String(source.TotalCost);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
        if (source.TopConsumers != null) {
            this.TopConsumers = new AIGWTopConsumersItem[source.TopConsumers.length];
            for (int i = 0; i < source.TopConsumers.length; i++) {
                this.TopConsumers[i] = new AIGWTopConsumersItem(source.TopConsumers[i]);
            }
        }
        if (source.TotalTokens != null) {
            this.TotalTokens = new Long(source.TotalTokens);
        }
        if (source.OrgAttributionIncomplete != null) {
            this.OrgAttributionIncomplete = new Boolean(source.OrgAttributionIncomplete);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalRequestCount", this.TotalRequestCount);
        this.setParamSimple(map, prefix + "TotalInputTokens", this.TotalInputTokens);
        this.setParamSimple(map, prefix + "TotalOutputTokens", this.TotalOutputTokens);
        this.setParamSimple(map, prefix + "TotalCachedReadInputTokens", this.TotalCachedReadInputTokens);
        this.setParamSimple(map, prefix + "TotalCost", this.TotalCost);
        this.setParamSimple(map, prefix + "Currency", this.Currency);
        this.setParamArrayObj(map, prefix + "TopConsumers.", this.TopConsumers);
        this.setParamSimple(map, prefix + "TotalTokens", this.TotalTokens);
        this.setParamSimple(map, prefix + "OrgAttributionIncomplete", this.OrgAttributionIncomplete);

    }
}

