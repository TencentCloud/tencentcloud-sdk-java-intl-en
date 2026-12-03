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

public class ConnectionProtectionConfig extends AbstractModel {

    /**
    * <p>Limit on the number of new connections per second from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
    */
    @SerializedName("SourceIPNewConnectionLimit")
    @Expose
    private Long SourceIPNewConnectionLimit;

    /**
    * <p>Limit on the number of concurrent connections from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
    */
    @SerializedName("SourceIPConcurrentConnectionLimit")
    @Expose
    private Long SourceIPConcurrentConnectionLimit;

    /**
    * <p>Limit on the number of new connections per second to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
    */
    @SerializedName("DestinationIPNewConnectionLimit")
    @Expose
    private Long DestinationIPNewConnectionLimit;

    /**
    * <p>Limit on the number of concurrent connections to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
    */
    @SerializedName("DestinationIPConcurrentConnectionLimit")
    @Expose
    private Long DestinationIPConcurrentConnectionLimit;

    /**
    * <p>Limit on abnormal connections from a source IP.</p>
    */
    @SerializedName("AbnormalConnectionLimit")
    @Expose
    private AbnormalConnectionLimit AbnormalConnectionLimit;

    /**
     * Get <p>Limit on the number of new connections per second from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p> 
     * @return SourceIPNewConnectionLimit <p>Limit on the number of new connections per second from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     */
    public Long getSourceIPNewConnectionLimit() {
        return this.SourceIPNewConnectionLimit;
    }

    /**
     * Set <p>Limit on the number of new connections per second from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     * @param SourceIPNewConnectionLimit <p>Limit on the number of new connections per second from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     */
    public void setSourceIPNewConnectionLimit(Long SourceIPNewConnectionLimit) {
        this.SourceIPNewConnectionLimit = SourceIPNewConnectionLimit;
    }

    /**
     * Get <p>Limit on the number of concurrent connections from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p> 
     * @return SourceIPConcurrentConnectionLimit <p>Limit on the number of concurrent connections from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     */
    public Long getSourceIPConcurrentConnectionLimit() {
        return this.SourceIPConcurrentConnectionLimit;
    }

    /**
     * Set <p>Limit on the number of concurrent connections from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     * @param SourceIPConcurrentConnectionLimit <p>Limit on the number of concurrent connections from a source IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     */
    public void setSourceIPConcurrentConnectionLimit(Long SourceIPConcurrentConnectionLimit) {
        this.SourceIPConcurrentConnectionLimit = SourceIPConcurrentConnectionLimit;
    }

    /**
     * Get <p>Limit on the number of new connections per second to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p> 
     * @return DestinationIPNewConnectionLimit <p>Limit on the number of new connections per second to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     */
    public Long getDestinationIPNewConnectionLimit() {
        return this.DestinationIPNewConnectionLimit;
    }

    /**
     * Set <p>Limit on the number of new connections per second to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     * @param DestinationIPNewConnectionLimit <p>Limit on the number of new connections per second to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     */
    public void setDestinationIPNewConnectionLimit(Long DestinationIPNewConnectionLimit) {
        this.DestinationIPNewConnectionLimit = DestinationIPNewConnectionLimit;
    }

    /**
     * Get <p>Limit on the number of concurrent connections to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p> 
     * @return DestinationIPConcurrentConnectionLimit <p>Limit on the number of concurrent connections to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     */
    public Long getDestinationIPConcurrentConnectionLimit() {
        return this.DestinationIPConcurrentConnectionLimit;
    }

    /**
     * Set <p>Limit on the number of concurrent connections to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     * @param DestinationIPConcurrentConnectionLimit <p>Limit on the number of concurrent connections to a destination IP. 0 indicates no limit (disabled), and a value greater than 0 enables the limit. New connections are limited after the threshold is reached.</p><p>Value range: [0, 4294967295]</p>
     */
    public void setDestinationIPConcurrentConnectionLimit(Long DestinationIPConcurrentConnectionLimit) {
        this.DestinationIPConcurrentConnectionLimit = DestinationIPConcurrentConnectionLimit;
    }

    /**
     * Get <p>Limit on abnormal connections from a source IP.</p> 
     * @return AbnormalConnectionLimit <p>Limit on abnormal connections from a source IP.</p>
     */
    public AbnormalConnectionLimit getAbnormalConnectionLimit() {
        return this.AbnormalConnectionLimit;
    }

    /**
     * Set <p>Limit on abnormal connections from a source IP.</p>
     * @param AbnormalConnectionLimit <p>Limit on abnormal connections from a source IP.</p>
     */
    public void setAbnormalConnectionLimit(AbnormalConnectionLimit AbnormalConnectionLimit) {
        this.AbnormalConnectionLimit = AbnormalConnectionLimit;
    }

    public ConnectionProtectionConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ConnectionProtectionConfig(ConnectionProtectionConfig source) {
        if (source.SourceIPNewConnectionLimit != null) {
            this.SourceIPNewConnectionLimit = new Long(source.SourceIPNewConnectionLimit);
        }
        if (source.SourceIPConcurrentConnectionLimit != null) {
            this.SourceIPConcurrentConnectionLimit = new Long(source.SourceIPConcurrentConnectionLimit);
        }
        if (source.DestinationIPNewConnectionLimit != null) {
            this.DestinationIPNewConnectionLimit = new Long(source.DestinationIPNewConnectionLimit);
        }
        if (source.DestinationIPConcurrentConnectionLimit != null) {
            this.DestinationIPConcurrentConnectionLimit = new Long(source.DestinationIPConcurrentConnectionLimit);
        }
        if (source.AbnormalConnectionLimit != null) {
            this.AbnormalConnectionLimit = new AbnormalConnectionLimit(source.AbnormalConnectionLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SourceIPNewConnectionLimit", this.SourceIPNewConnectionLimit);
        this.setParamSimple(map, prefix + "SourceIPConcurrentConnectionLimit", this.SourceIPConcurrentConnectionLimit);
        this.setParamSimple(map, prefix + "DestinationIPNewConnectionLimit", this.DestinationIPNewConnectionLimit);
        this.setParamSimple(map, prefix + "DestinationIPConcurrentConnectionLimit", this.DestinationIPConcurrentConnectionLimit);
        this.setParamObj(map, prefix + "AbnormalConnectionLimit.", this.AbnormalConnectionLimit);

    }
}

