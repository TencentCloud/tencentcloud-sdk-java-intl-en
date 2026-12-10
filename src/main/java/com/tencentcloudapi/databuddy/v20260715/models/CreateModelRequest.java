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

public class CreateModelRequest extends AbstractModel {

    /**
    * catalog information.
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * schema information.
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * Model name.
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * Unique id of the workspace where the call is made.
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * Description information
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * Extension parameter.
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
     * Get catalog information. 
     * @return CatalogName catalog information.
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set catalog information.
     * @param CatalogName catalog information.
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get schema information. 
     * @return SchemaName schema information.
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set schema information.
     * @param SchemaName schema information.
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get Model name. 
     * @return ModelName Model name.
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set Model name.
     * @param ModelName Model name.
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get Unique id of the workspace where the call is made. 
     * @return WorkspaceId Unique id of the workspace where the call is made.
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set Unique id of the workspace where the call is made.
     * @param WorkspaceId Unique id of the workspace where the call is made.
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get Description information 
     * @return Comment Description information
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Description information
     * @param Comment Description information
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get Extension parameter. 
     * @return Properties Extension parameter.
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set Extension parameter.
     * @param Properties Extension parameter.
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    public CreateModelRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateModelRequest(CreateModelRequest source) {
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Properties != null) {
            this.Properties = new KVPair[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new KVPair(source.Properties[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);

    }
}

