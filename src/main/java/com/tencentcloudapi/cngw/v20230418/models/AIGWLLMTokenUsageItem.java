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

public class AIGWLLMTokenUsageItem extends AbstractModel {

    /**
    * <p>Consumer Id.</p>
    */
    @SerializedName("ConsumerId")
    @Expose
    private String ConsumerId;

    /**
    * <p>Consumer name.</p>
    */
    @SerializedName("ConsumerName")
    @Expose
    private String ConsumerName;

    /**
    * <p>List of consumer group information.</p>
    */
    @SerializedName("ConsumerGroups")
    @Expose
    private AIGWConsumerGroupBrief [] ConsumerGroups;

    /**
    * <p>ModelService ID.</p>
    */
    @SerializedName("ModelServiceId")
    @Expose
    private String ModelServiceId;

    /**
    * <p>ModelService name.</p>
    */
    @SerializedName("ModelServiceName")
    @Expose
    private String ModelServiceName;

    /**
    * <p>Number of input tokens (including cached tokens).</p>
    */
    @SerializedName("InputTokens")
    @Expose
    private Long InputTokens;

    /**
    * <p>Number of cached input tokens.</p>
    */
    @SerializedName("CacheReadInputTokens")
    @Expose
    private Long CacheReadInputTokens;

    /**
    * <p>Number of output tokens.</p>
    */
    @SerializedName("OutputTokens")
    @Expose
    private Long OutputTokens;

    /**
    * <p>Total number of tokens consumed.</p>
    */
    @SerializedName("TotalTokens")
    @Expose
    private Long TotalTokens;

    /**
    * <p>Total number of requests.</p>
    */
    @SerializedName("RequestCount")
    @Expose
    private Long RequestCount;

    /**
    * <p>Cost.</p>
    */
    @SerializedName("Cost")
    @Expose
    private String Cost;

    /**
    * <p>Cost currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
    */
    @SerializedName("Currency")
    @Expose
    private String Currency;

    /**
    * <p>Dimension key-value pairs aggregated by Dimension. This field is not returned if Dimension is not specified.</p><p>Key order:</p><ul><li>SecretKey: SecretKeyId, SecretKeyName</li><li>Model: ModelName</li><li>ModelAPI: ModelAPIId, ModelAPIName</li><li>ModelService: ModelServiceId, ModelServiceName</li><li>Consumer: ConsumerId, ConsumerName, ConsumerGroupId, ConsumerGroupName, ConsumerGroupPath</li><li>ConsumerGroup group row: ConsumerGroupId, ConsumerGroupName, MemberCount, ConsumerGroupPath</li></ul><p>Starting from version 3.9.8, the ConsumerGroupId, ConsumerGroupName, and ConsumerGroupPath arrays in consumer rows correspond by index, indicating all current direct groups without filtering by IsPrimary. If no group is associated, [] is returned. In group rows, MemberCount indicates the deduplicated number of existing consumers that are not soft-deleted under the current node and its descendants, rather than the number of historically active consumers. If the count is known to be zero, ["0"] is returned; if unknown, [] is returned. The path comes from the current Kong CP directory. For multiple parent nodes, a deterministic display path is used. If metadata is missing, the name falls back to the ID, and the path is []. Earlier versions retain the original fields and omit ConsumerGroupPath.</p><p>For the User dimension, the end user ID is returned through UserId.</p>
    */
    @SerializedName("DimensionList")
    @Expose
    private AIGWLLMResourceDimension [] DimensionList;

    /**
    * <p>End user ID. If the user is not identified, "Unknown" is returned.</p>
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
     * Get <p>Consumer Id.</p> 
     * @return ConsumerId <p>Consumer Id.</p>
     */
    public String getConsumerId() {
        return this.ConsumerId;
    }

    /**
     * Set <p>Consumer Id.</p>
     * @param ConsumerId <p>Consumer Id.</p>
     */
    public void setConsumerId(String ConsumerId) {
        this.ConsumerId = ConsumerId;
    }

    /**
     * Get <p>Consumer name.</p> 
     * @return ConsumerName <p>Consumer name.</p>
     */
    public String getConsumerName() {
        return this.ConsumerName;
    }

    /**
     * Set <p>Consumer name.</p>
     * @param ConsumerName <p>Consumer name.</p>
     */
    public void setConsumerName(String ConsumerName) {
        this.ConsumerName = ConsumerName;
    }

    /**
     * Get <p>List of consumer group information.</p> 
     * @return ConsumerGroups <p>List of consumer group information.</p>
     */
    public AIGWConsumerGroupBrief [] getConsumerGroups() {
        return this.ConsumerGroups;
    }

