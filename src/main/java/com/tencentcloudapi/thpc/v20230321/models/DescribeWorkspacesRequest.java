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
package com.tencentcloudapi.thpc.v20230321.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeWorkspacesRequest extends AbstractModel {

    /**
    * <p>List of cluster IDs. This parameter can be used to specify the list of clusters to query.<br>If this parameter is not specified, information of clusters within the Limit quantity is returned.</p>
    */
    @SerializedName("SpaceIds")
    @Expose
    private String [] SpaceIds;

    /**
    * <p>Offset. Default value: 0. For more information about <code>Offset</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Number of returned results. Default value: 20. Maximum value: 100. For more information about <code>Limit</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <ul>   <li>     <strong>zone</strong>     <p style="padding-left: 30px;">Filter by <strong>AZ</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-id</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>cvm-instance-id</strong>     <p style="padding-left: 30px;">Filter by <strong>CVM instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-state</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace status</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-name</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace alias</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-charge-type</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance billing mode</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-key</strong>     <p style="padding-left: 30px;">Filter by <strong>tag key</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-value</strong>     <p style="padding-left: 30px;">Filter by <strong>tag value</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li> </ul> <p style="padding-left: 30px;">The maximum number of <code>Filters</code> per request is 10, and the maximum number of <code>Filter.Values</code> is 5.</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
     * Get <p>List of cluster IDs. This parameter can be used to specify the list of clusters to query.<br>If this parameter is not specified, information of clusters within the Limit quantity is returned.</p> 
     * @return SpaceIds <p>List of cluster IDs. This parameter can be used to specify the list of clusters to query.<br>If this parameter is not specified, information of clusters within the Limit quantity is returned.</p>
     */
    public String [] getSpaceIds() {
        return this.SpaceIds;
    }

    /**
     * Set <p>List of cluster IDs. This parameter can be used to specify the list of clusters to query.<br>If this parameter is not specified, information of clusters within the Limit quantity is returned.</p>
     * @param SpaceIds <p>List of cluster IDs. This parameter can be used to specify the list of clusters to query.<br>If this parameter is not specified, information of clusters within the Limit quantity is returned.</p>
     */
    public void setSpaceIds(String [] SpaceIds) {
        this.SpaceIds = SpaceIds;
    }

    /**
     * Get <p>Offset. Default value: 0. For more information about <code>Offset</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p> 
     * @return Offset <p>Offset. Default value: 0. For more information about <code>Offset</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Offset. Default value: 0. For more information about <code>Offset</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p>
     * @param Offset <p>Offset. Default value: 0. For more information about <code>Offset</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Number of returned results. Default value: 20. Maximum value: 100. For more information about <code>Limit</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p> 
     * @return Limit <p>Number of returned results. Default value: 20. Maximum value: 100. For more information about <code>Limit</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of returned results. Default value: 20. Maximum value: 100. For more information about <code>Limit</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p>
     * @param Limit <p>Number of returned results. Default value: 20. Maximum value: 100. For more information about <code>Limit</code>, see the relevant section in API <a href="https://www.tencentcloud.com/document/api/213/15688?from_cn_redirect=1">Overview</a>.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <ul>   <li>     <strong>zone</strong>     <p style="padding-left: 30px;">Filter by <strong>AZ</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-id</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>cvm-instance-id</strong>     <p style="padding-left: 30px;">Filter by <strong>CVM instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-state</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace status</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-name</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace alias</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-charge-type</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance billing mode</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-key</strong>     <p style="padding-left: 30px;">Filter by <strong>tag key</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-value</strong>     <p style="padding-left: 30px;">Filter by <strong>tag value</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li> </ul> <p style="padding-left: 30px;">The maximum number of <code>Filters</code> per request is 10, and the maximum number of <code>Filter.Values</code> is 5.</p> 
     * @return Filters <ul>   <li>     <strong>zone</strong>     <p style="padding-left: 30px;">Filter by <strong>AZ</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-id</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>cvm-instance-id</strong>     <p style="padding-left: 30px;">Filter by <strong>CVM instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-state</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace status</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-name</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace alias</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-charge-type</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance billing mode</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-key</strong>     <p style="padding-left: 30px;">Filter by <strong>tag key</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-value</strong>     <p style="padding-left: 30px;">Filter by <strong>tag value</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li> </ul> <p style="padding-left: 30px;">The maximum number of <code>Filters</code> per request is 10, and the maximum number of <code>Filter.Values</code> is 5.</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <ul>   <li>     <strong>zone</strong>     <p style="padding-left: 30px;">Filter by <strong>AZ</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-id</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>cvm-instance-id</strong>     <p style="padding-left: 30px;">Filter by <strong>CVM instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-state</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace status</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-name</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace alias</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-charge-type</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance billing mode</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-key</strong>     <p style="padding-left: 30px;">Filter by <strong>tag key</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-value</strong>     <p style="padding-left: 30px;">Filter by <strong>tag value</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li> </ul> <p style="padding-left: 30px;">The maximum number of <code>Filters</code> per request is 10, and the maximum number of <code>Filter.Values</code> is 5.</p>
     * @param Filters <ul>   <li>     <strong>zone</strong>     <p style="padding-left: 30px;">Filter by <strong>AZ</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-id</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>cvm-instance-id</strong>     <p style="padding-left: 30px;">Filter by <strong>CVM instance ID</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-state</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace status</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-name</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace alias</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>space-charge-type</strong>     <p style="padding-left: 30px;">Filter by <strong>workspace instance billing mode</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-key</strong>     <p style="padding-left: 30px;">Filter by <strong>tag key</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li>     <li>     <strong>tag-value</strong>     <p style="padding-left: 30px;">Filter by <strong>tag value</strong>.</p>     <p style="padding-left: 30px;">Type: String</p>     <p style="padding-left: 30px;">Required: No</p></li> </ul> <p style="padding-left: 30px;">The maximum number of <code>Filters</code> per request is 10, and the maximum number of <code>Filter.Values</code> is 5.</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    public DescribeWorkspacesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeWorkspacesRequest(DescribeWorkspacesRequest source) {
        if (source.SpaceIds != null) {
            this.SpaceIds = new String[source.SpaceIds.length];
            for (int i = 0; i < source.SpaceIds.length; i++) {
                this.SpaceIds[i] = new String(source.SpaceIds[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SpaceIds.", this.SpaceIds);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);

    }
}

