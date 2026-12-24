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

public class AIGWHealthCheckSetting extends AbstractModel {

    /**
    * <p>Health check type.</p><p>Valid values:</p><ul><li>MCP: Standard MCP.</li><li>HTTP: HTTP.</li></ul>
    */
    @SerializedName("HealthCheckType")
    @Expose
    private String HealthCheckType;

    /**
    * <p>Health check interval.</p>
    */
    @SerializedName("HealthCheckIntervalSecond")
    @Expose
    private Long HealthCheckIntervalSecond;

    /**
    * <p>Health check timeout period.</p>
    */
    @SerializedName("HealthCheckTimeout")
    @Expose
    private Long HealthCheckTimeout;

    /**
    * <p>Failure threshold for health checks.</p>
    */
    @SerializedName("HealthCheckFailThreshold")
    @Expose
    private Long HealthCheckFailThreshold;

    /**
    * <p>Recovery threshold for health checks.</p>
    */
    @SerializedName("HealthCheckRecoverThreshold")
    @Expose
    private Long HealthCheckRecoverThreshold;

    /**
    * <p>Health check path.</p>
    */
    @SerializedName("HealthCheckPath")
    @Expose
    private String HealthCheckPath;

    /**
    * <p>Health check method.</p>
    */
    @SerializedName("HealthCheckMethod")
    @Expose
    private String HealthCheckMethod;

    /**
    * <p>Custom status code range for health checks. Format of each item: ^\d{3}-\d{3}$. 200 ≤ start ≤ end ≤ 599. Up to 10 items.</p>
    */
    @SerializedName("HealthyHttpStatusRanges")
    @Expose
    private String [] HealthyHttpStatusRanges;

    /**
    * <p>Custom status code array for health checks. 200 ≤ code ≤ 599. Up to 20 items.</p>
    */
    @SerializedName("HealthyHttpStatuses")
    @Expose
    private Long [] HealthyHttpStatuses;

    /**
    * <p>Status code mode.</p><p>Enumeration values:</p><ul><li>default: Built-in default determination (2xx). Non-empty sets are not accepted.</li><li>custom: Custom set. An empty set means no match. If not passed, the existing value is retained.</li></ul>
    */
    @SerializedName("HealthyStatusMode")
    @Expose
    private String HealthyStatusMode;

    /**
     * Get <p>Health check type.</p><p>Valid values:</p><ul><li>MCP: Standard MCP.</li><li>HTTP: HTTP.</li></ul> 
     * @return HealthCheckType <p>Health check type.</p><p>Valid values:</p><ul><li>MCP: Standard MCP.</li><li>HTTP: HTTP.</li></ul>
     */
    public String getHealthCheckType() {
        return this.HealthCheckType;
    }

    /**
     * Set <p>Health check type.</p><p>Valid values:</p><ul><li>MCP: Standard MCP.</li><li>HTTP: HTTP.</li></ul>
     * @param HealthCheckType <p>Health check type.</p><p>Valid values:</p><ul><li>MCP: Standard MCP.</li><li>HTTP: HTTP.</li></ul>
     */
    public void setHealthCheckType(String HealthCheckType) {
        this.HealthCheckType = HealthCheckType;
    }

    /**
     * Get <p>Health check interval.</p> 
     * @return HealthCheckIntervalSecond <p>Health check interval.</p>
     */
    public Long getHealthCheckIntervalSecond() {
        return this.HealthCheckIntervalSecond;
    }

    /**
     * Set <p>Health check interval.</p>
     * @param HealthCheckIntervalSecond <p>Health check interval.</p>
     */
    public void setHealthCheckIntervalSecond(Long HealthCheckIntervalSecond) {
        this.HealthCheckIntervalSecond = HealthCheckIntervalSecond;
    }

    /**
     * Get <p>Health check timeout period.</p> 
     * @return HealthCheckTimeout <p>Health check timeout period.</p>
     */
    public Long getHealthCheckTimeout() {
        return this.HealthCheckTimeout;
    }

    /**
     * Set <p>Health check timeout period.</p>
     * @param HealthCheckTimeout <p>Health check timeout period.</p>
     */
    public void setHealthCheckTimeout(Long HealthCheckTimeout) {
        this.HealthCheckTimeout = HealthCheckTimeout;
    }

