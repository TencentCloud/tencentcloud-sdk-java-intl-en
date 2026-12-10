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

public class ListCatalogsRequest extends AbstractModel {

    /**
    * <p>Unique workspace id.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Maximum number of results.</p>
    */
    @SerializedName("MaxResults")
    @Expose
    private Long MaxResults;

    /**
    * <p>Pagination token.</p>
    */
    @SerializedName("PageToken")
    @Expose
    private String PageToken;

    /**
    * <p>catalog type. Valid values: TABLE, MODEL, and VOLUME.</p>
    */
    @SerializedName("Types")
    @Expose
    private String [] Types;

    /**
    * <p>Indicates whether to return only the catalogs that the current workspace has permission to access. If false, catalogs that the current user has permission to manage are also returned.</p>
    */
    @SerializedName("CurrentWorkspaceOnly")
    @Expose
    private Boolean CurrentWorkspaceOnly;

    /**
    * <p>Data retrieval option. Optional. Controls whether to return permission information and filter by permission.</p>
    */
    @SerializedName("FetchOption")
    @Expose
    private FetchOption FetchOption;

    /**
    * Data catalog source filter (new field in the integrated edition). For valid values, see CatalogSourceEnum. Empty array or not specified: Only tclake is queried. ["METALAKE"]: Only tclake is queried. ["CONNECTION"]: Only the analytics edition ana_catalog is queried. ["METALAKE","CONNECTION"]: Results are merged and returned.
    */
    @SerializedName("CatalogSources")
    @Expose
    private String [] CatalogSources;

    /**
    * Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is performed and all data is returned.
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
     * Get <p>Unique workspace id.</p> 
     * @return WorkspaceId <p>Unique workspace id.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Unique workspace id.</p>
     * @param WorkspaceId <p>Unique workspace id.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Maximum number of results.</p> 
     * @return MaxResults <p>Maximum number of results.</p>
     */
    public Long getMaxResults() {
        return this.MaxResults;
    }

    /**
     * Set <p>Maximum number of results.</p>
     * @param MaxResults <p>Maximum number of results.</p>
     */
    public void setMaxResults(Long MaxResults) {
        this.MaxResults = MaxResults;
    }

    /**
     * Get <p>Pagination token.</p> 
     * @return PageToken <p>Pagination token.</p>
     */
    public String getPageToken() {
        return this.PageToken;
    }

    /**
     * Set <p>Pagination token.</p>
     * @param PageToken <p>Pagination token.</p>
     */
    public void setPageToken(String PageToken) {
        this.PageToken = PageToken;
    }

    /**
     * Get <p>catalog type. Valid values: TABLE, MODEL, and VOLUME.</p> 
     * @return Types <p>catalog type. Valid values: TABLE, MODEL, and VOLUME.</p>
     */
    public String [] getTypes() {
        return this.Types;
    }

    /**
     * Set <p>catalog type. Valid values: TABLE, MODEL, and VOLUME.</p>
     * @param Types <p>catalog type. Valid values: TABLE, MODEL, and VOLUME.</p>
     */
    public void setTypes(String [] Types) {
        this.Types = Types;
    }

    /**
     * Get <p>Indicates whether to return only the catalogs that the current workspace has permission to access. If false, catalogs that the current user has permission to manage are also returned.</p> 
     * @return CurrentWorkspaceOnly <p>Indicates whether to return only the catalogs that the current workspace has permission to access. If false, catalogs that the current user has permission to manage are also returned.</p>
     */
    public Boolean getCurrentWorkspaceOnly() {
        return this.CurrentWorkspaceOnly;
    }

    /**
     * Set <p>Indicates whether to return only the catalogs that the current workspace has permission to access. If false, catalogs that the current user has permission to manage are also returned.</p>
     * @param CurrentWorkspaceOnly <p>Indicates whether to return only the catalogs that the current workspace has permission to access. If false, catalogs that the current user has permission to manage are also returned.</p>
     */
    public void setCurrentWorkspaceOnly(Boolean CurrentWorkspaceOnly) {
        this.CurrentWorkspaceOnly = CurrentWorkspaceOnly;
    }

    /**
     * Get <p>Data retrieval option. Optional. Controls whether to return permission information and filter by permission.</p> 
     * @return FetchOption <p>Data retrieval option. Optional. Controls whether to return permission information and filter by permission.</p>
     */
    public FetchOption getFetchOption() {
        return this.FetchOption;
    }

    /**
     * Set <p>Data retrieval option. Optional. Controls whether to return permission information and filter by permission.</p>
     * @param FetchOption <p>Data retrieval option. Optional. Controls whether to return permission information and filter by permission.</p>
     */
    public void setFetchOption(FetchOption FetchOption) {
        this.FetchOption = FetchOption;
    }

    /**
     * Get Data catalog source filter (new field in the integrated edition). For valid values, see CatalogSourceEnum. Empty array or not specified: Only tclake is queried. ["METALAKE"]: Only tclake is queried. ["CONNECTION"]: Only the analytics edition ana_catalog is queried. ["METALAKE","CONNECTION"]: Results are merged and returned. 
     * @return CatalogSources Data catalog source filter (new field in the integrated edition). For valid values, see CatalogSourceEnum. Empty array or not specified: Only tclake is queried. ["METALAKE"]: Only tclake is queried. ["CONNECTION"]: Only the analytics edition ana_catalog is queried. ["METALAKE","CONNECTION"]: Results are merged and returned.
     */
    public String [] getCatalogSources() {
        return this.CatalogSources;
    }

    /**
     * Set Data catalog source filter (new field in the integrated edition). For valid values, see CatalogSourceEnum. Empty array or not specified: Only tclake is queried. ["METALAKE"]: Only tclake is queried. ["CONNECTION"]: Only the analytics edition ana_catalog is queried. ["METALAKE","CONNECTION"]: Results are merged and returned.
     * @param CatalogSources Data catalog source filter (new field in the integrated edition). For valid values, see CatalogSourceEnum. Empty array or not specified: Only tclake is queried. ["METALAKE"]: Only tclake is queried. ["CONNECTION"]: Only the analytics edition ana_catalog is queried. ["METALAKE","CONNECTION"]: Results are merged and returned.
     */
    public void setCatalogSources(String [] CatalogSources) {
        this.CatalogSources = CatalogSources;
    }

    /**
     * Get Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is performed and all data is returned. 
     * @return ConnectionId Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is performed and all data is returned.
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is performed and all data is returned.
     * @param ConnectionId Data source connection ID. Optional. If specified, only catalogs/databases under this data source are returned. If not specified, no filtering is performed and all data is returned.
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    public ListCatalogsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListCatalogsRequest(ListCatalogsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.MaxResults != null) {
            this.MaxResults = new Long(source.MaxResults);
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
        if (source.CurrentWorkspaceOnly != null) {
            this.CurrentWorkspaceOnly = new Boolean(source.CurrentWorkspaceOnly);
        }
        if (source.FetchOption != null) {
            this.FetchOption = new FetchOption(source.FetchOption);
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
        this.setParamSimple(map, prefix + "CurrentWorkspaceOnly", this.CurrentWorkspaceOnly);
        this.setParamObj(map, prefix + "FetchOption.", this.FetchOption);
        this.setParamArraySimple(map, prefix + "CatalogSources.", this.CatalogSources);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);

    }
}

