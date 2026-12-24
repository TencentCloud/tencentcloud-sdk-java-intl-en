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

public class AIGWLogConfig extends AbstractModel {

    /**
    * <p>Whether to enable request payload logging.</p>
    */
    @SerializedName("EnableRequestLogPayloads")
    @Expose
    private Boolean EnableRequestLogPayloads;

    /**
    * <p>Whether to enable response payload logging.</p>
    */
    @SerializedName("EnableResponseLogPayloads")
    @Expose
    private Boolean EnableResponseLogPayloads;

    /**
    * <p>Maximum bytes of the request body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableRequestLogPayloads is set to true.</p>
    */
    @SerializedName("RequestLogPayloadMaxSize")
    @Expose
    private Long RequestLogPayloadMaxSize;

    /**
    * <p>Maximum bytes of the response body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableResponseLogPayloads is set to true.</p>
    */
    @SerializedName("ResponseLogPayloadMaxSize")
    @Expose
    private Long ResponseLogPayloadMaxSize;

    /**
    * <p>Request payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original client request.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul>
    */
    @SerializedName("RequestLogPayloadMode")
    @Expose
    private String RequestLogPayloadMode;

    /**
    * <p>Upstream original payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original upstream response from the client.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul>
    */
    @SerializedName("ResponseLogPayloadMode")
    @Expose
    private String ResponseLogPayloadMode;

    /**
    * <p>Request Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul>
    */
    @SerializedName("RequestLogPayloadTruncationPolicy")
    @Expose
    private String RequestLogPayloadTruncationPolicy;

    /**
    * <p>Response Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul>
    */
    @SerializedName("ResponseLogPayloadTruncationPolicy")
    @Expose
    private String ResponseLogPayloadTruncationPolicy;

    /**
     * Get <p>Whether to enable request payload logging.</p> 
     * @return EnableRequestLogPayloads <p>Whether to enable request payload logging.</p>
     */
    public Boolean getEnableRequestLogPayloads() {
        return this.EnableRequestLogPayloads;
    }

    /**
     * Set <p>Whether to enable request payload logging.</p>
     * @param EnableRequestLogPayloads <p>Whether to enable request payload logging.</p>
     */
    public void setEnableRequestLogPayloads(Boolean EnableRequestLogPayloads) {
        this.EnableRequestLogPayloads = EnableRequestLogPayloads;
    }

    /**
     * Get <p>Whether to enable response payload logging.</p> 
     * @return EnableResponseLogPayloads <p>Whether to enable response payload logging.</p>
     */
    public Boolean getEnableResponseLogPayloads() {
        return this.EnableResponseLogPayloads;
    }

    /**
     * Set <p>Whether to enable response payload logging.</p>
     * @param EnableResponseLogPayloads <p>Whether to enable response payload logging.</p>
     */
    public void setEnableResponseLogPayloads(Boolean EnableResponseLogPayloads) {
        this.EnableResponseLogPayloads = EnableResponseLogPayloads;
    }

    /**
     * Get <p>Maximum bytes of the request body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableRequestLogPayloads is set to true.</p> 
     * @return RequestLogPayloadMaxSize <p>Maximum bytes of the request body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableRequestLogPayloads is set to true.</p>
     */
    public Long getRequestLogPayloadMaxSize() {
        return this.RequestLogPayloadMaxSize;
    }

    /**
     * Set <p>Maximum bytes of the request body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableRequestLogPayloads is set to true.</p>
     * @param RequestLogPayloadMaxSize <p>Maximum bytes of the request body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableRequestLogPayloads is set to true.</p>
     */
    public void setRequestLogPayloadMaxSize(Long RequestLogPayloadMaxSize) {
        this.RequestLogPayloadMaxSize = RequestLogPayloadMaxSize;
    }

    /**
     * Get <p>Maximum bytes of the response body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableResponseLogPayloads is set to true.</p> 
     * @return ResponseLogPayloadMaxSize <p>Maximum bytes of the response body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableResponseLogPayloads is set to true.</p>
     */
    public Long getResponseLogPayloadMaxSize() {
        return this.ResponseLogPayloadMaxSize;
    }

    /**
     * Set <p>Maximum bytes of the response body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableResponseLogPayloads is set to true.</p>
     * @param ResponseLogPayloadMaxSize <p>Maximum bytes of the response body to be logged.</p><p>Value range: [512, 1048576].</p><p>It is required when EnableResponseLogPayloads is set to true.</p>
     */
    public void setResponseLogPayloadMaxSize(Long ResponseLogPayloadMaxSize) {
        this.ResponseLogPayloadMaxSize = ResponseLogPayloadMaxSize;
    }

    /**
     * Get <p>Request payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original client request.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul> 
     * @return RequestLogPayloadMode <p>Request payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original client request.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul>
     */
    public String getRequestLogPayloadMode() {
        return this.RequestLogPayloadMode;
    }

