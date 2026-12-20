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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeModelEndpointListRequest extends AbstractModel {

    /**
    * <p>Offset, starts from 0. Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Number of results per page. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Filter criteria list. Supported filter fields: Status (status, parameter value ACTIVE/INACTIVE), ChargeType (billing mode, parameter value FREE/TOKEN), RequestSource (create source, parameter value MC/GW), ModelName (model name), ModelId (model ID), PaymentEnabled (whether postpaid mode is enabled, parameter value true/false).</p>
    */
    @SerializedName("Filters")
    @Expose
    private RequestFilter [] Filters;

    /**
    * <p>List of sorting conditions. Supported sorting fields: CreatedTime, UpdatedTime. The default sorting rule is used when not specified.</p>
    */
    @SerializedName("Sorts")
    @Expose
    private RequestSort [] Sorts;

    /**
     * Get <p>Offset, starts from 0. Default value: 0.</p> 
     * @return Offset <p>Offset, starts from 0. Default value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Offset, starts from 0. Default value: 0.</p>
     * @param Offset <p>Offset, starts from 0. Default value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Number of results per page. Default value: 20. Maximum value: 100.</p> 
     * @return Limit <p>Number of results per page. Default value: 20. Maximum value: 100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of results per page. Default value: 20. Maximum value: 100.</p>
     * @param Limit <p>Number of results per page. Default value: 20. Maximum value: 100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Filter criteria list. Supported filter fields: Status (status, parameter value ACTIVE/INACTIVE), ChargeType (billing mode, parameter value FREE/TOKEN), RequestSource (create source, parameter value MC/GW), ModelName (model name), ModelId (model ID), PaymentEnabled (whether postpaid mode is enabled, parameter value true/false).</p> 
     * @return Filters <p>Filter criteria list. Supported filter fields: Status (status, parameter value ACTIVE/INACTIVE), ChargeType (billing mode, parameter value FREE/TOKEN), RequestSource (create source, parameter value MC/GW), ModelName (model name), ModelId (model ID), PaymentEnabled (whether postpaid mode is enabled, parameter value true/false).</p>
     */
    public RequestFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter criteria list. Supported filter fields: Status (status, parameter value ACTIVE/INACTIVE), ChargeType (billing mode, parameter value FREE/TOKEN), RequestSource (create source, parameter value MC/GW), ModelName (model name), ModelId (model ID), PaymentEnabled (whether postpaid mode is enabled, parameter value true/false).</p>
     * @param Filters <p>Filter criteria list. Supported filter fields: Status (status, parameter value ACTIVE/INACTIVE), ChargeType (billing mode, parameter value FREE/TOKEN), RequestSource (create source, parameter value MC/GW), ModelName (model name), ModelId (model ID), PaymentEnabled (whether postpaid mode is enabled, parameter value true/false).</p>
     */
    public void setFilters(RequestFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>List of sorting conditions. Supported sorting fields: CreatedTime, UpdatedTime. The default sorting rule is used when not specified.</p> 
     * @return Sorts <p>List of sorting conditions. Supported sorting fields: CreatedTime, UpdatedTime. The default sorting rule is used when not specified.</p>
     */
    public RequestSort [] getSorts() {
        return this.Sorts;
    }

    /**
     * Set <p>List of sorting conditions. Supported sorting fields: CreatedTime, UpdatedTime. The default sorting rule is used when not specified.</p>
     * @param Sorts <p>List of sorting conditions. Supported sorting fields: CreatedTime, UpdatedTime. The default sorting rule is used when not specified.</p>
     */
    public void setSorts(RequestSort [] Sorts) {
        this.Sorts = Sorts;
    }

    public DescribeModelEndpointListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeModelEndpointListRequest(DescribeModelEndpointListRequest source) {
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Filters != null) {
            this.Filters = new RequestFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new RequestFilter(source.Filters[i]);
            }
        }
        if (source.Sorts != null) {
            this.Sorts = new RequestSort[source.Sorts.length];
            for (int i = 0; i < source.Sorts.length; i++) {
                this.Sorts[i] = new RequestSort(source.Sorts[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamArrayObj(map, prefix + "Sorts.", this.Sorts);

    }
}