    /**
     * Set <p>List of consumer group information.</p>
     * @param ConsumerGroups <p>List of consumer group information.</p>
     */
    public void setConsumerGroups(AIGWConsumerGroupBrief [] ConsumerGroups) {
        this.ConsumerGroups = ConsumerGroups;
    }

    /**
     * Get <p>ModelService ID.</p> 
     * @return ModelServiceId <p>ModelService ID.</p>
     */
    public String getModelServiceId() {
        return this.ModelServiceId;
    }

    /**
     * Set <p>ModelService ID.</p>
     * @param ModelServiceId <p>ModelService ID.</p>
     */
    public void setModelServiceId(String ModelServiceId) {
        this.ModelServiceId = ModelServiceId;
    }

    /**
     * Get <p>ModelService name.</p> 
     * @return ModelServiceName <p>ModelService name.</p>
     */
    public String getModelServiceName() {
        return this.ModelServiceName;
    }

    /**
     * Set <p>ModelService name.</p>
     * @param ModelServiceName <p>ModelService name.</p>
     */
    public void setModelServiceName(String ModelServiceName) {
        this.ModelServiceName = ModelServiceName;
    }

    /**
     * Get <p>Number of input tokens (including cached tokens).</p> 
     * @return InputTokens <p>Number of input tokens (including cached tokens).</p>
     */
    public Long getInputTokens() {
        return this.InputTokens;
    }

    /**
     * Set <p>Number of input tokens (including cached tokens).</p>
     * @param InputTokens <p>Number of input tokens (including cached tokens).</p>
     */
    public void setInputTokens(Long InputTokens) {
        this.InputTokens = InputTokens;
    }

    /**
     * Get <p>Number of cached input tokens.</p> 
     * @return CacheReadInputTokens <p>Number of cached input tokens.</p>
     */
    public Long getCacheReadInputTokens() {
        return this.CacheReadInputTokens;
    }

    /**
     * Set <p>Number of cached input tokens.</p>
     * @param CacheReadInputTokens <p>Number of cached input tokens.</p>
     */
    public void setCacheReadInputTokens(Long CacheReadInputTokens) {
        this.CacheReadInputTokens = CacheReadInputTokens;
    }

    /**
     * Get <p>Number of output tokens.</p> 
     * @return OutputTokens <p>Number of output tokens.</p>
     */
    public Long getOutputTokens() {
        return this.OutputTokens;
    }

    /**
     * Set <p>Number of output tokens.</p>
     * @param OutputTokens <p>Number of output tokens.</p>
     */
    public void setOutputTokens(Long OutputTokens) {
        this.OutputTokens = OutputTokens;
    }

    /**
     * Get <p>Total number of tokens consumed.</p> 
     * @return TotalTokens <p>Total number of tokens consumed.</p>
     */
    public Long getTotalTokens() {
        return this.TotalTokens;
    }

    /**
     * Set <p>Total number of tokens consumed.</p>
     * @param TotalTokens <p>Total number of tokens consumed.</p>
     */
    public void setTotalTokens(Long TotalTokens) {
        this.TotalTokens = TotalTokens;
    }

    /**
     * Get <p>Total number of requests.</p> 
     * @return RequestCount <p>Total number of requests.</p>
     */
    public Long getRequestCount() {
        return this.RequestCount;
    }

    /**
     * Set <p>Total number of requests.</p>
     * @param RequestCount <p>Total number of requests.</p>
     */
    public void setRequestCount(Long RequestCount) {
        this.RequestCount = RequestCount;
    }

    /**
     * Get <p>Cost.</p> 
     * @return Cost <p>Cost.</p>
     */
    public String getCost() {
        return this.Cost;
    }

    /**
     * Set <p>Cost.</p>
     * @param Cost <p>Cost.</p>
     */
    public void setCost(String Cost) {
        this.Cost = Cost;
    }

    /**
     * Get <p>Cost currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p> 
     * @return Currency <p>Cost currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>Cost currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     * @param Currency <p>Cost currency unit.</p><p>Valid values:</p><ul><li>CNY: Chinese Yuan</li></ul><p>Currently, only CNY is supported.</p>
     */
    public void setCurrency(String Currency) {
        this.Currency = Currency;
    }

