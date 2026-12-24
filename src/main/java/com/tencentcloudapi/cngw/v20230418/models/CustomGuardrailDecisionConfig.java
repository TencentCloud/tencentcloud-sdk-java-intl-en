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

public class CustomGuardrailDecisionConfig extends AbstractModel {

    /**
    * <p>Saved judgment mode. New configurations support only field_mapping. Existing policies may return standard_v2. Migration is not required for querying, deleting, or disabling. Migration is required before modifying the judgment configuration or re-enabling.</p>
    */
    @SerializedName("ContractMode")
    @Expose
    private String ContractMode;

    /**
    * <p>You must explicitly specify default or response. Default uses BlockMessage. response uses FieldMapping.MessageFieldPath to read the message. If the value is missing or invalid, the default text is used. When set to default, BlockMessage is required. When set to response, MessageFieldPath is required.</p>
    */
    @SerializedName("BlockMessageMode")
    @Expose
    private String BlockMessageMode;

    /**
    * <p>Default/fallback block message for this policy, up to 512 characters. If not configured or empty, the system default message selected based on the request language is used. It is not the replaced business response Body.</p>
    */
    @SerializedName("BlockMessage")
    @Expose
    private String BlockMessage;

    /**
    * <p>Whether to allow output content replacement. Defaults to false when omitted. When enabled and RewriteFieldPath is configured, if the field exists in the output moderation response, replace takes priority. It does not require HitFieldPath/HitValue to match, nor does it require the engine decision=replace. Only when the replacement field does not exist is the hit rule processed. Input is never replaced. observe only records and does not block or replace. An invalid replacement body is a moderation exception. For streaming, only the current unsent batch is replaced. Content that has already been sent cannot be withdrawn.</p>
    */
    @SerializedName("RewriteEnabled")
    @Expose
    private Boolean RewriteEnabled;

    /**
    * <p>Response field mapping required for custom mode. HitFieldPath and HitValue are required. When output replacement is enabled and the replacement field exists, replace takes priority. Otherwise, the hit field must exist and be a valid scalar of the same type. If the values are equal, block is applied. If they are not equal, allow is applied. A missing or invalid hit field is an invalid moderation response and cannot be treated as a safe pass.</p>
    */
    @SerializedName("FieldMapping")
    @Expose
    private CustomGuardrailFieldMapping FieldMapping;

    /**
     * Get <p>Saved judgment mode. New configurations support only field_mapping. Existing policies may return standard_v2. Migration is not required for querying, deleting, or disabling. Migration is required before modifying the judgment configuration or re-enabling.</p> 
     * @return ContractMode <p>Saved judgment mode. New configurations support only field_mapping. Existing policies may return standard_v2. Migration is not required for querying, deleting, or disabling. Migration is required before modifying the judgment configuration or re-enabling.</p>
     */
    public String getContractMode() {
        return this.ContractMode;
    }

    /**
     * Set <p>Saved judgment mode. New configurations support only field_mapping. Existing policies may return standard_v2. Migration is not required for querying, deleting, or disabling. Migration is required before modifying the judgment configuration or re-enabling.</p>
     * @param ContractMode <p>Saved judgment mode. New configurations support only field_mapping. Existing policies may return standard_v2. Migration is not required for querying, deleting, or disabling. Migration is required before modifying the judgment configuration or re-enabling.</p>
     */
    public void setContractMode(String ContractMode) {
        this.ContractMode = ContractMode;
    }

    /**
     * Get <p>You must explicitly specify default or response. Default uses BlockMessage. response uses FieldMapping.MessageFieldPath to read the message. If the value is missing or invalid, the default text is used. When set to default, BlockMessage is required. When set to response, MessageFieldPath is required.</p> 
     * @return BlockMessageMode <p>You must explicitly specify default or response. Default uses BlockMessage. response uses FieldMapping.MessageFieldPath to read the message. If the value is missing or invalid, the default text is used. When set to default, BlockMessage is required. When set to response, MessageFieldPath is required.</p>
     */
    public String getBlockMessageMode() {
        return this.BlockMessageMode;
    }

    /**
     * Set <p>You must explicitly specify default or response. Default uses BlockMessage. response uses FieldMapping.MessageFieldPath to read the message. If the value is missing or invalid, the default text is used. When set to default, BlockMessage is required. When set to response, MessageFieldPath is required.</p>
     * @param BlockMessageMode <p>You must explicitly specify default or response. Default uses BlockMessage. response uses FieldMapping.MessageFieldPath to read the message. If the value is missing or invalid, the default text is used. When set to default, BlockMessage is required. When set to response, MessageFieldPath is required.</p>
     */
    public void setBlockMessageMode(String BlockMessageMode) {
        this.BlockMessageMode = BlockMessageMode;
    }

    /**
     * Get <p>Default/fallback block message for this policy, up to 512 characters. If not configured or empty, the system default message selected based on the request language is used. It is not the replaced business response Body.</p> 
     * @return BlockMessage <p>Default/fallback block message for this policy, up to 512 characters. If not configured or empty, the system default message selected based on the request language is used. It is not the replaced business response Body.</p>
     */
    public String getBlockMessage() {
        return this.BlockMessage;
    }

    /**
     * Set <p>Default/fallback block message for this policy, up to 512 characters. If not configured or empty, the system default message selected based on the request language is used. It is not the replaced business response Body.</p>
     * @param BlockMessage <p>Default/fallback block message for this policy, up to 512 characters. If not configured or empty, the system default message selected based on the request language is used. It is not the replaced business response Body.</p>
     */
    public void setBlockMessage(String BlockMessage) {
        this.BlockMessage = BlockMessage;
    }

