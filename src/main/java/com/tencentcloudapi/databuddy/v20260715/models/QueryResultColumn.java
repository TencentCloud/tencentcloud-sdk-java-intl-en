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

public class QueryResultColumn extends AbstractModel {

    /**
    * Field name.
    */
    @SerializedName("ColumnName")
    @Expose
    private String ColumnName;

    /**
    * Field type
    */
    @SerializedName("ColumnType")
    @Expose
    private String ColumnType;

    /**
    * Field comment (optional)
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
     * Get Field name. 
     * @return ColumnName Field name.
     */
    public String getColumnName() {
        return this.ColumnName;
    }

    /**
     * Set Field name.
     * @param ColumnName Field name.
     */
    public void setColumnName(String ColumnName) {
        this.ColumnName = ColumnName;
    }

    /**
     * Get Field type 
     * @return ColumnType Field type
     */
    public String getColumnType() {
        return this.ColumnType;
    }

    /**
     * Set Field type
     * @param ColumnType Field type
     */
    public void setColumnType(String ColumnType) {
        this.ColumnType = ColumnType;
    }

    /**
     * Get Field comment (optional) 
     * @return Comment Field comment (optional)
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Field comment (optional)
     * @param Comment Field comment (optional)
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    public QueryResultColumn() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryResultColumn(QueryResultColumn source) {
        if (source.ColumnName != null) {
            this.ColumnName = new String(source.ColumnName);
        }
        if (source.ColumnType != null) {
            this.ColumnType = new String(source.ColumnType);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ColumnName", this.ColumnName);
        this.setParamSimple(map, prefix + "ColumnType", this.ColumnType);
        this.setParamSimple(map, prefix + "Comment", this.Comment);

    }
}

