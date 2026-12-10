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

public class GetTableRequest extends AbstractModel {

    /**
    * <p>Data catalog name</p>
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * <p>Database name.</p>
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * <p>Table name</p>
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * <p>Unique id of the workspace where the call is made</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Data acquisition option. Optional. Controls whether to return permission information and filter by permission.</p>
    */
    @SerializedName("FetchOption")
    @Expose
    private FetchOption FetchOption;

    /**
    * Data source connection ID. Optional (new field in the integrated edition). If not empty, the analysis edition path is used. If empty/default, the professional edition TcLake path is used.
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * Data catalog source. Optional (new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored.
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
     * Get <p>Data catalog name</p> 
     * @return CatalogName <p>Data catalog name</p>
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set <p>Data catalog name</p>
     * @param CatalogName <p>Data catalog name</p>
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get <p>Database name.</p> 
     * @return SchemaName <p>Database name.</p>
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set <p>Database name.</p>
     * @param SchemaName <p>Database name.</p>
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get <p>Table name</p> 
     * @return TableName <p>Table name</p>
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set <p>Table name</p>
     * @param TableName <p>Table name</p>
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
    }

    /**
     * Get <p>Unique id of the workspace where the call is made</p> 
     * @return WorkspaceId <p>Unique id of the workspace where the call is made</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Unique id of the workspace where the call is made</p>
     * @param WorkspaceId <p>Unique id of the workspace where the call is made</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Data acquisition option. Optional. Controls whether to return permission information and filter by permission.</p> 
     * @return FetchOption <p>Data acquisition option. Optional. Controls whether to return permission information and filter by permission.</p>
     */
    public FetchOption getFetchOption() {
        return this.FetchOption;
    }

    /**
     * Set <p>Data acquisition option. Optional. Controls whether to return permission information and filter by permission.</p>
     * @param FetchOption <p>Data acquisition option. Optional. Controls whether to return permission information and filter by permission.</p>
     */
    public void setFetchOption(FetchOption FetchOption) {
        this.FetchOption = FetchOption;
    }

    /**
     * Get Data source connection ID. Optional (new field in the integrated edition). If not empty, the analysis edition path is used. If empty/default, the professional edition TcLake path is used. 
     * @return ConnectionId Data source connection ID. Optional (new field in the integrated edition). If not empty, the analysis edition path is used. If empty/default, the professional edition TcLake path is used.
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set Data source connection ID. Optional (new field in the integrated edition). If not empty, the analysis edition path is used. If empty/default, the professional edition TcLake path is used.
     * @param ConnectionId Data source connection ID. Optional (new field in the integrated edition). If not empty, the analysis edition path is used. If empty/default, the professional edition TcLake path is used.
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get Data catalog source. Optional (new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored. 
     * @return CatalogSource Data catalog source. Optional (new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored.
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set Data catalog source. Optional (new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored.
     * @param CatalogSource Data catalog source. Optional (new field in the Setats integrated edition). Valid values: METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId will be ignored.
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    public GetTableRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetTableRequest(GetTableRequest source) {
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.TableName != null) {
            this.TableName = new String(source.TableName);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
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
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "TableName", this.TableName);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamObj(map, prefix + "FetchOption.", this.FetchOption);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);

    }
}

