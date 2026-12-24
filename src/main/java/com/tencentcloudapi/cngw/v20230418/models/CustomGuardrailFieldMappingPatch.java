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

public class CustomGuardrailFieldMappingPatch extends AbstractModel {

    /**
    * <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. Dot-separated object path of the matched field, for example, decision or result.blocked. Array indexes, JSONPath, and wildcards are not supported.</p>
    */
    @SerializedName("HitFieldPath")
    @Expose
    private String HitFieldPath;

    /**
    * <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. The API type is string. You can enter a JSON string, number, or boolean scalar text. Non-empty plain text such as block is also accepted and normalized to a JSON string. Example: block or "block" matches a string, true matches a boolean, and 0 matches a number. null, objects, arrays, and blank text are not supported. Different types are not considered as normal misses.</p>
    */
    @SerializedName("HitValue")
    @Expose
    private String HitValue;

    /**
    * <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when BlockMessageMode=response, for example, message or result.message. The read result must be a string of 1 to 512 characters. Otherwise, the fallback text is used.</p>
    */
    @SerializedName("MessageFieldPath")
    @Expose
    private String MessageFieldPath;

    /**
    * <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when RewriteEnabled=true, for example, content.body. Only the output is read for moderation. If the field exists, replace takes priority regardless of whether the matched value is equal. The JSON replacement value must be complete business JSON. For SSE, it must be a complete event text ending with a blank line, replacing the current unsent event_batch, not the entire stream or a TCP chunk. Input is not replaced.</p>
    */
    @SerializedName("RewriteFieldPath")
    @Expose
    private String RewriteFieldPath;

    /**
     * Get <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. Dot-separated object path of the matched field, for example, decision or result.blocked. Array indexes, JSONPath, and wildcards are not supported.</p> 
     * @return HitFieldPath <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. Dot-separated object path of the matched field, for example, decision or result.blocked. Array indexes, JSONPath, and wildcards are not supported.</p>
     */
    public String getHitFieldPath() {
        return this.HitFieldPath;
    }

    /**
     * Set <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. Dot-separated object path of the matched field, for example, decision or result.blocked. Array indexes, JSONPath, and wildcards are not supported.</p>
     * @param HitFieldPath <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. Dot-separated object path of the matched field, for example, decision or result.blocked. Array indexes, JSONPath, and wildcards are not supported.</p>
     */
    public void setHitFieldPath(String HitFieldPath) {
        this.HitFieldPath = HitFieldPath;
    }

    /**
     * Get <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. The API type is string. You can enter a JSON string, number, or boolean scalar text. Non-empty plain text such as block is also accepted and normalized to a JSON string. Example: block or "block" matches a string, true matches a boolean, and 0 matches a number. null, objects, arrays, and blank text are not supported. Different types are not considered as normal misses.</p> 
     * @return HitValue <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. The API type is string. You can enter a JSON string, number, or boolean scalar text. Non-empty plain text such as block is also accepted and normalized to a JSON string. Example: block or "block" matches a string, true matches a boolean, and 0 matches a number. null, objects, arrays, and blank text are not supported. Different types are not considered as normal misses.</p>
     */
    public String getHitValue() {
        return this.HitValue;
    }

    /**
     * Set <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. The API type is string. You can enter a JSON string, number, or boolean scalar text. Non-empty plain text such as block is also accepted and normalized to a JSON string. Example: block or "block" matches a string, true matches a boolean, and 0 matches a number. null, objects, arrays, and blank text are not supported. Different types are not considered as normal misses.</p>
     * @param HitValue <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required. The API type is string. You can enter a JSON string, number, or boolean scalar text. Non-empty plain text such as block is also accepted and normalized to a JSON string. Example: block or "block" matches a string, true matches a boolean, and 0 matches a number. null, objects, arrays, and blank text are not supported. Different types are not considered as normal misses.</p>
     */
    public void setHitValue(String HitValue) {
        this.HitValue = HitValue;
    }

    /**
     * Get <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when BlockMessageMode=response, for example, message or result.message. The read result must be a string of 1 to 512 characters. Otherwise, the fallback text is used.</p> 
     * @return MessageFieldPath <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when BlockMessageMode=response, for example, message or result.message. The read result must be a string of 1 to 512 characters. Otherwise, the fallback text is used.</p>
     */
    public String getMessageFieldPath() {
        return this.MessageFieldPath;
    }

    /**
     * Set <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when BlockMessageMode=response, for example, message or result.message. The read result must be a string of 1 to 512 characters. Otherwise, the fallback text is used.</p>
     * @param MessageFieldPath <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when BlockMessageMode=response, for example, message or result.message. The read result must be a string of 1 to 512 characters. Otherwise, the fallback text is used.</p>
     */
    public void setMessageFieldPath(String MessageFieldPath) {
        this.MessageFieldPath = MessageFieldPath;
    }

    /**
     * Get <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when RewriteEnabled=true, for example, content.body. Only the output is read for moderation. If the field exists, replace takes priority regardless of whether the matched value is equal. The JSON replacement value must be complete business JSON. For SSE, it must be a complete event text ending with a blank line, replacing the current unsent event_batch, not the entire stream or a TCP chunk. Input is not replaced.</p> 
     * @return RewriteFieldPath <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when RewriteEnabled=true, for example, content.body. Only the output is read for moderation. If the field exists, replace takes priority regardless of whether the matched value is equal. The JSON replacement value must be complete business JSON. For SSE, it must be a complete event text ending with a blank line, replacing the current unsent event_batch, not the entire stream or a TCP chunk. Input is not replaced.</p>
     */
    public String getRewriteFieldPath() {
        return this.RewriteFieldPath;
    }

    /**
     * Set <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when RewriteEnabled=true, for example, content.body. Only the output is read for moderation. If the field exists, replace takes priority regardless of whether the matched value is equal. The JSON replacement value must be complete business JSON. For SSE, it must be a complete event text ending with a blank line, replacing the current unsent event_batch, not the entire stream or a TCP chunk. Input is not replaced.</p>
     * @param RewriteFieldPath <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when RewriteEnabled=true, for example, content.body. Only the output is read for moderation. If the field exists, replace takes priority regardless of whether the matched value is equal. The JSON replacement value must be complete business JSON. For SSE, it must be a complete event text ending with a blank line, replacing the current unsent event_batch, not the entire stream or a TCP chunk. Input is not replaced.</p>
     */
    public void setRewriteFieldPath(String RewriteFieldPath) {
        this.RewriteFieldPath = RewriteFieldPath;
    }

    public CustomGuardrailFieldMappingPatch() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailFieldMappingPatch(CustomGuardrailFieldMappingPatch source) {
        if (source.HitFieldPath != null) {
            this.HitFieldPath = new String(source.HitFieldPath);
        }
        if (source.HitValue != null) {
            this.HitValue = new String(source.HitValue);
        }
        if (source.MessageFieldPath != null) {
            this.MessageFieldPath = new String(source.MessageFieldPath);
        }
        if (source.RewriteFieldPath != null) {
            this.RewriteFieldPath = new String(source.RewriteFieldPath);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "HitFieldPath", this.HitFieldPath);
        this.setParamSimple(map, prefix + "HitValue", this.HitValue);
        this.setParamSimple(map, prefix + "MessageFieldPath", this.MessageFieldPath);
        this.setParamSimple(map, prefix + "RewriteFieldPath", this.RewriteFieldPath);

    }
}

