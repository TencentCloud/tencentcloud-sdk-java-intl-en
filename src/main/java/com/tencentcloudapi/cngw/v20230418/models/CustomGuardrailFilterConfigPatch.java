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

public class CustomGuardrailFilterConfigPatch extends AbstractModel {

    /**
    * <p>Streaming filter for the request direction: all (default at creation), streaming, or non_streaming. It is identified based on the streaming intent/protocol of the request. When it cannot be reliably determined, the request conservatively remains eligible for review. This field should not be relied upon for strong isolation.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("RequestStreamMode")
    @Expose
    private String RequestStreamMode;

    /**
    * <p>Streaming filter for the response direction: all (default at creation), streaming, or non_streaming. Enabling output review and selecting streaming can be used for SSE response review. This field does not set the window size or chunking step.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("ResponseStreamMode")
    @Expose
    private String ResponseStreamMode;

    /**
    * <p>Keywords that trigger request review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. When non-empty, review is triggered only when the conditions of KeywordMatchMode are met. This is not a local blocklist of prohibited words.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("RequestKeywords")
    @Expose
    private String [] RequestKeywords;

    /**
    * <p>Keywords that trigger response review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. Streaming review performs filtering by incremental review units, and does not mean waiting for the complete response before making a unified judgment.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("ResponseKeywords")
    @Expose
    private String [] ResponseKeywords;

    /**
    * <p>Keyword match mode: any means any keyword is matched (default at creation); all means all keywords are matched. Matching is performed by literal substring, not regular expressions.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("KeywordMatchMode")
    @Expose
    private String KeywordMatchMode;

    /**
    * <p>Whether keyword matching is case-sensitive. Default value at creation: false.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("KeywordCaseSensitive")
    @Expose
    private Boolean KeywordCaseSensitive;

    /**
    * <p>Whether to enable review sampling. Default value at creation: false (no skipping based on the sampling rate). Sampling is applied together with direction, streaming, and keyword filtering. Enabling low-rate sampling means that content not selected by sampling will not be sent for review.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("SamplingEnabled")
    @Expose
    private Boolean SamplingEnabled;

    /**
    * <p>Sampling ratio for request review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. 0 means no sampling, 1 means full sampling, and 0.1 means 10%. Do not enter the integer 10.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("RequestSamplingRate")
    @Expose
    private Float RequestSamplingRate;

    /**
    * <p>Sampling ratio for response review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. The same sampling decision is maintained for the entire response stream of a request, rather than sampling each SSE network chunk independently.</p><p>If this field is omitted during modification, the original value is retained.</p>
    */
    @SerializedName("ResponseSamplingRate")
    @Expose
    private Float ResponseSamplingRate;

