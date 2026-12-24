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

public class DescribeCloudNativeAPIGatewayLLMTokenUsageListRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Query start timestamp.</p><p>Unit: seconds</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>Query end timestamp.</p><p>Unit: seconds</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>Aggregation dimension. Valid values:</p><ul><li>SecretKey: Secret key</li><li>Model: Model</li><li>ModelAPI: Model API</li><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group (organization node)</li></ul><p>When the gateway version is 3.9.8 or later, ConsumerGroup indicates the consumer group (organization node), and the query is performed based on the organization to which the consumer belonged at the time of the request, including the node itself and all its descendants. Only CLS is supported. In earlier versions, ConsumerGroup retains the original consumer group query. OrganizationNode has been removed, and InvalidParameterValue is returned if it is passed in.</p><p>Optional. If not specified, aggregation is performed by the two dimensions of consumer and model service.</p>
    */
    @SerializedName("Dimension")
    @Expose
    private String Dimension;

    /**
    * <p>Query filter conditions. Name can be ConsumerId or ConsumerGroupId.</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>Pagination condition. Number of entries per page.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Pagination condition. Pagination offset.</p>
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
     * Get <p>Query start timestamp.</p><p>Unit: seconds</p> 
     * @return StartTime <p>Query start timestamp.</p><p>Unit: seconds</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Query start timestamp.</p><p>Unit: seconds</p>
     * @param StartTime <p>Query start timestamp.</p><p>Unit: seconds</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Query end timestamp.</p><p>Unit: seconds</p> 
     * @return EndTime <p>Query end timestamp.</p><p>Unit: seconds</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Query end timestamp.</p><p>Unit: seconds</p>
     * @param EndTime <p>Query end timestamp.</p><p>Unit: seconds</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Aggregation dimension. Valid values:</p><ul><li>SecretKey: Secret key</li><li>Model: Model</li><li>ModelAPI: Model API</li><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group (organization node)</li></ul><p>When the gateway version is 3.9.8 or later, ConsumerGroup indicates the consumer group (organization node), and the query is performed based on the organization to which the consumer belonged at the time of the request, including the node itself and all its descendants. Only CLS is supported. In earlier versions, ConsumerGroup retains the original consumer group query. OrganizationNode has been removed, and InvalidParameterValue is returned if it is passed in.</p><p>Optional. If not specified, aggregation is performed by the two dimensions of consumer and model service.</p> 
     * @return Dimension <p>Aggregation dimension. Valid values:</p><ul><li>SecretKey: Secret key</li><li>Model: Model</li><li>ModelAPI: Model API</li><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group (organization node)</li></ul><p>When the gateway version is 3.9.8 or later, ConsumerGroup indicates the consumer group (organization node), and the query is performed based on the organization to which the consumer belonged at the time of the request, including the node itself and all its descendants. Only CLS is supported. In earlier versions, ConsumerGroup retains the original consumer group query. OrganizationNode has been removed, and InvalidParameterValue is returned if it is passed in.</p><p>Optional. If not specified, aggregation is performed by the two dimensions of consumer and model service.</p>
     */
    public String getDimension() {
        return this.Dimension;
    }

    /**
     * Set <p>Aggregation dimension. Valid values:</p><ul><li>SecretKey: Secret key</li><li>Model: Model</li><li>ModelAPI: Model API</li><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group (organization node)</li></ul><p>When the gateway version is 3.9.8 or later, ConsumerGroup indicates the consumer group (organization node), and the query is performed based on the organization to which the consumer belonged at the time of the request, including the node itself and all its descendants. Only CLS is supported. In earlier versions, ConsumerGroup retains the original consumer group query. OrganizationNode has been removed, and InvalidParameterValue is returned if it is passed in.</p><p>Optional. If not specified, aggregation is performed by the two dimensions of consumer and model service.</p>
     * @param Dimension <p>Aggregation dimension. Valid values:</p><ul><li>SecretKey: Secret key</li><li>Model: Model</li><li>ModelAPI: Model API</li><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>ConsumerGroup: Consumer group (organization node)</li></ul><p>When the gateway version is 3.9.8 or later, ConsumerGroup indicates the consumer group (organization node), and the query is performed based on the organization to which the consumer belonged at the time of the request, including the node itself and all its descendants. Only CLS is supported. In earlier versions, ConsumerGroup retains the original consumer group query. OrganizationNode has been removed, and InvalidParameterValue is returned if it is passed in.</p><p>Optional. If not specified, aggregation is performed by the two dimensions of consumer and model service.</p>
     */
    public void setDimension(String Dimension) {
        this.Dimension = Dimension;
    }

    /**
     * Get <p>Query filter conditions. Name can be ConsumerId or ConsumerGroupId.</p> 
     * @return Filters <p>Query filter conditions. Name can be ConsumerId or ConsumerGroupId.</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Query filter conditions. Name can be ConsumerId or ConsumerGroupId.</p>
     * @param Filters <p>Query filter conditions. Name can be ConsumerId or ConsumerGroupId.</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Pagination condition. Number of entries per page.</p> 
     * @return Limit <p>Pagination condition. Number of entries per page.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Pagination condition. Number of entries per page.</p>
     * @param Limit <p>Pagination condition. Number of entries per page.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Pagination condition. Pagination offset.</p> 
     * @return Offset <p>Pagination condition. Pagination offset.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Pagination condition. Pagination offset.</p>
     * @param Offset <p>Pagination condition. Pagination offset.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeCloudNativeAPIGatewayLLMTokenUsageListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewayLLMTokenUsageListRequest(DescribeCloudNativeAPIGatewayLLMTokenUsageListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.Dimension != null) {
            this.Dimension = new String(source.Dimension);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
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
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Dimension", this.Dimension);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

