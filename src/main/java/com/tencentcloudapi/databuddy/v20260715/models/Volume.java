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

public class Volume extends AbstractModel {

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>catalog information.</p>
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * <p>schema information.</p>
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * <p>Model description.</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * <p>Storage location.</p>
    */
    @SerializedName("StorageLocation")
    @Expose
    private String StorageLocation;

    /**
    * <p>Extended data.</p>
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
    * <p>Audit data.</p>
    */
    @SerializedName("Audit")
    @Expose
    private Audit Audit;

    /**
    * Data volume type. Valid values: MANAGED (internal management) and EXTERNAL (external storage).
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Owner information.</p>
    */
    @SerializedName("MetaOwner")
    @Expose
    private MetaOwner MetaOwner;

    /**
    * <p>Globally unique asset ID.</p>
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * <p>Permissions of the current user on this entity.</p>
    */
    @SerializedName("PermissionDetail")
    @Expose
    private PermissionDetail PermissionDetail;

    /**
    * <p>List of tags. Note: This field is returned only when FetchTags=true is set in the request. By default, it is not returned.</p>
    */
    @SerializedName("Tags")
    @Expose
    private CommonTagInfo [] Tags;

    /**
     * Get <p>Name.</p> 
     * @return Name <p>Name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name.</p>
     * @param Name <p>Name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>catalog information.</p> 
     * @return CatalogName <p>catalog information.</p>
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set <p>catalog information.</p>
     * @param CatalogName <p>catalog information.</p>
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get <p>schema information.</p> 
     * @return SchemaName <p>schema information.</p>
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set <p>schema information.</p>
     * @param SchemaName <p>schema information.</p>
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get <p>Model description.</p> 
     * @return Comment <p>Model description.</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>Model description.</p>
     * @param Comment <p>Model description.</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get <p>Storage location.</p> 
     * @return StorageLocation <p>Storage location.</p>
     */
    public String getStorageLocation() {
        return this.StorageLocation;
    }

    /**
     * Set <p>Storage location.</p>
     * @param StorageLocation <p>Storage location.</p>
     */
    public void setStorageLocation(String StorageLocation) {
        this.StorageLocation = StorageLocation;
    }

    /**
     * Get <p>Extended data.</p> 
     * @return Properties <p>Extended data.</p>
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set <p>Extended data.</p>
     * @param Properties <p>Extended data.</p>
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get <p>Audit data.</p> 
     * @return Audit <p>Audit data.</p>
     */
    public Audit getAudit() {
        return this.Audit;
    }

    /**
     * Set <p>Audit data.</p>
     * @param Audit <p>Audit data.</p>
     */
    public void setAudit(Audit Audit) {
        this.Audit = Audit;
    }

    /**
     * Get Data volume type. Valid values: MANAGED (internal management) and EXTERNAL (external storage). 
     * @return Type Data volume type. Valid values: MANAGED (internal management) and EXTERNAL (external storage).
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set Data volume type. Valid values: MANAGED (internal management) and EXTERNAL (external storage).
     * @param Type Data volume type. Valid values: MANAGED (internal management) and EXTERNAL (external storage).
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Owner information.</p> 
     * @return MetaOwner <p>Owner information.</p>
     */
    public MetaOwner getMetaOwner() {
        return this.MetaOwner;
    }

    /**
     * Set <p>Owner information.</p>
     * @param MetaOwner <p>Owner information.</p>
     */
    public void setMetaOwner(MetaOwner MetaOwner) {
        this.MetaOwner = MetaOwner;
    }

    /**
     * Get <p>Globally unique asset ID.</p> 
     * @return AssetGuid <p>Globally unique asset ID.</p>
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set <p>Globally unique asset ID.</p>
     * @param AssetGuid <p>Globally unique asset ID.</p>
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    /**
     * Get <p>Permissions of the current user on this entity.</p> 
     * @return PermissionDetail <p>Permissions of the current user on this entity.</p>
     */
    public PermissionDetail getPermissionDetail() {
        return this.PermissionDetail;
    }

    /**
     * Set <p>Permissions of the current user on this entity.</p>
     * @param PermissionDetail <p>Permissions of the current user on this entity.</p>
     */
    public void setPermissionDetail(PermissionDetail PermissionDetail) {
        this.PermissionDetail = PermissionDetail;
    }

    /**
     * Get <p>List of tags. Note: This field is returned only when FetchTags=true is set in the request. By default, it is not returned.</p> 
     * @return Tags <p>List of tags. Note: This field is returned only when FetchTags=true is set in the request. By default, it is not returned.</p>
     */
    public CommonTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>List of tags. Note: This field is returned only when FetchTags=true is set in the request. By default, it is not returned.</p>
     * @param Tags <p>List of tags. Note: This field is returned only when FetchTags=true is set in the request. By default, it is not returned.</p>
     */
    public void setTags(CommonTagInfo [] Tags) {
        this.Tags = Tags;
    }

    public Volume() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Volume(Volume source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.StorageLocation != null) {
            this.StorageLocation = new String(source.StorageLocation);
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
        if (source.Type != null) {
            this.Type = new String(source.Type);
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
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "StorageLocation", this.StorageLocation);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamObj(map, prefix + "Audit.", this.Audit);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamObj(map, prefix + "MetaOwner.", this.MetaOwner);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);
        this.setParamObj(map, prefix + "PermissionDetail.", this.PermissionDetail);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

