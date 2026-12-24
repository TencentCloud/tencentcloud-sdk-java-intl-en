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

public class CreateCloudNativeAPIGatewayMCPServerRequest extends AbstractModel {

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Display name.</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>MCP service type.</p><p>Enumeration values:</p><ul><li>MCP: MCP</li><li>Rest2MCP: Rest2MCP</li><li>Database: Database</li></ul>
    */
    @SerializedName("ServerType")
    @Expose
    private String ServerType;

    /**
    * <p>Transport protocol: StreamableHttp or SSE.</p><p>Enumeration values:</p><ul><li>StreamableHttp: Streamable HTTP</li><li>SSE: Server-Sent Events</li></ul>
    */
    @SerializedName("Transport")
    @Expose
    private String Transport;

    /**
    * <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li><li>Database: Database</li></ul>
    */
    @SerializedName("UpstreamType")
    @Expose
    private String UpstreamType;

    /**
    * <p>Registry source information.</p>
    */
    @SerializedName("UpstreamInfo")
    @Expose
    private AIGWMCPUpstreamInfo UpstreamInfo;

    /**
    * <p>Session configuration.</p>
    */
    @SerializedName("SessionConfig")
    @Expose
    private AIGWMCPSessionConfig SessionConfig;

    /**
    * <p>Timeout period, in milliseconds. Maximum value: 60000.</p>
    */
    @SerializedName("Timeout")
    @Expose
    private Long Timeout;

    /**
    * <p>Number of retries. Maximum value: 3.</p>
    */
    @SerializedName("RetryCount")
    @Expose
    private Long RetryCount;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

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
    * <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>text/event-stream: Streaming transmission</li><li>application/json: json format</li></ul>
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
     * Get <p>Name.</p> 
     * @return Name <p>Name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name.</p>
     * @param Name <p>Name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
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
     * Get <p>MCP service type.</p><p>Enumeration values:</p><ul><li>MCP: MCP</li><li>Rest2MCP: Rest2MCP</li><li>Database: Database</li></ul> 
     * @return ServerType <p>MCP service type.</p><p>Enumeration values:</p><ul><li>MCP: MCP</li><li>Rest2MCP: Rest2MCP</li><li>Database: Database</li></ul>
     */
    public String getServerType() {
        return this.ServerType;
    }

    /**
     * Set <p>MCP service type.</p><p>Enumeration values:</p><ul><li>MCP: MCP</li><li>Rest2MCP: Rest2MCP</li><li>Database: Database</li></ul>
     * @param ServerType <p>MCP service type.</p><p>Enumeration values:</p><ul><li>MCP: MCP</li><li>Rest2MCP: Rest2MCP</li><li>Database: Database</li></ul>
     */
    public void setServerType(String ServerType) {
        this.ServerType = ServerType;
    }

    /**
     * Get <p>Transport protocol: StreamableHttp or SSE.</p><p>Enumeration values:</p><ul><li>StreamableHttp: Streamable HTTP</li><li>SSE: Server-Sent Events</li></ul> 
     * @return Transport <p>Transport protocol: StreamableHttp or SSE.</p><p>Enumeration values:</p><ul><li>StreamableHttp: Streamable HTTP</li><li>SSE: Server-Sent Events</li></ul>
     */
    public String getTransport() {
        return this.Transport;
    }

    /**
     * Set <p>Transport protocol: StreamableHttp or SSE.</p><p>Enumeration values:</p><ul><li>StreamableHttp: Streamable HTTP</li><li>SSE: Server-Sent Events</li></ul>
     * @param Transport <p>Transport protocol: StreamableHttp or SSE.</p><p>Enumeration values:</p><ul><li>StreamableHttp: Streamable HTTP</li><li>SSE: Server-Sent Events</li></ul>
     */
    public void setTransport(String Transport) {
        this.Transport = Transport;
    }

    /**
     * Get <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li><li>Database: Database</li></ul> 
     * @return UpstreamType <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li><li>Database: Database</li></ul>
     */
    public String getUpstreamType() {
        return this.UpstreamType;
    }

