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

public class UpdateModelVersionRequest extends AbstractModel {

    /**
    * <p>Catalog name. This parameter is required.</p>
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * <p>Schema name. This parameter is required.</p>
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * <p>Model name. This parameter is required.</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>Model version. This parameter is required.</p>
    */
    @SerializedName("ModelVersion")
    @Expose
    private Long ModelVersion;

    /**
    * <p>Unique id of the workspace where the call is made. This parameter is required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Alias to add. This parameter is optional.</p>
    */
    @SerializedName("AddedAliases")
    @Expose
    private String [] AddedAliases;

    /**
    * <p>Alias to remove. This parameter is optional.</p>
    */
    @SerializedName("RemovedAliases")
    @Expose
    private String [] RemovedAliases;

    /**
    * <p>New comment. This parameter is optional. If it is empty, the comment will not be modified.</p>
    */
    @SerializedName("NewComment")
    @Expose
    private String NewComment;

    /**
     * Get <p>Catalog name. This parameter is required.</p> 
     * @return CatalogName <p>Catalog name. This parameter is required.</p>
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set <p>Catalog name. This parameter is required.</p>
     * @param CatalogName <p>Catalog name. This parameter is required.</p>
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get <p>Schema name. This parameter is required.</p> 
     * @return SchemaName <p>Schema name. This parameter is required.</p>
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set <p>Schema name. This parameter is required.</p>
     * @param SchemaName <p>Schema name. This parameter is required.</p>
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get <p>Model name. This parameter is required.</p> 
     * @return ModelName <p>Model name. This parameter is required.</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>Model name. This parameter is required.</p>
     * @param ModelName <p>Model name. This parameter is required.</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>Model version. This parameter is required.</p> 
     * @return ModelVersion <p>Model version. This parameter is required.</p>
     */
    public Long getModelVersion() {
        return this.ModelVersion;
    }

    /**
     * Set <p>Model version. This parameter is required.</p>
     * @param ModelVersion <p>Model version. This parameter is required.</p>
     */
    public void setModelVersion(Long ModelVersion) {
        this.ModelVersion = ModelVersion;
    }

    /**
     * Get <p>Unique id of the workspace where the call is made. This parameter is required.</p> 
     * @return WorkspaceId <p>Unique id of the workspace where the call is made. This parameter is required.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Unique id of the workspace where the call is made. This parameter is required.</p>
     * @param WorkspaceId <p>Unique id of the workspace where the call is made. This parameter is required.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Alias to add. This parameter is optional.</p> 
     * @return AddedAliases <p>Alias to add. This parameter is optional.</p>
     */
    public String [] getAddedAliases() {
        return this.AddedAliases;
    }

    /**
     * Set <p>Alias to add. This parameter is optional.</p>
     * @param AddedAliases <p>Alias to add. This parameter is optional.</p>
     */
    public void setAddedAliases(String [] AddedAliases) {
        this.AddedAliases = AddedAliases;
    }

    /**
     * Get <p>Alias to remove. This parameter is optional.</p> 
     * @return RemovedAliases <p>Alias to remove. This parameter is optional.</p>
     */
    public String [] getRemovedAliases() {
        return this.RemovedAliases;
    }

    /**
     * Set <p>Alias to remove. This parameter is optional.</p>
     * @param RemovedAliases <p>Alias to remove. This parameter is optional.</p>
     */
    public void setRemovedAliases(String [] RemovedAliases) {
        this.RemovedAliases = RemovedAliases;
    }

    /**
     * Get <p>New comment. This parameter is optional. If it is empty, the comment will not be modified.</p> 
     * @return NewComment <p>New comment. This parameter is optional. If it is empty, the comment will not be modified.</p>
     */
    public String getNewComment() {
        return this.NewComment;
    }

    /**
     * Set <p>New comment. This parameter is optional. If it is empty, the comment will not be modified.</p>
     * @param NewComment <p>New comment. This parameter is optional. If it is empty, the comment will not be modified.</p>
     */
    public void setNewComment(String NewComment) {
        this.NewComment = NewComment;
    }

    public UpdateModelVersionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateModelVersionRequest(UpdateModelVersionRequest source) {
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.ModelVersion != null) {
            this.ModelVersion = new Long(source.ModelVersion);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.AddedAliases != null) {
            this.AddedAliases = new String[source.AddedAliases.length];
            for (int i = 0; i < source.AddedAliases.length; i++) {
                this.AddedAliases[i] = new String(source.AddedAliases[i]);
            }
        }
        if (source.RemovedAliases != null) {
            this.RemovedAliases = new String[source.RemovedAliases.length];
            for (int i = 0; i < source.RemovedAliases.length; i++) {
                this.RemovedAliases[i] = new String(source.RemovedAliases[i]);
            }
        }
        if (source.NewComment != null) {
            this.NewComment = new String(source.NewComment);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "ModelVersion", this.ModelVersion);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArraySimple(map, prefix + "AddedAliases.", this.AddedAliases);
        this.setParamArraySimple(map, prefix + "RemovedAliases.", this.RemovedAliases);
        this.setParamSimple(map, prefix + "NewComment", this.NewComment);

    }
}

