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

public class CustomGuardrailCapabilityLimits extends AbstractModel {

    /**
    * <p>Maximum number of entries in the Header allowlist.</p>
    */
    @SerializedName("MaxHeaderAllowList")
    @Expose
    private Long MaxHeaderAllowList;

    /**
    * <p>Maximum number of keywords in a single direction.</p>
    */
    @SerializedName("MaxKeywordsPerDirection")
    @Expose
    private Long MaxKeywordsPerDirection;

    /**
    * <p>Maximum size of the Body for direct inline review, in bytes.</p>
    */
    @SerializedName("InlineBodyBytes")
    @Expose
    private Long InlineBodyBytes;

    /**
    * <p>Maximum acceptable request Body size, in bytes.</p>
    */
    @SerializedName("MaxAcceptedBodyBytes")
    @Expose
    private Long MaxAcceptedBodyBytes;

    /**
    * <p>Default shard size for oversized request Body, in bytes.</p>
    */
    @SerializedName("TransferChunkBytes")
    @Expose
    private Long TransferChunkBytes;

    /**
    * <p>Maximum shard size for oversized request Body, in bytes.</p>
    */
    @SerializedName("MaxTransferChunkBytes")
    @Expose
    private Long MaxTransferChunkBytes;

    /**
    * <p>Maximum number of shards for shard transfer.</p>
    */
    @SerializedName("TransferTargetMaxChunks")
    @Expose
    private Long TransferTargetMaxChunks;

    /**
    * <p>Maximum Body size for standard response review, in bytes.</p>
    */
    @SerializedName("MaxResponseBodyBytes")
    @Expose
    private Long MaxResponseBodyBytes;

    /**
    * <p>Maximum size of a single streaming event, in bytes.</p>
    */
    @SerializedName("MaxStreamEventBytes")
    @Expose
    private Long MaxStreamEventBytes;

    /**
    * <p>Default concurrent slots for Stream Relay on a single data plane instance.</p>
    */
    @SerializedName("StreamRelayMaxConcurrentRequests")
    @Expose
    private Long StreamRelayMaxConcurrentRequests;

    /**
    * <p>Minimum review timeout, in milliseconds.</p>
    */
    @SerializedName("MinTimeoutMs")
    @Expose
    private Long MinTimeoutMs;

    /**
    * <p>Maximum review timeout, in milliseconds.</p>
    */
    @SerializedName("MaxTimeoutMs")
    @Expose
    private Long MaxTimeoutMs;

    /**
    * <p>Default review timeout, in milliseconds.</p>
    */
    @SerializedName("DefaultTimeoutMs")
    @Expose
    private Long DefaultTimeoutMs;

    /**
     * Get <p>Maximum number of entries in the Header allowlist.</p> 
     * @return MaxHeaderAllowList <p>Maximum number of entries in the Header allowlist.</p>
     */
    public Long getMaxHeaderAllowList() {
        return this.MaxHeaderAllowList;
    }

    /**
     * Set <p>Maximum number of entries in the Header allowlist.</p>
     * @param MaxHeaderAllowList <p>Maximum number of entries in the Header allowlist.</p>
     */
    public void setMaxHeaderAllowList(Long MaxHeaderAllowList) {
        this.MaxHeaderAllowList = MaxHeaderAllowList;
    }

    /**
     * Get <p>Maximum number of keywords in a single direction.</p> 
     * @return MaxKeywordsPerDirection <p>Maximum number of keywords in a single direction.</p>
     */
    public Long getMaxKeywordsPerDirection() {
        return this.MaxKeywordsPerDirection;
    }

    /**
     * Set <p>Maximum number of keywords in a single direction.</p>
     * @param MaxKeywordsPerDirection <p>Maximum number of keywords in a single direction.</p>
     */
    public void setMaxKeywordsPerDirection(Long MaxKeywordsPerDirection) {
        this.MaxKeywordsPerDirection = MaxKeywordsPerDirection;
    }

    /**
     * Get <p>Maximum size of the Body for direct inline review, in bytes.</p> 
     * @return InlineBodyBytes <p>Maximum size of the Body for direct inline review, in bytes.</p>
     */
    public Long getInlineBodyBytes() {
        return this.InlineBodyBytes;
    }

    /**
     * Set <p>Maximum size of the Body for direct inline review, in bytes.</p>
     * @param InlineBodyBytes <p>Maximum size of the Body for direct inline review, in bytes.</p>
     */
    public void setInlineBodyBytes(Long InlineBodyBytes) {
        this.InlineBodyBytes = InlineBodyBytes;
    }

    /**
     * Get <p>Maximum acceptable request Body size, in bytes.</p> 
     * @return MaxAcceptedBodyBytes <p>Maximum acceptable request Body size, in bytes.</p>
     */
    public Long getMaxAcceptedBodyBytes() {
        return this.MaxAcceptedBodyBytes;
    }

