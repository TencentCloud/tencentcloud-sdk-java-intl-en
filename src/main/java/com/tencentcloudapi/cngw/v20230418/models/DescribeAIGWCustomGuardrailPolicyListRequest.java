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

public class DescribeAIGWCustomGuardrailPolicyListRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Number of items per page. Value range: 1–100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Fuzzy search by policy name or description.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>Policy filter conditions.</p>
    */
    @SerializedName("Filters")
    @Expose
    private CustomGuardrailPolicyFilter [] Filters;

    /**
    * <p>Pagination offset. Minimum value: 0.</p>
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
     * Get <p>Number of items per page. Value range: 1–100.</p> 
     * @return Limit <p>Number of items per page. Value range: 1–100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of items per page. Value range: 1–100.</p>
     * @param Limit <p>Number of items per page. Value range: 1–100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Fuzzy search by policy name or description.</p> 
     * @return Keyword <p>Fuzzy search by policy name or description.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Fuzzy search by policy name or description.</p>
     * @param Keyword <p>Fuzzy search by policy name or description.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>Policy filter conditions.</p> 
     * @return Filters <p>Policy filter conditions.</p>
     */
    public CustomGuardrailPolicyFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Policy filter conditions.</p>
     * @param Filters <p>Policy filter conditions.</p>
     */
    public void setFilters(CustomGuardrailPolicyFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Pagination offset. Minimum value: 0.</p> 
     * @return Offset <p>Pagination offset. Minimum value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Pagination offset. Minimum value: 0.</p>
     * @param Offset <p>Pagination offset. Minimum value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeAIGWCustomGuardrailPolicyListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWCustomGuardrailPolicyListRequest(DescribeAIGWCustomGuardrailPolicyListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.Filters != null) {
            this.Filters = new CustomGuardrailPolicyFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new CustomGuardrailPolicyFilter(source.Filters[i]);
            }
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
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