    /**
     * Get <p>Streaming filter for the request direction: all (default at creation), streaming, or non_streaming. It is identified based on the streaming intent/protocol of the request. When it cannot be reliably determined, the request conservatively remains eligible for review. This field should not be relied upon for strong isolation.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return RequestStreamMode <p>Streaming filter for the request direction: all (default at creation), streaming, or non_streaming. It is identified based on the streaming intent/protocol of the request. When it cannot be reliably determined, the request conservatively remains eligible for review. This field should not be relied upon for strong isolation.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public String getRequestStreamMode() {
        return this.RequestStreamMode;
    }

    /**
     * Set <p>Streaming filter for the request direction: all (default at creation), streaming, or non_streaming. It is identified based on the streaming intent/protocol of the request. When it cannot be reliably determined, the request conservatively remains eligible for review. This field should not be relied upon for strong isolation.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param RequestStreamMode <p>Streaming filter for the request direction: all (default at creation), streaming, or non_streaming. It is identified based on the streaming intent/protocol of the request. When it cannot be reliably determined, the request conservatively remains eligible for review. This field should not be relied upon for strong isolation.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setRequestStreamMode(String RequestStreamMode) {
        this.RequestStreamMode = RequestStreamMode;
    }

    /**
     * Get <p>Streaming filter for the response direction: all (default at creation), streaming, or non_streaming. Enabling output review and selecting streaming can be used for SSE response review. This field does not set the window size or chunking step.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return ResponseStreamMode <p>Streaming filter for the response direction: all (default at creation), streaming, or non_streaming. Enabling output review and selecting streaming can be used for SSE response review. This field does not set the window size or chunking step.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public String getResponseStreamMode() {
        return this.ResponseStreamMode;
    }

    /**
     * Set <p>Streaming filter for the response direction: all (default at creation), streaming, or non_streaming. Enabling output review and selecting streaming can be used for SSE response review. This field does not set the window size or chunking step.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param ResponseStreamMode <p>Streaming filter for the response direction: all (default at creation), streaming, or non_streaming. Enabling output review and selecting streaming can be used for SSE response review. This field does not set the window size or chunking step.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setResponseStreamMode(String ResponseStreamMode) {
        this.ResponseStreamMode = ResponseStreamMode;
    }

    /**
     * Get <p>Keywords that trigger request review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. When non-empty, review is triggered only when the conditions of KeywordMatchMode are met. This is not a local blocklist of prohibited words.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return RequestKeywords <p>Keywords that trigger request review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. When non-empty, review is triggered only when the conditions of KeywordMatchMode are met. This is not a local blocklist of prohibited words.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public String [] getRequestKeywords() {
        return this.RequestKeywords;
    }

    /**
     * Set <p>Keywords that trigger request review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. When non-empty, review is triggered only when the conditions of KeywordMatchMode are met. This is not a local blocklist of prohibited words.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param RequestKeywords <p>Keywords that trigger request review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. When non-empty, review is triggered only when the conditions of KeywordMatchMode are met. This is not a local blocklist of prohibited words.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setRequestKeywords(String [] RequestKeywords) {
        this.RequestKeywords = RequestKeywords;
    }

    /**
     * Get <p>Keywords that trigger response review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. Streaming review performs filtering by incremental review units, and does not mean waiting for the complete response before making a unified judgment.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return ResponseKeywords <p>Keywords that trigger response review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. Streaming review performs filtering by incremental review units, and does not mean waiting for the complete response before making a unified judgment.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public String [] getResponseKeywords() {
        return this.ResponseKeywords;
    }

    /**
     * Set <p>Keywords that trigger response review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. Streaming review performs filtering by incremental review units, and does not mean waiting for the complete response before making a unified judgment.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param ResponseKeywords <p>Keywords that trigger response review. A maximum of 64 items is allowed. Each item must be non-empty and can contain up to 128 characters. Default []. When empty, no keyword filtering is applied. Streaming review performs filtering by incremental review units, and does not mean waiting for the complete response before making a unified judgment.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setResponseKeywords(String [] ResponseKeywords) {
        this.ResponseKeywords = ResponseKeywords;
    }

    /**
     * Get <p>Keyword match mode: any means any keyword is matched (default at creation); all means all keywords are matched. Matching is performed by literal substring, not regular expressions.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return KeywordMatchMode <p>Keyword match mode: any means any keyword is matched (default at creation); all means all keywords are matched. Matching is performed by literal substring, not regular expressions.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public String getKeywordMatchMode() {
        return this.KeywordMatchMode;
    }

    /**
     * Set <p>Keyword match mode: any means any keyword is matched (default at creation); all means all keywords are matched. Matching is performed by literal substring, not regular expressions.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param KeywordMatchMode <p>Keyword match mode: any means any keyword is matched (default at creation); all means all keywords are matched. Matching is performed by literal substring, not regular expressions.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setKeywordMatchMode(String KeywordMatchMode) {
        this.KeywordMatchMode = KeywordMatchMode;
    }

    /**
     * Get <p>Whether keyword matching is case-sensitive. Default value at creation: false.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return KeywordCaseSensitive <p>Whether keyword matching is case-sensitive. Default value at creation: false.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public Boolean getKeywordCaseSensitive() {
        return this.KeywordCaseSensitive;
    }

    /**
     * Set <p>Whether keyword matching is case-sensitive. Default value at creation: false.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param KeywordCaseSensitive <p>Whether keyword matching is case-sensitive. Default value at creation: false.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setKeywordCaseSensitive(Boolean KeywordCaseSensitive) {
        this.KeywordCaseSensitive = KeywordCaseSensitive;
    }

    /**
     * Get <p>Whether to enable review sampling. Default value at creation: false (no skipping based on the sampling rate). Sampling is applied together with direction, streaming, and keyword filtering. Enabling low-rate sampling means that content not selected by sampling will not be sent for review.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return SamplingEnabled <p>Whether to enable review sampling. Default value at creation: false (no skipping based on the sampling rate). Sampling is applied together with direction, streaming, and keyword filtering. Enabling low-rate sampling means that content not selected by sampling will not be sent for review.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public Boolean getSamplingEnabled() {
        return this.SamplingEnabled;
    }

    /**
     * Set <p>Whether to enable review sampling. Default value at creation: false (no skipping based on the sampling rate). Sampling is applied together with direction, streaming, and keyword filtering. Enabling low-rate sampling means that content not selected by sampling will not be sent for review.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param SamplingEnabled <p>Whether to enable review sampling. Default value at creation: false (no skipping based on the sampling rate). Sampling is applied together with direction, streaming, and keyword filtering. Enabling low-rate sampling means that content not selected by sampling will not be sent for review.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setSamplingEnabled(Boolean SamplingEnabled) {
        this.SamplingEnabled = SamplingEnabled;
    }

    /**
     * Get <p>Sampling ratio for request review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. 0 means no sampling, 1 means full sampling, and 0.1 means 10%. Do not enter the integer 10.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return RequestSamplingRate <p>Sampling ratio for request review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. 0 means no sampling, 1 means full sampling, and 0.1 means 10%. Do not enter the integer 10.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public Float getRequestSamplingRate() {
        return this.RequestSamplingRate;
    }

    /**
     * Set <p>Sampling ratio for request review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. 0 means no sampling, 1 means full sampling, and 0.1 means 10%. Do not enter the integer 10.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param RequestSamplingRate <p>Sampling ratio for request review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. 0 means no sampling, 1 means full sampling, and 0.1 means 10%. Do not enter the integer 10.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setRequestSamplingRate(Float RequestSamplingRate) {
        this.RequestSamplingRate = RequestSamplingRate;
    }

    /**
     * Get <p>Sampling ratio for response review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. The same sampling decision is maintained for the entire response stream of a request, rather than sampling each SSE network chunk independently.</p><p>If this field is omitted during modification, the original value is retained.</p> 
     * @return ResponseSamplingRate <p>Sampling ratio for response review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. The same sampling decision is maintained for the entire response stream of a request, rather than sampling each SSE network chunk independently.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public Float getResponseSamplingRate() {
        return this.ResponseSamplingRate;
    }

    /**
     * Set <p>Sampling ratio for response review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. The same sampling decision is maintained for the entire response stream of a request, rather than sampling each SSE network chunk independently.</p><p>If this field is omitted during modification, the original value is retained.</p>
     * @param ResponseSamplingRate <p>Sampling ratio for response review. Value range: 0–1. Default value at creation: 1. Used when SamplingEnabled=true. The same sampling decision is maintained for the entire response stream of a request, rather than sampling each SSE network chunk independently.</p><p>If this field is omitted during modification, the original value is retained.</p>
     */
    public void setResponseSamplingRate(Float ResponseSamplingRate) {
        this.ResponseSamplingRate = ResponseSamplingRate;
    }

