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

public class ListCatalogNamesRequest extends AbstractModel {

    /**
    * <p>Unique workspace id. Required.</p>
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
    * <p>Pagination token (Base64-encoded, containing offset, snapshotId, and other information).</p>
    */
    @SerializedName("PageToken")
    @Expose
    private String PageToken;

    /**
    * <p>catalog type. See CatalogType (currently supported: TABLE, MODEL, VOLUME). Optional. If not specified, all types are queried by default.</p>
    */
    @SerializedName("Types")
    @Expose
    private String [] Types;

    /**
    * <p>Data catalog source filter. See CatalogSourceEnum for valid values (METALAKE/CONNECTION/SETATS).</p>
    */
    @SerializedName("CatalogSources")
    @Expose
    private String [] CatalogSources;

    /**
    * Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is applied and all data is returned.</p>
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
     * Get <p>Unique workspace id. Required.</p> 
     * @return WorkspaceId <p>Unique workspace id. Required.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Unique workspace id. Required.</p>
     * @param WorkspaceId <p>Unique workspace id. Required.</p>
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
     * Get <p>Pagination token (Base64-encoded, containing offset, snapshotId, and other information).</p> 
     * @return PageToken <p>Pagination token (Base64-encoded, containing offset, snapshotId, and other information).</p>
     */
    public String getPageToken() {
        return this.PageToken;
    }

    /**
     * Set <p>Pagination token (Base64-encoded, containing offset, snapshotId, and other information).</p>
     * @param PageToken <p>Pagination token (Base64-encoded, containing offset, snapshotId, and other information).</p>
     */
    public void setPageToken(String PageToken) {
        this.PageToken = PageToken;
    }

    /**
     * Get <p>catalog type. See CatalogType (currently supported: TABLE, MODEL, VOLUME). Optional. If not specified, all types are queried by default.</p> 
     * @return Types <p>catalog type. See CatalogType (currently supported: TABLE, MODEL, VOLUME). Optional. If not specified, all types are queried by default.</p>
     */
    public String [] getTypes() {
        return this.Types;
    }

    /**
     * Set <p>catalog type. See CatalogType (currently supported: TABLE, MODEL, VOLUME). Optional. If not specified, all types are queried by default.</p>
     * @param Types <p>catalog type. See CatalogType (currently supported: TABLE, MODEL, VOLUME). Optional. If not specified, all types are queried by default.</p>
     */
    public void setTypes(String [] Types) {
        this.Types = Types;
    }

    /**
     * Get <p>Data catalog source filter. See CatalogSourceEnum for valid values (METALAKE/CONNECTION/SETATS).</p> 
     * @return CatalogSources <p>Data catalog source filter. See CatalogSourceEnum for valid values (METALAKE/CONNECTION/SETATS).</p>
     */
    public String [] getCatalogSources() {
        return this.CatalogSources;
    }

    /**
     * Set <p>Data catalog source filter. See CatalogSourceEnum for valid values (METALAKE/CONNECTION/SETATS).</p>
     * @param CatalogSources <p>Data catalog source filter. See CatalogSourceEnum for valid values (METALAKE/CONNECTION/SETATS).</p>
     */
    public void setCatalogSources(String [] CatalogSources) {
        this.CatalogSources = CatalogSources;
    }

    /**
     * Get Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is applied and all data is returned.</p> 
     * @return ConnectionId Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is applied and all data is returned.</p>
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is applied and all data is returned.</p>
     * @param ConnectionId Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is applied and all data is returned.</p>
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    public ListCatalogNamesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListCatalogNamesRequest(ListCatalogNamesRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.MaxResults != null) {
            this.MaxResults = new String(source.MaxResults);
        }
        if (source.PageToken != null) {
            this.PageToken = new String(source.PageToken);
        }
        if (source.Types != null) {
            this.Types = new String[source.Types.length];
            for (int i = 0; i < source.Types.length; i++) {
                this.Types[i] = new String(source.Types[i]);
            }
        }
        if (source.CatalogSources != null) {
            this.CatalogSources = new String[source.CatalogSources.length];
            for (int i = 0; i < source.CatalogSources.length; i++) {
                this.CatalogSources[i] = new String(source.CatalogSources[i]);
            }
        }
        if (source.ConnectionId != null) {
            this.ConnectionId = new String(source.ConnectionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "MaxResults", this.MaxResults);
        this.setParamSimple(map, prefix + "PageToken", this.PageToken);
        this.setParamArraySimple(map, prefix + "Types.", this.Types);
        this.setParamArraySimple(map, prefix + "CatalogSources.", this.CatalogSources);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);

    }
}

