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

public class TableInfo extends AbstractModel {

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
    * Partition
    */
    @SerializedName("Partitioning")
    @Expose
    private Partitioning [] Partitioning;

    /**
    * Index.
    */
    @SerializedName("Indexes")
    @Expose
    private Index [] Indexes;

    /**
    * Editor.
    */
    @SerializedName("Audit")
    @Expose
    private Audit Audit;

    /**
    * Table version.
    */
    @SerializedName("TableFormat")
    @Expose
    private String TableFormat;

    /**
    * owner information.
    */
    @SerializedName("MetaOwner")
    @Expose
    private MetaOwner MetaOwner;

    /**
    * Globally unique asset ID.
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * Total number of files.
    */
    @SerializedName("FilesCount")
    @Expose
    private String FilesCount;

    /**
    * Total data size.
    */
    @SerializedName("FilesSize")
    @Expose
    private String FilesSize;

    /**
    * Table type

- Managed internal
- External
    */
    @SerializedName("TableType")
    @Expose
    private String TableType;

    /**
    * Feature table type. Online: online table. Offline: offline table. Empty string: non-feature table.
    */
    @SerializedName("FeatureTableType")
    @Expose
    private String FeatureTableType;

    /**
    * Feature table details. This parameter has a value only when `FeatureTableType` is not empty.
    */
    @SerializedName("FeatureTableDetail")
    @Expose
    private FeatureTableDetail FeatureTableDetail;

    /**
    * Permissions of the current user on this entity.
    */
    @SerializedName("PermissionDetail")
    @Expose
    private PermissionDetail PermissionDetail;

    /**
    * List of table-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default.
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
     * Get Partition 
     * @return Partitioning Partition
     */
    public Partitioning [] getPartitioning() {
        return this.Partitioning;
    }

    /**
     * Set Partition
     * @param Partitioning Partition
     */
    public void setPartitioning(Partitioning [] Partitioning) {
        this.Partitioning = Partitioning;
    }

    /**
     * Get Index. 
     * @return Indexes Index.
     */
    public Index [] getIndexes() {
        return this.Indexes;
    }

    /**
     * Set Index.
     * @param Indexes Index.
     */
    public void setIndexes(Index [] Indexes) {
        this.Indexes = Indexes;
    }

    /**
     * Get Editor. 
     * @return Audit Editor.
     */
    public Audit getAudit() {
        return this.Audit;
    }

    /**
     * Set Editor.
     * @param Audit Editor.
     */
    public void setAudit(Audit Audit) {
        this.Audit = Audit;
    }

    /**
     * Get Table version. 
     * @return TableFormat Table version.
     */
    public String getTableFormat() {
        return this.TableFormat;
    }

    /**
     * Set Table version.
     * @param TableFormat Table version.
     */
    public void setTableFormat(String TableFormat) {
        this.TableFormat = TableFormat;
    }

    /**
     * Get owner information. 
     * @return MetaOwner owner information.
     */
    public MetaOwner getMetaOwner() {
        return this.MetaOwner;
    }

    /**
     * Set owner information.
     * @param MetaOwner owner information.
     */
    public void setMetaOwner(MetaOwner MetaOwner) {
        this.MetaOwner = MetaOwner;
    }

    /**
     * Get Globally unique asset ID. 
     * @return AssetGuid Globally unique asset ID.
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set Globally unique asset ID.
     * @param AssetGuid Globally unique asset ID.
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    /**
     * Get Total number of files. 
     * @return FilesCount Total number of files.
     */
    public String getFilesCount() {
        return this.FilesCount;
    }

    /**
     * Set Total number of files.
     * @param FilesCount Total number of files.
     */
    public void setFilesCount(String FilesCount) {
        this.FilesCount = FilesCount;
    }

    /**
     * Get Total data size. 
     * @return FilesSize Total data size.
     */
    public String getFilesSize() {
        return this.FilesSize;
    }

    /**
     * Set Total data size.
     * @param FilesSize Total data size.
     */
    public void setFilesSize(String FilesSize) {
        this.FilesSize = FilesSize;
    }

    /**
     * Get Table type

- Managed internal
- External 
     * @return TableType Table type

- Managed internal
- External
     */
    public String getTableType() {
        return this.TableType;
    }

    /**
     * Set Table type

- Managed internal
- External
     * @param TableType Table type

- Managed internal
- External
     */
    public void setTableType(String TableType) {
        this.TableType = TableType;
    }

