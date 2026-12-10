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

public class NodeDataVO extends AbstractModel {

    /**
    * Data source ID
    */
    @SerializedName("DatasourceId")
    @Expose
    private String DatasourceId;

    /**
    * Data source name
    */
    @SerializedName("DatasourceName")
    @Expose
    private String DatasourceName;

    /**
    * Data directory name
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * Library ID.
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * Library name
    */
    @SerializedName("DatabaseName")
    @Expose
    private String DatabaseName;

    /**
    * Table ID
    */
    @SerializedName("TableId")
    @Expose
    private String TableId;

    /**
    * Table name
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * Table Chinese name
    */
    @SerializedName("TableNameCn")
    @Expose
    private String TableNameCn;

    /**
    * Table description
    */
    @SerializedName("TableDesc")
    @Expose
    private String TableDesc;

    /**
    * Table type
    */
    @SerializedName("TableType")
    @Expose
    private String TableType;

    /**
    * Whether it is the primary table
    */
    @SerializedName("MainNode")
    @Expose
    private Boolean MainNode;

    /**
    * Field list
    */
    @SerializedName("ColList")
    @Expose
    private ColVO [] ColList;

    /**
    * Expression list
    */
    @SerializedName("ExpressionList")
    @Expose
    private ExpressionVO [] ExpressionList;

    /**
    * Access type: 0-PLATFORM
    */
    @SerializedName("AccessType")
    @Expose
    private Long AccessType;

    /**
    * Source type: 0-Data table 1-Logical view
    */
    @SerializedName("SourceCategory")
    @Expose
    private Long SourceCategory;

    /**
    * Logical view ID
    */
    @SerializedName("LogicalViewId")
    @Expose
    private String LogicalViewId;

    /**
     * Get Data source ID 
     * @return DatasourceId Data source ID
     */
    public String getDatasourceId() {
        return this.DatasourceId;
    }

    /**
     * Set Data source ID
     * @param DatasourceId Data source ID
     */
    public void setDatasourceId(String DatasourceId) {
        this.DatasourceId = DatasourceId;
    }

    /**
     * Get Data source name 
     * @return DatasourceName Data source name
     */
    public String getDatasourceName() {
        return this.DatasourceName;
    }

    /**
     * Set Data source name
     * @param DatasourceName Data source name
     */
    public void setDatasourceName(String DatasourceName) {
        this.DatasourceName = DatasourceName;
    }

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
     * Get Library ID. 
     * @return DatabaseId Library ID.
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set Library ID.
     * @param DatabaseId Library ID.
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get Library name 
     * @return DatabaseName Library name
     */
    public String getDatabaseName() {
        return this.DatabaseName;
    }

    /**
     * Set Library name
     * @param DatabaseName Library name
     */
    public void setDatabaseName(String DatabaseName) {
        this.DatabaseName = DatabaseName;
    }

    /**
     * Get Table ID 
     * @return TableId Table ID
     */
    public String getTableId() {
        return this.TableId;
    }

    /**
     * Set Table ID
     * @param TableId Table ID
     */
    public void setTableId(String TableId) {
        this.TableId = TableId;
    }

    /**
     * Get Table name 
     * @return TableName Table name
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set Table name
     * @param TableName Table name
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
    }

    /**
     * Get Table Chinese name 
     * @return TableNameCn Table Chinese name
     */
    public String getTableNameCn() {
        return this.TableNameCn;
    }

    /**
     * Set Table Chinese name
     * @param TableNameCn Table Chinese name
     */
    public void setTableNameCn(String TableNameCn) {
        this.TableNameCn = TableNameCn;
    }

    /**
     * Get Table description 
     * @return TableDesc Table description
     */
    public String getTableDesc() {
        return this.TableDesc;
    }

    /**
     * Set Table description
     * @param TableDesc Table description
     */
    public void setTableDesc(String TableDesc) {
        this.TableDesc = TableDesc;
    }

    /**
     * Get Table type 
     * @return TableType Table type
     */
    public String getTableType() {
        return this.TableType;
    }

    /**
     * Set Table type
     * @param TableType Table type
     */
    public void setTableType(String TableType) {
        this.TableType = TableType;
    }

    /**
     * Get Whether it is the primary table 
     * @return MainNode Whether it is the primary table
     */
    public Boolean getMainNode() {
        return this.MainNode;
    }

    /**
     * Set Whether it is the primary table
     * @param MainNode Whether it is the primary table
     */
    public void setMainNode(Boolean MainNode) {
        this.MainNode = MainNode;
    }

