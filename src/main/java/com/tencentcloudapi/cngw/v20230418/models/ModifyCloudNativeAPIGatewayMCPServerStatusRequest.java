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

public class ModifyCloudNativeAPIGatewayMCPServerStatusRequest extends AbstractModel {

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>mcp server id</p>
    */
    @SerializedName("ServerId")
    @Expose
    private String ServerId;

    /**
    * <p>mcp server status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
     * Get <p>Instance ID.</p> 
     * @return GatewayId <p>Instance ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Instance ID.</p>
     * @param GatewayId <p>Instance ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>mcp server id</p> 
     * @return ServerId <p>mcp server id</p>
     */
    public String getServerId() {
        return this.ServerId;
    }

    /**
     * Set <p>mcp server id</p>
     * @param ServerId <p>mcp server id</p>
     */
    public void setServerId(String ServerId) {
        this.ServerId = ServerId;
    }

    /**
     * Get <p>mcp server status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li></ul> 
     * @return Status <p>mcp server status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>mcp server status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li></ul>
     * @param Status <p>mcp server status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    public ModifyCloudNativeAPIGatewayMCPServerStatusRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewayMCPServerStatusRequest(ModifyCloudNativeAPIGatewayMCPServerStatusRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ServerId != null) {
            this.ServerId = new String(source.ServerId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ServerId", this.ServerId);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