    /**
     * Set <p>Maximum acceptable request Body size, in bytes.</p>
     * @param MaxAcceptedBodyBytes <p>Maximum acceptable request Body size, in bytes.</p>
     */
    public void setMaxAcceptedBodyBytes(Long MaxAcceptedBodyBytes) {
        this.MaxAcceptedBodyBytes = MaxAcceptedBodyBytes;
    }

    /**
     * Get <p>Default shard size for oversized request Body, in bytes.</p> 
     * @return TransferChunkBytes <p>Default shard size for oversized request Body, in bytes.</p>
     */
    public Long getTransferChunkBytes() {
        return this.TransferChunkBytes;
    }

    /**
     * Set <p>Default shard size for oversized request Body, in bytes.</p>
     * @param TransferChunkBytes <p>Default shard size for oversized request Body, in bytes.</p>
     */
    public void setTransferChunkBytes(Long TransferChunkBytes) {
        this.TransferChunkBytes = TransferChunkBytes;
    }

    /**
     * Get <p>Maximum shard size for oversized request Body, in bytes.</p> 
     * @return MaxTransferChunkBytes <p>Maximum shard size for oversized request Body, in bytes.</p>
     */
    public Long getMaxTransferChunkBytes() {
        return this.MaxTransferChunkBytes;
    }

    /**
     * Set <p>Maximum shard size for oversized request Body, in bytes.</p>
     * @param MaxTransferChunkBytes <p>Maximum shard size for oversized request Body, in bytes.</p>
     */
    public void setMaxTransferChunkBytes(Long MaxTransferChunkBytes) {
        this.MaxTransferChunkBytes = MaxTransferChunkBytes;
    }

    /**
     * Get <p>Maximum number of shards for shard transfer.</p> 
     * @return TransferTargetMaxChunks <p>Maximum number of shards for shard transfer.</p>
     */
    public Long getTransferTargetMaxChunks() {
        return this.TransferTargetMaxChunks;
    }

    /**
     * Set <p>Maximum number of shards for shard transfer.</p>
     * @param TransferTargetMaxChunks <p>Maximum number of shards for shard transfer.</p>
     */
    public void setTransferTargetMaxChunks(Long TransferTargetMaxChunks) {
        this.TransferTargetMaxChunks = TransferTargetMaxChunks;
    }

    /**
     * Get <p>Maximum Body size for standard response review, in bytes.</p> 
     * @return MaxResponseBodyBytes <p>Maximum Body size for standard response review, in bytes.</p>
     */
    public Long getMaxResponseBodyBytes() {
        return this.MaxResponseBodyBytes;
    }

    /**
     * Set <p>Maximum Body size for standard response review, in bytes.</p>
     * @param MaxResponseBodyBytes <p>Maximum Body size for standard response review, in bytes.</p>
     */
    public void setMaxResponseBodyBytes(Long MaxResponseBodyBytes) {
        this.MaxResponseBodyBytes = MaxResponseBodyBytes;
    }

    /**
     * Get <p>Maximum size of a single streaming event, in bytes.</p> 
     * @return MaxStreamEventBytes <p>Maximum size of a single streaming event, in bytes.</p>
     */
    public Long getMaxStreamEventBytes() {
        return this.MaxStreamEventBytes;
    }

    /**
     * Set <p>Maximum size of a single streaming event, in bytes.</p>
     * @param MaxStreamEventBytes <p>Maximum size of a single streaming event, in bytes.</p>
     */
    public void setMaxStreamEventBytes(Long MaxStreamEventBytes) {
        this.MaxStreamEventBytes = MaxStreamEventBytes;
    }

    /**
     * Get <p>Default concurrent slots for Stream Relay on a single data plane instance.</p> 
     * @return StreamRelayMaxConcurrentRequests <p>Default concurrent slots for Stream Relay on a single data plane instance.</p>
     */
    public Long getStreamRelayMaxConcurrentRequests() {
        return this.StreamRelayMaxConcurrentRequests;
    }

    /**
     * Set <p>Default concurrent slots for Stream Relay on a single data plane instance.</p>
     * @param StreamRelayMaxConcurrentRequests <p>Default concurrent slots for Stream Relay on a single data plane instance.</p>
     */
    public void setStreamRelayMaxConcurrentRequests(Long StreamRelayMaxConcurrentRequests) {
        this.StreamRelayMaxConcurrentRequests = StreamRelayMaxConcurrentRequests;
    }

    /**
     * Get <p>Minimum review timeout, in milliseconds.</p> 
     * @return MinTimeoutMs <p>Minimum review timeout, in milliseconds.</p>
     */
    public Long getMinTimeoutMs() {
        return this.MinTimeoutMs;
    }

    /**
     * Set <p>Minimum review timeout, in milliseconds.</p>
     * @param MinTimeoutMs <p>Minimum review timeout, in milliseconds.</p>
     */
    public void setMinTimeoutMs(Long MinTimeoutMs) {
        this.MinTimeoutMs = MinTimeoutMs;
    }

