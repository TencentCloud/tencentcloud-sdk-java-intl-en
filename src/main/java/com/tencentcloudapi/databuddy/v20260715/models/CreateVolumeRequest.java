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

public class CreateVolumeRequest extends AbstractModel {

    /**
    * catalog information
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * schema information
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * Data volume name.
    */
    @SerializedName("VolumeName")
    @Expose
    private String VolumeName;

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
    * Storage location.
    */
    @SerializedName("StorageLocation")
    @Expose
    private String StorageLocation;

    /**
    * Data volume type.
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
     * Get catalog information 
     * @return CatalogName catalog information
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set catalog information
     * @param CatalogName catalog information
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get schema information 
     * @return SchemaName schema information
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set schema information
     * @param SchemaName schema information
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get Data volume name. 
     * @return VolumeName Data volume name.
     */
    public String getVolumeName() {
        return this.VolumeName;
    }

    /**
     * Set Data volume name.
     * @param VolumeName Data volume name.
     */
    public void setVolumeName(String VolumeName) {
        this.VolumeName = VolumeName;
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

    /**
     * Get Storage location. 
     * @return StorageLocation Storage location.
     */
    public String getStorageLocation() {
        return this.StorageLocation;
    }

    /**
     * Set Storage location.
     * @param StorageLocation Storage location.
     */
    public void setStorageLocation(String StorageLocation) {
        this.StorageLocation = StorageLocation;
    }

    /**
     * Get Data volume type. 
     * @return Type Data volume type.
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set Data volume type.
     * @param Type Data volume type.
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    public CreateVolumeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateVolumeRequest(CreateVolumeRequest source) {
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.VolumeName != null) {
            this.VolumeName = new String(source.VolumeName);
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
        if (source.StorageLocation != null) {
            this.StorageLocation = new String(source.StorageLocation);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "VolumeName", this.VolumeName);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamSimple(map, prefix + "StorageLocation", this.StorageLocation);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

