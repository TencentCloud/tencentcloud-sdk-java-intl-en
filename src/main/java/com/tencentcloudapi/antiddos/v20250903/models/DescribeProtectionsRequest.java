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

public class DescribeProtectionsRequest extends AbstractModel {

    /**
    * <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protection instances that the current account has permission to access are returned.</p><p>Supported filter fields:</p><ul><li><code>Name</code>: Filter by protection instance name.</li><li><code>ProtectionId</code>: Filter by protection instance ID.</li><li><code>ProtectionLevel</code>: Filter by protection instance level. Valid values: <ul><li><code>advanced</code>: Advanced protection.</li><li><code>ultimate</code>: Ultimate protection.</li></ul></li><li><code>Status</code>: Filter by protection instance status. Valid values: <ul><li><code>protecting</code>: Protecting.</li><li><code>processing</code>: Changing.</li><li><code>disabling</code>: Isolating or deleting.</li><li><code>disabled</code>: Isolated.</li></ul></li><li><code>TagKey</code>: Filter by tag key.</li><li><code>TagValue</code>: Filter by tag value.</li></ul><p>Filter field names supported for fuzzy query include <code>Name</code>, <code>ProtectionId</code>, <code>ProtectionLevel</code>, <code>Status</code>, <code>TagKey</code>, and <code>TagValue</code>.</p></p>
    */
    @SerializedName("Filters")
    @Expose
    private ProtectionFilter [] Filters;

    /**
    * <p>Pagination query offset. Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Maximum number of results per page for pagination query. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protection instances that the current account has permission to access are returned.</p><p>Supported filter fields:</p><ul><li><code>Name</code>: Filter by protection instance name.</li><li><code>ProtectionId</code>: Filter by protection instance ID.</li><li><code>ProtectionLevel</code>: Filter by protection instance level. Valid values: <ul><li><code>advanced</code>: Advanced protection.</li><li><code>ultimate</code>: Ultimate protection.</li></ul></li><li><code>Status</code>: Filter by protection instance status. Valid values: <ul><li><code>protecting</code>: Protecting.</li><li><code>processing</code>: Changing.</li><li><code>disabling</code>: Isolating or deleting.</li><li><code>disabled</code>: Isolated.</li></ul></li><li><code>TagKey</code>: Filter by tag key.</li><li><code>TagValue</code>: Filter by tag value.</li></ul><p>Filter field names supported for fuzzy query include <code>Name</code>, <code>ProtectionId</code>, <code>ProtectionLevel</code>, <code>Status</code>, <code>TagKey</code>, and <code>TagValue</code>.</p></p> 
     * @return Filters <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protection instances that the current account has permission to access are returned.</p><p>Supported filter fields:</p><ul><li><code>Name</code>: Filter by protection instance name.</li><li><code>ProtectionId</code>: Filter by protection instance ID.</li><li><code>ProtectionLevel</code>: Filter by protection instance level. Valid values: <ul><li><code>advanced</code>: Advanced protection.</li><li><code>ultimate</code>: Ultimate protection.</li></ul></li><li><code>Status</code>: Filter by protection instance status. Valid values: <ul><li><code>protecting</code>: Protecting.</li><li><code>processing</code>: Changing.</li><li><code>disabling</code>: Isolating or deleting.</li><li><code>disabled</code>: Isolated.</li></ul></li><li><code>TagKey</code>: Filter by tag key.</li><li><code>TagValue</code>: Filter by tag value.</li></ul><p>Filter field names supported for fuzzy query include <code>Name</code>, <code>ProtectionId</code>, <code>ProtectionLevel</code>, <code>Status</code>, <code>TagKey</code>, and <code>TagValue</code>.</p></p>
     */
    public ProtectionFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protection instances that the current account has permission to access are returned.</p><p>Supported filter fields:</p><ul><li><code>Name</code>: Filter by protection instance name.</li><li><code>ProtectionId</code>: Filter by protection instance ID.</li><li><code>ProtectionLevel</code>: Filter by protection instance level. Valid values: <ul><li><code>advanced</code>: Advanced protection.</li><li><code>ultimate</code>: Ultimate protection.</li></ul></li><li><code>Status</code>: Filter by protection instance status. Valid values: <ul><li><code>protecting</code>: Protecting.</li><li><code>processing</code>: Changing.</li><li><code>disabling</code>: Isolating or deleting.</li><li><code>disabled</code>: Isolated.</li></ul></li><li><code>TagKey</code>: Filter by tag key.</li><li><code>TagValue</code>: Filter by tag value.</li></ul><p>Filter field names supported for fuzzy query include <code>Name</code>, <code>ProtectionId</code>, <code>ProtectionLevel</code>, <code>Status</code>, <code>TagKey</code>, and <code>TagValue</code>.</p></p>
     * @param Filters <p>Filter conditions.<p>The maximum number of elements in the <code>Filters</code> array is 20. If this parameter is not specified, all protection instances that the current account has permission to access are returned.</p><p>Supported filter fields:</p><ul><li><code>Name</code>: Filter by protection instance name.</li><li><code>ProtectionId</code>: Filter by protection instance ID.</li><li><code>ProtectionLevel</code>: Filter by protection instance level. Valid values: <ul><li><code>advanced</code>: Advanced protection.</li><li><code>ultimate</code>: Ultimate protection.</li></ul></li><li><code>Status</code>: Filter by protection instance status. Valid values: <ul><li><code>protecting</code>: Protecting.</li><li><code>processing</code>: Changing.</li><li><code>disabling</code>: Isolating or deleting.</li><li><code>disabled</code>: Isolated.</li></ul></li><li><code>TagKey</code>: Filter by tag key.</li><li><code>TagValue</code>: Filter by tag value.</li></ul><p>Filter field names supported for fuzzy query include <code>Name</code>, <code>ProtectionId</code>, <code>ProtectionLevel</code>, <code>Status</code>, <code>TagKey</code>, and <code>TagValue</code>.</p></p>
     */
    public void setFilters(ProtectionFilter [] Filters) {
        this.Filters = Filters;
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
     * Get <p>Maximum number of results per page for pagination query. Default value: 20. Maximum value: 100.</p> 
     * @return Limit <p>Maximum number of results per page for pagination query. Default value: 20. Maximum value: 100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of results per page for pagination query. Default value: 20. Maximum value: 100.</p>
     * @param Limit <p>Maximum number of results per page for pagination query. Default value: 20. Maximum value: 100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeProtectionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeProtectionsRequest(DescribeProtectionsRequest source) {
        if (source.Filters != null) {
            this.Filters = new ProtectionFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new ProtectionFilter(source.Filters[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

