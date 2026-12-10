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

public class ColVO extends AbstractModel {

    /**
    * Field name
    */
    @SerializedName("ColName")
    @Expose
    private String ColName;

    /**
    * Field attribute type. Valid values: 0-DIMENSION and 1-MEASURE.
    */
    @SerializedName("ColAttributeType")
    @Expose
    private Long ColAttributeType;

    /**
    * Field type
    */
    @SerializedName("ColType")
    @Expose
    private String ColType;

    /**
    * Field description
    */
    @SerializedName("ColDesc")
    @Expose
    private String ColDesc;

    /**
    * Whether it is a partition field
    */
    @SerializedName("PartitionCol")
    @Expose
    private Boolean PartitionCol;

    /**
    * Dictionary table ID
    */
    @SerializedName("DictCodeId")
    @Expose
    private String DictCodeId;

    /**
    * Chinese name of the dictionary table
    */
    @SerializedName("DictCodeName")
    @Expose
    private String DictCodeName;

    /**
    * Time precision. Valid values: 1-YEAR, 2-MONTH, 3-DAY, 4-HOUR, 5-MINUTE, 6-SECOND, 7-MILLISECOND, 8-WEEK, 9-QUARTER, and -999-UNKNOW.
    */
    @SerializedName("TimePrecision")
    @Expose
    private Long TimePrecision;

    /**
    * Associated dimension identifier
    */
    @SerializedName("DimensionName")
    @Expose
    private String DimensionName;

    /**
    * Associated dimension name
    */
    @SerializedName("DimensionLabel")
    @Expose
    private String DimensionLabel;

    /**
    * Whether selected
    */
    @SerializedName("Selected")
    @Expose
    private Boolean Selected;

    /**
    * Whether it is an expression field
    */
    @SerializedName("IsExpression")
    @Expose
    private Boolean IsExpression;

    /**
    * Expression
    */
    @SerializedName("Expression")
    @Expose
    private String Expression;

    /**
    * Expression field ID
    */
    @SerializedName("ExpressionId")
    @Expose
    private String ExpressionId;

    /**
     * Get Field name 
     * @return ColName Field name
     */
    public String getColName() {
        return this.ColName;
    }

    /**
     * Set Field name
     * @param ColName Field name
     */
    public void setColName(String ColName) {
        this.ColName = ColName;
    }

    /**
     * Get Field attribute type. Valid values: 0-DIMENSION and 1-MEASURE. 
     * @return ColAttributeType Field attribute type. Valid values: 0-DIMENSION and 1-MEASURE.
     */
    public Long getColAttributeType() {
        return this.ColAttributeType;
    }

    /**
     * Set Field attribute type. Valid values: 0-DIMENSION and 1-MEASURE.
     * @param ColAttributeType Field attribute type. Valid values: 0-DIMENSION and 1-MEASURE.
     */
    public void setColAttributeType(Long ColAttributeType) {
        this.ColAttributeType = ColAttributeType;
    }

    /**
     * Get Field type 
     * @return ColType Field type
     */
    public String getColType() {
        return this.ColType;
    }

    /**
     * Set Field type
     * @param ColType Field type
     */
    public void setColType(String ColType) {
        this.ColType = ColType;
    }

    /**
     * Get Field description 
     * @return ColDesc Field description
     */
    public String getColDesc() {
        return this.ColDesc;
    }

    /**
     * Set Field description
     * @param ColDesc Field description
     */
    public void setColDesc(String ColDesc) {
        this.ColDesc = ColDesc;
    }

    /**
     * Get Whether it is a partition field 
     * @return PartitionCol Whether it is a partition field
     */
    public Boolean getPartitionCol() {
        return this.PartitionCol;
    }

    /**
     * Set Whether it is a partition field
     * @param PartitionCol Whether it is a partition field
     */
    public void setPartitionCol(Boolean PartitionCol) {
        this.PartitionCol = PartitionCol;
    }

    /**
     * Get Dictionary table ID 
     * @return DictCodeId Dictionary table ID
     */
    public String getDictCodeId() {
        return this.DictCodeId;
    }

    /**
     * Set Dictionary table ID
     * @param DictCodeId Dictionary table ID
     */
    public void setDictCodeId(String DictCodeId) {
        this.DictCodeId = DictCodeId;
    }

    /**
     * Get Chinese name of the dictionary table 
     * @return DictCodeName Chinese name of the dictionary table
     */
    public String getDictCodeName() {
        return this.DictCodeName;
    }

    /**
     * Set Chinese name of the dictionary table
     * @param DictCodeName Chinese name of the dictionary table
     */
    public void setDictCodeName(String DictCodeName) {
        this.DictCodeName = DictCodeName;
    }

    /**
     * Get Time precision. Valid values: 1-YEAR, 2-MONTH, 3-DAY, 4-HOUR, 5-MINUTE, 6-SECOND, 7-MILLISECOND, 8-WEEK, 9-QUARTER, and -999-UNKNOW. 
     * @return TimePrecision Time precision. Valid values: 1-YEAR, 2-MONTH, 3-DAY, 4-HOUR, 5-MINUTE, 6-SECOND, 7-MILLISECOND, 8-WEEK, 9-QUARTER, and -999-UNKNOW.
     */
    public Long getTimePrecision() {
        return this.TimePrecision;
    }

