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

public class DescribeCloudNativeAPIGatewayLLMModelAPIsRequest extends AbstractModel {

    /**
    * Gateway ID.
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Number of items per page. Value range: [1, 1000]. Default value: 10.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Start position, starting from 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Filter conditions. No specific fields are enabled currently.</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>Fuzzy match by modelAPI name.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>Consumer group ID (starting with cg-), used together with UseToBind.</p>
    */
    @SerializedName("ConsumerGroupId")
    @Expose
    private String ConsumerGroupId;

    /**
    * <p>Indicates whether the model API is used for binding scenarios. If true, only model APIs that can be bound to the specified consumer group are returned.</p>
    */
    @SerializedName("UseToBind")
    @Expose
    private Boolean UseToBind;

    /**
    * <p>Consumer ID (starting with consumer-).</p>
    */
    @SerializedName("ConsumerId")
    @Expose
    private String ConsumerId;

    /**
    * <p>Secret key ID.</p>
    */
    @SerializedName("SecretKeyId")
    @Expose
    private String SecretKeyId;

    /**
     * Get Gateway ID. 
     * @return GatewayId Gateway ID.
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set Gateway ID.
     * @param GatewayId Gateway ID.
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Number of items per page. Value range: [1, 1000]. Default value: 10.</p> 
     * @return Limit <p>Number of items per page. Value range: [1, 1000]. Default value: 10.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of items per page. Value range: [1, 1000]. Default value: 10.</p>
     * @param Limit <p>Number of items per page. Value range: [1, 1000]. Default value: 10.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Start position, starting from 0.</p> 
     * @return Offset <p>Start position, starting from 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Start position, starting from 0.</p>
     * @param Offset <p>Start position, starting from 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Filter conditions. No specific fields are enabled currently.</p> 
     * @return Filters <p>Filter conditions. No specific fields are enabled currently.</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter conditions. No specific fields are enabled currently.</p>
     * @param Filters <p>Filter conditions. No specific fields are enabled currently.</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Fuzzy match by modelAPI name.</p> 
     * @return Keyword <p>Fuzzy match by modelAPI name.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Fuzzy match by modelAPI name.</p>
     * @param Keyword <p>Fuzzy match by modelAPI name.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>Consumer group ID (starting with cg-), used together with UseToBind.</p> 
     * @return ConsumerGroupId <p>Consumer group ID (starting with cg-), used together with UseToBind.</p>
     */
    public String getConsumerGroupId() {
        return this.ConsumerGroupId;
    }

    /**
     * Set <p>Consumer group ID (starting with cg-), used together with UseToBind.</p>
     * @param ConsumerGroupId <p>Consumer group ID (starting with cg-), used together with UseToBind.</p>
     */
    public void setConsumerGroupId(String ConsumerGroupId) {
        this.ConsumerGroupId = ConsumerGroupId;
    }

    /**
     * Get <p>Indicates whether the model API is used for binding scenarios. If true, only model APIs that can be bound to the specified consumer group are returned.</p> 
     * @return UseToBind <p>Indicates whether the model API is used for binding scenarios. If true, only model APIs that can be bound to the specified consumer group are returned.</p>
     */
    public Boolean getUseToBind() {
        return this.UseToBind;
    }

    /**
     * Set <p>Indicates whether the model API is used for binding scenarios. If true, only model APIs that can be bound to the specified consumer group are returned.</p>
     * @param UseToBind <p>Indicates whether the model API is used for binding scenarios. If true, only model APIs that can be bound to the specified consumer group are returned.</p>
     */
    public void setUseToBind(Boolean UseToBind) {
        this.UseToBind = UseToBind;
    }

    /**
     * Get <p>Consumer ID (starting with consumer-).</p> 
     * @return ConsumerId <p>Consumer ID (starting with consumer-).</p>
     */
    public String getConsumerId() {
        return this.ConsumerId;
    }

    /**
     * Set <p>Consumer ID (starting with consumer-).</p>
     * @param ConsumerId <p>Consumer ID (starting with consumer-).</p>
     */
    public void setConsumerId(String ConsumerId) {
        this.ConsumerId = ConsumerId;
    }

    /**
     * Get <p>Secret key ID.</p> 
     * @return SecretKeyId <p>Secret key ID.</p>
     */
    public String getSecretKeyId() {
        return this.SecretKeyId;
    }

    /**
     * Set <p>Secret key ID.</p>
     * @param SecretKeyId <p>Secret key ID.</p>
     */
    public void setSecretKeyId(String SecretKeyId) {
        this.SecretKeyId = SecretKeyId;
    }

    public DescribeCloudNativeAPIGatewayLLMModelAPIsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewayLLMModelAPIsRequest(DescribeCloudNativeAPIGatewayLLMModelAPIsRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.ConsumerGroupId != null) {
            this.ConsumerGroupId = new String(source.ConsumerGroupId);
        }
        if (source.UseToBind != null) {
            this.UseToBind = new Boolean(source.UseToBind);
        }
        if (source.ConsumerId != null) {
            this.ConsumerId = new String(source.ConsumerId);
        }
        if (source.SecretKeyId != null) {
            this.SecretKeyId = new String(source.SecretKeyId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamSimple(map, prefix + "ConsumerGroupId", this.ConsumerGroupId);
        this.setParamSimple(map, prefix + "UseToBind", this.UseToBind);
        this.setParamSimple(map, prefix + "ConsumerId", this.ConsumerId);
        this.setParamSimple(map, prefix + "SecretKeyId", this.SecretKeyId);

    }
}