    /**
     * Get <p>Maximum review timeout, in milliseconds.</p> 
     * @return MaxTimeoutMs <p>Maximum review timeout, in milliseconds.</p>
     */
    public Long getMaxTimeoutMs() {
        return this.MaxTimeoutMs;
    }

    /**
     * Set <p>Maximum review timeout, in milliseconds.</p>
     * @param MaxTimeoutMs <p>Maximum review timeout, in milliseconds.</p>
     */
    public void setMaxTimeoutMs(Long MaxTimeoutMs) {
        this.MaxTimeoutMs = MaxTimeoutMs;
    }

    /**
     * Get <p>Default review timeout, in milliseconds.</p> 
     * @return DefaultTimeoutMs <p>Default review timeout, in milliseconds.</p>
     */
    public Long getDefaultTimeoutMs() {
        return this.DefaultTimeoutMs;
    }

    /**
     * Set <p>Default review timeout, in milliseconds.</p>
     * @param DefaultTimeoutMs <p>Default review timeout, in milliseconds.</p>
     */
    public void setDefaultTimeoutMs(Long DefaultTimeoutMs) {
        this.DefaultTimeoutMs = DefaultTimeoutMs;
    }

    public CustomGuardrailCapabilityLimits() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailCapabilityLimits(CustomGuardrailCapabilityLimits source) {
        if (source.MaxHeaderAllowList != null) {
            this.MaxHeaderAllowList = new Long(source.MaxHeaderAllowList);
        }
        if (source.MaxKeywordsPerDirection != null) {
            this.MaxKeywordsPerDirection = new Long(source.MaxKeywordsPerDirection);
        }
        if (source.InlineBodyBytes != null) {
            this.InlineBodyBytes = new Long(source.InlineBodyBytes);
        }
        if (source.MaxAcceptedBodyBytes != null) {
            this.MaxAcceptedBodyBytes = new Long(source.MaxAcceptedBodyBytes);
        }
        if (source.TransferChunkBytes != null) {
            this.TransferChunkBytes = new Long(source.TransferChunkBytes);
        }
        if (source.MaxTransferChunkBytes != null) {
            this.MaxTransferChunkBytes = new Long(source.MaxTransferChunkBytes);
        }
        if (source.TransferTargetMaxChunks != null) {
            this.TransferTargetMaxChunks = new Long(source.TransferTargetMaxChunks);
        }
        if (source.MaxResponseBodyBytes != null) {
            this.MaxResponseBodyBytes = new Long(source.MaxResponseBodyBytes);
        }
        if (source.MaxStreamEventBytes != null) {
            this.MaxStreamEventBytes = new Long(source.MaxStreamEventBytes);
        }
        if (source.StreamRelayMaxConcurrentRequests != null) {
            this.StreamRelayMaxConcurrentRequests = new Long(source.StreamRelayMaxConcurrentRequests);
        }
        if (source.MinTimeoutMs != null) {
            this.MinTimeoutMs = new Long(source.MinTimeoutMs);
        }
        if (source.MaxTimeoutMs != null) {
            this.MaxTimeoutMs = new Long(source.MaxTimeoutMs);
        }
        if (source.DefaultTimeoutMs != null) {
            this.DefaultTimeoutMs = new Long(source.DefaultTimeoutMs);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MaxHeaderAllowList", this.MaxHeaderAllowList);
        this.setParamSimple(map, prefix + "MaxKeywordsPerDirection", this.MaxKeywordsPerDirection);
        this.setParamSimple(map, prefix + "InlineBodyBytes", this.InlineBodyBytes);
        this.setParamSimple(map, prefix + "MaxAcceptedBodyBytes", this.MaxAcceptedBodyBytes);
        this.setParamSimple(map, prefix + "TransferChunkBytes", this.TransferChunkBytes);
        this.setParamSimple(map, prefix + "MaxTransferChunkBytes", this.MaxTransferChunkBytes);
        this.setParamSimple(map, prefix + "TransferTargetMaxChunks", this.TransferTargetMaxChunks);
        this.setParamSimple(map, prefix + "MaxResponseBodyBytes", this.MaxResponseBodyBytes);
        this.setParamSimple(map, prefix + "MaxStreamEventBytes", this.MaxStreamEventBytes);
        this.setParamSimple(map, prefix + "StreamRelayMaxConcurrentRequests", this.StreamRelayMaxConcurrentRequests);
        this.setParamSimple(map, prefix + "MinTimeoutMs", this.MinTimeoutMs);
        this.setParamSimple(map, prefix + "MaxTimeoutMs", this.MaxTimeoutMs);
        this.setParamSimple(map, prefix + "DefaultTimeoutMs", this.DefaultTimeoutMs);

    }
}

