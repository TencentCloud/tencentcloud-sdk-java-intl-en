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

public class ListEntityPermissionsRequest extends AbstractModel {

    /**
    * <p>Workspace ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Entity ID, the unique identifier of the target resource, corresponding to EntityType. It can be obtained through the list API of the corresponding resource type. For example, workflows can be obtained through ListWorkflows, files/folders through ListFiles, data connections through ListConnections, dashboards through ListDashboards, compute resources through ListComputes, and offline ingestion tasks through ListBatchIngestionTasks.</p>
    */
    @SerializedName("EntityId")
    @Expose
    private String EntityId;

    /**
    * <p>Entity type. Valid values can be queried through the ListEntityTypeMetas API (which returns all entity types supported by the current workspace). Common values include WORKFLOW (workflow), FOLDER (folder), FILE (file), and DASHBOARD (dashboard).</p><p>If a type outside the valid values is passed in, the API returns an empty list instead of an error.</p>
    */
    @SerializedName("EntityType")
    @Expose
    private String EntityType;

    /**
    * <p>Page number. Default value: 1. Values less than 1 are treated as 1.</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Number of items per page. Default value: 10. The value range is [10,200]. Values outside this range are automatically adjusted to the nearest boundary.</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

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
     * Get <p>Entity ID, the unique identifier of the target resource, corresponding to EntityType. It can be obtained through the list API of the corresponding resource type. For example, workflows can be obtained through ListWorkflows, files/folders through ListFiles, data connections through ListConnections, dashboards through ListDashboards, compute resources through ListComputes, and offline ingestion tasks through ListBatchIngestionTasks.</p> 
     * @return EntityId <p>Entity ID, the unique identifier of the target resource, corresponding to EntityType. It can be obtained through the list API of the corresponding resource type. For example, workflows can be obtained through ListWorkflows, files/folders through ListFiles, data connections through ListConnections, dashboards through ListDashboards, compute resources through ListComputes, and offline ingestion tasks through ListBatchIngestionTasks.</p>
     */
    public String getEntityId() {
        return this.EntityId;
    }

    /**
     * Set <p>Entity ID, the unique identifier of the target resource, corresponding to EntityType. It can be obtained through the list API of the corresponding resource type. For example, workflows can be obtained through ListWorkflows, files/folders through ListFiles, data connections through ListConnections, dashboards through ListDashboards, compute resources through ListComputes, and offline ingestion tasks through ListBatchIngestionTasks.</p>
     * @param EntityId <p>Entity ID, the unique identifier of the target resource, corresponding to EntityType. It can be obtained through the list API of the corresponding resource type. For example, workflows can be obtained through ListWorkflows, files/folders through ListFiles, data connections through ListConnections, dashboards through ListDashboards, compute resources through ListComputes, and offline ingestion tasks through ListBatchIngestionTasks.</p>
     */
    public void setEntityId(String EntityId) {
        this.EntityId = EntityId;
    }

    /**
     * Get <p>Entity type. Valid values can be queried through the ListEntityTypeMetas API (which returns all entity types supported by the current workspace). Common values include WORKFLOW (workflow), FOLDER (folder), FILE (file), and DASHBOARD (dashboard).</p><p>If a type outside the valid values is passed in, the API returns an empty list instead of an error.</p> 
     * @return EntityType <p>Entity type. Valid values can be queried through the ListEntityTypeMetas API (which returns all entity types supported by the current workspace). Common values include WORKFLOW (workflow), FOLDER (folder), FILE (file), and DASHBOARD (dashboard).</p><p>If a type outside the valid values is passed in, the API returns an empty list instead of an error.</p>
     */
    public String getEntityType() {
        return this.EntityType;
    }

    /**
     * Set <p>Entity type. Valid values can be queried through the ListEntityTypeMetas API (which returns all entity types supported by the current workspace). Common values include WORKFLOW (workflow), FOLDER (folder), FILE (file), and DASHBOARD (dashboard).</p><p>If a type outside the valid values is passed in, the API returns an empty list instead of an error.</p>
     * @param EntityType <p>Entity type. Valid values can be queried through the ListEntityTypeMetas API (which returns all entity types supported by the current workspace). Common values include WORKFLOW (workflow), FOLDER (folder), FILE (file), and DASHBOARD (dashboard).</p><p>If a type outside the valid values is passed in, the API returns an empty list instead of an error.</p>
     */
    public void setEntityType(String EntityType) {
        this.EntityType = EntityType;
    }

    /**
     * Get <p>Page number. Default value: 1. Values less than 1 are treated as 1.</p> 
     * @return PageNumber <p>Page number. Default value: 1. Values less than 1 are treated as 1.</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>Page number. Default value: 1. Values less than 1 are treated as 1.</p>
     * @param PageNumber <p>Page number. Default value: 1. Values less than 1 are treated as 1.</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>Number of items per page. Default value: 10. The value range is [10,200]. Values outside this range are automatically adjusted to the nearest boundary.</p> 
     * @return PageSize <p>Number of items per page. Default value: 10. The value range is [10,200]. Values outside this range are automatically adjusted to the nearest boundary.</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of items per page. Default value: 10. The value range is [10,200]. Values outside this range are automatically adjusted to the nearest boundary.</p>
     * @param PageSize <p>Number of items per page. Default value: 10. The value range is [10,200]. Values outside this range are automatically adjusted to the nearest boundary.</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    public ListEntityPermissionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListEntityPermissionsRequest(ListEntityPermissionsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.EntityId != null) {
            this.EntityId = new String(source.EntityId);
        }
        if (source.EntityType != null) {
            this.EntityType = new String(source.EntityType);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "EntityId", this.EntityId);
        this.setParamSimple(map, prefix + "EntityType", this.EntityType);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);

    }
}

