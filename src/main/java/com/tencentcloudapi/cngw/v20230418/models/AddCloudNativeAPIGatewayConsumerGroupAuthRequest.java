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

public class AddCloudNativeAPIGatewayConsumerGroupAuthRequest extends AbstractModel {

    /**
    * <p>Gateway instance id.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>ID of the corresponding resource.</p><ul><li>When ResourceType=ModelAPI, it is the model API ID.</li><li>When ResourceType=MCPServer, it is the MCP Server ID.</li></ul>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>List of consumer group IDs (each ID starting with cg-), with a length of 1 to 10.</p>
    */
    @SerializedName("ConsumerGroupIds")
    @Expose
    private String [] ConsumerGroupIds;

    /**
    * <p>Available scope of the AI gateway model.</p>
    */
    @SerializedName("ModelScopes")
    @Expose
    private AIGWModelScope [] ModelScopes;

    /**
     * Get <p>Gateway instance id.</p> 
     * @return GatewayId <p>Gateway instance id.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance id.</p>
     * @param GatewayId <p>Gateway instance id.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul> 
     * @return ResourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul>
     * @param ResourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>ID of the corresponding resource.</p><ul><li>When ResourceType=ModelAPI, it is the model API ID.</li><li>When ResourceType=MCPServer, it is the MCP Server ID.</li></ul> 
     * @return ResourceId <p>ID of the corresponding resource.</p><ul><li>When ResourceType=ModelAPI, it is the model API ID.</li><li>When ResourceType=MCPServer, it is the MCP Server ID.</li></ul>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>ID of the corresponding resource.</p><ul><li>When ResourceType=ModelAPI, it is the model API ID.</li><li>When ResourceType=MCPServer, it is the MCP Server ID.</li></ul>
     * @param ResourceId <p>ID of the corresponding resource.</p><ul><li>When ResourceType=ModelAPI, it is the model API ID.</li><li>When ResourceType=MCPServer, it is the MCP Server ID.</li></ul>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>List of consumer group IDs (each ID starting with cg-), with a length of 1 to 10.</p> 
     * @return ConsumerGroupIds <p>List of consumer group IDs (each ID starting with cg-), with a length of 1 to 10.</p>
     */
    public String [] getConsumerGroupIds() {
        return this.ConsumerGroupIds;
    }

    /**
     * Set <p>List of consumer group IDs (each ID starting with cg-), with a length of 1 to 10.</p>
     * @param ConsumerGroupIds <p>List of consumer group IDs (each ID starting with cg-), with a length of 1 to 10.</p>
     */
    public void setConsumerGroupIds(String [] ConsumerGroupIds) {
        this.ConsumerGroupIds = ConsumerGroupIds;
    }

    /**
     * Get <p>Available scope of the AI gateway model.</p> 
     * @return ModelScopes <p>Available scope of the AI gateway model.</p>
     */
    public AIGWModelScope [] getModelScopes() {
        return this.ModelScopes;
    }

    /**
     * Set <p>Available scope of the AI gateway model.</p>
     * @param ModelScopes <p>Available scope of the AI gateway model.</p>
     */
    public void setModelScopes(AIGWModelScope [] ModelScopes) {
        this.ModelScopes = ModelScopes;
    }

    public AddCloudNativeAPIGatewayConsumerGroupAuthRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddCloudNativeAPIGatewayConsumerGroupAuthRequest(AddCloudNativeAPIGatewayConsumerGroupAuthRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ConsumerGroupIds != null) {
            this.ConsumerGroupIds = new String[source.ConsumerGroupIds.length];
            for (int i = 0; i < source.ConsumerGroupIds.length; i++) {
                this.ConsumerGroupIds[i] = new String(source.ConsumerGroupIds[i]);
            }
        }
        if (source.ModelScopes != null) {
            this.ModelScopes = new AIGWModelScope[source.ModelScopes.length];
            for (int i = 0; i < source.ModelScopes.length; i++) {
                this.ModelScopes[i] = new AIGWModelScope(source.ModelScopes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamArraySimple(map, prefix + "ConsumerGroupIds.", this.ConsumerGroupIds);
        this.setParamArrayObj(map, prefix + "ModelScopes.", this.ModelScopes);

    }
}

