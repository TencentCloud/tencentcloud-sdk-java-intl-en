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

public class ExportSemanticModelRequest extends AbstractModel {

    /**
    * <p>Workspace ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Semantic model ID, which can be obtained through the ListSemanticModels API.</p>
    */
    @SerializedName("SemanticModelId")
    @Expose
    private String SemanticModelId;

    /**
    * <p>Metric ID, which can be obtained through the ListMetrics API.</p>
    */
    @SerializedName("MetricId")
    @Expose
    private String MetricId;

    /**
    * <p>Dimension ID, which can be obtained through the ListDimensions API.</p>
    */
    @SerializedName("DimensionId")
    @Expose
    private String DimensionId;

    /**
    * <p>Semantic model name</p>
    */
    @SerializedName("SemanticModelName")
    @Expose
    private String SemanticModelName;

    /**
    * <p>Metric name</p>
    */
    @SerializedName("MetricName")
    @Expose
    private String MetricName;

    /**
    * <p>Dimension name</p>
    */
    @SerializedName("DimensionName")
    @Expose
    private String DimensionName;

    /**
    * <p>Entity ID, which can be obtained through the ListEntities API of the wedata cloud API. Alternatively, you can pass EntityName (the English name of the entity).</p>
    */
    @SerializedName("EntityId")
    @Expose
    private String EntityId;

    /**
    * <p>Entity name</p>
    */
    @SerializedName("EntityName")
    @Expose
    private String EntityName;

    /**
     * Get <p>Workspace ID</p> 
     * @return WorkspaceId <p>Workspace ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID</p>
     * @param WorkspaceId <p>Workspace ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Semantic model ID, which can be obtained through the ListSemanticModels API.</p> 
     * @return SemanticModelId <p>Semantic model ID, which can be obtained through the ListSemanticModels API.</p>
     */
    public String getSemanticModelId() {
        return this.SemanticModelId;
    }

    /**
     * Set <p>Semantic model ID, which can be obtained through the ListSemanticModels API.</p>
     * @param SemanticModelId <p>Semantic model ID, which can be obtained through the ListSemanticModels API.</p>
     */
    public void setSemanticModelId(String SemanticModelId) {
        this.SemanticModelId = SemanticModelId;
    }

    /**
     * Get <p>Metric ID, which can be obtained through the ListMetrics API.</p> 
     * @return MetricId <p>Metric ID, which can be obtained through the ListMetrics API.</p>
     */
    public String getMetricId() {
        return this.MetricId;
    }

    /**
     * Set <p>Metric ID, which can be obtained through the ListMetrics API.</p>
     * @param MetricId <p>Metric ID, which can be obtained through the ListMetrics API.</p>
     */
    public void setMetricId(String MetricId) {
        this.MetricId = MetricId;
    }

    /**
     * Get <p>Dimension ID, which can be obtained through the ListDimensions API.</p> 
     * @return DimensionId <p>Dimension ID, which can be obtained through the ListDimensions API.</p>
     */
    public String getDimensionId() {
        return this.DimensionId;
    }

    /**
     * Set <p>Dimension ID, which can be obtained through the ListDimensions API.</p>
     * @param DimensionId <p>Dimension ID, which can be obtained through the ListDimensions API.</p>
     */
    public void setDimensionId(String DimensionId) {
        this.DimensionId = DimensionId;
    }

    /**
     * Get <p>Semantic model name</p> 
     * @return SemanticModelName <p>Semantic model name</p>
     */
    public String getSemanticModelName() {
        return this.SemanticModelName;
    }

    /**
     * Set <p>Semantic model name</p>
     * @param SemanticModelName <p>Semantic model name</p>
     */
    public void setSemanticModelName(String SemanticModelName) {
        this.SemanticModelName = SemanticModelName;
    }

    /**
     * Get <p>Metric name</p> 
     * @return MetricName <p>Metric name</p>
     */
    public String getMetricName() {
        return this.MetricName;
    }

    /**
     * Set <p>Metric name</p>
     * @param MetricName <p>Metric name</p>
     */
    public void setMetricName(String MetricName) {
        this.MetricName = MetricName;
    }

    /**
     * Get <p>Dimension name</p> 
     * @return DimensionName <p>Dimension name</p>
     */
    public String getDimensionName() {
        return this.DimensionName;
    }

    /**
     * Set <p>Dimension name</p>
     * @param DimensionName <p>Dimension name</p>
     */
    public void setDimensionName(String DimensionName) {
        this.DimensionName = DimensionName;
    }

    /**
     * Get <p>Entity ID, which can be obtained through the ListEntities API of the wedata cloud API. Alternatively, you can pass EntityName (the English name of the entity).</p> 
     * @return EntityId <p>Entity ID, which can be obtained through the ListEntities API of the wedata cloud API. Alternatively, you can pass EntityName (the English name of the entity).</p>
     */
    public String getEntityId() {
        return this.EntityId;
    }

    /**
     * Set <p>Entity ID, which can be obtained through the ListEntities API of the wedata cloud API. Alternatively, you can pass EntityName (the English name of the entity).</p>
     * @param EntityId <p>Entity ID, which can be obtained through the ListEntities API of the wedata cloud API. Alternatively, you can pass EntityName (the English name of the entity).</p>
     */
    public void setEntityId(String EntityId) {
        this.EntityId = EntityId;
    }

    /**
     * Get <p>Entity name</p> 
     * @return EntityName <p>Entity name</p>
     */
    public String getEntityName() {
        return this.EntityName;
    }

    /**
     * Set <p>Entity name</p>
     * @param EntityName <p>Entity name</p>
     */
    public void setEntityName(String EntityName) {
        this.EntityName = EntityName;
    }

    public ExportSemanticModelRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportSemanticModelRequest(ExportSemanticModelRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.SemanticModelId != null) {
            this.SemanticModelId = new String(source.SemanticModelId);
        }
        if (source.MetricId != null) {
            this.MetricId = new String(source.MetricId);
        }
        if (source.DimensionId != null) {
            this.DimensionId = new String(source.DimensionId);
        }
        if (source.SemanticModelName != null) {
            this.SemanticModelName = new String(source.SemanticModelName);
        }
        if (source.MetricName != null) {
            this.MetricName = new String(source.MetricName);
        }
        if (source.DimensionName != null) {
            this.DimensionName = new String(source.DimensionName);
        }
        if (source.EntityId != null) {
            this.EntityId = new String(source.EntityId);
        }
        if (source.EntityName != null) {
            this.EntityName = new String(source.EntityName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "SemanticModelId", this.SemanticModelId);
        this.setParamSimple(map, prefix + "MetricId", this.MetricId);
        this.setParamSimple(map, prefix + "DimensionId", this.DimensionId);
        this.setParamSimple(map, prefix + "SemanticModelName", this.SemanticModelName);
        this.setParamSimple(map, prefix + "MetricName", this.MetricName);
        this.setParamSimple(map, prefix + "DimensionName", this.DimensionName);
        this.setParamSimple(map, prefix + "EntityId", this.EntityId);
        this.setParamSimple(map, prefix + "EntityName", this.EntityName);

    }
}

