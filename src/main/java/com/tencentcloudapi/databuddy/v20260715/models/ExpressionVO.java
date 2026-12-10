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

public class ExpressionVO extends AbstractModel {

    /**
    * Field name
    */
    @SerializedName("ColName")
    @Expose
    private String ColName;

    /**
    * Field type
    */
    @SerializedName("ColType")
    @Expose
    private String ColType;

    /**
    * Expression
    */
    @SerializedName("Expression")
    @Expose
    private String Expression;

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

    public ExpressionVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExpressionVO(ExpressionVO source) {
        if (source.ColName != null) {
            this.ColName = new String(source.ColName);
        }
        if (source.ColType != null) {
            this.ColType = new String(source.ColType);
        }
        if (source.Expression != null) {
            this.Expression = new String(source.Expression);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ColName", this.ColName);
        this.setParamSimple(map, prefix + "ColType", this.ColType);
        this.setParamSimple(map, prefix + "Expression", this.Expression);

    }
}

