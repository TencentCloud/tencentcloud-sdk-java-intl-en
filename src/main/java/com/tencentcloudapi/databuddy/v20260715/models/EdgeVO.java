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

public class EdgeVO extends AbstractModel {

    /**
    * Connection ID
    */
    @SerializedName("EdgeId")
    @Expose
    private String EdgeId;

    /**
    * Source node ID
    */
    @SerializedName("SourceNodeId")
    @Expose
    private String SourceNodeId;

    /**
    * Source handle
    */
    @SerializedName("SourceHandle")
    @Expose
    private String SourceHandle;

    /**
    * Target node ID
    */
    @SerializedName("TargetNodeId")
    @Expose
    private String TargetNodeId;

    /**
    * Target handle
    */
    @SerializedName("TargetHandle")
    @Expose
    private String TargetHandle;

    /**
    * Relationship list
    */
    @SerializedName("EdgeRelationList")
    @Expose
    private EdgeRelationVO [] EdgeRelationList;

    /**
    * Connection type
    */
    @SerializedName("EdgeType")
    @Expose
    private String EdgeType;

    /**
    * join alias (the value materialized to edge from joins[].name in the YAML model; the ontology relationship join_ref.name is referenced by this. Empty string if not created by YAML or unnamed)
    */
    @SerializedName("JoinName")
    @Expose
    private String JoinName;

    /**
    * join description (the value materialized to edge from joins[].description in the YAML model; can be an empty string)
    */
    @SerializedName("JoinDescription")
    @Expose
    private String JoinDescription;

    /**
     * Get Connection ID 
     * @return EdgeId Connection ID
     */
    public String getEdgeId() {
        return this.EdgeId;
    }

    /**
     * Set Connection ID
     * @param EdgeId Connection ID
     */
    public void setEdgeId(String EdgeId) {
        this.EdgeId = EdgeId;
    }

    /**
     * Get Source node ID 
     * @return SourceNodeId Source node ID
     */
    public String getSourceNodeId() {
        return this.SourceNodeId;
    }

    /**
     * Set Source node ID
     * @param SourceNodeId Source node ID
     */
    public void setSourceNodeId(String SourceNodeId) {
        this.SourceNodeId = SourceNodeId;
    }

    /**
     * Get Source handle 
     * @return SourceHandle Source handle
     */
    public String getSourceHandle() {
        return this.SourceHandle;
    }

    /**
     * Set Source handle
     * @param SourceHandle Source handle
     */
    public void setSourceHandle(String SourceHandle) {
        this.SourceHandle = SourceHandle;
    }

    /**
     * Get Target node ID 
     * @return TargetNodeId Target node ID
     */
    public String getTargetNodeId() {
        return this.TargetNodeId;
    }

    /**
     * Set Target node ID
     * @param TargetNodeId Target node ID
     */
    public void setTargetNodeId(String TargetNodeId) {
        this.TargetNodeId = TargetNodeId;
    }

    /**
     * Get Target handle 
     * @return TargetHandle Target handle
     */
    public String getTargetHandle() {
        return this.TargetHandle;
    }

    /**
     * Set Target handle
     * @param TargetHandle Target handle
     */
    public void setTargetHandle(String TargetHandle) {
        this.TargetHandle = TargetHandle;
    }

    /**
     * Get Relationship list 
     * @return EdgeRelationList Relationship list
     */
    public EdgeRelationVO [] getEdgeRelationList() {
        return this.EdgeRelationList;
    }

    /**
     * Set Relationship list
     * @param EdgeRelationList Relationship list
     */
    public void setEdgeRelationList(EdgeRelationVO [] EdgeRelationList) {
        this.EdgeRelationList = EdgeRelationList;
    }

    /**
     * Get Connection type 
     * @return EdgeType Connection type
     */
    public String getEdgeType() {
        return this.EdgeType;
    }

    /**
     * Set Connection type
     * @param EdgeType Connection type
     */
    public void setEdgeType(String EdgeType) {
        this.EdgeType = EdgeType;
    }

    /**
     * Get join alias (the value materialized to edge from joins[].name in the YAML model; the ontology relationship join_ref.name is referenced by this. Empty string if not created by YAML or unnamed) 
     * @return JoinName join alias (the value materialized to edge from joins[].name in the YAML model; the ontology relationship join_ref.name is referenced by this. Empty string if not created by YAML or unnamed)
     */
    public String getJoinName() {
        return this.JoinName;
    }

    /**
     * Set join alias (the value materialized to edge from joins[].name in the YAML model; the ontology relationship join_ref.name is referenced by this. Empty string if not created by YAML or unnamed)
     * @param JoinName join alias (the value materialized to edge from joins[].name in the YAML model; the ontology relationship join_ref.name is referenced by this. Empty string if not created by YAML or unnamed)
     */
    public void setJoinName(String JoinName) {
        this.JoinName = JoinName;
    }

    /**
     * Get join description (the value materialized to edge from joins[].description in the YAML model; can be an empty string) 
     * @return JoinDescription join description (the value materialized to edge from joins[].description in the YAML model; can be an empty string)
     */
    public String getJoinDescription() {
        return this.JoinDescription;
    }

    /**
     * Set join description (the value materialized to edge from joins[].description in the YAML model; can be an empty string)
     * @param JoinDescription join description (the value materialized to edge from joins[].description in the YAML model; can be an empty string)
     */
    public void setJoinDescription(String JoinDescription) {
        this.JoinDescription = JoinDescription;
    }

    public EdgeVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EdgeVO(EdgeVO source) {
        if (source.EdgeId != null) {
            this.EdgeId = new String(source.EdgeId);
        }
        if (source.SourceNodeId != null) {
            this.SourceNodeId = new String(source.SourceNodeId);
        }
        if (source.SourceHandle != null) {
            this.SourceHandle = new String(source.SourceHandle);
        }
        if (source.TargetNodeId != null) {
            this.TargetNodeId = new String(source.TargetNodeId);
        }
        if (source.TargetHandle != null) {
            this.TargetHandle = new String(source.TargetHandle);
        }
        if (source.EdgeRelationList != null) {
            this.EdgeRelationList = new EdgeRelationVO[source.EdgeRelationList.length];
            for (int i = 0; i < source.EdgeRelationList.length; i++) {
                this.EdgeRelationList[i] = new EdgeRelationVO(source.EdgeRelationList[i]);
            }
        }
        if (source.EdgeType != null) {
            this.EdgeType = new String(source.EdgeType);
        }
        if (source.JoinName != null) {
            this.JoinName = new String(source.JoinName);
        }
        if (source.JoinDescription != null) {
            this.JoinDescription = new String(source.JoinDescription);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EdgeId", this.EdgeId);
        this.setParamSimple(map, prefix + "SourceNodeId", this.SourceNodeId);
        this.setParamSimple(map, prefix + "SourceHandle", this.SourceHandle);
        this.setParamSimple(map, prefix + "TargetNodeId", this.TargetNodeId);
        this.setParamSimple(map, prefix + "TargetHandle", this.TargetHandle);
        this.setParamArrayObj(map, prefix + "EdgeRelationList.", this.EdgeRelationList);
        this.setParamSimple(map, prefix + "EdgeType", this.EdgeType);
        this.setParamSimple(map, prefix + "JoinName", this.JoinName);
        this.setParamSimple(map, prefix + "JoinDescription", this.JoinDescription);

    }
}

