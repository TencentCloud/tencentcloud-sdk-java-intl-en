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

public class DimensionSourceVO extends AbstractModel {

    /**
    * Binding record ID.
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * Source type. Valid values: 0 (data table) and 1 (logical view).
    */
    @SerializedName("SourceCategory")
    @Expose
    private Long SourceCategory;

    /**
    * Source table information (has a value when SourceCategory=0), including database name/table name/catalog.
    */
    @SerializedName("Source")
    @Expose
    private SourceVO Source;

    /**
    * Logical view ID (has a value when SourceCategory=1).
    */
    @SerializedName("LogicalViewId")
    @Expose
    private String LogicalViewId;

    /**
    * Logical view name (has a value when SourceCategory=1).
    */
    @SerializedName("LogicalViewName")
    @Expose
    private String LogicalViewName;

    /**
    * Dimension field name under this source (column names can vary across sources).
    */
    @SerializedName("ColName")
    @Expose
    private String ColName;

    /**
    * Field type under this source.
    */
    @SerializedName("ColType")
    @Expose
    private String ColType;

    /**
    * Field description under this source.
    */
    @SerializedName("ColDesc")
    @Expose
    private String ColDesc;

    /**
    * Virtual field expression under this source. If not empty, the field is a virtual field. Multiple sources must be under the same catalog. For the data source/catalog source, see the corresponding fields of the top-level DimensionVO.
    */
    @SerializedName("Expression")
    @Expose
    private String Expression;

    /**
    * Indicates whether the field is a partition field under this source.
    */
    @SerializedName("PartitionCol")
    @Expose
    private Boolean PartitionCol;

    /**
    * Indicates whether it is the primary binding: the source of values for dictionary values and legacy protocol single-value fields (ColName, Source). Exactly one entry in SourceList is true.
    */
    @SerializedName("PrimaryBinding")
    @Expose
    private Boolean PrimaryBinding;

    /**
     * Get Binding record ID. 
     * @return Id Binding record ID.
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set Binding record ID.
     * @param Id Binding record ID.
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get Source type. Valid values: 0 (data table) and 1 (logical view). 
     * @return SourceCategory Source type. Valid values: 0 (data table) and 1 (logical view).
     */
    public Long getSourceCategory() {
        return this.SourceCategory;
    }

    /**
     * Set Source type. Valid values: 0 (data table) and 1 (logical view).
     * @param SourceCategory Source type. Valid values: 0 (data table) and 1 (logical view).
     */
    public void setSourceCategory(Long SourceCategory) {
        this.SourceCategory = SourceCategory;
    }

    /**
     * Get Source table information (has a value when SourceCategory=0), including database name/table name/catalog. 
     * @return Source Source table information (has a value when SourceCategory=0), including database name/table name/catalog.
     */
    public SourceVO getSource() {
        return this.Source;
    }

    /**
     * Set Source table information (has a value when SourceCategory=0), including database name/table name/catalog.
     * @param Source Source table information (has a value when SourceCategory=0), including database name/table name/catalog.
     */
    public void setSource(SourceVO Source) {
        this.Source = Source;
    }

    /**
     * Get Logical view ID (has a value when SourceCategory=1). 
     * @return LogicalViewId Logical view ID (has a value when SourceCategory=1).
     */
    public String getLogicalViewId() {
        return this.LogicalViewId;
    }

    /**
     * Set Logical view ID (has a value when SourceCategory=1).
     * @param LogicalViewId Logical view ID (has a value when SourceCategory=1).
     */
    public void setLogicalViewId(String LogicalViewId) {
        this.LogicalViewId = LogicalViewId;
    }

    /**
     * Get Logical view name (has a value when SourceCategory=1). 
     * @return LogicalViewName Logical view name (has a value when SourceCategory=1).
     */
    public String getLogicalViewName() {
        return this.LogicalViewName;
    }

    /**
     * Set Logical view name (has a value when SourceCategory=1).
     * @param LogicalViewName Logical view name (has a value when SourceCategory=1).
     */
    public void setLogicalViewName(String LogicalViewName) {
        this.LogicalViewName = LogicalViewName;
    }

    /**
     * Get Dimension field name under this source (column names can vary across sources). 
     * @return ColName Dimension field name under this source (column names can vary across sources).
     */
    public String getColName() {
        return this.ColName;
    }

    /**
     * Set Dimension field name under this source (column names can vary across sources).
     * @param ColName Dimension field name under this source (column names can vary across sources).
     */
    public void setColName(String ColName) {
        this.ColName = ColName;
    }

    /**
     * Get Field type under this source. 
     * @return ColType Field type under this source.
     */
    public String getColType() {
        return this.ColType;
    }

