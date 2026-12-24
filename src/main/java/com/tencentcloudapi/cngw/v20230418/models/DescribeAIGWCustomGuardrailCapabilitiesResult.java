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

public class DescribeAIGWCustomGuardrailCapabilitiesResult extends AbstractModel {

    /**
    * <p>Minimum gateway version that supports this capability. Currently, it is 3.9.6.</p>
    */
    @SerializedName("MinGatewayVersion")
    @Expose
    private String MinGatewayVersion;

    /**
    * <p>Business resource types that can be bound.</p>
    */
    @SerializedName("SupportedResourceTypes")
    @Expose
    private String [] SupportedResourceTypes;

    /**
    * <p>Protocol categories that the current control plane allows to bind, subject to the returned values. It does not mean that every protocol variant is available. Dify, Custom Agent, and Legacy SSE MCP are not open currently.</p>
    */
    @SerializedName("SupportedProtocols")
    @Expose
    private String [] SupportedProtocols;

    /**
    * <p>Audit directions that can be configured currently. Valid values: input and both.</p>
    */
    @SerializedName("SupportedDirections")
    @Expose
    private String [] SupportedDirections;

    /**
    * <p>Indicates whether streaming request and response review is supported.</p>
    */
    @SerializedName("SupportsStreaming")
    @Expose
    private Boolean SupportsStreaming;

    /**
    * <p>Indicates whether custom review response field mapping is supported.</p>
    */
    @SerializedName("SupportsFieldMapping")
    @Expose
    private Boolean SupportsFieldMapping;

    /**
    * <p>Default system block message.</p>
    */
    @SerializedName("DefaultBlockMessage")
    @Expose
    private String DefaultBlockMessage;

    /**
    * <p>Maximum characters of the block message.</p>
    */
    @SerializedName("MaxBlockMessageLength")
    @Expose
    private Long MaxBlockMessageLength;

    /**
    * <p>Capability limits/default values published by the control plane. They are not configuration objects that can be modified in the current request, nor are they values read from each DP in real time. Window size, concurrent review count, and other parameters are not exposed as policy API input parameters.</p>
    */
    @SerializedName("Limits")
    @Expose
    private CustomGuardrailCapabilityLimits Limits;

    /**
     * Get <p>Minimum gateway version that supports this capability. Currently, it is 3.9.6.</p> 
     * @return MinGatewayVersion <p>Minimum gateway version that supports this capability. Currently, it is 3.9.6.</p>
     */
    public String getMinGatewayVersion() {
        return this.MinGatewayVersion;
    }

    /**
     * Set <p>Minimum gateway version that supports this capability. Currently, it is 3.9.6.</p>
     * @param MinGatewayVersion <p>Minimum gateway version that supports this capability. Currently, it is 3.9.6.</p>
     */
    public void setMinGatewayVersion(String MinGatewayVersion) {
        this.MinGatewayVersion = MinGatewayVersion;
    }

    /**
     * Get <p>Business resource types that can be bound.</p> 
     * @return SupportedResourceTypes <p>Business resource types that can be bound.</p>
     */
    public String [] getSupportedResourceTypes() {
        return this.SupportedResourceTypes;
    }

    /**
     * Set <p>Business resource types that can be bound.</p>
     * @param SupportedResourceTypes <p>Business resource types that can be bound.</p>
     */
    public void setSupportedResourceTypes(String [] SupportedResourceTypes) {
        this.SupportedResourceTypes = SupportedResourceTypes;
    }

    /**
     * Get <p>Protocol categories that the current control plane allows to bind, subject to the returned values. It does not mean that every protocol variant is available. Dify, Custom Agent, and Legacy SSE MCP are not open currently.</p> 
     * @return SupportedProtocols <p>Protocol categories that the current control plane allows to bind, subject to the returned values. It does not mean that every protocol variant is available. Dify, Custom Agent, and Legacy SSE MCP are not open currently.</p>
     */
    public String [] getSupportedProtocols() {
        return this.SupportedProtocols;
    }

    /**
     * Set <p>Protocol categories that the current control plane allows to bind, subject to the returned values. It does not mean that every protocol variant is available. Dify, Custom Agent, and Legacy SSE MCP are not open currently.</p>
     * @param SupportedProtocols <p>Protocol categories that the current control plane allows to bind, subject to the returned values. It does not mean that every protocol variant is available. Dify, Custom Agent, and Legacy SSE MCP are not open currently.</p>
     */
    public void setSupportedProtocols(String [] SupportedProtocols) {
        this.SupportedProtocols = SupportedProtocols;
    }

    /**
     * Get <p>Audit directions that can be configured currently. Valid values: input and both.</p> 
     * @return SupportedDirections <p>Audit directions that can be configured currently. Valid values: input and both.</p>
     */
    public String [] getSupportedDirections() {
        return this.SupportedDirections;
    }

    /**
     * Set <p>Audit directions that can be configured currently. Valid values: input and both.</p>
     * @param SupportedDirections <p>Audit directions that can be configured currently. Valid values: input and both.</p>
     */
    public void setSupportedDirections(String [] SupportedDirections) {
        this.SupportedDirections = SupportedDirections;
    }

    /**
     * Get <p>Indicates whether streaming request and response review is supported.</p> 
     * @return SupportsStreaming <p>Indicates whether streaming request and response review is supported.</p>
     */
    public Boolean getSupportsStreaming() {
        return this.SupportsStreaming;
    }

    /**
     * Set <p>Indicates whether streaming request and response review is supported.</p>
     * @param SupportsStreaming <p>Indicates whether streaming request and response review is supported.</p>
     */
    public void setSupportsStreaming(Boolean SupportsStreaming) {
        this.SupportsStreaming = SupportsStreaming;
    }