    /**
     * Set Time precision. Valid values: 1-YEAR, 2-MONTH, 3-DAY, 4-HOUR, 5-MINUTE, 6-SECOND, 7-MILLISECOND, 8-WEEK, 9-QUARTER, and -999-UNKNOW.
     * @param TimePrecision Time precision. Valid values: 1-YEAR, 2-MONTH, 3-DAY, 4-HOUR, 5-MINUTE, 6-SECOND, 7-MILLISECOND, 8-WEEK, 9-QUARTER, and -999-UNKNOW.
     */
    public void setTimePrecision(Long TimePrecision) {
        this.TimePrecision = TimePrecision;
    }

    /**
     * Get Associated dimension identifier 
     * @return DimensionName Associated dimension identifier
     */
    public String getDimensionName() {
        return this.DimensionName;
    }

    /**
     * Set Associated dimension identifier
     * @param DimensionName Associated dimension identifier
     */
    public void setDimensionName(String DimensionName) {
        this.DimensionName = DimensionName;
    }

    /**
     * Get Associated dimension name 
     * @return DimensionLabel Associated dimension name
     */
    public String getDimensionLabel() {
        return this.DimensionLabel;
    }

    /**
     * Set Associated dimension name
     * @param DimensionLabel Associated dimension name
     */
    public void setDimensionLabel(String DimensionLabel) {
        this.DimensionLabel = DimensionLabel;
    }

    /**
     * Get Whether selected 
     * @return Selected Whether selected
     */
    public Boolean getSelected() {
        return this.Selected;
    }

    /**
     * Set Whether selected
     * @param Selected Whether selected
     */
    public void setSelected(Boolean Selected) {
        this.Selected = Selected;
    }

    /**
     * Get Whether it is an expression field 
     * @return IsExpression Whether it is an expression field
     */
    public Boolean getIsExpression() {
        return this.IsExpression;
    }

    /**
     * Set Whether it is an expression field
     * @param IsExpression Whether it is an expression field
     */
    public void setIsExpression(Boolean IsExpression) {
        this.IsExpression = IsExpression;
    }

    /**
     * Get Expression 
     * @return Expression Expression
     */
    public String getExpression() {
        return this.Expression;
    }

    /**
     * Set Expression
     * @param Expression Expression
     */
    public void setExpression(String Expression) {
        this.Expression = Expression;
    }

    /**
     * Get Expression field ID 
     * @return ExpressionId Expression field ID
     */
    public String getExpressionId() {
        return this.ExpressionId;
    }

    /**
     * Set Expression field ID
     * @param ExpressionId Expression field ID
     */
    public void setExpressionId(String ExpressionId) {
        this.ExpressionId = ExpressionId;
    }

    public ColVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ColVO(ColVO source) {
        if (source.ColName != null) {
            this.ColName = new String(source.ColName);
        }
        if (source.ColAttributeType != null) {
            this.ColAttributeType = new Long(source.ColAttributeType);
        }
        if (source.ColType != null) {
            this.ColType = new String(source.ColType);
        }
        if (source.ColDesc != null) {
            this.ColDesc = new String(source.ColDesc);
        }
        if (source.PartitionCol != null) {
            this.PartitionCol = new Boolean(source.PartitionCol);
        }
        if (source.DictCodeId != null) {
            this.DictCodeId = new String(source.DictCodeId);
        }
        if (source.DictCodeName != null) {
            this.DictCodeName = new String(source.DictCodeName);
        }
        if (source.TimePrecision != null) {
            this.TimePrecision = new Long(source.TimePrecision);
        }
        if (source.DimensionName != null) {
            this.DimensionName = new String(source.DimensionName);
        }
        if (source.DimensionLabel != null) {
            this.DimensionLabel = new String(source.DimensionLabel);
        }
        if (source.Selected != null) {
            this.Selected = new Boolean(source.Selected);
        }
        if (source.IsExpression != null) {
            this.IsExpression = new Boolean(source.IsExpression);
        }
        if (source.Expression != null) {
            this.Expression = new String(source.Expression);
        }
        if (source.ExpressionId != null) {
            this.ExpressionId = new String(source.ExpressionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ColName", this.ColName);
        this.setParamSimple(map, prefix + "ColAttributeType", this.ColAttributeType);
        this.setParamSimple(map, prefix + "ColType", this.ColType);
        this.setParamSimple(map, prefix + "ColDesc", this.ColDesc);
        this.setParamSimple(map, prefix + "PartitionCol", this.PartitionCol);
        this.setParamSimple(map, prefix + "DictCodeId", this.DictCodeId);
        this.setParamSimple(map, prefix + "DictCodeName", this.DictCodeName);
        this.setParamSimple(map, prefix + "TimePrecision", this.TimePrecision);
        this.setParamSimple(map, prefix + "DimensionName", this.DimensionName);
        this.setParamSimple(map, prefix + "DimensionLabel", this.DimensionLabel);
        this.setParamSimple(map, prefix + "Selected", this.Selected);
        this.setParamSimple(map, prefix + "IsExpression", this.IsExpression);
        this.setParamSimple(map, prefix + "Expression", this.Expression);
        this.setParamSimple(map, prefix + "ExpressionId", this.ExpressionId);

    }
}