    /**
     * Set Field type under this source.
     * @param ColType Field type under this source.
     */
    public void setColType(String ColType) {
        this.ColType = ColType;
    }

    /**
     * Get Field description under this source. 
     * @return ColDesc Field description under this source.
     */
    public String getColDesc() {
        return this.ColDesc;
    }

    /**
     * Set Field description under this source.
     * @param ColDesc Field description under this source.
     */
    public void setColDesc(String ColDesc) {
        this.ColDesc = ColDesc;
    }

    /**
     * Get Virtual field expression under this source. If not empty, the field is a virtual field. Multiple sources must be under the same catalog. For the data source/catalog source, see the corresponding fields of the top-level DimensionVO. 
     * @return Expression Virtual field expression under this source. If not empty, the field is a virtual field. Multiple sources must be under the same catalog. For the data source/catalog source, see the corresponding fields of the top-level DimensionVO.
     */
    public String getExpression() {
        return this.Expression;
    }

    /**
     * Set Virtual field expression under this source. If not empty, the field is a virtual field. Multiple sources must be under the same catalog. For the data source/catalog source, see the corresponding fields of the top-level DimensionVO.
     * @param Expression Virtual field expression under this source. If not empty, the field is a virtual field. Multiple sources must be under the same catalog. For the data source/catalog source, see the corresponding fields of the top-level DimensionVO.
     */
    public void setExpression(String Expression) {
        this.Expression = Expression;
    }

    /**
     * Get Indicates whether the field is a partition field under this source. 
     * @return PartitionCol Indicates whether the field is a partition field under this source.
     */
    public Boolean getPartitionCol() {
        return this.PartitionCol;
    }

    /**
     * Set Indicates whether the field is a partition field under this source.
     * @param PartitionCol Indicates whether the field is a partition field under this source.
     */
    public void setPartitionCol(Boolean PartitionCol) {
        this.PartitionCol = PartitionCol;
    }

    /**
     * Get Indicates whether it is the primary binding: the source of values for dictionary values and legacy protocol single-value fields (ColName, Source). Exactly one entry in SourceList is true. 
     * @return PrimaryBinding Indicates whether it is the primary binding: the source of values for dictionary values and legacy protocol single-value fields (ColName, Source). Exactly one entry in SourceList is true.
     */
    public Boolean getPrimaryBinding() {
        return this.PrimaryBinding;
    }

    /**
     * Set Indicates whether it is the primary binding: the source of values for dictionary values and legacy protocol single-value fields (ColName, Source). Exactly one entry in SourceList is true.
     * @param PrimaryBinding Indicates whether it is the primary binding: the source of values for dictionary values and legacy protocol single-value fields (ColName, Source). Exactly one entry in SourceList is true.
     */
    public void setPrimaryBinding(Boolean PrimaryBinding) {
        this.PrimaryBinding = PrimaryBinding;
    }

    public DimensionSourceVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DimensionSourceVO(DimensionSourceVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.SourceCategory != null) {
            this.SourceCategory = new Long(source.SourceCategory);
        }
        if (source.Source != null) {
            this.Source = new SourceVO(source.Source);
        }
        if (source.LogicalViewId != null) {
            this.LogicalViewId = new String(source.LogicalViewId);
        }
        if (source.LogicalViewName != null) {
            this.LogicalViewName = new String(source.LogicalViewName);
        }
        if (source.ColName != null) {
            this.ColName = new String(source.ColName);
        }
        if (source.ColType != null) {
            this.ColType = new String(source.ColType);
        }
        if (source.ColDesc != null) {
            this.ColDesc = new String(source.ColDesc);
        }
        if (source.Expression != null) {
            this.Expression = new String(source.Expression);
        }
        if (source.PartitionCol != null) {
            this.PartitionCol = new Boolean(source.PartitionCol);
        }
        if (source.PrimaryBinding != null) {
            this.PrimaryBinding = new Boolean(source.PrimaryBinding);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "SourceCategory", this.SourceCategory);
        this.setParamObj(map, prefix + "Source.", this.Source);
        this.setParamSimple(map, prefix + "LogicalViewId", this.LogicalViewId);
        this.setParamSimple(map, prefix + "LogicalViewName", this.LogicalViewName);
        this.setParamSimple(map, prefix + "ColName", this.ColName);
        this.setParamSimple(map, prefix + "ColType", this.ColType);
        this.setParamSimple(map, prefix + "ColDesc", this.ColDesc);
        this.setParamSimple(map, prefix + "Expression", this.Expression);
        this.setParamSimple(map, prefix + "PartitionCol", this.PartitionCol);
        this.setParamSimple(map, prefix + "PrimaryBinding", this.PrimaryBinding);

    }
}