    /**
     * Set <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li><li>Database: Database</li></ul>
     * @param UpstreamType <p>Backend type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: MCP registry</li><li>Registry: Common registry</li><li>HostIP: Domain name or ip</li><li>VirtualMCPServer: Virtual MCP server</li><li>DNS: Private domain name</li><li>Kubernetes: Kubernetes service</li><li>Database: Database</li></ul>
     */
    public void setUpstreamType(String UpstreamType) {
        this.UpstreamType = UpstreamType;
    }

    /**
     * Get <p>Registry source information.</p> 
     * @return UpstreamInfo <p>Registry source information.</p>
     */
    public AIGWMCPUpstreamInfo getUpstreamInfo() {
        return this.UpstreamInfo;
    }

    /**
     * Set <p>Registry source information.</p>
     * @param UpstreamInfo <p>Registry source information.</p>
     */
    public void setUpstreamInfo(AIGWMCPUpstreamInfo UpstreamInfo) {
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
     * Get <p>Timeout period, in milliseconds. Maximum value: 60000.</p> 
     * @return Timeout <p>Timeout period, in milliseconds. Maximum value: 60000.</p>
     */
    public Long getTimeout() {
        return this.Timeout;
    }

    /**
     * Set <p>Timeout period, in milliseconds. Maximum value: 60000.</p>
     * @param Timeout <p>Timeout period, in milliseconds. Maximum value: 60000.</p>
     */
    public void setTimeout(Long Timeout) {
        this.Timeout = Timeout;
    }

    /**
     * Get <p>Number of retries. Maximum value: 3.</p> 
     * @return RetryCount <p>Number of retries. Maximum value: 3.</p>
     */
    public Long getRetryCount() {
        return this.RetryCount;
    }

    /**
     * Set <p>Number of retries. Maximum value: 3.</p>
     * @param RetryCount <p>Number of retries. Maximum value: 3.</p>
     */
    public void setRetryCount(Long RetryCount) {
        this.RetryCount = RetryCount;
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
     * Get <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>text/event-stream: Streaming transmission</li><li>application/json: json format</li></ul> 
     * @return ResponseContentType <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>text/event-stream: Streaming transmission</li><li>application/json: json format</li></ul>
     */
    public String getResponseContentType() {
        return this.ResponseContentType;
    }

    /**
     * Set <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>text/event-stream: Streaming transmission</li><li>application/json: json format</li></ul>
     * @param ResponseContentType <p>Response format of the Rest2MCP service.</p><p>Enumeration values:</p><ul><li>text/event-stream: Streaming transmission</li><li>application/json: json format</li></ul>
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

    public CreateCloudNativeAPIGatewayMCPServerRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayMCPServerRequest(CreateCloudNativeAPIGatewayMCPServerRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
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
        if (source.UpstreamInfo != null) {
            this.UpstreamInfo = new AIGWMCPUpstreamInfo(source.UpstreamInfo);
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
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.EnableHealthCheck != null) {
            this.EnableHealthCheck = new Boolean(source.EnableHealthCheck);
        }
        if (source.HealthCheck != null) {
            this.HealthCheck = new AIGWHealthCheckSetting(source.HealthCheck);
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
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "ServerType", this.ServerType);
        this.setParamSimple(map, prefix + "Transport", this.Transport);
        this.setParamSimple(map, prefix + "UpstreamType", this.UpstreamType);
        this.setParamObj(map, prefix + "UpstreamInfo.", this.UpstreamInfo);
        this.setParamObj(map, prefix + "SessionConfig.", this.SessionConfig);
        this.setParamSimple(map, prefix + "Timeout", this.Timeout);
        this.setParamSimple(map, prefix + "RetryCount", this.RetryCount);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "EnableHealthCheck", this.EnableHealthCheck);
        this.setParamObj(map, prefix + "HealthCheck.", this.HealthCheck);
        this.setParamSimple(map, prefix + "PreserveHost", this.PreserveHost);
        this.setParamObj(map, prefix + "LogConfig.", this.LogConfig);
        this.setParamObj(map, prefix + "ParamRewriteConfig.", this.ParamRewriteConfig);
        this.setParamSimple(map, prefix + "ResponseContentType", this.ResponseContentType);
        this.setParamObj(map, prefix + "MappingConfig.", this.MappingConfig);

    }
}

