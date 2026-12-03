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
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeProtectionResourcesRequest extends AbstractModel {

    /**
    * <p>ID of the protection instance.</p>
    */
    @SerializedName("ProtectionId")
    @Expose
    private String ProtectionId;

    /**
    * <p>Pagination query offset. Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Maximum number of results returned by pagination query. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protected resources under the protection instance are returned.</p><p>Supported filter fields:</p><ul><li><code>ResourceType</code>: Filters by protected resource type. Valid values:<ul><li><code>cvm</code>: CVM instance.</li><li><code>lighthouse</code>: Lighthouse instance.</li><li><code>clb</code>: CLB instance.</li><li><code>eip</code>: EIP.</li><li><code>waf</code>: WAF instance.</li><li><code>teo_l7_domain</code>: EdgeOne domain.</li><li><code>teo_l4_proxy</code>: EdgeOne L4 proxy.</li></ul></li></ul></p>
    */
    @SerializedName("Filters")
    @Expose
    private ProtectionFilter [] Filters;

    /**
     * Get <p>ID of the protection instance.</p> 
     * @return ProtectionId <p>ID of the protection instance.</p>
     */
    public String getProtectionId() {
        return this.ProtectionId;
    }

    /**
     * Set <p>ID of the protection instance.</p>
     * @param ProtectionId <p>ID of the protection instance.</p>
     */
    public void setProtectionId(String ProtectionId) {
        this.ProtectionId = ProtectionId;
    }

    /**
     * Get <p>Pagination query offset. Default value: 0.</p> 
     * @return Offset <p>Pagination query offset. Default value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Pagination query offset. Default value: 0.</p>
     * @param Offset <p>Pagination query offset. Default value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Maximum number of results returned by pagination query. Default value: 20. Maximum value: 100.</p> 
     * @return Limit <p>Maximum number of results returned by pagination query. Default value: 20. Maximum value: 100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of results returned by pagination query. Default value: 20. Maximum value: 100.</p>
     * @param Limit <p>Maximum number of results returned by pagination query. Default value: 20. Maximum value: 100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protected resources under the protection instance are returned.</p><p>Supported filter fields:</p><ul><li><code>ResourceType</code>: Filters by protected resource type. Valid values:<ul><li><code>cvm</code>: CVM instance.</li><li><code>lighthouse</code>: Lighthouse instance.</li><li><code>clb</code>: CLB instance.</li><li><code>eip</code>: EIP.</li><li><code>waf</code>: WAF instance.</li><li><code>teo_l7_domain</code>: EdgeOne domain.</li><li><code>teo_l4_proxy</code>: EdgeOne L4 proxy.</li></ul></li></ul></p> 
     * @return Filters <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protected resources under the protection instance are returned.</p><p>Supported filter fields:</p><ul><li><code>ResourceType</code>: Filters by protected resource type. Valid values:<ul><li><code>cvm</code>: CVM instance.</li><li><code>lighthouse</code>: Lighthouse instance.</li><li><code>clb</code>: CLB instance.</li><li><code>eip</code>: EIP.</li><li><code>waf</code>: WAF instance.</li><li><code>teo_l7_domain</code>: EdgeOne domain.</li><li><code>teo_l4_proxy</code>: EdgeOne L4 proxy.</li></ul></li></ul></p>
     */
    public ProtectionFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protected resources under the protection instance are returned.</p><p>Supported filter fields:</p><ul><li><code>ResourceType</code>: Filters by protected resource type. Valid values:<ul><li><code>cvm</code>: CVM instance.</li><li><code>lighthouse</code>: Lighthouse instance.</li><li><code>clb</code>: CLB instance.</li><li><code>eip</code>: EIP.</li><li><code>waf</code>: WAF instance.</li><li><code>teo_l7_domain</code>: EdgeOne domain.</li><li><code>teo_l4_proxy</code>: EdgeOne L4 proxy.</li></ul></li></ul></p>
     * @param Filters <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protected resources under the protection instance are returned.</p><p>Supported filter fields:</p><ul><li><code>ResourceType</code>: Filters by protected resource type. Valid values:<ul><li><code>cvm</code>: CVM instance.</li><li><code>lighthouse</code>: Lighthouse instance.</li><li><code>clb</code>: CLB instance.</li><li><code>eip</code>: EIP.</li><li><code>waf</code>: WAF instance.</li><li><code>teo_l7_domain</code>: EdgeOne domain.</li><li><code>teo_l4_proxy</code>: EdgeOne L4 proxy.</li></ul></li></ul></p>
     */
    public void setFilters(ProtectionFilter [] Filters) {
        this.Filters = Filters;
    }

    public DescribeProtectionResourcesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeProtectionResourcesRequest(DescribeProtectionResourcesRequest source) {
        if (source.ProtectionId != null) {
            this.ProtectionId = new String(source.ProtectionId);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Filters != null) {
            this.Filters = new ProtectionFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new ProtectionFilter(source.Filters[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProtectionId", this.ProtectionId);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);

    }
}

