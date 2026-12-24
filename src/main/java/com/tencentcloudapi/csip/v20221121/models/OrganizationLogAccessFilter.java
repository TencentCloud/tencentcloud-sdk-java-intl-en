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

public class OrganizationLogAccessFilter extends AbstractModel {

    /**
    * <p>Filter conditions. Unrecognized fields are ignored.</p>
    */
    @SerializedName("Filters")
    @Expose
    private OrganizationLogAccessFilterItem [] Filters;

    /**
    * <p>Offset. If not specified, the value is 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Number of returned results. If not specified or set to 0, 100 results are returned.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>Filter conditions. Unrecognized fields are ignored.</p> 
     * @return Filters <p>Filter conditions. Unrecognized fields are ignored.</p>
     */
    public OrganizationLogAccessFilterItem [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter conditions. Unrecognized fields are ignored.</p>
     * @param Filters <p>Filter conditions. Unrecognized fields are ignored.</p>
     */
    public void setFilters(OrganizationLogAccessFilterItem [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Offset. If not specified, the value is 0.</p> 
     * @return Offset <p>Offset. If not specified, the value is 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Offset. If not specified, the value is 0.</p>
     * @param Offset <p>Offset. If not specified, the value is 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Number of returned results. If not specified or set to 0, 100 results are returned.</p> 
     * @return Limit <p>Number of returned results. If not specified or set to 0, 100 results are returned.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of returned results. If not specified or set to 0, 100 results are returned.</p>
     * @param Limit <p>Number of returned results. If not specified or set to 0, 100 results are returned.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public OrganizationLogAccessFilter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OrganizationLogAccessFilter(OrganizationLogAccessFilter source) {
        if (source.Filters != null) {
            this.Filters = new OrganizationLogAccessFilterItem[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new OrganizationLogAccessFilterItem(source.Filters[i]);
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

