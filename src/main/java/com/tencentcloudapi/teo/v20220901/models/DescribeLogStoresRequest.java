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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeLogStoresRequest extends AbstractModel {

    /**
    * <p>List of zone IDs. You can pass in up to 100 zone IDs. To query data of all zones under the Tencent Cloud root account, use <code>["*"]</code> instead. To query account-level data, you must have permissions for all zone resources of this API.</p>
    */
    @SerializedName("ZoneIds")
    @Expose
    private String [] ZoneIds;

    /**
    * <p>Filter criteria. The maximum number of Filters.Values is 20. The detailed filter criteria are as follows:</p><ul><li>log-store-id: filters by log store ID;</li><li>area: filters by data area. Valid values: <ol>mainland: Chinese mainland;</ol><ol>overseas: global (excluding the Chinese mainland);</ol></li><li>log-type: filters by log type. Valid values: <ol>l7-access-logs: L7 access logs;</ol><ol>web-attack: managed rule logs.</ol></li></ul><p></p>
    */
    @SerializedName("Filters")
    @Expose
    private AdvancedFilter [] Filters;

    /**
    * <p>Number limit of paginated query. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Offset of paginated query. Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
     * Get <p>List of zone IDs. You can pass in up to 100 zone IDs. To query data of all zones under the Tencent Cloud root account, use <code>["*"]</code> instead. To query account-level data, you must have permissions for all zone resources of this API.</p> 
     * @return ZoneIds <p>List of zone IDs. You can pass in up to 100 zone IDs. To query data of all zones under the Tencent Cloud root account, use <code>["*"]</code> instead. To query account-level data, you must have permissions for all zone resources of this API.</p>
     */
    public String [] getZoneIds() {
        return this.ZoneIds;
    }

    /**
     * Set <p>List of zone IDs. You can pass in up to 100 zone IDs. To query data of all zones under the Tencent Cloud root account, use <code>["*"]</code> instead. To query account-level data, you must have permissions for all zone resources of this API.</p>
     * @param ZoneIds <p>List of zone IDs. You can pass in up to 100 zone IDs. To query data of all zones under the Tencent Cloud root account, use <code>["*"]</code> instead. To query account-level data, you must have permissions for all zone resources of this API.</p>
     */
    public void setZoneIds(String [] ZoneIds) {
        this.ZoneIds = ZoneIds;
    }

    /**
     * Get <p>Filter criteria. The maximum number of Filters.Values is 20. The detailed filter criteria are as follows:</p><ul><li>log-store-id: filters by log store ID;</li><li>area: filters by data area. Valid values: <ol>mainland: Chinese mainland;</ol><ol>overseas: global (excluding the Chinese mainland);</ol></li><li>log-type: filters by log type. Valid values: <ol>l7-access-logs: L7 access logs;</ol><ol>web-attack: managed rule logs.</ol></li></ul><p></p> 
     * @return Filters <p>Filter criteria. The maximum number of Filters.Values is 20. The detailed filter criteria are as follows:</p><ul><li>log-store-id: filters by log store ID;</li><li>area: filters by data area. Valid values: <ol>mainland: Chinese mainland;</ol><ol>overseas: global (excluding the Chinese mainland);</ol></li><li>log-type: filters by log type. Valid values: <ol>l7-access-logs: L7 access logs;</ol><ol>web-attack: managed rule logs.</ol></li></ul><p></p>
     */
    public AdvancedFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter criteria. The maximum number of Filters.Values is 20. The detailed filter criteria are as follows:</p><ul><li>log-store-id: filters by log store ID;</li><li>area: filters by data area. Valid values: <ol>mainland: Chinese mainland;</ol><ol>overseas: global (excluding the Chinese mainland);</ol></li><li>log-type: filters by log type. Valid values: <ol>l7-access-logs: L7 access logs;</ol><ol>web-attack: managed rule logs.</ol></li></ul><p></p>
     * @param Filters <p>Filter criteria. The maximum number of Filters.Values is 20. The detailed filter criteria are as follows:</p><ul><li>log-store-id: filters by log store ID;</li><li>area: filters by data area. Valid values: <ol>mainland: Chinese mainland;</ol><ol>overseas: global (excluding the Chinese mainland);</ol></li><li>log-type: filters by log type. Valid values: <ol>l7-access-logs: L7 access logs;</ol><ol>web-attack: managed rule logs.</ol></li></ul><p></p>
     */
    public void setFilters(AdvancedFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Number limit of paginated query. Default value: 20. Maximum value: 100.</p> 
     * @return Limit <p>Number limit of paginated query. Default value: 20. Maximum value: 100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number limit of paginated query. Default value: 20. Maximum value: 100.</p>
     * @param Limit <p>Number limit of paginated query. Default value: 20. Maximum value: 100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Offset of paginated query. Default value: 0.</p> 
     * @return Offset <p>Offset of paginated query. Default value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Offset of paginated query. Default value: 0.</p>
     * @param Offset <p>Offset of paginated query. Default value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeLogStoresRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLogStoresRequest(DescribeLogStoresRequest source) {
        if (source.ZoneIds != null) {
            this.ZoneIds = new String[source.ZoneIds.length];
            for (int i = 0; i < source.ZoneIds.length; i++) {
                this.ZoneIds[i] = new String(source.ZoneIds[i]);
            }
        }
        if (source.Filters != null) {
            this.Filters = new AdvancedFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new AdvancedFilter(source.Filters[i]);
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
        this.setParamArraySimple(map, prefix + "ZoneIds.", this.ZoneIds);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

