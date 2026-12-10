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

public class CreateCatalogRequest extends AbstractModel {

    /**
    * catalog name
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * catalog type. Valid values: TABLE, MODEL, and VOLUME.
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * Unique workspace id.
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * Description.
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * connection ID.
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * Data catalog source. This parameter is optional (a new field in the integrated version). Valid values refer to CatalogSourceEnum: METALAKE (professional edition)/CONNECTION (analysis edition). If this parameter is not specified, METALAKE is used by default.
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
    * Name of the data catalog or database on the connection side. This parameter is required for three-part data sources and optional for two-part data sources (such as MySQL). For three-part data sources with MySQL kernel (such as Doris/StarRocks/TChouse-D), enter the external catalog name. For three-part data sources with PG kernel (such as PostgreSQL/Tencent PG/GaussDB/Hologres), enter the databaseName. For two-part data sources such as MySQL, leave this parameter empty.
    */
    @SerializedName("ConnectionCatalogName")
    @Expose
    private String ConnectionCatalogName;

    /**
    * Automatic metadata collection configuration. This parameter is optional. It applies only to the original API for creating a CONNECTION direct-connect catalog and does not participate in the catalog creation logic. The behavior is determined by the presence of the outer message: If not specified, the previous behavior is retained, and only the catalog is created without creating a collection task. If specified and the configuration is valid, a collection task is created after the catalog is created successfully, and the task runs once immediately. Explicitly passing {} is an invalid configuration, but it does not block catalog creation or roll back the catalog. The catalog is retained and no collection task is created. Automatic collection results do not extend CreateCatalogRsp; the response still returns only CatalogId.
    */
    @SerializedName("AutoCollectConfig")
    @Expose
    private CatalogAutoCollectConfig AutoCollectConfig;

    /**
     * Get catalog name 
     * @return Name catalog name
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set catalog name
     * @param Name catalog name
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get catalog type. Valid values: TABLE, MODEL, and VOLUME. 
     * @return Type catalog type. Valid values: TABLE, MODEL, and VOLUME.
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set catalog type. Valid values: TABLE, MODEL, and VOLUME.
     * @param Type catalog type. Valid values: TABLE, MODEL, and VOLUME.
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get Unique workspace id. 
     * @return WorkspaceId Unique workspace id.
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set Unique workspace id.
     * @param WorkspaceId Unique workspace id.
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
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
     * Get connection ID. 
     * @return ConnectionId connection ID.
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set connection ID.
     * @param ConnectionId connection ID.
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get Data catalog source. This parameter is optional (a new field in the integrated version). Valid values refer to CatalogSourceEnum: METALAKE (professional edition)/CONNECTION (analysis edition). If this parameter is not specified, METALAKE is used by default. 
     * @return CatalogSource Data catalog source. This parameter is optional (a new field in the integrated version). Valid values refer to CatalogSourceEnum: METALAKE (professional edition)/CONNECTION (analysis edition). If this parameter is not specified, METALAKE is used by default.
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set Data catalog source. This parameter is optional (a new field in the integrated version). Valid values refer to CatalogSourceEnum: METALAKE (professional edition)/CONNECTION (analysis edition). If this parameter is not specified, METALAKE is used by default.
     * @param CatalogSource Data catalog source. This parameter is optional (a new field in the integrated version). Valid values refer to CatalogSourceEnum: METALAKE (professional edition)/CONNECTION (analysis edition). If this parameter is not specified, METALAKE is used by default.
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    /**
     * Get Name of the data catalog or database on the connection side. This parameter is required for three-part data sources and optional for two-part data sources (such as MySQL). For three-part data sources with MySQL kernel (such as Doris/StarRocks/TChouse-D), enter the external catalog name. For three-part data sources with PG kernel (such as PostgreSQL/Tencent PG/GaussDB/Hologres), enter the databaseName. For two-part data sources such as MySQL, leave this parameter empty. 
     * @return ConnectionCatalogName Name of the data catalog or database on the connection side. This parameter is required for three-part data sources and optional for two-part data sources (such as MySQL). For three-part data sources with MySQL kernel (such as Doris/StarRocks/TChouse-D), enter the external catalog name. For three-part data sources with PG kernel (such as PostgreSQL/Tencent PG/GaussDB/Hologres), enter the databaseName. For two-part data sources such as MySQL, leave this parameter empty.
     */
    public String getConnectionCatalogName() {
        return this.ConnectionCatalogName;
    }

