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

public class FeatureTable extends AbstractModel {

    /**
    * Table name
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Full name.
    */
    @SerializedName("FullName")
    @Expose
    private String FullName;

    /**
    * Asset description.
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * Database name.
    */
    @SerializedName("DatabaseName")
    @Expose
    private String DatabaseName;

    /**
    * Modification time in ISO 8601 format.
    */
    @SerializedName("ModifiedTime")
    @Expose
    private String ModifiedTime;

    /**
    * Creation time in ISO 8601 format.
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * Tag.
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * Owner.
    */
    @SerializedName("Owner")
    @Expose
    private Owner Owner;

    /**
    * Workspace ID.
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * Asset ID.
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
     * Get Table name 
     * @return Name Table name
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Table name
     * @param Name Table name
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Full name. 
     * @return FullName Full name.
     */
    public String getFullName() {
        return this.FullName;
    }

    /**
     * Set Full name.
     * @param FullName Full name.
     */
    public void setFullName(String FullName) {
        this.FullName = FullName;
    }

    /**
     * Get Asset description. 
     * @return Comment Asset description.
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Asset description.
     * @param Comment Asset description.
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get Database name. 
     * @return DatabaseName Database name.
     */
    public String getDatabaseName() {
        return this.DatabaseName;
    }

    /**
     * Set Database name.
     * @param DatabaseName Database name.
     */
    public void setDatabaseName(String DatabaseName) {
        this.DatabaseName = DatabaseName;
    }

    /**
     * Get Modification time in ISO 8601 format. 
     * @return ModifiedTime Modification time in ISO 8601 format.
     */
    public String getModifiedTime() {
        return this.ModifiedTime;
    }

    /**
     * Set Modification time in ISO 8601 format.
     * @param ModifiedTime Modification time in ISO 8601 format.
     */
    public void setModifiedTime(String ModifiedTime) {
        this.ModifiedTime = ModifiedTime;
    }

    /**
     * Get Creation time in ISO 8601 format. 
     * @return CreateTime Creation time in ISO 8601 format.
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set Creation time in ISO 8601 format.
     * @param CreateTime Creation time in ISO 8601 format.
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get Tag. 
     * @return Tags Tag.
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set Tag.
     * @param Tags Tag.
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get Owner. 
     * @return Owner Owner.
     */
    public Owner getOwner() {
        return this.Owner;
    }

    /**
     * Set Owner.
     * @param Owner Owner.
     */
    public void setOwner(Owner Owner) {
        this.Owner = Owner;
    }

    /**
     * Get Workspace ID. 
     * @return WorkspaceId Workspace ID.
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set Workspace ID.
     * @param WorkspaceId Workspace ID.
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get Asset ID. 
     * @return AssetGuid Asset ID.
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set Asset ID.
     * @param AssetGuid Asset ID.
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    public FeatureTable() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FeatureTable(FeatureTable source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.FullName != null) {
            this.FullName = new String(source.FullName);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.DatabaseName != null) {
            this.DatabaseName = new String(source.DatabaseName);
        }
        if (source.ModifiedTime != null) {
            this.ModifiedTime = new String(source.ModifiedTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.Owner != null) {
            this.Owner = new Owner(source.Owner);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "FullName", this.FullName);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "DatabaseName", this.DatabaseName);
        this.setParamSimple(map, prefix + "ModifiedTime", this.ModifiedTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "Owner.", this.Owner);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);

    }
}