    /**
     * Get <p>Whether to allow output content replacement. Defaults to false when omitted. When enabled and RewriteFieldPath is configured, if the field exists in the output moderation response, replace takes priority. It does not require HitFieldPath/HitValue to match, nor does it require the engine decision=replace. Only when the replacement field does not exist is the hit rule processed. Input is never replaced. observe only records and does not block or replace. An invalid replacement body is a moderation exception. For streaming, only the current unsent batch is replaced. Content that has already been sent cannot be withdrawn.</p> 
     * @return RewriteEnabled <p>Whether to allow output content replacement. Defaults to false when omitted. When enabled and RewriteFieldPath is configured, if the field exists in the output moderation response, replace takes priority. It does not require HitFieldPath/HitValue to match, nor does it require the engine decision=replace. Only when the replacement field does not exist is the hit rule processed. Input is never replaced. observe only records and does not block or replace. An invalid replacement body is a moderation exception. For streaming, only the current unsent batch is replaced. Content that has already been sent cannot be withdrawn.</p>
     */
    public Boolean getRewriteEnabled() {
        return this.RewriteEnabled;
    }

    /**
     * Set <p>Whether to allow output content replacement. Defaults to false when omitted. When enabled and RewriteFieldPath is configured, if the field exists in the output moderation response, replace takes priority. It does not require HitFieldPath/HitValue to match, nor does it require the engine decision=replace. Only when the replacement field does not exist is the hit rule processed. Input is never replaced. observe only records and does not block or replace. An invalid replacement body is a moderation exception. For streaming, only the current unsent batch is replaced. Content that has already been sent cannot be withdrawn.</p>
     * @param RewriteEnabled <p>Whether to allow output content replacement. Defaults to false when omitted. When enabled and RewriteFieldPath is configured, if the field exists in the output moderation response, replace takes priority. It does not require HitFieldPath/HitValue to match, nor does it require the engine decision=replace. Only when the replacement field does not exist is the hit rule processed. Input is never replaced. observe only records and does not block or replace. An invalid replacement body is a moderation exception. For streaming, only the current unsent batch is replaced. Content that has already been sent cannot be withdrawn.</p>
     */
    public void setRewriteEnabled(Boolean RewriteEnabled) {
        this.RewriteEnabled = RewriteEnabled;
    }

    /**
     * Get <p>Response field mapping required for custom mode. HitFieldPath and HitValue are required. When output replacement is enabled and the replacement field exists, replace takes priority. Otherwise, the hit field must exist and be a valid scalar of the same type. If the values are equal, block is applied. If they are not equal, allow is applied. A missing or invalid hit field is an invalid moderation response and cannot be treated as a safe pass.</p> 
     * @return FieldMapping <p>Response field mapping required for custom mode. HitFieldPath and HitValue are required. When output replacement is enabled and the replacement field exists, replace takes priority. Otherwise, the hit field must exist and be a valid scalar of the same type. If the values are equal, block is applied. If they are not equal, allow is applied. A missing or invalid hit field is an invalid moderation response and cannot be treated as a safe pass.</p>
     */
    public CustomGuardrailFieldMapping getFieldMapping() {
        return this.FieldMapping;
    }

    /**
     * Set <p>Response field mapping required for custom mode. HitFieldPath and HitValue are required. When output replacement is enabled and the replacement field exists, replace takes priority. Otherwise, the hit field must exist and be a valid scalar of the same type. If the values are equal, block is applied. If they are not equal, allow is applied. A missing or invalid hit field is an invalid moderation response and cannot be treated as a safe pass.</p>
     * @param FieldMapping <p>Response field mapping required for custom mode. HitFieldPath and HitValue are required. When output replacement is enabled and the replacement field exists, replace takes priority. Otherwise, the hit field must exist and be a valid scalar of the same type. If the values are equal, block is applied. If they are not equal, allow is applied. A missing or invalid hit field is an invalid moderation response and cannot be treated as a safe pass.</p>
     */
    public void setFieldMapping(CustomGuardrailFieldMapping FieldMapping) {
        this.FieldMapping = FieldMapping;
    }

    public CustomGuardrailDecisionConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailDecisionConfig(CustomGuardrailDecisionConfig source) {
        if (source.ContractMode != null) {
            this.ContractMode = new String(source.ContractMode);
        }
        if (source.BlockMessageMode != null) {
            this.BlockMessageMode = new String(source.BlockMessageMode);
        }
        if (source.BlockMessage != null) {
            this.BlockMessage = new String(source.BlockMessage);
        }
        if (source.RewriteEnabled != null) {
            this.RewriteEnabled = new Boolean(source.RewriteEnabled);
        }
        if (source.FieldMapping != null) {
            this.FieldMapping = new CustomGuardrailFieldMapping(source.FieldMapping);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ContractMode", this.ContractMode);
        this.setParamSimple(map, prefix + "BlockMessageMode", this.BlockMessageMode);
        this.setParamSimple(map, prefix + "BlockMessage", this.BlockMessage);
        this.setParamSimple(map, prefix + "RewriteEnabled", this.RewriteEnabled);
        this.setParamObj(map, prefix + "FieldMapping.", this.FieldMapping);

    }
}

