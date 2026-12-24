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

public class DescribeCloudNativeAPIGatewayMCPToolListRequest extends AbstractModel {

    /**
    * <p>Instance id.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>MCP service id.</p>
    */
    @SerializedName("ServerId")
    @Expose
    private String ServerId;

    /**
    * <p>Number of items.</p><p>Value range: [1, 100].</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Start position.</p><p>Value range: [1, 100000].</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Filters Tool types. If not specified, no filtering is performed.</p><p>Enumeration values:</p><ul><li>DB: Database table mapping</li><li>HTTP: Others</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
     * Get <p>Instance id.</p> 
     * @return GatewayId <p>Instance id.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Instance id.</p>
     * @param GatewayId <p>Instance id.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>MCP service id.</p> 
     * @return ServerId <p>MCP service id.</p>
     */
    public String getServerId() {
        return this.ServerId;
    }

    /**
     * Set <p>MCP service id.</p>
     * @param ServerId <p>MCP service id.</p>
     */
    public void setServerId(String ServerId) {
        this.ServerId = ServerId;
    }

    /**
     * Get <p>Number of items.</p><p>Value range: [1, 100].</p> 
     * @return Limit <p>Number of items.</p><p>Value range: [1, 100].</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of items.</p><p>Value range: [1, 100].</p>
     * @param Limit <p>Number of items.</p><p>Value range: [1, 100].</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Start position.</p><p>Value range: [1, 100000].</p> 
     * @return Offset <p>Start position.</p><p>Value range: [1, 100000].</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Start position.</p><p>Value range: [1, 100000].</p>
     * @param Offset <p>Start position.</p><p>Value range: [1, 100000].</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Filters Tool types. If not specified, no filtering is performed.</p><p>Enumeration values:</p><ul><li>DB: Database table mapping</li><li>HTTP: Others</li></ul> 
     * @return Type <p>Filters Tool types. If not specified, no filtering is performed.</p><p>Enumeration values:</p><ul><li>DB: Database table mapping</li><li>HTTP: Others</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Filters Tool types. If not specified, no filtering is performed.</p><p>Enumeration values:</p><ul><li>DB: Database table mapping</li><li>HTTP: Others</li></ul>
     * @param Type <p>Filters Tool types. If not specified, no filtering is performed.</p><p>Enumeration values:</p><ul><li>DB: Database table mapping</li><li>HTTP: Others</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    public DescribeCloudNativeAPIGatewayMCPToolListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewayMCPToolListRequest(DescribeCloudNativeAPIGatewayMCPToolListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ServerId != null) {
            this.ServerId = new String(source.ServerId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ServerId", this.ServerId);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

