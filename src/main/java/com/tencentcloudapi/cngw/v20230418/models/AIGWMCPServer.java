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

public class AIGWMCPServer extends AbstractModel {

    /**
    * <p>MCP Server ID</p>
    */
    @SerializedName("ServerId")
    @Expose
    private String ServerId;

    /**
    * <p>MCP Server name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>MCP Server type. Valid values: MCP/Rest2MCP.</p>
    */
    @SerializedName("ServerType")
    @Expose
    private String ServerType;

    /**
    * <p>Protocol type. Valid values: StreamableHttp.</p>
    */
    @SerializedName("Transport")
    @Expose
    private String Transport;

    /**
    * <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li></ul>
    */
    @SerializedName("UpstreamType")
    @Expose
    private String UpstreamType;

    /**
    * <p>Display name.</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>Endpoint provided by MCP to clients.</p>
    */
    @SerializedName("MCPEndpoint")
    @Expose
    private String MCPEndpoint;

    /**
    * <p>Registry source information.</p>
    */
    @SerializedName("UpstreamInfo")
    @Expose
    private AIGWMCPUpstreamInfoDetail UpstreamInfo;

    /**
    * <p>Session configuration.</p>
    */
    @SerializedName("SessionConfig")
    @Expose
    private AIGWMCPSessionConfig SessionConfig;

    /**
    * <p>Timeout period, in milliseconds.</p>
    */
    @SerializedName("Timeout")
    @Expose
    private Long Timeout;

    /**
    * <p>Number of retries after failure.</p>
    */
    @SerializedName("RetryCount")
    @Expose
    private Long RetryCount;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Update time.</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Running status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li><li>Error: Error</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Whether to enable health check.</p>
    */
    @SerializedName("EnableHealthCheck")
    @Expose
    private Boolean EnableHealthCheck;

    /**
    * <p>Health check configuration.</p>
    */
    @SerializedName("HealthCheck")
    @Expose
    private AIGWHealthCheckSetting HealthCheck;

    /**
    * <p>Limit on the number of tools in a Tool group.</p>
    */
    @SerializedName("ToolCountLimit")
    @Expose
    private Long ToolCountLimit;

    /**
    * <p>Policy for handling tool naming conflicts within a Tool group.</p><p>Enumeration values:</p><ul><li>AutoPrefix: Auto prefix</li><li>Reject: Reject</li></ul>
    */
    @SerializedName("ConflictStrategy")
    @Expose
    private String ConflictStrategy;

    /**
    * <p>MCP market publishing status.</p><p>Enumeration values:</p><ul><li>None: Unpublished</li><li>Published: Published</li></ul>
    */
    @SerializedName("MarketStatus")
    @Expose
    private String MarketStatus;

    /**
    * <p>Whether to enable the feature of retaining the original Host.</p>
    */
    @SerializedName("PreserveHost")
    @Expose
    private Boolean PreserveHost;

    /**
    * <p>Log collection configuration.</p>
    */
    @SerializedName("LogConfig")
    @Expose
    private AIGWLogConfig LogConfig;

    /**
    * <p>Service-level parameter rewriting rule.</p>
    */
    @SerializedName("ParamRewriteConfig")
    @Expose
    private AIGWMCPServerParamRewriteConfig ParamRewriteConfig;

    /**
    * <p>Gateway signature verification configuration.</p>
    */
    @SerializedName("GatewayVerifyConfig")
    @Expose
    private AIGWGatewayVerifyConfig GatewayVerifyConfig;

    /**
    * <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>text/event-stream: Streaming transmission</li></ul>
    */
    @SerializedName("ResponseContentType")
    @Expose
    private String ResponseContentType;

    /**
    * <p>Database mapping configuration.</p>
    */
    @SerializedName("MappingConfig")
    @Expose
    private AIGWDBMappingConfig MappingConfig;

    /**
     * Get <p>MCP Server ID</p> 
     * @return ServerId <p>MCP Server ID</p>
     */
    public String getServerId() {
        return this.ServerId;
    }