    /**
     * Get Field list 
     * @return ColList Field list
     */
    public ColVO [] getColList() {
        return this.ColList;
    }

    /**
     * Set Field list
     * @param ColList Field list
     */
    public void setColList(ColVO [] ColList) {
        this.ColList = ColList;
    }

    /**
     * Get Expression list 
     * @return ExpressionList Expression list
     */
    public ExpressionVO [] getExpressionList() {
        return this.ExpressionList;
    }

    /**
     * Set Expression list
     * @param ExpressionList Expression list
     */
    public void setExpressionList(ExpressionVO [] ExpressionList) {
        this.ExpressionList = ExpressionList;
    }

    /**
     * Get Access type: 0-PLATFORM 
     * @return AccessType Access type: 0-PLATFORM
     */
    public Long getAccessType() {
        return this.AccessType;
    }

    /**
     * Set Access type: 0-PLATFORM
     * @param AccessType Access type: 0-PLATFORM
     */
    public void setAccessType(Long AccessType) {
        this.AccessType = AccessType;
    }

    /**
     * Get Source type: 0-Data table 1-Logical view 
     * @return SourceCategory Source type: 0-Data table 1-Logical view
     */
    public Long getSourceCategory() {
        return this.SourceCategory;
    }

    /**
     * Set Source type: 0-Data table 1-Logical view
     * @param SourceCategory Source type: 0-Data table 1-Logical view
     */
    public void setSourceCategory(Long SourceCategory) {
        this.SourceCategory = SourceCategory;
    }

    /**
     * Get Logical view ID 
     * @return LogicalViewId Logical view ID
     */
    public String getLogicalViewId() {
        return this.LogicalViewId;
    }

    /**
     * Set Logical view ID
     * @param LogicalViewId Logical view ID
     */
    public void setLogicalViewId(String LogicalViewId) {
        this.LogicalViewId = LogicalViewId;
    }

    public NodeDataVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NodeDataVO(NodeDataVO source) {
        if (source.DatasourceId != null) {
            this.DatasourceId = new String(source.DatasourceId);
        }
        if (source.DatasourceName != null) {
            this.DatasourceName = new String(source.DatasourceName);
        }
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.DatabaseName != null) {
            this.DatabaseName = new String(source.DatabaseName);
        }
        if (source.TableId != null) {
            this.TableId = new String(source.TableId);
        }
        if (source.TableName != null) {
            this.TableName = new String(source.TableName);
        }
        if (source.TableNameCn != null) {
            this.TableNameCn = new String(source.TableNameCn);
        }
        if (source.TableDesc != null) {
            this.TableDesc = new String(source.TableDesc);
        }
        if (source.TableType != null) {
            this.TableType = new String(source.TableType);
        }
        if (source.MainNode != null) {
            this.MainNode = new Boolean(source.MainNode);
        }
        if (source.ColList != null) {
            this.ColList = new ColVO[source.ColList.length];
            for (int i = 0; i < source.ColList.length; i++) {
                this.ColList[i] = new ColVO(source.ColList[i]);
            }
        }
        if (source.ExpressionList != null) {
            this.ExpressionList = new ExpressionVO[source.ExpressionList.length];
            for (int i = 0; i < source.ExpressionList.length; i++) {
                this.ExpressionList[i] = new ExpressionVO(source.ExpressionList[i]);
            }
        }
        if (source.AccessType != null) {
            this.AccessType = new Long(source.AccessType);
        }
        if (source.SourceCategory != null) {
            this.SourceCategory = new Long(source.SourceCategory);
        }
        if (source.LogicalViewId != null) {
            this.LogicalViewId = new String(source.LogicalViewId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatasourceId", this.DatasourceId);
        this.setParamSimple(map, prefix + "DatasourceName", this.DatasourceName);
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "DatabaseName", this.DatabaseName);
        this.setParamSimple(map, prefix + "TableId", this.TableId);
        this.setParamSimple(map, prefix + "TableName", this.TableName);
        this.setParamSimple(map, prefix + "TableNameCn", this.TableNameCn);
        this.setParamSimple(map, prefix + "TableDesc", this.TableDesc);
        this.setParamSimple(map, prefix + "TableType", this.TableType);
        this.setParamSimple(map, prefix + "MainNode", this.MainNode);
        this.setParamArrayObj(map, prefix + "ColList.", this.ColList);
        this.setParamArrayObj(map, prefix + "ExpressionList.", this.ExpressionList);
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);
        this.setParamSimple(map, prefix + "SourceCategory", this.SourceCategory);
        this.setParamSimple(map, prefix + "LogicalViewId", this.LogicalViewId);

    }
}

