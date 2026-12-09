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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PortDetectInfo extends AbstractModel {

    /**
    * <p>Host address (ip or domain name)</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>Port</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>Protocol.</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>Status.</p><p>Valid values:</p><ul><li>open: Open</li><li>acl: Restricted access</li><li>close: Inaccessible</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Last discovery time</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>Host address (ip or domain name)</p> 
     * @return Host <p>Host address (ip or domain name)</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>Host address (ip or domain name)</p>
     * @param Host <p>Host address (ip or domain name)</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>Port</p> 
     * @return Port <p>Port</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>Port</p>
     * @param Port <p>Port</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>Protocol.</p> 
     * @return Protocol <p>Protocol.</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>Protocol.</p>
     * @param Protocol <p>Protocol.</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>Status.</p><p>Valid values:</p><ul><li>open: Open</li><li>acl: Restricted access</li><li>close: Inaccessible</li></ul> 
     * @return Status <p>Status.</p><p>Valid values:</p><ul><li>open: Open</li><li>acl: Restricted access</li><li>close: Inaccessible</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status.</p><p>Valid values:</p><ul><li>open: Open</li><li>acl: Restricted access</li><li>close: Inaccessible</li></ul>
     * @param Status <p>Status.</p><p>Valid values:</p><ul><li>open: Open</li><li>acl: Restricted access</li><li>close: Inaccessible</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Last discovery time</p> 
     * @return UpdateTime <p>Last discovery time</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Last discovery time</p>
     * @param UpdateTime <p>Last discovery time</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public PortDetectInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PortDetectInfo(PortDetectInfo source) {
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