    /**
     * Set <p>MCP Server ID</p>
     * @param ServerId <p>MCP Server ID</p>
     */
    public void setServerId(String ServerId) {
        this.ServerId = ServerId;
    }

    /**
     * Get <p>MCP Server name.</p> 
     * @return Name <p>MCP Server name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>MCP Server name.</p>
     * @param Name <p>MCP Server name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>MCP Server type. Valid values: MCP/Rest2MCP.</p> 
     * @return ServerType <p>MCP Server type. Valid values: MCP/Rest2MCP.</p>
     */
    public String getServerType() {
        return this.ServerType;
    }

    /**
     * Set <p>MCP Server type. Valid values: MCP/Rest2MCP.</p>
     * @param ServerType <p>MCP Server type. Valid values: MCP/Rest2MCP.</p>
     */
    public void setServerType(String ServerType) {
        this.ServerType = ServerType;
    }

    /**
     * Get <p>Protocol type. Valid values: StreamableHttp.</p> 
     * @return Transport <p>Protocol type. Valid values: StreamableHttp.</p>
     */
    public String getTransport() {
        return this.Transport;
    }

    /**
     * Set <p>Protocol type. Valid values: StreamableHttp.</p>
     * @param Transport <p>Protocol type. Valid values: StreamableHttp.</p>
     */
    public void setTransport(String Transport) {
        this.Transport = Transport;
    }

    /**
     * Get <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li></ul> 
     * @return UpstreamType <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li></ul>
     */
    public String getUpstreamType() {
        return this.UpstreamType;
    }

    /**
     * Set <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li></ul>
     * @param UpstreamType <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li></ul>
     */
    public void setUpstreamType(String UpstreamType) {
        this.UpstreamType = UpstreamType;
    }

    /**
     * Get <p>Display name.</p> 
     * @return DisplayName <p>Display name.</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>Display name.</p>
     * @param DisplayName <p>Display name.</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>Endpoint provided by MCP to clients.</p> 
     * @return MCPEndpoint <p>Endpoint provided by MCP to clients.</p>
     */
    public String getMCPEndpoint() {
        return this.MCPEndpoint;
    }

    /**
     * Set <p>Endpoint provided by MCP to clients.</p>
     * @param MCPEndpoint <p>Endpoint provided by MCP to clients.</p>
     */
    public void setMCPEndpoint(String MCPEndpoint) {
        this.MCPEndpoint = MCPEndpoint;
    }

    /**
     * Get <p>Registry source information.</p> 
     * @return UpstreamInfo <p>Registry source information.</p>
     */
    public AIGWMCPUpstreamInfoDetail getUpstreamInfo() {
        return this.UpstreamInfo;
    }

    /**
     * Set <p>Registry source information.</p>
     * @param UpstreamInfo <p>Registry source information.</p>
     */
    public void setUpstreamInfo(AIGWMCPUpstreamInfoDetail UpstreamInfo) {
        this.UpstreamInfo = UpstreamInfo;
    }

    /**
     * Get <p>Session configuration.</p> 
     * @return SessionConfig <p>Session configuration.</p>
     */
    public AIGWMCPSessionConfig getSessionConfig() {
        return this.SessionConfig;
    }

    /**
     * Set <p>Session configuration.</p>
     * @param SessionConfig <p>Session configuration.</p>
     */
    public void setSessionConfig(AIGWMCPSessionConfig SessionConfig) {
        this.SessionConfig = SessionConfig;
    }

    /**
     * Get <p>Timeout period, in milliseconds.</p> 
     * @return Timeout <p>Timeout period, in milliseconds.</p>
     */
    public Long getTimeout() {
        return this.Timeout;
    }

    /**
     * Set <p>Timeout period, in milliseconds.</p>
     * @param Timeout <p>Timeout period, in milliseconds.</p>
     */
    public void setTimeout(Long Timeout) {
        this.Timeout = Timeout;
    }