    /**
     * Get Feature table type. Online: online table. Offline: offline table. Empty string: non-feature table. 
     * @return FeatureTableType Feature table type. Online: online table. Offline: offline table. Empty string: non-feature table.
     */
    public String getFeatureTableType() {
        return this.FeatureTableType;
    }

    /**
     * Set Feature table type. Online: online table. Offline: offline table. Empty string: non-feature table.
     * @param FeatureTableType Feature table type. Online: online table. Offline: offline table. Empty string: non-feature table.
     */
    public void setFeatureTableType(String FeatureTableType) {
        this.FeatureTableType = FeatureTableType;
    }

    /**
     * Get Feature table details. This parameter has a value only when `FeatureTableType` is not empty. 
     * @return FeatureTableDetail Feature table details. This parameter has a value only when `FeatureTableType` is not empty.
     */
    public FeatureTableDetail getFeatureTableDetail() {
        return this.FeatureTableDetail;
    }

    /**
     * Set Feature table details. This parameter has a value only when `FeatureTableType` is not empty.
     * @param FeatureTableDetail Feature table details. This parameter has a value only when `FeatureTableType` is not empty.
     */
    public void setFeatureTableDetail(FeatureTableDetail FeatureTableDetail) {
        this.FeatureTableDetail = FeatureTableDetail;
    }

    /**
     * Get Permissions of the current user on this entity. 
     * @return PermissionDetail Permissions of the current user on this entity.
     */
    public PermissionDetail getPermissionDetail() {
        return this.PermissionDetail;
    }

    /**
     * Set Permissions of the current user on this entity.
     * @param PermissionDetail Permissions of the current user on this entity.
     */
    public void setPermissionDetail(PermissionDetail PermissionDetail) {
        this.PermissionDetail = PermissionDetail;
    }

    /**
     * Get List of table-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default. 
     * @return Tags List of table-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default.
     */
    public CommonTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set List of table-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default.
     * @param Tags List of table-level tags. Returned only when `FetchOption.FetchTags=true` in the request. Not returned by default.
     */
    public void setTags(CommonTagInfo [] Tags) {
        this.Tags = Tags;
    }

    public TableInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TableInfo(TableInfo source) {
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
        if (source.Partitioning != null) {
            this.Partitioning = new Partitioning[source.Partitioning.length];
            for (int i = 0; i < source.Partitioning.length; i++) {
                this.Partitioning[i] = new Partitioning(source.Partitioning[i]);
            }
        }
        if (source.Indexes != null) {
            this.Indexes = new Index[source.Indexes.length];
            for (int i = 0; i < source.Indexes.length; i++) {
                this.Indexes[i] = new Index(source.Indexes[i]);
            }
        }
        if (source.Audit != null) {
            this.Audit = new Audit(source.Audit);
        }
        if (source.TableFormat != null) {
            this.TableFormat = new String(source.TableFormat);
        }
        if (source.MetaOwner != null) {
            this.MetaOwner = new MetaOwner(source.MetaOwner);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
        if (source.FilesCount != null) {
            this.FilesCount = new String(source.FilesCount);
        }
        if (source.FilesSize != null) {
            this.FilesSize = new String(source.FilesSize);
        }
        if (source.TableType != null) {
            this.TableType = new String(source.TableType);
        }
        if (source.FeatureTableType != null) {
            this.FeatureTableType = new String(source.FeatureTableType);
        }
        if (source.FeatureTableDetail != null) {
            this.FeatureTableDetail = new FeatureTableDetail(source.FeatureTableDetail);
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
        this.setParamArrayObj(map, prefix + "Partitioning.", this.Partitioning);
        this.setParamArrayObj(map, prefix + "Indexes.", this.Indexes);
        this.setParamObj(map, prefix + "Audit.", this.Audit);
        this.setParamSimple(map, prefix + "TableFormat", this.TableFormat);
        this.setParamObj(map, prefix + "MetaOwner.", this.MetaOwner);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);
        this.setParamSimple(map, prefix + "FilesCount", this.FilesCount);
        this.setParamSimple(map, prefix + "FilesSize", this.FilesSize);
        this.setParamSimple(map, prefix + "TableType", this.TableType);
        this.setParamSimple(map, prefix + "FeatureTableType", this.FeatureTableType);
        this.setParamObj(map, prefix + "FeatureTableDetail.", this.FeatureTableDetail);
        this.setParamObj(map, prefix + "PermissionDetail.", this.PermissionDetail);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