    /**
     * Get <p>Dimension key-value pairs aggregated by Dimension. This field is not returned if Dimension is not specified.</p><p>Key order:</p><ul><li>SecretKey: SecretKeyId, SecretKeyName</li><li>Model: ModelName</li><li>ModelAPI: ModelAPIId, ModelAPIName</li><li>ModelService: ModelServiceId, ModelServiceName</li><li>Consumer: ConsumerId, ConsumerName, ConsumerGroupId, ConsumerGroupName, ConsumerGroupPath</li><li>ConsumerGroup group row: ConsumerGroupId, ConsumerGroupName, MemberCount, ConsumerGroupPath</li></ul><p>Starting from version 3.9.8, the ConsumerGroupId, ConsumerGroupName, and ConsumerGroupPath arrays in consumer rows correspond by index, indicating all current direct groups without filtering by IsPrimary. If no group is associated, [] is returned. In group rows, MemberCount indicates the deduplicated number of existing consumers that are not soft-deleted under the current node and its descendants, rather than the number of historically active consumers. If the count is known to be zero, ["0"] is returned; if unknown, [] is returned. The path comes from the current Kong CP directory. For multiple parent nodes, a deterministic display path is used. If metadata is missing, the name falls back to the ID, and the path is []. Earlier versions retain the original fields and omit ConsumerGroupPath.</p><p>For the User dimension, the end user ID is returned through UserId.</p> 
     * @return DimensionList <p>Dimension key-value pairs aggregated by Dimension. This field is not returned if Dimension is not specified.</p><p>Key order:</p><ul><li>SecretKey: SecretKeyId, SecretKeyName</li><li>Model: ModelName</li><li>ModelAPI: ModelAPIId, ModelAPIName</li><li>ModelService: ModelServiceId, ModelServiceName</li><li>Consumer: ConsumerId, ConsumerName, ConsumerGroupId, ConsumerGroupName, ConsumerGroupPath</li><li>ConsumerGroup group row: ConsumerGroupId, ConsumerGroupName, MemberCount, ConsumerGroupPath</li></ul><p>Starting from version 3.9.8, the ConsumerGroupId, ConsumerGroupName, and ConsumerGroupPath arrays in consumer rows correspond by index, indicating all current direct groups without filtering by IsPrimary. If no group is associated, [] is returned. In group rows, MemberCount indicates the deduplicated number of existing consumers that are not soft-deleted under the current node and its descendants, rather than the number of historically active consumers. If the count is known to be zero, ["0"] is returned; if unknown, [] is returned. The path comes from the current Kong CP directory. For multiple parent nodes, a deterministic display path is used. If metadata is missing, the name falls back to the ID, and the path is []. Earlier versions retain the original fields and omit ConsumerGroupPath.</p><p>For the User dimension, the end user ID is returned through UserId.</p>
     */
    public AIGWLLMResourceDimension [] getDimensionList() {
        return this.DimensionList;
    }

    /**
     * Set <p>Dimension key-value pairs aggregated by Dimension. This field is not returned if Dimension is not specified.</p><p>Key order:</p><ul><li>SecretKey: SecretKeyId, SecretKeyName</li><li>Model: ModelName</li><li>ModelAPI: ModelAPIId, ModelAPIName</li><li>ModelService: ModelServiceId, ModelServiceName</li><li>Consumer: ConsumerId, ConsumerName, ConsumerGroupId, ConsumerGroupName, ConsumerGroupPath</li><li>ConsumerGroup group row: ConsumerGroupId, ConsumerGroupName, MemberCount, ConsumerGroupPath</li></ul><p>Starting from version 3.9.8, the ConsumerGroupId, ConsumerGroupName, and ConsumerGroupPath arrays in consumer rows correspond by index, indicating all current direct groups without filtering by IsPrimary. If no group is associated, [] is returned. In group rows, MemberCount indicates the deduplicated number of existing consumers that are not soft-deleted under the current node and its descendants, rather than the number of historically active consumers. If the count is known to be zero, ["0"] is returned; if unknown, [] is returned. The path comes from the current Kong CP directory. For multiple parent nodes, a deterministic display path is used. If metadata is missing, the name falls back to the ID, and the path is []. Earlier versions retain the original fields and omit ConsumerGroupPath.</p><p>For the User dimension, the end user ID is returned through UserId.</p>
     * @param DimensionList <p>Dimension key-value pairs aggregated by Dimension. This field is not returned if Dimension is not specified.</p><p>Key order:</p><ul><li>SecretKey: SecretKeyId, SecretKeyName</li><li>Model: ModelName</li><li>ModelAPI: ModelAPIId, ModelAPIName</li><li>ModelService: ModelServiceId, ModelServiceName</li><li>Consumer: ConsumerId, ConsumerName, ConsumerGroupId, ConsumerGroupName, ConsumerGroupPath</li><li>ConsumerGroup group row: ConsumerGroupId, ConsumerGroupName, MemberCount, ConsumerGroupPath</li></ul><p>Starting from version 3.9.8, the ConsumerGroupId, ConsumerGroupName, and ConsumerGroupPath arrays in consumer rows correspond by index, indicating all current direct groups without filtering by IsPrimary. If no group is associated, [] is returned. In group rows, MemberCount indicates the deduplicated number of existing consumers that are not soft-deleted under the current node and its descendants, rather than the number of historically active consumers. If the count is known to be zero, ["0"] is returned; if unknown, [] is returned. The path comes from the current Kong CP directory. For multiple parent nodes, a deterministic display path is used. If metadata is missing, the name falls back to the ID, and the path is []. Earlier versions retain the original fields and omit ConsumerGroupPath.</p><p>For the User dimension, the end user ID is returned through UserId.</p>
     */
    public void setDimensionList(AIGWLLMResourceDimension [] DimensionList) {
        this.DimensionList = DimensionList;
    }

