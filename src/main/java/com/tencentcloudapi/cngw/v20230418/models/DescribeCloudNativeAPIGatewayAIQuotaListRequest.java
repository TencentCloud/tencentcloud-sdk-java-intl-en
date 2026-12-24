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

public class DescribeCloudNativeAPIGatewayAIQuotaListRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Number of items per page.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Start position.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>When ResourceType=User, a case-sensitive literal substring match is performed by user ID, with a maximum length of 128 bytes. Only rules for the specified user are matched. An empty string does not filter. For other principals, the original keyword search is used, with a maximum length of 60 characters.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>Filter conditions.</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>Quota alert level.</p><p>Enumeration values:</p><ul><li>Normal: Normal</li><li>Warning: Warning</li><li>NearLimit: Near limit</li><li>Exceeded: Limit exceeded</li></ul>
    */
    @SerializedName("AlarmLevels")
    @Expose
    private String [] AlarmLevels;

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
     * Get <p>Number of items per page.</p> 
     * @return Limit <p>Number of items per page.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of items per page.</p>
     * @param Limit <p>Number of items per page.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Start position.</p> 
     * @return Offset <p>Start position.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Start position.</p>
     * @param Offset <p>Start position.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>When ResourceType=User, a case-sensitive literal substring match is performed by user ID, with a maximum length of 128 bytes. Only rules for the specified user are matched. An empty string does not filter. For other principals, the original keyword search is used, with a maximum length of 60 characters.</p> 
     * @return Keyword <p>When ResourceType=User, a case-sensitive literal substring match is performed by user ID, with a maximum length of 128 bytes. Only rules for the specified user are matched. An empty string does not filter. For other principals, the original keyword search is used, with a maximum length of 60 characters.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>When ResourceType=User, a case-sensitive literal substring match is performed by user ID, with a maximum length of 128 bytes. Only rules for the specified user are matched. An empty string does not filter. For other principals, the original keyword search is used, with a maximum length of 60 characters.</p>
     * @param Keyword <p>When ResourceType=User, a case-sensitive literal substring match is performed by user ID, with a maximum length of 128 bytes. Only rules for the specified user are matched. An empty string does not filter. For other principals, the original keyword search is used, with a maximum length of 60 characters.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>Filter conditions.</p> 
     * @return Filters <p>Filter conditions.</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter conditions.</p>
     * @param Filters <p>Filter conditions.</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Quota alert level.</p><p>Enumeration values:</p><ul><li>Normal: Normal</li><li>Warning: Warning</li><li>NearLimit: Near limit</li><li>Exceeded: Limit exceeded</li></ul> 
     * @return AlarmLevels <p>Quota alert level.</p><p>Enumeration values:</p><ul><li>Normal: Normal</li><li>Warning: Warning</li><li>NearLimit: Near limit</li><li>Exceeded: Limit exceeded</li></ul>
     */
    public String [] getAlarmLevels() {
        return this.AlarmLevels;
    }

    /**
     * Set <p>Quota alert level.</p><p>Enumeration values:</p><ul><li>Normal: Normal</li><li>Warning: Warning</li><li>NearLimit: Near limit</li><li>Exceeded: Limit exceeded</li></ul>
     * @param AlarmLevels <p>Quota alert level.</p><p>Enumeration values:</p><ul><li>Normal: Normal</li><li>Warning: Warning</li><li>NearLimit: Near limit</li><li>Exceeded: Limit exceeded</li></ul>
     */
    public void setAlarmLevels(String [] AlarmLevels) {
        this.AlarmLevels = AlarmLevels;
    }

    public DescribeCloudNativeAPIGatewayAIQuotaListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewayAIQuotaListRequest(DescribeCloudNativeAPIGatewayAIQuotaListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.AlarmLevels != null) {
            this.AlarmLevels = new String[source.AlarmLevels.length];
            for (int i = 0; i < source.AlarmLevels.length; i++) {
                this.AlarmLevels[i] = new String(source.AlarmLevels[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamArraySimple(map, prefix + "AlarmLevels.", this.AlarmLevels);

    }
}

