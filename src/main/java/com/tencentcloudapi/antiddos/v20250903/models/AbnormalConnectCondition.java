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
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AbnormalConnectCondition extends AbstractModel {

    /**
    * <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 100]</p>
    */
    @SerializedName("SynRatioThreshold")
    @Expose
    private Long SynRatioThreshold;

    /**
    * <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p>
    */
    @SerializedName("SynCountThreshold")
    @Expose
    private Long SynCountThreshold;

    /**
    * <p>Connection timeout (in seconds). 0 indicates that the check is disabled. If no data is received within the configured timeout period, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p>
    */
    @SerializedName("ConnectTimeout")
    @Expose
    private Long ConnectTimeout;

    /**
    * <p>Whether to enable empty connection protection. If a large number of empty connections are associated with the same client, they are considered abnormal connections.</p><p>Valid values:</p><ul><li>on: Enable</li><li>off: Disable</li></ul>
    */
    @SerializedName("EmptyConnection")
    @Expose
    private String EmptyConnection;

    /**
     * Get <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 100]</p> 
     * @return SynRatioThreshold <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 100]</p>
     */
    public Long getSynRatioThreshold() {
        return this.SynRatioThreshold;
    }

    /**
     * Set <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 100]</p>
     * @param SynRatioThreshold <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 100]</p>
     */
    public void setSynRatioThreshold(Long SynRatioThreshold) {
        this.SynRatioThreshold = SynRatioThreshold;
    }

    /**
     * Get <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p> 
     * @return SynCountThreshold <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p>
     */
    public Long getSynCountThreshold() {
        return this.SynCountThreshold;
    }

    /**
     * Set <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p>
     * @param SynCountThreshold <p>SYN packet ratio threshold (percentage). 0 indicates that the check is disabled. If the SYN packet ratio in a connection exceeds the configured threshold, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p>
     */
    public void setSynCountThreshold(Long SynCountThreshold) {
        this.SynCountThreshold = SynCountThreshold;
    }

    /**
     * Get <p>Connection timeout (in seconds). 0 indicates that the check is disabled. If no data is received within the configured timeout period, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p> 
     * @return ConnectTimeout <p>Connection timeout (in seconds). 0 indicates that the check is disabled. If no data is received within the configured timeout period, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p>
     */
    public Long getConnectTimeout() {
        return this.ConnectTimeout;
    }

    /**
     * Set <p>Connection timeout (in seconds). 0 indicates that the check is disabled. If no data is received within the configured timeout period, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p>
     * @param ConnectTimeout <p>Connection timeout (in seconds). 0 indicates that the check is disabled. If no data is received within the configured timeout period, the connection is considered abnormal.</p><p>Valid range: [0, 65535]</p>
     */
    public void setConnectTimeout(Long ConnectTimeout) {
        this.ConnectTimeout = ConnectTimeout;
    }

    /**
     * Get <p>Whether to enable empty connection protection. If a large number of empty connections are associated with the same client, they are considered abnormal connections.</p><p>Valid values:</p><ul><li>on: Enable</li><li>off: Disable</li></ul> 
     * @return EmptyConnection <p>Whether to enable empty connection protection. If a large number of empty connections are associated with the same client, they are considered abnormal connections.</p><p>Valid values:</p><ul><li>on: Enable</li><li>off: Disable</li></ul>
     */
    public String getEmptyConnection() {
        return this.EmptyConnection;
    }

    /**
     * Set <p>Whether to enable empty connection protection. If a large number of empty connections are associated with the same client, they are considered abnormal connections.</p><p>Valid values:</p><ul><li>on: Enable</li><li>off: Disable</li></ul>
     * @param EmptyConnection <p>Whether to enable empty connection protection. If a large number of empty connections are associated with the same client, they are considered abnormal connections.</p><p>Valid values:</p><ul><li>on: Enable</li><li>off: Disable</li></ul>
     */
    public void setEmptyConnection(String EmptyConnection) {
        this.EmptyConnection = EmptyConnection;
    }

    public AbnormalConnectCondition() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AbnormalConnectCondition(AbnormalConnectCondition source) {
        if (source.SynRatioThreshold != null) {
            this.SynRatioThreshold = new Long(source.SynRatioThreshold);
        }
        if (source.SynCountThreshold != null) {
            this.SynCountThreshold = new Long(source.SynCountThreshold);
        }
        if (source.ConnectTimeout != null) {
            this.ConnectTimeout = new Long(source.ConnectTimeout);
        }
        if (source.EmptyConnection != null) {
            this.EmptyConnection = new String(source.EmptyConnection);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SynRatioThreshold", this.SynRatioThreshold);
        this.setParamSimple(map, prefix + "SynCountThreshold", this.SynCountThreshold);
        this.setParamSimple(map, prefix + "ConnectTimeout", this.ConnectTimeout);
        this.setParamSimple(map, prefix + "EmptyConnection", this.EmptyConnection);

    }
}

