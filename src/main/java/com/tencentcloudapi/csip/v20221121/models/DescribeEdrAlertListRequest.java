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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeEdrAlertListRequest extends AbstractModel {

    /**
    * <p>Member id of the group account.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Filter criteria. Supported Name values are as follows:<br/>[Resource attribute filtering] (prefix fuzzy match; the backend automatically queries assets and filters by instance)<br/>InstanceName - string - optional - Asset name (prefix match)<br/>InstanceID - string - optional - Instance ID (prefix match)<br/>IP - string - optional - IP address, supporting private/public IPs (prefix match)<br/>Tags - string - optional - Tencent Cloud tag, in the format tagKey$tagValue (effective only in single-account scenarios)<br/>CSIPTag - string - optional - Security Center tag name (prefix match, matching Chinese/English fields based on the language environment)<br/>AssetTagIds - string - optional - Security Center asset tag ID (exact match, with an OR relationship between multiple tag IDs; tag IDs can be obtained through the asset center tag tree API DescribeAssetTagTree)<br/>[Container dimension filtering] (prefix fuzzy match; only container alerts are returned after a match)<br/>ClusterName - string - optional - Cluster name (prefix match)<br/>ContainerName - string - optional - Container name (prefix match)<br/>[Alert field filtering] (exact match, supporting multiple values)<br/>Status - int - optional - Processing status<br/>Level - int - optional - Threat level<br/>AlertCategory - string - optional - Alert category<br/>AlertSubType - string - optional - Alert subtype<br/>AttackStage - string - optional - Attack stage<br/>DetectMode - string - optional - Detection mode<br/>AlertSource - string - optional - Alert source (HOST/CONTAINER)<br/>AlertId - string - optional - Alert ID<br/>InstanceId - string - optional - Instance ID (exact match)<br/>ContainerId - string - optional - Container ID (exact match)<br/>ClusterId - string - optional - Cluster ID (exact match)<br/>[Time range]<br/>StartTime - string - optional - Start time, in the format 2006-01-02 15:04:05 (default: last 180 days)<br/>EndTime - string - optional - End time, in the format 2006-01-02 15:04:05 (default: current time)</p>
    */
    @SerializedName("Filters")
    @Expose
    private EDRFilter [] Filters;

    /**
    * <p>Maximum number of entries to return. Default value: 10. Maximum value: 100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Offset. Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Sorting order: [ASC: ascending | DESC: descending]</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>Optional sorting column: [LatestDetectTime]</p>
    */
    @SerializedName("By")
    @Expose
    private String By;

    /**
     * Get <p>Member id of the group account.</p> 
     * @return MemberId <p>Member id of the group account.</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the group account.</p>
     * @param MemberId <p>Member id of the group account.</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Filter criteria. Supported Name values are as follows:<br/>[Resource attribute filtering] (prefix fuzzy match; the backend automatically queries assets and filters by instance)<br/>InstanceName - string - optional - Asset name (prefix match)<br/>InstanceID - string - optional - Instance ID (prefix match)<br/>IP - string - optional - IP address, supporting private/public IPs (prefix match)<br/>Tags - string - optional - Tencent Cloud tag, in the format tagKey$tagValue (effective only in single-account scenarios)<br/>CSIPTag - string - optional - Security Center tag name (prefix match, matching Chinese/English fields based on the language environment)<br/>AssetTagIds - string - optional - Security Center asset tag ID (exact match, with an OR relationship between multiple tag IDs; tag IDs can be obtained through the asset center tag tree API DescribeAssetTagTree)<br/>[Container dimension filtering] (prefix fuzzy match; only container alerts are returned after a match)<br/>ClusterName - string - optional - Cluster name (prefix match)<br/>ContainerName - string - optional - Container name (prefix match)<br/>[Alert field filtering] (exact match, supporting multiple values)<br/>Status - int - optional - Processing status<br/>Level - int - optional - Threat level<br/>AlertCategory - string - optional - Alert category<br/>AlertSubType - string - optional - Alert subtype<br/>AttackStage - string - optional - Attack stage<br/>DetectMode - string - optional - Detection mode<br/>AlertSource - string - optional - Alert source (HOST/CONTAINER)<br/>AlertId - string - optional - Alert ID<br/>InstanceId - string - optional - Instance ID (exact match)<br/>ContainerId - string - optional - Container ID (exact match)<br/>ClusterId - string - optional - Cluster ID (exact match)<br/>[Time range]<br/>StartTime - string - optional - Start time, in the format 2006-01-02 15:04:05 (default: last 180 days)<br/>EndTime - string - optional - End time, in the format 2006-01-02 15:04:05 (default: current time)</p> 
     * @return Filters <p>Filter criteria. Supported Name values are as follows:<br/>[Resource attribute filtering] (prefix fuzzy match; the backend automatically queries assets and filters by instance)<br/>InstanceName - string - optional - Asset name (prefix match)<br/>InstanceID - string - optional - Instance ID (prefix match)<br/>IP - string - optional - IP address, supporting private/public IPs (prefix match)<br/>Tags - string - optional - Tencent Cloud tag, in the format tagKey$tagValue (effective only in single-account scenarios)<br/>CSIPTag - string - optional - Security Center tag name (prefix match, matching Chinese/English fields based on the language environment)<br/>AssetTagIds - string - optional - Security Center asset tag ID (exact match, with an OR relationship between multiple tag IDs; tag IDs can be obtained through the asset center tag tree API DescribeAssetTagTree)<br/>[Container dimension filtering] (prefix fuzzy match; only container alerts are returned after a match)<br/>ClusterName - string - optional - Cluster name (prefix match)<br/>ContainerName - string - optional - Container name (prefix match)<br/>[Alert field filtering] (exact match, supporting multiple values)<br/>Status - int - optional - Processing status<br/>Level - int - optional - Threat level<br/>AlertCategory - string - optional - Alert category<br/>AlertSubType - string - optional - Alert subtype<br/>AttackStage - string - optional - Attack stage<br/>DetectMode - string - optional - Detection mode<br/>AlertSource - string - optional - Alert source (HOST/CONTAINER)<br/>AlertId - string - optional - Alert ID<br/>InstanceId - string - optional - Instance ID (exact match)<br/>ContainerId - string - optional - Container ID (exact match)<br/>ClusterId - string - optional - Cluster ID (exact match)<br/>[Time range]<br/>StartTime - string - optional - Start time, in the format 2006-01-02 15:04:05 (default: last 180 days)<br/>EndTime - string - optional - End time, in the format 2006-01-02 15:04:05 (default: current time)</p>
     */
    public EDRFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter criteria. Supported Name values are as follows:<br/>[Resource attribute filtering] (prefix fuzzy match; the backend automatically queries assets and filters by instance)<br/>InstanceName - string - optional - Asset name (prefix match)<br/>InstanceID - string - optional - Instance ID (prefix match)<br/>IP - string - optional - IP address, supporting private/public IPs (prefix match)<br/>Tags - string - optional - Tencent Cloud tag, in the format tagKey$tagValue (effective only in single-account scenarios)<br/>CSIPTag - string - optional - Security Center tag name (prefix match, matching Chinese/English fields based on the language environment)<br/>AssetTagIds - string - optional - Security Center asset tag ID (exact match, with an OR relationship between multiple tag IDs; tag IDs can be obtained through the asset center tag tree API DescribeAssetTagTree)<br/>[Container dimension filtering] (prefix fuzzy match; only container alerts are returned after a match)<br/>ClusterName - string - optional - Cluster name (prefix match)<br/>ContainerName - string - optional - Container name (prefix match)<br/>[Alert field filtering] (exact match, supporting multiple values)<br/>Status - int - optional - Processing status<br/>Level - int - optional - Threat level<br/>AlertCategory - string - optional - Alert category<br/>AlertSubType - string - optional - Alert subtype<br/>AttackStage - string - optional - Attack stage<br/>DetectMode - string - optional - Detection mode<br/>AlertSource - string - optional - Alert source (HOST/CONTAINER)<br/>AlertId - string - optional - Alert ID<br/>InstanceId - string - optional - Instance ID (exact match)<br/>ContainerId - string - optional - Container ID (exact match)<br/>ClusterId - string - optional - Cluster ID (exact match)<br/>[Time range]<br/>StartTime - string - optional - Start time, in the format 2006-01-02 15:04:05 (default: last 180 days)<br/>EndTime - string - optional - End time, in the format 2006-01-02 15:04:05 (default: current time)</p>
     * @param Filters <p>Filter criteria. Supported Name values are as follows:<br/>[Resource attribute filtering] (prefix fuzzy match; the backend automatically queries assets and filters by instance)<br/>InstanceName - string - optional - Asset name (prefix match)<br/>InstanceID - string - optional - Instance ID (prefix match)<br/>IP - string - optional - IP address, supporting private/public IPs (prefix match)<br/>Tags - string - optional - Tencent Cloud tag, in the format tagKey$tagValue (effective only in single-account scenarios)<br/>CSIPTag - string - optional - Security Center tag name (prefix match, matching Chinese/English fields based on the language environment)<br/>AssetTagIds - string - optional - Security Center asset tag ID (exact match, with an OR relationship between multiple tag IDs; tag IDs can be obtained through the asset center tag tree API DescribeAssetTagTree)<br/>[Container dimension filtering] (prefix fuzzy match; only container alerts are returned after a match)<br/>ClusterName - string - optional - Cluster name (prefix match)<br/>ContainerName - string - optional - Container name (prefix match)<br/>[Alert field filtering] (exact match, supporting multiple values)<br/>Status - int - optional - Processing status<br/>Level - int - optional - Threat level<br/>AlertCategory - string - optional - Alert category<br/>AlertSubType - string - optional - Alert subtype<br/>AttackStage - string - optional - Attack stage<br/>DetectMode - string - optional - Detection mode<br/>AlertSource - string - optional - Alert source (HOST/CONTAINER)<br/>AlertId - string - optional - Alert ID<br/>InstanceId - string - optional - Instance ID (exact match)<br/>ContainerId - string - optional - Container ID (exact match)<br/>ClusterId - string - optional - Cluster ID (exact match)<br/>[Time range]<br/>StartTime - string - optional - Start time, in the format 2006-01-02 15:04:05 (default: last 180 days)<br/>EndTime - string - optional - End time, in the format 2006-01-02 15:04:05 (default: current time)</p>
     */
    public void setFilters(EDRFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Maximum number of entries to return. Default value: 10. Maximum value: 100.</p> 
     * @return Limit <p>Maximum number of entries to return. Default value: 10. Maximum value: 100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of entries to return. Default value: 10. Maximum value: 100.</p>
     * @param Limit <p>Maximum number of entries to return. Default value: 10. Maximum value: 100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Offset. Default value: 0.</p> 
     * @return Offset <p>Offset. Default value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Offset. Default value: 0.</p>
     * @param Offset <p>Offset. Default value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Sorting order: [ASC: ascending | DESC: descending]</p> 
     * @return Order <p>Sorting order: [ASC: ascending | DESC: descending]</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>Sorting order: [ASC: ascending | DESC: descending]</p>
     * @param Order <p>Sorting order: [ASC: ascending | DESC: descending]</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <p>Optional sorting column: [LatestDetectTime]</p> 
     * @return By <p>Optional sorting column: [LatestDetectTime]</p>
     */
    public String getBy() {
        return this.By;
    }

    /**
     * Set <p>Optional sorting column: [LatestDetectTime]</p>
     * @param By <p>Optional sorting column: [LatestDetectTime]</p>
     */
    public void setBy(String By) {
        this.By = By;
    }

    public DescribeEdrAlertListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEdrAlertListRequest(DescribeEdrAlertListRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.Filters != null) {
            this.Filters = new EDRFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new EDRFilter(source.Filters[i]);
            }
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Order != null) {
            this.Order = new String(source.Order);
        }
        if (source.By != null) {
            this.By = new String(source.By);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "By", this.By);

    }
}

