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

public class ViewInfo extends AbstractModel {

    /**
    * Table name
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Description.
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * Field information
    */
    @SerializedName("Columns")
    @Expose
    private ColumnInfo [] Columns;

    /**
    * Attribute Value
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
    * Editor
    */
    @SerializedName("Audit")
    @Expose
    private Audit Audit;

    /**
    * owner information
    */
    @SerializedName("MetaOwner")
    @Expose
    private MetaOwner MetaOwner;

    /**
    * Globally unique asset ID
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * Permission information of the current user on this entity.
    */
    @SerializedName("PermissionDetail")
    @Expose
    private PermissionDetail PermissionDetail;

    /**
    * List of tag information. Note: This is returned only when FetchTags=true is set in the request. By default, it is not returned.
    */
    @SerializedName("Tags")
    @Expose
    private CommonTagInfo [] Tags;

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
     * Get Description. 
     * @return Comment Description.
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Description.
     * @param Comment Description.
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get Field information 
     * @return Columns Field information
     */
    public ColumnInfo [] getColumns() {
        return this.Columns;
    }

    /**
     * Set Field information
     * @param Columns Field information
     */
    public void setColumns(ColumnInfo [] Columns) {
        this.Columns = Columns;
    }

    /**
     * Get Attribute Value 
     * @return Properties Attribute Value
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set Attribute Value
     * @param Properties Attribute Value
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get Editor 
     * @return Audit Editor
     */
    public Audit getAudit() {
        return this.Audit;
    }

    /**
     * Set Editor
     * @param Audit Editor
     */
    public void setAudit(Audit Audit) {
        this.Audit = Audit;
    }

    /**
     * Get owner information 
     * @return MetaOwner owner information
     */
    public MetaOwner getMetaOwner() {
        return this.MetaOwner;
    }

    /**
     * Set owner information
     * @param MetaOwner owner information
     */
    public void setMetaOwner(MetaOwner MetaOwner) {
        this.MetaOwner = MetaOwner;
    }

    /**
     * Get Globally unique asset ID 
     * @return AssetGuid Globally unique asset ID
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set Globally unique asset ID
     * @param AssetGuid Globally unique asset ID
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    /**
     * Get Permission information of the current user on this entity. 
     * @return PermissionDetail Permission information of the current user on this entity.
     */
    public PermissionDetail getPermissionDetail() {
        return this.PermissionDetail;
    }

    /**
     * Set Permission information of the current user on this entity.
     * @param PermissionDetail Permission information of the current user on this entity.
     */
    public void setPermissionDetail(PermissionDetail PermissionDetail) {
        this.PermissionDetail = PermissionDetail;
    }

    /**
     * Get List of tag information. Note: This is returned only when FetchTags=true is set in the request. By default, it is not returned. 
     * @return Tags List of tag information. Note: This is returned only when FetchTags=true is set in the request. By default, it is not returned.
     */
    public CommonTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set List of tag information. Note: This is returned only when FetchTags=true is set in the request. By default, it is not returned.
     * @param Tags List of tag information. Note: This is returned only when FetchTags=true is set in the request. By default, it is not returned.
     */
    public void setTags(CommonTagInfo [] Tags) {
        this.Tags = Tags;
    }

    public ViewInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ViewInfo(ViewInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Columns != null) {
            this.Columns = new ColumnInfo[source.Columns.length];
            for (int i = 0; i < source.Columns.length; i++) {
                this.Columns[i] = new ColumnInfo(source.Columns[i]);
            }
        }
        if (source.Properties != null) {
            this.Properties = new KVPair[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new KVPair(source.Properties[i]);
            }
        }
        if (source.Audit != null) {
            this.Audit = new Audit(source.Audit);
        }
        if (source.MetaOwner != null) {
            this.MetaOwner = new MetaOwner(source.MetaOwner);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
        if (source.PermissionDetail != null) {
            this.PermissionDetail = new PermissionDetail(source.PermissionDetail);
        }
        if (source.Tags != null) {
            this.Tags = new CommonTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new CommonTagInfo(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamArrayObj(map, prefix + "Columns.", this.Columns);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamObj(map, prefix + "Audit.", this.Audit);
        this.setParamObj(map, prefix + "MetaOwner.", this.MetaOwner);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);
        this.setParamObj(map, prefix + "PermissionDetail.", this.PermissionDetail);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

