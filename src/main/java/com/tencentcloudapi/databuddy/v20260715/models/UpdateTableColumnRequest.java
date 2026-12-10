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

public class UpdateTableColumnRequest extends AbstractModel {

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
    * <p>Table name. Required.</p>
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * <p>Unique id of the workspace where the call is made. Required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of field descriptions. Required.</p>
    */
    @SerializedName("Columns")
    @Expose
    private ColumnBrief [] Columns;

    /**
    * <p>Data source connection ID. Optional. The analysis edition catalog does not support write operations. If a non-empty value is passed in, an error is returned. You can obtain the ID through ListConnections.</p>
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * <p>Data catalog source. Optional (new field added for Setats integration). Valid values: METALAKE (pro edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p>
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
     * Get <p>Table name. Required.</p> 
     * @return TableName <p>Table name. Required.</p>
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set <p>Table name. Required.</p>
     * @param TableName <p>Table name. Required.</p>
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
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
     * Get <p>List of field descriptions. Required.</p> 
     * @return Columns <p>List of field descriptions. Required.</p>
     */
    public ColumnBrief [] getColumns() {
        return this.Columns;
    }

    /**
     * Set <p>List of field descriptions. Required.</p>
     * @param Columns <p>List of field descriptions. Required.</p>
     */
    public void setColumns(ColumnBrief [] Columns) {
        this.Columns = Columns;
    }

    /**
     * Get <p>Data source connection ID. Optional. The analysis edition catalog does not support write operations. If a non-empty value is passed in, an error is returned. You can obtain the ID through ListConnections.</p> 
     * @return ConnectionId <p>Data source connection ID. Optional. The analysis edition catalog does not support write operations. If a non-empty value is passed in, an error is returned. You can obtain the ID through ListConnections.</p>
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set <p>Data source connection ID. Optional. The analysis edition catalog does not support write operations. If a non-empty value is passed in, an error is returned. You can obtain the ID through ListConnections.</p>
     * @param ConnectionId <p>Data source connection ID. Optional. The analysis edition catalog does not support write operations. If a non-empty value is passed in, an error is returned. You can obtain the ID through ListConnections.</p>
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get <p>Data catalog source. Optional (new field added for Setats integration). Valid values: METALAKE (pro edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p> 
     * @return CatalogSource <p>Data catalog source. Optional (new field added for Setats integration). Valid values: METALAKE (pro edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Data catalog source. Optional (new field added for Setats integration). Valid values: METALAKE (pro edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p>
     * @param CatalogSource <p>Data catalog source. Optional (new field added for Setats integration). Valid values: METALAKE (pro edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource > non-empty ConnectionId (treated as CONNECTION) > default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    public UpdateTableColumnRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateTableColumnRequest(UpdateTableColumnRequest source) {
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
        if (source.Columns != null) {
            this.Columns = new ColumnBrief[source.Columns.length];
            for (int i = 0; i < source.Columns.length; i++) {
                this.Columns[i] = new ColumnBrief(source.Columns[i]);
            }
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
        this.setParamArrayObj(map, prefix + "Columns.", this.Columns);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);

    }
}

