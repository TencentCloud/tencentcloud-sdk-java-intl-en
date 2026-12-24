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

public class AIGWMCPUpstreamInfoDetail extends AbstractModel {

    /**
    * <p>Registry source ID.</p>
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * <p>Registry source name. This parameter is not required in the request and is only returned in the response.</p>
    */
    @SerializedName("SourceName")
    @Expose
    private String SourceName;

    /**
    * <p>Namespace.</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * <p>Service id.</p>
    */
    @SerializedName("MCPServerId")
    @Expose
    private String MCPServerId;

    /**
    * <p>Protocol. This parameter is required when UpstreamType is Registry.</p><ul><li>http</li><li>https</li></ul>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>Domain name or ip.</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>Port.</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>Service id.</p>
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * <p>Service name.</p>
    */
    @SerializedName("ServiceName")
    @Expose
    private String ServiceName;

    /**
    * <p>Service group.</p>
    */
    @SerializedName("ServiceGroup")
    @Expose
    private String ServiceGroup;

    /**
    * <p>mcp endpoint</p>
    */
    @SerializedName("MCPEndpoint")
    @Expose
    private String MCPEndpoint;

    /**
    * <p>SSE message path.</p>
    */
    @SerializedName("MessageEndpoint")
    @Expose
    private String MessageEndpoint;

    /**
    * <p>TLS configuration.</p>
    */
    @SerializedName("TLSConfig")
    @Expose
    private AIGWUpstreamTLSConfig TLSConfig;

    /**
     * Get <p>Registry source ID.</p> 
     * @return SourceId <p>Registry source ID.</p>
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set <p>Registry source ID.</p>
     * @param SourceId <p>Registry source ID.</p>
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get <p>Registry source name. This parameter is not required in the request and is only returned in the response.</p> 
     * @return SourceName <p>Registry source name. This parameter is not required in the request and is only returned in the response.</p>
     */
    public String getSourceName() {
        return this.SourceName;
    }

    /**
     * Set <p>Registry source name. This parameter is not required in the request and is only returned in the response.</p>
     * @param SourceName <p>Registry source name. This parameter is not required in the request and is only returned in the response.</p>
     */
    public void setSourceName(String SourceName) {
        this.SourceName = SourceName;
    }

    /**
     * Get <p>Namespace.</p> 
     * @return Namespace <p>Namespace.</p>
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>Namespace.</p>
     * @param Namespace <p>Namespace.</p>
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get <p>Service id.</p> 
     * @return MCPServerId <p>Service id.</p>
     */
    public String getMCPServerId() {
        return this.MCPServerId;
    }

    /**
     * Set <p>Service id.</p>
     * @param MCPServerId <p>Service id.</p>
     */
    public void setMCPServerId(String MCPServerId) {
        this.MCPServerId = MCPServerId;
    }

    /**
     * Get <p>Protocol. This parameter is required when UpstreamType is Registry.</p><ul><li>http</li><li>https</li></ul> 
     * @return Protocol <p>Protocol. This parameter is required when UpstreamType is Registry.</p><ul><li>http</li><li>https</li></ul>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>Protocol. This parameter is required when UpstreamType is Registry.</p><ul><li>http</li><li>https</li></ul>
     * @param Protocol <p>Protocol. This parameter is required when UpstreamType is Registry.</p><ul><li>http</li><li>https</li></ul>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>Domain name or ip.</p> 
     * @return Host <p>Domain name or ip.</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>Domain name or ip.</p>
     * @param Host <p>Domain name or ip.</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>Port.</p> 
     * @return Port <p>Port.</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>Port.</p>
     * @param Port <p>Port.</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>Service id.</p> 
     * @return ServiceId <p>Service id.</p>
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set <p>Service id.</p>
     * @param ServiceId <p>Service id.</p>
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get <p>Service name.</p> 
     * @return ServiceName <p>Service name.</p>
     */
    public String getServiceName() {
        return this.ServiceName;
    }

    /**
     * Set <p>Service name.</p>
     * @param ServiceName <p>Service name.</p>
     */
    public void setServiceName(String ServiceName) {
        this.ServiceName = ServiceName;
    }

    /**
     * Get <p>Service group.</p> 
     * @return ServiceGroup <p>Service group.</p>
     */
    public String getServiceGroup() {
        return this.ServiceGroup;
    }

    /**
     * Set <p>Service group.</p>
     * @param ServiceGroup <p>Service group.</p>
     */
    public void setServiceGroup(String ServiceGroup) {
        this.ServiceGroup = ServiceGroup;
    }

    /**
     * Get <p>mcp endpoint</p> 
     * @return MCPEndpoint <p>mcp endpoint</p>
     */
    public String getMCPEndpoint() {
        return this.MCPEndpoint;
    }

    /**
     * Set <p>mcp endpoint</p>
     * @param MCPEndpoint <p>mcp endpoint</p>
     */
    public void setMCPEndpoint(String MCPEndpoint) {
        this.MCPEndpoint = MCPEndpoint;
    }

    /**
     * Get <p>SSE message path.</p> 
     * @return MessageEndpoint <p>SSE message path.</p>
     */
    public String getMessageEndpoint() {
        return this.MessageEndpoint;
    }

    /**
     * Set <p>SSE message path.</p>
     * @param MessageEndpoint <p>SSE message path.</p>
     */
    public void setMessageEndpoint(String MessageEndpoint) {
        this.MessageEndpoint = MessageEndpoint;
    }

    /**
     * Get <p>TLS configuration.</p> 
     * @return TLSConfig <p>TLS configuration.</p>
     */
    public AIGWUpstreamTLSConfig getTLSConfig() {
        return this.TLSConfig;
    }

    /**
     * Set <p>TLS configuration.</p>
     * @param TLSConfig <p>TLS configuration.</p>
     */
    public void setTLSConfig(AIGWUpstreamTLSConfig TLSConfig) {
        this.TLSConfig = TLSConfig;
    }

    public AIGWMCPUpstreamInfoDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPUpstreamInfoDetail(AIGWMCPUpstreamInfoDetail source) {
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.SourceName != null) {
            this.SourceName = new String(source.SourceName);
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
        if (source.MCPServerId != null) {
            this.MCPServerId = new String(source.MCPServerId);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.ServiceName != null) {
            this.ServiceName = new String(source.ServiceName);
        }
        if (source.ServiceGroup != null) {
            this.ServiceGroup = new String(source.ServiceGroup);
        }
        if (source.MCPEndpoint != null) {
            this.MCPEndpoint = new String(source.MCPEndpoint);
        }
        if (source.MessageEndpoint != null) {
            this.MessageEndpoint = new String(source.MessageEndpoint);
        }
        if (source.TLSConfig != null) {
            this.TLSConfig = new AIGWUpstreamTLSConfig(source.TLSConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamSimple(map, prefix + "SourceName", this.SourceName);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "MCPServerId", this.MCPServerId);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamSimple(map, prefix + "ServiceName", this.ServiceName);
        this.setParamSimple(map, prefix + "ServiceGroup", this.ServiceGroup);
        this.setParamSimple(map, prefix + "MCPEndpoint", this.MCPEndpoint);
        this.setParamSimple(map, prefix + "MessageEndpoint", this.MessageEndpoint);
        this.setParamObj(map, prefix + "TLSConfig.", this.TLSConfig);

    }
}