    /**
     * Get <p>End user ID. If the user is not identified, "Unknown" is returned.</p> 
     * @return UserId <p>End user ID. If the user is not identified, "Unknown" is returned.</p>
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set <p>End user ID. If the user is not identified, "Unknown" is returned.</p>
     * @param UserId <p>End user ID. If the user is not identified, "Unknown" is returned.</p>
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    public AIGWLLMTokenUsageItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMTokenUsageItem(AIGWLLMTokenUsageItem source) {
        if (source.ConsumerId != null) {
            this.ConsumerId = new String(source.ConsumerId);
        }
        if (source.ConsumerName != null) {
            this.ConsumerName = new String(source.ConsumerName);
        }
        if (source.ConsumerGroups != null) {
            this.ConsumerGroups = new AIGWConsumerGroupBrief[source.ConsumerGroups.length];
            for (int i = 0; i < source.ConsumerGroups.length; i++) {
                this.ConsumerGroups[i] = new AIGWConsumerGroupBrief(source.ConsumerGroups[i]);
            }
        }
        if (source.ModelServiceId != null) {
            this.ModelServiceId = new String(source.ModelServiceId);
        }
        if (source.ModelServiceName != null) {
            this.ModelServiceName = new String(source.ModelServiceName);
        }
        if (source.InputTokens != null) {
            this.InputTokens = new Long(source.InputTokens);
        }
        if (source.CacheReadInputTokens != null) {
            this.CacheReadInputTokens = new Long(source.CacheReadInputTokens);
        }
        if (source.OutputTokens != null) {
            this.OutputTokens = new Long(source.OutputTokens);
        }
        if (source.TotalTokens != null) {
            this.TotalTokens = new Long(source.TotalTokens);
        }
        if (source.RequestCount != null) {
            this.RequestCount = new Long(source.RequestCount);
        }
        if (source.Cost != null) {
            this.Cost = new String(source.Cost);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
        if (source.DimensionList != null) {
            this.DimensionList = new AIGWLLMResourceDimension[source.DimensionList.length];
            for (int i = 0; i < source.DimensionList.length; i++) {
                this.DimensionList[i] = new AIGWLLMResourceDimension(source.DimensionList[i]);
            }
        }
        if (source.UserId != null) {
            this.UserId = new String(source.UserId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConsumerId", this.ConsumerId);
        this.setParamSimple(map, prefix + "ConsumerName", this.ConsumerName);
        this.setParamArrayObj(map, prefix + "ConsumerGroups.", this.ConsumerGroups);
        this.setParamSimple(map, prefix + "ModelServiceId", this.ModelServiceId);
        this.setParamSimple(map, prefix + "ModelServiceName", this.ModelServiceName);
        this.setParamSimple(map, prefix + "InputTokens", this.InputTokens);
        this.setParamSimple(map, prefix + "CacheReadInputTokens", this.CacheReadInputTokens);
        this.setParamSimple(map, prefix + "OutputTokens", this.OutputTokens);
        this.setParamSimple(map, prefix + "TotalTokens", this.TotalTokens);
        this.setParamSimple(map, prefix + "RequestCount", this.RequestCount);
        this.setParamSimple(map, prefix + "Cost", this.Cost);
        this.setParamSimple(map, prefix + "Currency", this.Currency);
        this.setParamArrayObj(map, prefix + "DimensionList.", this.DimensionList);
        this.setParamSimple(map, prefix + "UserId", this.UserId);

    }
}

