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

public class Catalog extends AbstractModel {

    /**
    * <p>Unique id of the data catalog.</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Data catalog name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Data catalog type.</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Data catalog description.</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * <p>Status information: Registering: 0, pending test: 1, connected: 2, connection failed: 3, deleting: 4, deleted: 5.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Data catalog attributes.</p>
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
    * <p>Operator.</p>
    */
    @SerializedName("Operator")
    @Expose
    private String Operator;

    /**
    * <p>Owner information.</p>
    */
    @SerializedName("MetaOwner")
    @Expose
    private MetaOwner MetaOwner;

    /**
    * <p>Audit information.</p>
    */
    @SerializedName("Audit")
    @Expose
    private Audit Audit;

    /**
    * <p>Globally unique asset ID.</p>
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * <p>Current workspace permission level. The value corresponds to PermissionLevel: 0: no permission, 1: read-only, 2: read/write.</p>
    */
    @SerializedName("CurrentWorkspacePermissionLevel")
    @Expose
    private Long CurrentWorkspacePermissionLevel;

    /**
    * <p>tccatalog.identifier in tccatalog attributes.</p>
    */
    @SerializedName("Identifier")
    @Expose
    private String Identifier;

    /**
    * <p>Permission information of the current user on this entity.</p>
    */
    @SerializedName("PermissionDetail")
    @Expose
    private PermissionDetail PermissionDetail;

    /**
    * <p>Indicates whether it is an external data catalog (a catalog created based on a data source connection, such as MYSQL, EMR_HIVE, TCHOUSE_D, POSTGRESQL, or DLC). true: external catalog; false: built-in catalog (TABLE/MODEL/VOLUME).</p>
    */
    @SerializedName("IsExternal")
    @Expose
    private Boolean IsExternal;

    /**
    * <p>List of tag information. Note: This is returned only when FetchTags=true in the request. By default, it is not returned.</p>
    */
    @SerializedName("Tags")
    @Expose
    private CommonTagInfo [] Tags;

    /**
    * <p>Data catalog source.</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
    * <p>Catalog name or database name on the connection side (only available for three-part data sources in the analysis edition; empty string for two-part data sources). For MySQL-kernel three-part data sources such as Doris, StarRocks, and TChouse-D: external catalog name. For PG-kernel three-part data sources such as PostgreSQL, Tencent PG, GaussDB, and Hologres: databaseName. For two-part data sources such as MySQL: empty string. Note: This field is valid only in the analysis edition (CatalogSource=CONNECTION) and is not populated in the professional edition (METALAKE).</p>
    */
    @SerializedName("ConnectionCatalogName")
    @Expose
    private String ConnectionCatalogName;

    /**
     * Get <p>Unique id of the data catalog.</p> 
     * @return Id <p>Unique id of the data catalog.</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Unique id of the data catalog.</p>
     * @param Id <p>Unique id of the data catalog.</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Data catalog name.</p> 
     * @return Name <p>Data catalog name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Data catalog name.</p>
     * @param Name <p>Data catalog name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Data catalog type.</p> 
     * @return Type <p>Data catalog type.</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Data catalog type.</p>
     * @param Type <p>Data catalog type.</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Data catalog description.</p> 
     * @return Comment <p>Data catalog description.</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>Data catalog description.</p>
     * @param Comment <p>Data catalog description.</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get <p>Status information: Registering: 0, pending test: 1, connected: 2, connection failed: 3, deleting: 4, deleted: 5.</p> 
     * @return Status <p>Status information: Registering: 0, pending test: 1, connected: 2, connection failed: 3, deleting: 4, deleted: 5.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status information: Registering: 0, pending test: 1, connected: 2, connection failed: 3, deleting: 4, deleted: 5.</p>
     * @param Status <p>Status information: Registering: 0, pending test: 1, connected: 2, connection failed: 3, deleting: 4, deleted: 5.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Data catalog attributes.</p> 
     * @return Properties <p>Data catalog attributes.</p>
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set <p>Data catalog attributes.</p>
     * @param Properties <p>Data catalog attributes.</p>
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get <p>Operator.</p> 
     * @return Operator <p>Operator.</p>
     */
    public String getOperator() {
        return this.Operator;
    }

