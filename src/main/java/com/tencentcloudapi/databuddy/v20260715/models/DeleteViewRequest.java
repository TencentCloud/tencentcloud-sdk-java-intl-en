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

public class DeleteViewRequest extends AbstractModel {

    /**
    * Data directory name
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * Database name
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * View name
    */
    @SerializedName("ViewName")
    @Expose
    private String ViewName;

    /**
    * Unique id of the workspace where the call is made
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get Data directory name 
     * @return CatalogName Data directory name
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set Data directory name
     * @param CatalogName Data directory name
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get Database name 
     * @return SchemaName Database name
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set Database name
     * @param SchemaName Database name
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get View name 
     * @return ViewName View name
     */
    public String getViewName() {
        return this.ViewName;
    }

    /**
     * Set View name
     * @param ViewName View name
     */
    public void setViewName(String ViewName) {
        this.ViewName = ViewName;
    }

    /**
     * Get Unique id of the workspace where the call is made 
     * @return WorkspaceId Unique id of the workspace where the call is made
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set Unique id of the workspace where the call is made
     * @param WorkspaceId Unique id of the workspace where the call is made
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public DeleteViewRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteViewRequest(DeleteViewRequest source) {
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.ViewName != null) {
            this.ViewName = new String(source.ViewName);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "ViewName", this.ViewName);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