    public CustomGuardrailFilterConfigPatch() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailFilterConfigPatch(CustomGuardrailFilterConfigPatch source) {
        if (source.RequestStreamMode != null) {
            this.RequestStreamMode = new String(source.RequestStreamMode);
        }
        if (source.ResponseStreamMode != null) {
            this.ResponseStreamMode = new String(source.ResponseStreamMode);
        }
        if (source.RequestKeywords != null) {
            this.RequestKeywords = new String[source.RequestKeywords.length];
            for (int i = 0; i < source.RequestKeywords.length; i++) {
                this.RequestKeywords[i] = new String(source.RequestKeywords[i]);
            }
        }
        if (source.ResponseKeywords != null) {
            this.ResponseKeywords = new String[source.ResponseKeywords.length];
            for (int i = 0; i < source.ResponseKeywords.length; i++) {
                this.ResponseKeywords[i] = new String(source.ResponseKeywords[i]);
            }
        }
        if (source.KeywordMatchMode != null) {
            this.KeywordMatchMode = new String(source.KeywordMatchMode);
        }
        if (source.KeywordCaseSensitive != null) {
            this.KeywordCaseSensitive = new Boolean(source.KeywordCaseSensitive);
        }
        if (source.SamplingEnabled != null) {
            this.SamplingEnabled = new Boolean(source.SamplingEnabled);
        }
        if (source.RequestSamplingRate != null) {
            this.RequestSamplingRate = new Float(source.RequestSamplingRate);
        }
        if (source.ResponseSamplingRate != null) {
            this.ResponseSamplingRate = new Float(source.ResponseSamplingRate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RequestStreamMode", this.RequestStreamMode);
        this.setParamSimple(map, prefix + "ResponseStreamMode", this.ResponseStreamMode);
        this.setParamArraySimple(map, prefix + "RequestKeywords.", this.RequestKeywords);
        this.setParamArraySimple(map, prefix + "ResponseKeywords.", this.ResponseKeywords);
        this.setParamSimple(map, prefix + "KeywordMatchMode", this.KeywordMatchMode);
        this.setParamSimple(map, prefix + "KeywordCaseSensitive", this.KeywordCaseSensitive);
        this.setParamSimple(map, prefix + "SamplingEnabled", this.SamplingEnabled);
        this.setParamSimple(map, prefix + "RequestSamplingRate", this.RequestSamplingRate);
        this.setParamSimple(map, prefix + "ResponseSamplingRate", this.ResponseSamplingRate);

    }
}

