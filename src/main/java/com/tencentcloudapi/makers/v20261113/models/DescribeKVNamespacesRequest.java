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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeKVNamespacesRequest extends AbstractModel {

    /**
    * <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Exact filter for namespace ID. It must contain at least one non-whitespace character</p>
    */
    @SerializedName("NamespaceId")
    @Expose
    private String NamespaceId;

    /**
    * <p>Exact match filter by name. LIKE fuzzy match is not supported. It must contain 1–63 ASCII letters, digits, underscores, or hyphens</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Offset from which to start returning rows (starting from 0, not a page number). Only non-negative safe integers are accepted. Default: 0</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Maximum number of rows to return per page. The value must be an integer from 1 to 100. Default: 20</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character</p> 
     * @return ZoneId <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character</p>
     * @param ZoneId <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Exact filter for namespace ID. It must contain at least one non-whitespace character</p> 
     * @return NamespaceId <p>Exact filter for namespace ID. It must contain at least one non-whitespace character</p>
     */
    public String getNamespaceId() {
        return this.NamespaceId;
    }

    /**
     * Set <p>Exact filter for namespace ID. It must contain at least one non-whitespace character</p>
     * @param NamespaceId <p>Exact filter for namespace ID. It must contain at least one non-whitespace character</p>
     */
    public void setNamespaceId(String NamespaceId) {
        this.NamespaceId = NamespaceId;
    }

    /**
     * Get <p>Exact match filter by name. LIKE fuzzy match is not supported. It must contain 1–63 ASCII letters, digits, underscores, or hyphens</p> 
     * @return Name <p>Exact match filter by name. LIKE fuzzy match is not supported. It must contain 1–63 ASCII letters, digits, underscores, or hyphens</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Exact match filter by name. LIKE fuzzy match is not supported. It must contain 1–63 ASCII letters, digits, underscores, or hyphens</p>
     * @param Name <p>Exact match filter by name. LIKE fuzzy match is not supported. It must contain 1–63 ASCII letters, digits, underscores, or hyphens</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Offset from which to start returning rows (starting from 0, not a page number). Only non-negative safe integers are accepted. Default: 0</p> 
     * @return Offset <p>Offset from which to start returning rows (starting from 0, not a page number). Only non-negative safe integers are accepted. Default: 0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Offset from which to start returning rows (starting from 0, not a page number). Only non-negative safe integers are accepted. Default: 0</p>
     * @param Offset <p>Offset from which to start returning rows (starting from 0, not a page number). Only non-negative safe integers are accepted. Default: 0</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Maximum number of rows to return per page. The value must be an integer from 1 to 100. Default: 20</p> 
     * @return Limit <p>Maximum number of rows to return per page. The value must be an integer from 1 to 100. Default: 20</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of rows to return per page. The value must be an integer from 1 to 100. Default: 20</p>
     * @param Limit <p>Maximum number of rows to return per page. The value must be an integer from 1 to 100. Default: 20</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeKVNamespacesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeKVNamespacesRequest(DescribeKVNamespacesRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.NamespaceId != null) {
            this.NamespaceId = new String(source.NamespaceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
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
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "NamespaceId", this.NamespaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