    /**
     * Get <p>Failure threshold for health checks.</p> 
     * @return HealthCheckFailThreshold <p>Failure threshold for health checks.</p>
     */
    public Long getHealthCheckFailThreshold() {
        return this.HealthCheckFailThreshold;
    }

    /**
     * Set <p>Failure threshold for health checks.</p>
     * @param HealthCheckFailThreshold <p>Failure threshold for health checks.</p>
     */
    public void setHealthCheckFailThreshold(Long HealthCheckFailThreshold) {
        this.HealthCheckFailThreshold = HealthCheckFailThreshold;
    }

    /**
     * Get <p>Recovery threshold for health checks.</p> 
     * @return HealthCheckRecoverThreshold <p>Recovery threshold for health checks.</p>
     */
    public Long getHealthCheckRecoverThreshold() {
        return this.HealthCheckRecoverThreshold;
    }

    /**
     * Set <p>Recovery threshold for health checks.</p>
     * @param HealthCheckRecoverThreshold <p>Recovery threshold for health checks.</p>
     */
    public void setHealthCheckRecoverThreshold(Long HealthCheckRecoverThreshold) {
        this.HealthCheckRecoverThreshold = HealthCheckRecoverThreshold;
    }

    /**
     * Get <p>Health check path.</p> 
     * @return HealthCheckPath <p>Health check path.</p>
     */
    public String getHealthCheckPath() {
        return this.HealthCheckPath;
    }

    /**
     * Set <p>Health check path.</p>
     * @param HealthCheckPath <p>Health check path.</p>
     */
    public void setHealthCheckPath(String HealthCheckPath) {
        this.HealthCheckPath = HealthCheckPath;
    }

    /**
     * Get <p>Health check method.</p> 
     * @return HealthCheckMethod <p>Health check method.</p>
     */
    public String getHealthCheckMethod() {
        return this.HealthCheckMethod;
    }

    /**
     * Set <p>Health check method.</p>
     * @param HealthCheckMethod <p>Health check method.</p>
     */
    public void setHealthCheckMethod(String HealthCheckMethod) {
        this.HealthCheckMethod = HealthCheckMethod;
    }

    /**
     * Get <p>Custom status code range for health checks. Format of each item: ^\d{3}-\d{3}$. 200 ≤ start ≤ end ≤ 599. Up to 10 items.</p> 
     * @return HealthyHttpStatusRanges <p>Custom status code range for health checks. Format of each item: ^\d{3}-\d{3}$. 200 ≤ start ≤ end ≤ 599. Up to 10 items.</p>
     */
    public String [] getHealthyHttpStatusRanges() {
        return this.HealthyHttpStatusRanges;
    }

    /**
     * Set <p>Custom status code range for health checks. Format of each item: ^\d{3}-\d{3}$. 200 ≤ start ≤ end ≤ 599. Up to 10 items.</p>
     * @param HealthyHttpStatusRanges <p>Custom status code range for health checks. Format of each item: ^\d{3}-\d{3}$. 200 ≤ start ≤ end ≤ 599. Up to 10 items.</p>
     */
    public void setHealthyHttpStatusRanges(String [] HealthyHttpStatusRanges) {
        this.HealthyHttpStatusRanges = HealthyHttpStatusRanges;
    }

    /**
     * Get <p>Custom status code array for health checks. 200 ≤ code ≤ 599. Up to 20 items.</p> 
     * @return HealthyHttpStatuses <p>Custom status code array for health checks. 200 ≤ code ≤ 599. Up to 20 items.</p>
     */
    public Long [] getHealthyHttpStatuses() {
        return this.HealthyHttpStatuses;
    }

    /**
     * Set <p>Custom status code array for health checks. 200 ≤ code ≤ 599. Up to 20 items.</p>
     * @param HealthyHttpStatuses <p>Custom status code array for health checks. 200 ≤ code ≤ 599. Up to 20 items.</p>
     */
    public void setHealthyHttpStatuses(Long [] HealthyHttpStatuses) {
        this.HealthyHttpStatuses = HealthyHttpStatuses;
    }

