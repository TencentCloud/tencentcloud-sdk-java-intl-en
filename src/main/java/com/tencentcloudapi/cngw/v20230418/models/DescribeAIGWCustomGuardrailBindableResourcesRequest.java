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

public class DescribeAIGWCustomGuardrailBindableResourcesRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Resource type: model_api, mcp_server, or agent_api.</p>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Current policy ID, used to exclude its own occupation.</p>
    */
    @SerializedName("PolicyId")
    @Expose
    private String PolicyId;

    /**
    * <p>Fuzzy search by resource name or path.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>Pagination offset. Minimum value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Number of items per page. Value range: 1–100. Default value: 20.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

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
     * Get <p>Resource type: model_api, mcp_server, or agent_api.</p> 
     * @return ResourceType <p>Resource type: model_api, mcp_server, or agent_api.</p>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type: model_api, mcp_server, or agent_api.</p>
     * @param ResourceType <p>Resource type: model_api, mcp_server, or agent_api.</p>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Current policy ID, used to exclude its own occupation.</p> 
     * @return PolicyId <p>Current policy ID, used to exclude its own occupation.</p>
     */
    public String getPolicyId() {
        return this.PolicyId;
    }

    /**
     * Set <p>Current policy ID, used to exclude its own occupation.</p>
     * @param PolicyId <p>Current policy ID, used to exclude its own occupation.</p>
     */
    public void setPolicyId(String PolicyId) {
        this.PolicyId = PolicyId;
    }

    /**
     * Get <p>Fuzzy search by resource name or path.</p> 
     * @return Keyword <p>Fuzzy search by resource name or path.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Fuzzy search by resource name or path.</p>
     * @param Keyword <p>Fuzzy search by resource name or path.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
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

    /**
     * Get <p>Number of items per page. Value range: 1–100. Default value: 20.</p> 
     * @return Limit <p>Number of items per page. Value range: 1–100. Default value: 20.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of items per page. Value range: 1–100. Default value: 20.</p>
     * @param Limit <p>Number of items per page. Value range: 1–100. Default value: 20.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeAIGWCustomGuardrailBindableResourcesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWCustomGuardrailBindableResourcesRequest(DescribeAIGWCustomGuardrailBindableResourcesRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.PolicyId != null) {
            this.PolicyId = new String(source.PolicyId);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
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
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