    /**
     * Get <p>Indicates whether custom review response field mapping is supported.</p> 
     * @return SupportsFieldMapping <p>Indicates whether custom review response field mapping is supported.</p>
     */
    public Boolean getSupportsFieldMapping() {
        return this.SupportsFieldMapping;
    }

    /**
     * Set <p>Indicates whether custom review response field mapping is supported.</p>
     * @param SupportsFieldMapping <p>Indicates whether custom review response field mapping is supported.</p>
     */
    public void setSupportsFieldMapping(Boolean SupportsFieldMapping) {
        this.SupportsFieldMapping = SupportsFieldMapping;
    }

    /**
     * Get <p>Default system block message.</p> 
     * @return DefaultBlockMessage <p>Default system block message.</p>
     */
    public String getDefaultBlockMessage() {
        return this.DefaultBlockMessage;
    }

    /**
     * Set <p>Default system block message.</p>
     * @param DefaultBlockMessage <p>Default system block message.</p>
     */
    public void setDefaultBlockMessage(String DefaultBlockMessage) {
        this.DefaultBlockMessage = DefaultBlockMessage;
    }

    /**
     * Get <p>Maximum characters of the block message.</p> 
     * @return MaxBlockMessageLength <p>Maximum characters of the block message.</p>
     */
    public Long getMaxBlockMessageLength() {
        return this.MaxBlockMessageLength;
    }

    /**
     * Set <p>Maximum characters of the block message.</p>
     * @param MaxBlockMessageLength <p>Maximum characters of the block message.</p>
     */
    public void setMaxBlockMessageLength(Long MaxBlockMessageLength) {
        this.MaxBlockMessageLength = MaxBlockMessageLength;
    }

    /**
     * Get <p>Capability limits/default values published by the control plane. They are not configuration objects that can be modified in the current request, nor are they values read from each DP in real time. Window size, concurrent review count, and other parameters are not exposed as policy API input parameters.</p> 
     * @return Limits <p>Capability limits/default values published by the control plane. They are not configuration objects that can be modified in the current request, nor are they values read from each DP in real time. Window size, concurrent review count, and other parameters are not exposed as policy API input parameters.</p>
     */
    public CustomGuardrailCapabilityLimits getLimits() {
        return this.Limits;
    }

    /**
     * Set <p>Capability limits/default values published by the control plane. They are not configuration objects that can be modified in the current request, nor are they values read from each DP in real time. Window size, concurrent review count, and other parameters are not exposed as policy API input parameters.</p>
     * @param Limits <p>Capability limits/default values published by the control plane. They are not configuration objects that can be modified in the current request, nor are they values read from each DP in real time. Window size, concurrent review count, and other parameters are not exposed as policy API input parameters.</p>
     */
    public void setLimits(CustomGuardrailCapabilityLimits Limits) {
        this.Limits = Limits;
    }

    public DescribeAIGWCustomGuardrailCapabilitiesResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWCustomGuardrailCapabilitiesResult(DescribeAIGWCustomGuardrailCapabilitiesResult source) {
        if (source.MinGatewayVersion != null) {
            this.MinGatewayVersion = new String(source.MinGatewayVersion);
        }
        if (source.SupportedResourceTypes != null) {
            this.SupportedResourceTypes = new String[source.SupportedResourceTypes.length];
            for (int i = 0; i < source.SupportedResourceTypes.length; i++) {
                this.SupportedResourceTypes[i] = new String(source.SupportedResourceTypes[i]);
            }
        }
        if (source.SupportedProtocols != null) {
            this.SupportedProtocols = new String[source.SupportedProtocols.length];
            for (int i = 0; i < source.SupportedProtocols.length; i++) {
                this.SupportedProtocols[i] = new String(source.SupportedProtocols[i]);
            }
        }
        if (source.SupportedDirections != null) {
            this.SupportedDirections = new String[source.SupportedDirections.length];
            for (int i = 0; i < source.SupportedDirections.length; i++) {
                this.SupportedDirections[i] = new String(source.SupportedDirections[i]);
            }
        }
        if (source.SupportsStreaming != null) {
            this.SupportsStreaming = new Boolean(source.SupportsStreaming);
        }
        if (source.SupportsFieldMapping != null) {
            this.SupportsFieldMapping = new Boolean(source.SupportsFieldMapping);
        }
        if (source.DefaultBlockMessage != null) {
            this.DefaultBlockMessage = new String(source.DefaultBlockMessage);
        }
        if (source.MaxBlockMessageLength != null) {
            this.MaxBlockMessageLength = new Long(source.MaxBlockMessageLength);
        }
        if (source.Limits != null) {
            this.Limits = new CustomGuardrailCapabilityLimits(source.Limits);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MinGatewayVersion", this.MinGatewayVersion);
        this.setParamArraySimple(map, prefix + "SupportedResourceTypes.", this.SupportedResourceTypes);
        this.setParamArraySimple(map, prefix + "SupportedProtocols.", this.SupportedProtocols);
        this.setParamArraySimple(map, prefix + "SupportedDirections.", this.SupportedDirections);
        this.setParamSimple(map, prefix + "SupportsStreaming", this.SupportsStreaming);
        this.setParamSimple(map, prefix + "SupportsFieldMapping", this.SupportsFieldMapping);
        this.setParamSimple(map, prefix + "DefaultBlockMessage", this.DefaultBlockMessage);
        this.setParamSimple(map, prefix + "MaxBlockMessageLength", this.MaxBlockMessageLength);
        this.setParamObj(map, prefix + "Limits.", this.Limits);

    }
}

