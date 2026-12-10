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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class NodeVO extends AbstractModel {

    /**
    * Node ID.
    */
    @SerializedName("NodeId")
    @Expose
    private String NodeId;

    /**
    * Node type.
    */
    @SerializedName("NodeType")
    @Expose
    private String NodeType;

    /**
    * Node coordinate.
    */
    @SerializedName("Position")
    @Expose
    private String Position;

    /**
    * Node data.
    */
    @SerializedName("NodeData")
    @Expose
    private NodeDataVO NodeData;

    /**
     * Get Node ID. 
     * @return NodeId Node ID.
     */
    public String getNodeId() {
        return this.NodeId;
    }

    /**
     * Set Node ID.
     * @param NodeId Node ID.
     */
    public void setNodeId(String NodeId) {
        this.NodeId = NodeId;
    }

    /**
     * Get Node type. 
     * @return NodeType Node type.
     */
    public String getNodeType() {
        return this.NodeType;
    }

    /**
     * Set Node type.
     * @param NodeType Node type.
     */
    public void setNodeType(String NodeType) {
        this.NodeType = NodeType;
    }

    /**
     * Get Node coordinate. 
     * @return Position Node coordinate.
     */
    public String getPosition() {
        return this.Position;
    }

    /**
     * Set Node coordinate.
     * @param Position Node coordinate.
     */
    public void setPosition(String Position) {
        this.Position = Position;
    }

    /**
     * Get Node data. 
     * @return NodeData Node data.
     */
    public NodeDataVO getNodeData() {
        return this.NodeData;
    }

    /**
     * Set Node data.
     * @param NodeData Node data.
     */
    public void setNodeData(NodeDataVO NodeData) {
        this.NodeData = NodeData;
    }

    public NodeVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NodeVO(NodeVO source) {
        if (source.NodeId != null) {
            this.NodeId = new String(source.NodeId);
        }
        if (source.NodeType != null) {
            this.NodeType = new String(source.NodeType);
        }
        if (source.Position != null) {
            this.Position = new String(source.Position);
        }
        if (source.NodeData != null) {
            this.NodeData = new NodeDataVO(source.NodeData);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NodeId", this.NodeId);
        this.setParamSimple(map, prefix + "NodeType", this.NodeType);
        this.setParamSimple(map, prefix + "Position", this.Position);
        this.setParamObj(map, prefix + "NodeData.", this.NodeData);

    }
}

