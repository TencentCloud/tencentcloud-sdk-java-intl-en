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

public class GetTablesRequest extends AbstractModel {

    /**
    * <p>Unique id of the workspace where the API is called. This parameter is required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of full table names in the format of catalogName.schemaName.tableName. This parameter is required. At least 1 and at most 20 entries are allowed.</p>
    */
    @SerializedName("FullNames")
    @Expose
    private String [] FullNames;

    /**
    * <p>Data retrieval option. This parameter is optional. It controls whether to return permission information and whether to filter by permission.</p>
    */
    @SerializedName("FetchOption")
    @Expose
    private FetchOption FetchOption;

    /**
    * Data source connection ID. This parameter is optional (a new field in the integrated edition). If it is not empty, the analysis edition path is used, and all FullNames must belong to the same catalog (an additional constraint of the analysis edition). If it is empty/not specified, the professional edition TcLake path is used.
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * Data catalog source. This parameter is optional (a new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicitly non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored.
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
     * Get <p>Unique id of the workspace where the API is called. This parameter is required.</p> 
     * @return WorkspaceId <p>Unique id of the workspace where the API is called. This parameter is required.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Unique id of the workspace where the API is called. This parameter is required.</p>
     * @param WorkspaceId <p>Unique id of the workspace where the API is called. This parameter is required.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>List of full table names in the format of catalogName.schemaName.tableName. This parameter is required. At least 1 and at most 20 entries are allowed.</p> 
     * @return FullNames <p>List of full table names in the format of catalogName.schemaName.tableName. This parameter is required. At least 1 and at most 20 entries are allowed.</p>
     */
    public String [] getFullNames() {
        return this.FullNames;
    }

    /**
     * Set <p>List of full table names in the format of catalogName.schemaName.tableName. This parameter is required. At least 1 and at most 20 entries are allowed.</p>
     * @param FullNames <p>List of full table names in the format of catalogName.schemaName.tableName. This parameter is required. At least 1 and at most 20 entries are allowed.</p>
     */
    public void setFullNames(String [] FullNames) {
        this.FullNames = FullNames;
    }

    /**
     * Get <p>Data retrieval option. This parameter is optional. It controls whether to return permission information and whether to filter by permission.</p> 
     * @return FetchOption <p>Data retrieval option. This parameter is optional. It controls whether to return permission information and whether to filter by permission.</p>
     */
    public FetchOption getFetchOption() {
        return this.FetchOption;
    }

    /**
     * Set <p>Data retrieval option. This parameter is optional. It controls whether to return permission information and whether to filter by permission.</p>
     * @param FetchOption <p>Data retrieval option. This parameter is optional. It controls whether to return permission information and whether to filter by permission.</p>
     */
    public void setFetchOption(FetchOption FetchOption) {
        this.FetchOption = FetchOption;
    }

    /**
     * Get Data source connection ID. This parameter is optional (a new field in the integrated edition). If it is not empty, the analysis edition path is used, and all FullNames must belong to the same catalog (an additional constraint of the analysis edition). If it is empty/not specified, the professional edition TcLake path is used. 
     * @return ConnectionId Data source connection ID. This parameter is optional (a new field in the integrated edition). If it is not empty, the analysis edition path is used, and all FullNames must belong to the same catalog (an additional constraint of the analysis edition). If it is empty/not specified, the professional edition TcLake path is used.
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set Data source connection ID. This parameter is optional (a new field in the integrated edition). If it is not empty, the analysis edition path is used, and all FullNames must belong to the same catalog (an additional constraint of the analysis edition). If it is empty/not specified, the professional edition TcLake path is used.
     * @param ConnectionId Data source connection ID. This parameter is optional (a new field in the integrated edition). If it is not empty, the analysis edition path is used, and all FullNames must belong to the same catalog (an additional constraint of the analysis edition). If it is empty/not specified, the professional edition TcLake path is used.
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get Data catalog source. This parameter is optional (a new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicitly non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored. 
     * @return CatalogSource Data catalog source. This parameter is optional (a new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicitly non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored.
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set Data catalog source. This parameter is optional (a new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicitly non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored.
     * @param CatalogSource Data catalog source. This parameter is optional (a new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicitly non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored.
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    public GetTablesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetTablesRequest(GetTablesRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.FullNames != null) {
            this.FullNames = new String[source.FullNames.length];
            for (int i = 0; i < source.FullNames.length; i++) {
                this.FullNames[i] = new String(source.FullNames[i]);
            }
        }
        if (source.FetchOption != null) {
            this.FetchOption = new FetchOption(source.FetchOption);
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
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArraySimple(map, prefix + "FullNames.", this.FullNames);
        this.setParamObj(map, prefix + "FetchOption.", this.FetchOption);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);

    }
}

