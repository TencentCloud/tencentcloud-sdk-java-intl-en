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

public class PutKVRecordRequest extends AbstractModel {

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
    * <p>UTF-8 text, 1–512 bytes. Spaces are preserved. C0/C1 control characters (including DEL) or unpaired UTF-16 surrogates are not allowed.</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>Non-empty UTF-8 text, 1–1048576 bytes (1 MiB). Unpaired UTF-16 surrogates are not allowed. Submit the text directly without Base64 encoding.</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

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
     * Get <p>UTF-8 text, 1–512 bytes. Spaces are preserved. C0/C1 control characters (including DEL) or unpaired UTF-16 surrogates are not allowed.</p> 
     * @return Key <p>UTF-8 text, 1–512 bytes. Spaces are preserved. C0/C1 control characters (including DEL) or unpaired UTF-16 surrogates are not allowed.</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>UTF-8 text, 1–512 bytes. Spaces are preserved. C0/C1 control characters (including DEL) or unpaired UTF-16 surrogates are not allowed.</p>
     * @param Key <p>UTF-8 text, 1–512 bytes. Spaces are preserved. C0/C1 control characters (including DEL) or unpaired UTF-16 surrogates are not allowed.</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>Non-empty UTF-8 text, 1–1048576 bytes (1 MiB). Unpaired UTF-16 surrogates are not allowed. Submit the text directly without Base64 encoding.</p> 
     * @return Value <p>Non-empty UTF-8 text, 1–1048576 bytes (1 MiB). Unpaired UTF-16 surrogates are not allowed. Submit the text directly without Base64 encoding.</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>Non-empty UTF-8 text, 1–1048576 bytes (1 MiB). Unpaired UTF-16 surrogates are not allowed. Submit the text directly without Base64 encoding.</p>
     * @param Value <p>Non-empty UTF-8 text, 1–1048576 bytes (1 MiB). Unpaired UTF-16 surrogates are not allowed. Submit the text directly without Base64 encoding.</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    public PutKVRecordRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PutKVRecordRequest(PutKVRecordRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.NamespaceId != null) {
            this.NamespaceId = new String(source.NamespaceId);
        }
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "NamespaceId", this.NamespaceId);
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Value", this.Value);

    }
}