    /**
     * Get <p>Number of retries after failure.</p> 
     * @return RetryCount <p>Number of retries after failure.</p>
     */
    public Long getRetryCount() {
        return this.RetryCount;
    }

    /**
     * Set <p>Number of retries after failure.</p>
     * @param RetryCount <p>Number of retries after failure.</p>
     */
    public void setRetryCount(Long RetryCount) {
        this.RetryCount = RetryCount;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Update time.</p> 
     * @return UpdateTime <p>Update time.</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update time.</p>
     * @param UpdateTime <p>Update time.</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Running status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li><li>Error: Error</li></ul> 
     * @return Status <p>Running status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li><li>Error: Error</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Running status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li><li>Error: Error</li></ul>
     * @param Status <p>Running status.</p><p>Enumeration values:</p><ul><li>Online: Online</li><li>Offline: Offline</li><li>Error: Error</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Whether to enable health check.</p> 
     * @return EnableHealthCheck <p>Whether to enable health check.</p>
     */
    public Boolean getEnableHealthCheck() {
        return this.EnableHealthCheck;
    }

    /**
     * Set <p>Whether to enable health check.</p>
     * @param EnableHealthCheck <p>Whether to enable health check.</p>
     */
    public void setEnableHealthCheck(Boolean EnableHealthCheck) {
        this.EnableHealthCheck = EnableHealthCheck;
    }

    /**
     * Get <p>Health check configuration.</p> 
     * @return HealthCheck <p>Health check configuration.</p>
     */
    public AIGWHealthCheckSetting getHealthCheck() {
        return this.HealthCheck;
    }

    /**
     * Set <p>Health check configuration.</p>
     * @param HealthCheck <p>Health check configuration.</p>
     */
    public void setHealthCheck(AIGWHealthCheckSetting HealthCheck) {
        this.HealthCheck = HealthCheck;
    }

    /**
     * Get <p>Limit on the number of tools in a Tool group.</p> 
     * @return ToolCountLimit <p>Limit on the number of tools in a Tool group.</p>
     */
    public Long getToolCountLimit() {
        return this.ToolCountLimit;
    }

    /**
     * Set <p>Limit on the number of tools in a Tool group.</p>
     * @param ToolCountLimit <p>Limit on the number of tools in a Tool group.</p>
     */
    public void setToolCountLimit(Long ToolCountLimit) {
        this.ToolCountLimit = ToolCountLimit;
    }

    /**
     * Get <p>Policy for handling tool naming conflicts within a Tool group.</p><p>Enumeration values:</p><ul><li>AutoPrefix: Auto prefix</li><li>Reject: Reject</li></ul> 
     * @return ConflictStrategy <p>Policy for handling tool naming conflicts within a Tool group.</p><p>Enumeration values:</p><ul><li>AutoPrefix: Auto prefix</li><li>Reject: Reject</li></ul>
     */
    public String getConflictStrategy() {
        return this.ConflictStrategy;
    }

    /**
     * Set <p>Policy for handling tool naming conflicts within a Tool group.</p><p>Enumeration values:</p><ul><li>AutoPrefix: Auto prefix</li><li>Reject: Reject</li></ul>
     * @param ConflictStrategy <p>Policy for handling tool naming conflicts within a Tool group.</p><p>Enumeration values:</p><ul><li>AutoPrefix: Auto prefix</li><li>Reject: Reject</li></ul>
     */
    public void setConflictStrategy(String ConflictStrategy) {
        this.ConflictStrategy = ConflictStrategy;
    }

    /**
     * Get <p>MCP market publishing status.</p><p>Enumeration values:</p><ul><li>None: Unpublished</li><li>Published: Published</li></ul> 
     * @return MarketStatus <p>MCP market publishing status.</p><p>Enumeration values:</p><ul><li>None: Unpublished</li><li>Published: Published</li></ul>
     */
    public String getMarketStatus() {
        return this.MarketStatus;
    }

    /**
     * Set <p>MCP market publishing status.</p><p>Enumeration values:</p><ul><li>None: Unpublished</li><li>Published: Published</li></ul>
     * @param MarketStatus <p>MCP market publishing status.</p><p>Enumeration values:</p><ul><li>None: Unpublished</li><li>Published: Published</li></ul>
     */
    public void setMarketStatus(String MarketStatus) {
        this.MarketStatus = MarketStatus;
    }

    /**
     * Get <p>Whether to enable the feature of retaining the original Host.</p> 
     * @return PreserveHost <p>Whether to enable the feature of retaining the original Host.</p>
     */
    public Boolean getPreserveHost() {
        return this.PreserveHost;
    }

    /**
     * Set <p>Whether to enable the feature of retaining the original Host.</p>
     * @param PreserveHost <p>Whether to enable the feature of retaining the original Host.</p>
     */
    public void setPreserveHost(Boolean PreserveHost) {
        this.PreserveHost = PreserveHost;
    }

    /**
     * Get <p>Log collection configuration.</p> 
     * @return LogConfig <p>Log collection configuration.</p>
     */
    public AIGWLogConfig getLogConfig() {
        return this.LogConfig;
    }

    /**
     * Set <p>Log collection configuration.</p>
     * @param LogConfig <p>Log collection configuration.</p>
     */
    public void setLogConfig(AIGWLogConfig LogConfig) {
        this.LogConfig = LogConfig;
    }

    /**
     * Get <p>Service-level parameter rewriting rule.</p> 
     * @return ParamRewriteConfig <p>Service-level parameter rewriting rule.</p>
     */
    public AIGWMCPServerParamRewriteConfig getParamRewriteConfig() {
        return this.ParamRewriteConfig;
    }

    /**
     * Set <p>Service-level parameter rewriting rule.</p>
     * @param ParamRewriteConfig <p>Service-level parameter rewriting rule.</p>
     */
    public void setParamRewriteConfig(AIGWMCPServerParamRewriteConfig ParamRewriteConfig) {
        this.ParamRewriteConfig = ParamRewriteConfig;
    }

    /**
     * Get <p>Gateway signature verification configuration.</p> 
     * @return GatewayVerifyConfig <p>Gateway signature verification configuration.</p>
     */
    public AIGWGatewayVerifyConfig getGatewayVerifyConfig() {
        return this.GatewayVerifyConfig;
    }

    /**
     * Set <p>Gateway signature verification configuration.</p>
     * @param GatewayVerifyConfig <p>Gateway signature verification configuration.</p>
     */
    public void setGatewayVerifyConfig(AIGWGatewayVerifyConfig GatewayVerifyConfig) {
        this.GatewayVerifyConfig = GatewayVerifyConfig;
    }

    /**
     * Get <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>text/event-stream: Streaming transmission</li></ul> 
     * @return ResponseContentType <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>text/event-stream: Streaming transmission</li></ul>
     */
    public String getResponseContentType() {
        return this.ResponseContentType;
    }

    /**
     * Set <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>text/event-stream: Streaming transmission</li></ul>
     * @param ResponseContentType <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>application/json: json format</li><li>text/event-stream: Streaming transmission</li></ul>
     */
    public void setResponseContentType(String ResponseContentType) {
        this.ResponseContentType = ResponseContentType;
    }

    /**
     * Get <p>Database mapping configuration.</p> 
     * @return MappingConfig <p>Database mapping configuration.</p>
     */
    public AIGWDBMappingConfig getMappingConfig() {
        return this.MappingConfig;
    }

    /**
     * Set <p>Database mapping configuration.</p>
     * @param MappingConfig <p>Database mapping configuration.</p>
     */
    public void setMappingConfig(AIGWDBMappingConfig MappingConfig) {
        this.MappingConfig = MappingConfig;
    }

    public AIGWMCPServer() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPServer(AIGWMCPServer source) {
        if (source.ServerId != null) {
            this.ServerId = new String(source.ServerId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ServerType != null) {
            this.ServerType = new String(source.ServerType);
        }
        if (source.Transport != null) {
            this.Transport = new String(source.Transport);
        }
        if (source.UpstreamType != null) {
            this.UpstreamType = new String(source.UpstreamType);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.MCPEndpoint != null) {
            this.MCPEndpoint = new String(source.MCPEndpoint);
        }
        if (source.UpstreamInfo != null) {
            this.UpstreamInfo = new AIGWMCPUpstreamInfoDetail(source.UpstreamInfo);
        }
        if (source.SessionConfig != null) {
            this.SessionConfig = new AIGWMCPSessionConfig(source.SessionConfig);
        }
        if (source.Timeout != null) {
            this.Timeout = new Long(source.Timeout);
        }
        if (source.RetryCount != null) {
            this.RetryCount = new Long(source.RetryCount);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.EnableHealthCheck != null) {
            this.EnableHealthCheck = new Boolean(source.EnableHealthCheck);
        }
        if (source.HealthCheck != null) {
            this.HealthCheck = new AIGWHealthCheckSetting(source.HealthCheck);
        }
        if (source.ToolCountLimit != null) {
            this.ToolCountLimit = new Long(source.ToolCountLimit);
        }
        if (source.ConflictStrategy != null) {
            this.ConflictStrategy = new String(source.ConflictStrategy);
        }
        if (source.MarketStatus != null) {
            this.MarketStatus = new String(source.MarketStatus);
        }
        if (source.PreserveHost != null) {
            this.PreserveHost = new Boolean(source.PreserveHost);
        }
        if (source.LogConfig != null) {
            this.LogConfig = new AIGWLogConfig(source.LogConfig);
        }
        if (source.ParamRewriteConfig != null) {
            this.ParamRewriteConfig = new AIGWMCPServerParamRewriteConfig(source.ParamRewriteConfig);
        }
        if (source.GatewayVerifyConfig != null) {
            this.GatewayVerifyConfig = new AIGWGatewayVerifyConfig(source.GatewayVerifyConfig);
        }
        if (source.ResponseContentType != null) {
            this.ResponseContentType = new String(source.ResponseContentType);
        }
        if (source.MappingConfig != null) {
            this.MappingConfig = new AIGWDBMappingConfig(source.MappingConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServerId", this.ServerId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ServerType", this.ServerType);
        this.setParamSimple(map, prefix + "Transport", this.Transport);
        this.setParamSimple(map, prefix + "UpstreamType", this.UpstreamType);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "MCPEndpoint", this.MCPEndpoint);
        this.setParamObj(map, prefix + "UpstreamInfo.", this.UpstreamInfo);
        this.setParamObj(map, prefix + "SessionConfig.", this.SessionConfig);
        this.setParamSimple(map, prefix + "Timeout", this.Timeout);
        this.setParamSimple(map, prefix + "RetryCount", this.RetryCount);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "EnableHealthCheck", this.EnableHealthCheck);
        this.setParamObj(map, prefix + "HealthCheck.", this.HealthCheck);
        this.setParamSimple(map, prefix + "ToolCountLimit", this.ToolCountLimit);
        this.setParamSimple(map, prefix + "ConflictStrategy", this.ConflictStrategy);
        this.setParamSimple(map, prefix + "MarketStatus", this.MarketStatus);
        this.setParamSimple(map, prefix + "PreserveHost", this.PreserveHost);
        this.setParamObj(map, prefix + "LogConfig.", this.LogConfig);
        this.setParamObj(map, prefix + "ParamRewriteConfig.", this.ParamRewriteConfig);
        this.setParamObj(map, prefix + "GatewayVerifyConfig.", this.GatewayVerifyConfig);
        this.setParamSimple(map, prefix + "ResponseContentType", this.ResponseContentType);
        this.setParamObj(map, prefix + "MappingConfig.", this.MappingConfig);

    }
}