    /**
     * Set <p>Operator.</p>
     * @param Operator <p>Operator.</p>
     */
    public void setOperator(String Operator) {
        this.Operator = Operator;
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
     * Get <p>Audit information.</p> 
     * @return Audit <p>Audit information.</p>
     */
    public Audit getAudit() {
        return this.Audit;
    }

    /**
     * Set <p>Audit information.</p>
     * @param Audit <p>Audit information.</p>
     */
    public void setAudit(Audit Audit) {
        this.Audit = Audit;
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
     * Get <p>Current workspace permission level. The value corresponds to PermissionLevel: 0: no permission, 1: read-only, 2: read/write.</p> 
     * @return CurrentWorkspacePermissionLevel <p>Current workspace permission level. The value corresponds to PermissionLevel: 0: no permission, 1: read-only, 2: read/write.</p>
     */
    public Long getCurrentWorkspacePermissionLevel() {
        return this.CurrentWorkspacePermissionLevel;
    }

    /**
     * Set <p>Current workspace permission level. The value corresponds to PermissionLevel: 0: no permission, 1: read-only, 2: read/write.</p>
     * @param CurrentWorkspacePermissionLevel <p>Current workspace permission level. The value corresponds to PermissionLevel: 0: no permission, 1: read-only, 2: read/write.</p>
     */
    public void setCurrentWorkspacePermissionLevel(Long CurrentWorkspacePermissionLevel) {
        this.CurrentWorkspacePermissionLevel = CurrentWorkspacePermissionLevel;
    }

    /**
     * Get <p>tccatalog.identifier in tccatalog attributes.</p> 
     * @return Identifier <p>tccatalog.identifier in tccatalog attributes.</p>
     */
    public String getIdentifier() {
        return this.Identifier;
    }

    /**
     * Set <p>tccatalog.identifier in tccatalog attributes.</p>
     * @param Identifier <p>tccatalog.identifier in tccatalog attributes.</p>
     */
    public void setIdentifier(String Identifier) {
        this.Identifier = Identifier;
    }

    /**
     * Get <p>Permission information of the current user on this entity.</p> 
     * @return PermissionDetail <p>Permission information of the current user on this entity.</p>
     */
    public PermissionDetail getPermissionDetail() {
        return this.PermissionDetail;
    }

    /**
     * Set <p>Permission information of the current user on this entity.</p>
     * @param PermissionDetail <p>Permission information of the current user on this entity.</p>
     */
    public void setPermissionDetail(PermissionDetail PermissionDetail) {
        this.PermissionDetail = PermissionDetail;
    }

    /**
     * Get <p>Indicates whether it is an external data catalog (a catalog created based on a data source connection, such as MYSQL, EMR_HIVE, TCHOUSE_D, POSTGRESQL, or DLC). true: external catalog; false: built-in catalog (TABLE/MODEL/VOLUME).</p> 
     * @return IsExternal <p>Indicates whether it is an external data catalog (a catalog created based on a data source connection, such as MYSQL, EMR_HIVE, TCHOUSE_D, POSTGRESQL, or DLC). true: external catalog; false: built-in catalog (TABLE/MODEL/VOLUME).</p>
     */
    public Boolean getIsExternal() {
        return this.IsExternal;
    }

    /**
     * Set <p>Indicates whether it is an external data catalog (a catalog created based on a data source connection, such as MYSQL, EMR_HIVE, TCHOUSE_D, POSTGRESQL, or DLC). true: external catalog; false: built-in catalog (TABLE/MODEL/VOLUME).</p>
     * @param IsExternal <p>Indicates whether it is an external data catalog (a catalog created based on a data source connection, such as MYSQL, EMR_HIVE, TCHOUSE_D, POSTGRESQL, or DLC). true: external catalog; false: built-in catalog (TABLE/MODEL/VOLUME).</p>
     */
    public void setIsExternal(Boolean IsExternal) {
        this.IsExternal = IsExternal;
    }

    /**
     * Get <p>List of tag information. Note: This is returned only when FetchTags=true in the request. By default, it is not returned.</p> 
     * @return Tags <p>List of tag information. Note: This is returned only when FetchTags=true in the request. By default, it is not returned.</p>
     */
    public CommonTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>List of tag information. Note: This is returned only when FetchTags=true in the request. By default, it is not returned.</p>
     * @param Tags <p>List of tag information. Note: This is returned only when FetchTags=true in the request. By default, it is not returned.</p>
     */
    public void setTags(CommonTagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Data catalog source.</p> 
     * @return CatalogSource <p>Data catalog source.</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Data catalog source.</p>
     * @param CatalogSource <p>Data catalog source.</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    /**
     * Get <p>Catalog name or database name on the connection side (only available for three-part data sources in the analysis edition; empty string for two-part data sources). For MySQL-kernel three-part data sources such as Doris, StarRocks, and TChouse-D: external catalog name. For PG-kernel three-part data sources such as PostgreSQL, Tencent PG, GaussDB, and Hologres: databaseName. For two-part data sources such as MySQL: empty string. Note: This field is valid only in the analysis edition (CatalogSource=CONNECTION) and is not populated in the professional edition (METALAKE).</p> 
     * @return ConnectionCatalogName <p>Catalog name or database name on the connection side (only available for three-part data sources in the analysis edition; empty string for two-part data sources). For MySQL-kernel three-part data sources such as Doris, StarRocks, and TChouse-D: external catalog name. For PG-kernel three-part data sources such as PostgreSQL, Tencent PG, GaussDB, and Hologres: databaseName. For two-part data sources such as MySQL: empty string. Note: This field is valid only in the analysis edition (CatalogSource=CONNECTION) and is not populated in the professional edition (METALAKE).</p>
     */
    public String getConnectionCatalogName() {
        return this.ConnectionCatalogName;
    }

    /**
     * Set <p>Catalog name or database name on the connection side (only available for three-part data sources in the analysis edition; empty string for two-part data sources). For MySQL-kernel three-part data sources such as Doris, StarRocks, and TChouse-D: external catalog name. For PG-kernel three-part data sources such as PostgreSQL, Tencent PG, GaussDB, and Hologres: databaseName. For two-part data sources such as MySQL: empty string. Note: This field is valid only in the analysis edition (CatalogSource=CONNECTION) and is not populated in the professional edition (METALAKE).</p>
     * @param ConnectionCatalogName <p>Catalog name or database name on the connection side (only available for three-part data sources in the analysis edition; empty string for two-part data sources). For MySQL-kernel three-part data sources such as Doris, StarRocks, and TChouse-D: external catalog name. For PG-kernel three-part data sources such as PostgreSQL, Tencent PG, GaussDB, and Hologres: databaseName. For two-part data sources such as MySQL: empty string. Note: This field is valid only in the analysis edition (CatalogSource=CONNECTION) and is not populated in the professional edition (METALAKE).</p>
     */
    public void setConnectionCatalogName(String ConnectionCatalogName) {
        this.ConnectionCatalogName = ConnectionCatalogName;
    }

    public Catalog() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Catalog(Catalog source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Properties != null) {
            this.Properties = new KVPair[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new KVPair(source.Properties[i]);
            }
        }
        if (source.Operator != null) {
            this.Operator = new String(source.Operator);
        }
        if (source.MetaOwner != null) {
            this.MetaOwner = new MetaOwner(source.MetaOwner);
        }
        if (source.Audit != null) {
            this.Audit = new Audit(source.Audit);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
        if (source.CurrentWorkspacePermissionLevel != null) {
            this.CurrentWorkspacePermissionLevel = new Long(source.CurrentWorkspacePermissionLevel);
        }
        if (source.Identifier != null) {
            this.Identifier = new String(source.Identifier);
        }
        if (source.PermissionDetail != null) {
            this.PermissionDetail = new PermissionDetail(source.PermissionDetail);
        }
        if (source.IsExternal != null) {
            this.IsExternal = new Boolean(source.IsExternal);
        }
        if (source.Tags != null) {
            this.Tags = new CommonTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new CommonTagInfo(source.Tags[i]);
            }
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
        if (source.ConnectionCatalogName != null) {
            this.ConnectionCatalogName = new String(source.ConnectionCatalogName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamSimple(map, prefix + "Operator", this.Operator);
        this.setParamObj(map, prefix + "MetaOwner.", this.MetaOwner);
        this.setParamObj(map, prefix + "Audit.", this.Audit);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);
        this.setParamSimple(map, prefix + "CurrentWorkspacePermissionLevel", this.CurrentWorkspacePermissionLevel);
        this.setParamSimple(map, prefix + "Identifier", this.Identifier);
        this.setParamObj(map, prefix + "PermissionDetail.", this.PermissionDetail);
        this.setParamSimple(map, prefix + "IsExternal", this.IsExternal);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);
        this.setParamSimple(map, prefix + "ConnectionCatalogName", this.ConnectionCatalogName);

    }
}