    /**
     * Get <p>Status code mode.</p><p>Enumeration values:</p><ul><li>default: Built-in default determination (2xx). Non-empty sets are not accepted.</li><li>custom: Custom set. An empty set means no match. If not passed, the existing value is retained.</li></ul> 
     * @return HealthyStatusMode <p>Status code mode.</p><p>Enumeration values:</p><ul><li>default: Built-in default determination (2xx). Non-empty sets are not accepted.</li><li>custom: Custom set. An empty set means no match. If not passed, the existing value is retained.</li></ul>
     */
    public String getHealthyStatusMode() {
        return this.HealthyStatusMode;
    }

    /**
     * Set <p>Status code mode.</p><p>Enumeration values:</p><ul><li>default: Built-in default determination (2xx). Non-empty sets are not accepted.</li><li>custom: Custom set. An empty set means no match. If not passed, the existing value is retained.</li></ul>
     * @param HealthyStatusMode <p>Status code mode.</p><p>Enumeration values:</p><ul><li>default: Built-in default determination (2xx). Non-empty sets are not accepted.</li><li>custom: Custom set. An empty set means no match. If not passed, the existing value is retained.</li></ul>
     */
    public void setHealthyStatusMode(String HealthyStatusMode) {
        this.HealthyStatusMode = HealthyStatusMode;
    }

    public AIGWHealthCheckSetting() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWHealthCheckSetting(AIGWHealthCheckSetting source) {
        if (source.HealthCheckType != null) {
            this.HealthCheckType = new String(source.HealthCheckType);
        }
        if (source.HealthCheckIntervalSecond != null) {
            this.HealthCheckIntervalSecond = new Long(source.HealthCheckIntervalSecond);
        }
        if (source.HealthCheckTimeout != null) {
            this.HealthCheckTimeout = new Long(source.HealthCheckTimeout);
        }
        if (source.HealthCheckFailThreshold != null) {
            this.HealthCheckFailThreshold = new Long(source.HealthCheckFailThreshold);
        }
        if (source.HealthCheckRecoverThreshold != null) {
            this.HealthCheckRecoverThreshold = new Long(source.HealthCheckRecoverThreshold);
        }
        if (source.HealthCheckPath != null) {
            this.HealthCheckPath = new String(source.HealthCheckPath);
        }
        if (source.HealthCheckMethod != null) {
            this.HealthCheckMethod = new String(source.HealthCheckMethod);
        }
        if (source.HealthyHttpStatusRanges != null) {
            this.HealthyHttpStatusRanges = new String[source.HealthyHttpStatusRanges.length];
            for (int i = 0; i < source.HealthyHttpStatusRanges.length; i++) {
                this.HealthyHttpStatusRanges[i] = new String(source.HealthyHttpStatusRanges[i]);
            }
        }
        if (source.HealthyHttpStatuses != null) {
            this.HealthyHttpStatuses = new Long[source.HealthyHttpStatuses.length];
            for (int i = 0; i < source.HealthyHttpStatuses.length; i++) {
                this.HealthyHttpStatuses[i] = new Long(source.HealthyHttpStatuses[i]);
            }
        }
        if (source.HealthyStatusMode != null) {
            this.HealthyStatusMode = new String(source.HealthyStatusMode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "HealthCheckType", this.HealthCheckType);
        this.setParamSimple(map, prefix + "HealthCheckIntervalSecond", this.HealthCheckIntervalSecond);
        this.setParamSimple(map, prefix + "HealthCheckTimeout", this.HealthCheckTimeout);
        this.setParamSimple(map, prefix + "HealthCheckFailThreshold", this.HealthCheckFailThreshold);
        this.setParamSimple(map, prefix + "HealthCheckRecoverThreshold", this.HealthCheckRecoverThreshold);
        this.setParamSimple(map, prefix + "HealthCheckPath", this.HealthCheckPath);
        this.setParamSimple(map, prefix + "HealthCheckMethod", this.HealthCheckMethod);
        this.setParamArraySimple(map, prefix + "HealthyHttpStatusRanges.", this.HealthyHttpStatusRanges);
        this.setParamArraySimple(map, prefix + "HealthyHttpStatuses.", this.HealthyHttpStatuses);
        this.setParamSimple(map, prefix + "HealthyStatusMode", this.HealthyStatusMode);

    }
}

