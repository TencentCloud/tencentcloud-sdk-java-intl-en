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

public class ListEntityPermissionScopesRequest extends AbstractModel {

    /**
    * <p>Entity type</p><p>Valid values:</p><ul><li>WORKFLOW: Workflow</li><li>FOLDER: Folder</li><li>FILE: File</li><li>DASHBOARD: Dashboard</li><li>COMPUTE_RESOURCE: Compute resource</li><li>NOTEBOOK_FILE: Notebook</li><li>SQL_FILE: SQL</li><li>JOB: Offline ingestion</li><li>CONNECTION: Data connection</li><li>SCIENCE_EXPERIENCE: Model experiment</li><li>SCIENCE_ML_SERVER: Model service</li><li>CHAT_BI: Intelligent analysis space</li><li>STREAM_TASK: Real-time ingestion</li><li>METRIC: Metric</li><li>AGENT: Agent</li><li>DATABUDDY_BUSINESS_SPACE: Databuddy business space</li><li>SEMANTIC_MODEL: Semantic model</li><li>KNOWLEDGE_BASE: Knowledge base</li></ul>
    */
    @SerializedName("EntityType")
    @Expose
    private String EntityType;

    /**
    * <p>Workspace ID (recommended)</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get <p>Entity type</p><p>Valid values:</p><ul><li>WORKFLOW: Workflow</li><li>FOLDER: Folder</li><li>FILE: File</li><li>DASHBOARD: Dashboard</li><li>COMPUTE_RESOURCE: Compute resource</li><li>NOTEBOOK_FILE: Notebook</li><li>SQL_FILE: SQL</li><li>JOB: Offline ingestion</li><li>CONNECTION: Data connection</li><li>SCIENCE_EXPERIENCE: Model experiment</li><li>SCIENCE_ML_SERVER: Model service</li><li>CHAT_BI: Intelligent analysis space</li><li>STREAM_TASK: Real-time ingestion</li><li>METRIC: Metric</li><li>AGENT: Agent</li><li>DATABUDDY_BUSINESS_SPACE: Databuddy business space</li><li>SEMANTIC_MODEL: Semantic model</li><li>KNOWLEDGE_BASE: Knowledge base</li></ul> 
     * @return EntityType <p>Entity type</p><p>Valid values:</p><ul><li>WORKFLOW: Workflow</li><li>FOLDER: Folder</li><li>FILE: File</li><li>DASHBOARD: Dashboard</li><li>COMPUTE_RESOURCE: Compute resource</li><li>NOTEBOOK_FILE: Notebook</li><li>SQL_FILE: SQL</li><li>JOB: Offline ingestion</li><li>CONNECTION: Data connection</li><li>SCIENCE_EXPERIENCE: Model experiment</li><li>SCIENCE_ML_SERVER: Model service</li><li>CHAT_BI: Intelligent analysis space</li><li>STREAM_TASK: Real-time ingestion</li><li>METRIC: Metric</li><li>AGENT: Agent</li><li>DATABUDDY_BUSINESS_SPACE: Databuddy business space</li><li>SEMANTIC_MODEL: Semantic model</li><li>KNOWLEDGE_BASE: Knowledge base</li></ul>
     */
    public String getEntityType() {
        return this.EntityType;
    }

    /**
     * Set <p>Entity type</p><p>Valid values:</p><ul><li>WORKFLOW: Workflow</li><li>FOLDER: Folder</li><li>FILE: File</li><li>DASHBOARD: Dashboard</li><li>COMPUTE_RESOURCE: Compute resource</li><li>NOTEBOOK_FILE: Notebook</li><li>SQL_FILE: SQL</li><li>JOB: Offline ingestion</li><li>CONNECTION: Data connection</li><li>SCIENCE_EXPERIENCE: Model experiment</li><li>SCIENCE_ML_SERVER: Model service</li><li>CHAT_BI: Intelligent analysis space</li><li>STREAM_TASK: Real-time ingestion</li><li>METRIC: Metric</li><li>AGENT: Agent</li><li>DATABUDDY_BUSINESS_SPACE: Databuddy business space</li><li>SEMANTIC_MODEL: Semantic model</li><li>KNOWLEDGE_BASE: Knowledge base</li></ul>
     * @param EntityType <p>Entity type</p><p>Valid values:</p><ul><li>WORKFLOW: Workflow</li><li>FOLDER: Folder</li><li>FILE: File</li><li>DASHBOARD: Dashboard</li><li>COMPUTE_RESOURCE: Compute resource</li><li>NOTEBOOK_FILE: Notebook</li><li>SQL_FILE: SQL</li><li>JOB: Offline ingestion</li><li>CONNECTION: Data connection</li><li>SCIENCE_EXPERIENCE: Model experiment</li><li>SCIENCE_ML_SERVER: Model service</li><li>CHAT_BI: Intelligent analysis space</li><li>STREAM_TASK: Real-time ingestion</li><li>METRIC: Metric</li><li>AGENT: Agent</li><li>DATABUDDY_BUSINESS_SPACE: Databuddy business space</li><li>SEMANTIC_MODEL: Semantic model</li><li>KNOWLEDGE_BASE: Knowledge base</li></ul>
     */
    public void setEntityType(String EntityType) {
        this.EntityType = EntityType;
    }

    /**
     * Get <p>Workspace ID (recommended)</p> 
     * @return WorkspaceId <p>Workspace ID (recommended)</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID (recommended)</p>
     * @param WorkspaceId <p>Workspace ID (recommended)</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public ListEntityPermissionScopesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListEntityPermissionScopesRequest(ListEntityPermissionScopesRequest source) {
        if (source.EntityType != null) {
            this.EntityType = new String(source.EntityType);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EntityType", this.EntityType);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

