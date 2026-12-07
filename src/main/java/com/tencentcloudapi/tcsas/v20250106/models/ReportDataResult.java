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
package com.tencentcloudapi.tcsas.v20250106.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ReportDataResult extends AbstractModel {

    /**
    * <p>Base64-encoded result data.</p>
    */
    @SerializedName("DataResult")
    @Expose
    private String DataResult;

    /**
    * <p>Executed SQL statement.</p>
    */
    @SerializedName("ExecSql")
    @Expose
    private String ExecSql;

    /**
    * <p>Execution duration, in milliseconds.</p>
    */
    @SerializedName("ExecTime")
    @Expose
    private Long ExecTime;

    /**
    * <p>Metric ID.</p>
    */
    @SerializedName("IndexId")
    @Expose
    private String IndexId;

    /**
     * Get <p>Base64-encoded result data.</p> 
     * @return DataResult <p>Base64-encoded result data.</p>
     */
    public String getDataResult() {
        return this.DataResult;
    }

    /**
     * Set <p>Base64-encoded result data.</p>
     * @param DataResult <p>Base64-encoded result data.</p>
     */
    public void setDataResult(String DataResult) {
        this.DataResult = DataResult;
    }

    /**
     * Get <p>Executed SQL statement.</p> 
     * @return ExecSql <p>Executed SQL statement.</p>
     */
    public String getExecSql() {
        return this.ExecSql;
    }

    /**
     * Set <p>Executed SQL statement.</p>
     * @param ExecSql <p>Executed SQL statement.</p>
     */
    public void setExecSql(String ExecSql) {
        this.ExecSql = ExecSql;
    }

    /**
     * Get <p>Execution duration, in milliseconds.</p> 
     * @return ExecTime <p>Execution duration, in milliseconds.</p>
     */
    public Long getExecTime() {
        return this.ExecTime;
    }

    /**
     * Set <p>Execution duration, in milliseconds.</p>
     * @param ExecTime <p>Execution duration, in milliseconds.</p>
     */
    public void setExecTime(Long ExecTime) {
        this.ExecTime = ExecTime;
    }

    /**
     * Get <p>Metric ID.</p> 
     * @return IndexId <p>Metric ID.</p>
     */
    public String getIndexId() {
        return this.IndexId;
    }

    /**
     * Set <p>Metric ID.</p>
     * @param IndexId <p>Metric ID.</p>
     */
    public void setIndexId(String IndexId) {
        this.IndexId = IndexId;
    }

    public ReportDataResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ReportDataResult(ReportDataResult source) {
        if (source.DataResult != null) {
            this.DataResult = new String(source.DataResult);
        }
        if (source.ExecSql != null) {
            this.ExecSql = new String(source.ExecSql);
        }
        if (source.ExecTime != null) {
            this.ExecTime = new Long(source.ExecTime);
        }
        if (source.IndexId != null) {
            this.IndexId = new String(source.IndexId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DataResult", this.DataResult);
        this.setParamSimple(map, prefix + "ExecSql", this.ExecSql);
        this.setParamSimple(map, prefix + "ExecTime", this.ExecTime);
        this.setParamSimple(map, prefix + "IndexId", this.IndexId);

    }
}

