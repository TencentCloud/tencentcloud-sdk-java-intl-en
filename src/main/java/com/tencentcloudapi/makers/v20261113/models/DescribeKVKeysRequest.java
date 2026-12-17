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

public class DescribeKVKeysRequest extends AbstractModel {

    /**
    * <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p>
    */
    @SerializedName("NamespaceId")
    @Expose
    private String NamespaceId;

    /**
    * <p>Filter by key prefix. Omit this parameter to disable filtering. If provided, it must be 1–512 bytes of UTF-8 text, with spaces preserved. C0/C1 control characters (including DEL) and unpaired UTF-16 surrogates are not allowed.</p>
    */
    @SerializedName("Prefix")
    @Expose
    private String Prefix;

    /**
    * <p>Opaque pagination cursor. It must be 1–4096 bytes of UTF-8 text, and unpaired UTF-16 surrogates are not allowed. Omit this parameter for the first page. For subsequent pages, pass the non-empty NextCursor from the previous page as-is. Do not pass an empty string.</p>
    */
    @SerializedName("Cursor")
    @Expose
    private String Cursor;

    /**
    * <p>Maximum number of keys to return per page. If omitted, the default value is 20. Valid range: 1–1000.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p> 
     * @return ZoneId <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p>
     * @param ZoneId <p>Site ID. It must be explicitly specified and contain at least one non-whitespace character.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p> 
     * @return NamespaceId <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p>
     */
    public String getNamespaceId() {
        return this.NamespaceId;
    }

    /**
     * Set <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p>
     * @param NamespaceId <p>ID of the KV namespace under the site. It must contain at least one non-whitespace character.</p>
     */
    public void setNamespaceId(String NamespaceId) {
        this.NamespaceId = NamespaceId;
    }

    /**
     * Get <p>Filter by key prefix. Omit this parameter to disable filtering. If provided, it must be 1–512 bytes of UTF-8 text, with spaces preserved. C0/C1 control characters (including DEL) and unpaired UTF-16 surrogates are not allowed.</p> 
     * @return Prefix <p>Filter by key prefix. Omit this parameter to disable filtering. If provided, it must be 1–512 bytes of UTF-8 text, with spaces preserved. C0/C1 control characters (including DEL) and unpaired UTF-16 surrogates are not allowed.</p>
     */
    public String getPrefix() {
        return this.Prefix;
    }

    /**
     * Set <p>Filter by key prefix. Omit this parameter to disable filtering. If provided, it must be 1–512 bytes of UTF-8 text, with spaces preserved. C0/C1 control characters (including DEL) and unpaired UTF-16 surrogates are not allowed.</p>
     * @param Prefix <p>Filter by key prefix. Omit this parameter to disable filtering. If provided, it must be 1–512 bytes of UTF-8 text, with spaces preserved. C0/C1 control characters (including DEL) and unpaired UTF-16 surrogates are not allowed.</p>
     */
    public void setPrefix(String Prefix) {
        this.Prefix = Prefix;
    }

    /**
     * Get <p>Opaque pagination cursor. It must be 1–4096 bytes of UTF-8 text, and unpaired UTF-16 surrogates are not allowed. Omit this parameter for the first page. For subsequent pages, pass the non-empty NextCursor from the previous page as-is. Do not pass an empty string.</p> 
     * @return Cursor <p>Opaque pagination cursor. It must be 1–4096 bytes of UTF-8 text, and unpaired UTF-16 surrogates are not allowed. Omit this parameter for the first page. For subsequent pages, pass the non-empty NextCursor from the previous page as-is. Do not pass an empty string.</p>
     */
    public String getCursor() {
        return this.Cursor;
    }

    /**
     * Set <p>Opaque pagination cursor. It must be 1–4096 bytes of UTF-8 text, and unpaired UTF-16 surrogates are not allowed. Omit this parameter for the first page. For subsequent pages, pass the non-empty NextCursor from the previous page as-is. Do not pass an empty string.</p>
     * @param Cursor <p>Opaque pagination cursor. It must be 1–4096 bytes of UTF-8 text, and unpaired UTF-16 surrogates are not allowed. Omit this parameter for the first page. For subsequent pages, pass the non-empty NextCursor from the previous page as-is. Do not pass an empty string.</p>
     */
    public void setCursor(String Cursor) {
        this.Cursor = Cursor;
    }

    /**
     * Get <p>Maximum number of keys to return per page. If omitted, the default value is 20. Valid range: 1–1000.</p> 
     * @return Limit <p>Maximum number of keys to return per page. If omitted, the default value is 20. Valid range: 1–1000.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of keys to return per page. If omitted, the default value is 20. Valid range: 1–1000.</p>
     * @param Limit <p>Maximum number of keys to return per page. If omitted, the default value is 20. Valid range: 1–1000.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeKVKeysRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeKVKeysRequest(DescribeKVKeysRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.NamespaceId != null) {
            this.NamespaceId = new String(source.NamespaceId);
        }
        if (source.Prefix != null) {
            this.Prefix = new String(source.Prefix);
        }
        if (source.Cursor != null) {
            this.Cursor = new String(source.Cursor);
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
        this.setParamSimple(map, prefix + "Prefix", this.Prefix);
        this.setParamSimple(map, prefix + "Cursor", this.Cursor);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