    /**
     * Set <p>Request payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original client request.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul>
     * @param RequestLogPayloadMode <p>Request payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original client request.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul>
     */
    public void setRequestLogPayloadMode(String RequestLogPayloadMode) {
        this.RequestLogPayloadMode = RequestLogPayloadMode;
    }

    /**
     * Get <p>Upstream original payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original upstream response from the client.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul> 
     * @return ResponseLogPayloadMode <p>Upstream original payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original upstream response from the client.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul>
     */
    public String getResponseLogPayloadMode() {
        return this.ResponseLogPayloadMode;
    }

    /**
     * Set <p>Upstream original payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original upstream response from the client.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul>
     * @param ResponseLogPayloadMode <p>Upstream original payload access log output mode.</p><p>Valid values:</p><ul><li>raw: The body in the access log records the original upstream response from the client.</li><li>processed: The body in the access log records the OpenAI-compatible content after AI gateway protocol adaptation, rewriting, and normalization.</li></ul>
     */
    public void setResponseLogPayloadMode(String ResponseLogPayloadMode) {
        this.ResponseLogPayloadMode = ResponseLogPayloadMode;
    }

    /**
     * Get <p>Request Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul> 
     * @return RequestLogPayloadTruncationPolicy <p>Request Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul>
     */
    public String getRequestLogPayloadTruncationPolicy() {
        return this.RequestLogPayloadTruncationPolicy;
    }

    /**
     * Set <p>Request Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul>
     * @param RequestLogPayloadTruncationPolicy <p>Request Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul>
     */
    public void setRequestLogPayloadTruncationPolicy(String RequestLogPayloadTruncationPolicy) {
        this.RequestLogPayloadTruncationPolicy = RequestLogPayloadTruncationPolicy;
    }

    /**
     * Get <p>Response Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul> 
     * @return ResponseLogPayloadTruncationPolicy <p>Response Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul>
     */
    public String getResponseLogPayloadTruncationPolicy() {
        return this.ResponseLogPayloadTruncationPolicy;
    }

    /**
     * Set <p>Response Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul>
     * @param ResponseLogPayloadTruncationPolicy <p>Response Body size truncation policy.</p><p>Valid values:</p><ul><li>Bounded: Truncate the size.</li><li>UnBounded: Do not truncate the size.</li></ul>
     */
    public void setResponseLogPayloadTruncationPolicy(String ResponseLogPayloadTruncationPolicy) {
        this.ResponseLogPayloadTruncationPolicy = ResponseLogPayloadTruncationPolicy;
    }

    public AIGWLogConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLogConfig(AIGWLogConfig source) {
        if (source.EnableRequestLogPayloads != null) {
            this.EnableRequestLogPayloads = new Boolean(source.EnableRequestLogPayloads);
        }
        if (source.EnableResponseLogPayloads != null) {
            this.EnableResponseLogPayloads = new Boolean(source.EnableResponseLogPayloads);
        }
        if (source.RequestLogPayloadMaxSize != null) {
            this.RequestLogPayloadMaxSize = new Long(source.RequestLogPayloadMaxSize);
        }
        if (source.ResponseLogPayloadMaxSize != null) {
            this.ResponseLogPayloadMaxSize = new Long(source.ResponseLogPayloadMaxSize);
        }
        if (source.RequestLogPayloadMode != null) {
            this.RequestLogPayloadMode = new String(source.RequestLogPayloadMode);
        }
        if (source.ResponseLogPayloadMode != null) {
            this.ResponseLogPayloadMode = new String(source.ResponseLogPayloadMode);
        }
        if (source.RequestLogPayloadTruncationPolicy != null) {
            this.RequestLogPayloadTruncationPolicy = new String(source.RequestLogPayloadTruncationPolicy);
        }
        if (source.ResponseLogPayloadTruncationPolicy != null) {
            this.ResponseLogPayloadTruncationPolicy = new String(source.ResponseLogPayloadTruncationPolicy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnableRequestLogPayloads", this.EnableRequestLogPayloads);
        this.setParamSimple(map, prefix + "EnableResponseLogPayloads", this.EnableResponseLogPayloads);
        this.setParamSimple(map, prefix + "RequestLogPayloadMaxSize", this.RequestLogPayloadMaxSize);
        this.setParamSimple(map, prefix + "ResponseLogPayloadMaxSize", this.ResponseLogPayloadMaxSize);
        this.setParamSimple(map, prefix + "RequestLogPayloadMode", this.RequestLogPayloadMode);
        this.setParamSimple(map, prefix + "ResponseLogPayloadMode", this.ResponseLogPayloadMode);
        this.setParamSimple(map, prefix + "RequestLogPayloadTruncationPolicy", this.RequestLogPayloadTruncationPolicy);
        this.setParamSimple(map, prefix + "ResponseLogPayloadTruncationPolicy", this.ResponseLogPayloadTruncationPolicy);

    }
}