    /**
     * Set Name of the data catalog or database on the connection side. This parameter is required for three-part data sources and optional for two-part data sources (such as MySQL). For three-part data sources with MySQL kernel (such as Doris/StarRocks/TChouse-D), enter the external catalog name. For three-part data sources with PG kernel (such as PostgreSQL/Tencent PG/GaussDB/Hologres), enter the databaseName. For two-part data sources such as MySQL, leave this parameter empty.
     * @param ConnectionCatalogName Name of the data catalog or database on the connection side. This parameter is required for three-part data sources and optional for two-part data sources (such as MySQL). For three-part data sources with MySQL kernel (such as Doris/StarRocks/TChouse-D), enter the external catalog name. For three-part data sources with PG kernel (such as PostgreSQL/Tencent PG/GaussDB/Hologres), enter the databaseName. For two-part data sources such as MySQL, leave this parameter empty.
     */
    public void setConnectionCatalogName(String ConnectionCatalogName) {
        this.ConnectionCatalogName = ConnectionCatalogName;
    }

    /**
     * Get Automatic metadata collection configuration. This parameter is optional. It applies only to the original API for creating a CONNECTION direct-connect catalog and does not participate in the catalog creation logic. The behavior is determined by the presence of the outer message: If not specified, the previous behavior is retained, and only the catalog is created without creating a collection task. If specified and the configuration is valid, a collection task is created after the catalog is created successfully, and the task runs once immediately. Explicitly passing {} is an invalid configuration, but it does not block catalog creation or roll back the catalog. The catalog is retained and no collection task is created. Automatic collection results do not extend CreateCatalogRsp; the response still returns only CatalogId. 
     * @return AutoCollectConfig Automatic metadata collection configuration. This parameter is optional. It applies only to the original API for creating a CONNECTION direct-connect catalog and does not participate in the catalog creation logic. The behavior is determined by the presence of the outer message: If not specified, the previous behavior is retained, and only the catalog is created without creating a collection task. If specified and the configuration is valid, a collection task is created after the catalog is created successfully, and the task runs once immediately. Explicitly passing {} is an invalid configuration, but it does not block catalog creation or roll back the catalog. The catalog is retained and no collection task is created. Automatic collection results do not extend CreateCatalogRsp; the response still returns only CatalogId.
     */
    public CatalogAutoCollectConfig getAutoCollectConfig() {
        return this.AutoCollectConfig;
    }

    /**
     * Set Automatic metadata collection configuration. This parameter is optional. It applies only to the original API for creating a CONNECTION direct-connect catalog and does not participate in the catalog creation logic. The behavior is determined by the presence of the outer message: If not specified, the previous behavior is retained, and only the catalog is created without creating a collection task. If specified and the configuration is valid, a collection task is created after the catalog is created successfully, and the task runs once immediately. Explicitly passing {} is an invalid configuration, but it does not block catalog creation or roll back the catalog. The catalog is retained and no collection task is created. Automatic collection results do not extend CreateCatalogRsp; the response still returns only CatalogId.
     * @param AutoCollectConfig Automatic metadata collection configuration. This parameter is optional. It applies only to the original API for creating a CONNECTION direct-connect catalog and does not participate in the catalog creation logic. The behavior is determined by the presence of the outer message: If not specified, the previous behavior is retained, and only the catalog is created without creating a collection task. If specified and the configuration is valid, a collection task is created after the catalog is created successfully, and the task runs once immediately. Explicitly passing {} is an invalid configuration, but it does not block catalog creation or roll back the catalog. The catalog is retained and no collection task is created. Automatic collection results do not extend CreateCatalogRsp; the response still returns only CatalogId.
     */
    public void setAutoCollectConfig(CatalogAutoCollectConfig AutoCollectConfig) {
        this.AutoCollectConfig = AutoCollectConfig;
    }

    public CreateCatalogRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCatalogRequest(CreateCatalogRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.ConnectionId != null) {
            this.ConnectionId = new String(source.ConnectionId);
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
        if (source.ConnectionCatalogName != null) {
            this.ConnectionCatalogName = new String(source.ConnectionCatalogName);
        }
        if (source.AutoCollectConfig != null) {
            this.AutoCollectConfig = new CatalogAutoCollectConfig(source.AutoCollectConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);
        this.setParamSimple(map, prefix + "ConnectionCatalogName", this.ConnectionCatalogName);
        this.setParamObj(map, prefix + "AutoCollectConfig.", this.AutoCollectConfig);

    }
}

