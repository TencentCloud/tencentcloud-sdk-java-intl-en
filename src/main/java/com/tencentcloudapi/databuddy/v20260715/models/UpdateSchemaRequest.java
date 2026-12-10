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

public class UpdateSchemaRequest extends AbstractModel {

    /**
    * <p>Data catalog name. Required.</p>
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * <p>schema name. Required.</p>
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
    * <p>New description. Optional. If empty, the comment is not modified.</p>
    */
    @SerializedName("NewComment")
    @Expose
    private String NewComment;

    /**
    * <p>Data source connection ID. Optional. The analytics edition catalog does not support write operations. If a non-empty value is passed, an error is returned. You can obtain the ID through ListConnections.</p>
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * <p>Data catalog source. Optional (new field added for Setats fusion). Valid values: METALAKE (pro edition tclake) / CONNECTION (analytics edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource &gt; Non-empty ConnectionId (treated as CONNECTION) &gt; Default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p>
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
     * Get <p>schema name. Required.</p> 
     * @return SchemaName <p>schema name. Required.</p>
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set <p>schema name. Required.</p>
     * @param SchemaName <p>schema name. Required.</p>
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
     * Get <p>New description. Optional. If empty, the comment is not modified.</p> 
     * @return NewComment <p>New description. Optional. If empty, the comment is not modified.</p>
     */
    public String getNewComment() {
        return this.NewComment;
    }

    /**
     * Set <p>New description. Optional. If empty, the comment is not modified.</p>
     * @param NewComment <p>New description. Optional. If empty, the comment is not modified.</p>
     */
    public void setNewComment(String NewComment) {
        this.NewComment = NewComment;
    }

    /**
     * Get <p>Data source connection ID. Optional. The analytics edition catalog does not support write operations. If a non-empty value is passed, an error is returned. You can obtain the ID through ListConnections.</p> 
     * @return ConnectionId <p>Data source connection ID. Optional. The analytics edition catalog does not support write operations. If a non-empty value is passed, an error is returned. You can obtain the ID through ListConnections.</p>
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set <p>Data source connection ID. Optional. The analytics edition catalog does not support write operations. If a non-empty value is passed, an error is returned. You can obtain the ID through ListConnections.</p>
     * @param ConnectionId <p>Data source connection ID. Optional. The analytics edition catalog does not support write operations. If a non-empty value is passed, an error is returned. You can obtain the ID through ListConnections.</p>
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get <p>Data catalog source. Optional (new field added for Setats fusion). Valid values: METALAKE (pro edition tclake) / CONNECTION (analytics edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource &gt; Non-empty ConnectionId (treated as CONNECTION) &gt; Default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p> 
     * @return CatalogSource <p>Data catalog source. Optional (new field added for Setats fusion). Valid values: METALAKE (pro edition tclake) / CONNECTION (analytics edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource &gt; Non-empty ConnectionId (treated as CONNECTION) &gt; Default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Data catalog source. Optional (new field added for Setats fusion). Valid values: METALAKE (pro edition tclake) / CONNECTION (analytics edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource &gt; Non-empty ConnectionId (treated as CONNECTION) &gt; Default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p>
     * @param CatalogSource <p>Data catalog source. Optional (new field added for Setats fusion). Valid values: METALAKE (pro edition tclake) / CONNECTION (analytics edition Linked Catalog) / SETATS (Setats metadata). Routing priority: Explicit non-empty CatalogSource &gt; Non-empty ConnectionId (treated as CONNECTION) &gt; Default METALAKE. If CatalogSource is not empty, ConnectionId is ignored.</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    public UpdateSchemaRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateSchemaRequest(UpdateSchemaRequest source) {
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.NewComment != null) {
            this.NewComment = new String(source.NewComment);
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
        this.setParamSimple(map, prefix + "NewComment", this.NewComment);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);

    }
}

