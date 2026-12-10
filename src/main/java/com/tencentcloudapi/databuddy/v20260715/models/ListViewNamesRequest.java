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

public class ListViewNamesRequest extends AbstractModel {

    /**
    * <p>Data catalog name. Required.</p>
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * <p>Database name. Required.</p>
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * <p>Unique id of the workspace where the call is made. Required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Maximum number of results. Optional. Default value: 10.</p>
    */
    @SerializedName("MaxResults")
    @Expose
    private String MaxResults;

    /**
    * <p>Pagination token information (Base64-encoded, including offset, snapshotId, etc.)</p>
    */
    @SerializedName("PageToken")
    @Expose
    private String PageToken;

    /**
    * <p>Data source connection ID. Optional. (New field in the integrated version.)</p>
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * <p>Data catalog source. Valid values refer to CatalogSourceEnum: METALAKE/CONNECTION/SETATS.</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
     * Get <p>Data catalog name. Required.</p> 
     * @return CatalogName <p>Data catalog name. Required.</p>
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set <p>Data catalog name. Required.</p>
     * @param CatalogName <p>Data catalog name. Required.</p>
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get <p>Database name. Required.</p> 
     * @return SchemaName <p>Database name. Required.</p>
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set <p>Database name. Required.</p>
     * @param SchemaName <p>Database name. Required.</p>
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get <p>Unique id of the workspace where the call is made. Required.</p> 
     * @return WorkspaceId <p>Unique id of the workspace where the call is made. Required.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Unique id of the workspace where the call is made. Required.</p>
     * @param WorkspaceId <p>Unique id of the workspace where the call is made. Required.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Maximum number of results. Optional. Default value: 10.</p> 
     * @return MaxResults <p>Maximum number of results. Optional. Default value: 10.</p>
     */
    public String getMaxResults() {
        return this.MaxResults;
    }

    /**
     * Set <p>Maximum number of results. Optional. Default value: 10.</p>
     * @param MaxResults <p>Maximum number of results. Optional. Default value: 10.</p>
     */
    public void setMaxResults(String MaxResults) {
        this.MaxResults = MaxResults;
    }

    /**
     * Get <p>Pagination token information (Base64-encoded, including offset, snapshotId, etc.)</p> 
     * @return PageToken <p>Pagination token information (Base64-encoded, including offset, snapshotId, etc.)</p>
     */
    public String getPageToken() {
        return this.PageToken;
    }

    /**
     * Set <p>Pagination token information (Base64-encoded, including offset, snapshotId, etc.)</p>
     * @param PageToken <p>Pagination token information (Base64-encoded, including offset, snapshotId, etc.)</p>
     */
    public void setPageToken(String PageToken) {
        this.PageToken = PageToken;
    }

    /**
     * Get <p>Data source connection ID. Optional. (New field in the integrated version.)</p> 
     * @return ConnectionId <p>Data source connection ID. Optional. (New field in the integrated version.)</p>
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set <p>Data source connection ID. Optional. (New field in the integrated version.)</p>
     * @param ConnectionId <p>Data source connection ID. Optional. (New field in the integrated version.)</p>
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get <p>Data catalog source. Valid values refer to CatalogSourceEnum: METALAKE/CONNECTION/SETATS.</p> 
     * @return CatalogSource <p>Data catalog source. Valid values refer to CatalogSourceEnum: METALAKE/CONNECTION/SETATS.</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Data catalog source. Valid values refer to CatalogSourceEnum: METALAKE/CONNECTION/SETATS.</p>
     * @param CatalogSource <p>Data catalog source. Valid values refer to CatalogSourceEnum: METALAKE/CONNECTION/SETATS.</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    public ListViewNamesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListViewNamesRequest(ListViewNamesRequest source) {
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.MaxResults != null) {
            this.MaxResults = new String(source.MaxResults);
        }
        if (source.PageToken != null) {
            this.PageToken = new String(source.PageToken);
        }
        if (source.ConnectionId != null) {
            this.ConnectionId = new String(source.ConnectionId);
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "MaxResults", this.MaxResults);
        this.setParamSimple(map, prefix + "PageToken", this.PageToken);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);

    }
}

