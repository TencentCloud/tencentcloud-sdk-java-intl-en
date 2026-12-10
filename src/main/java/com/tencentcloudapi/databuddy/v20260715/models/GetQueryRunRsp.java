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

public class GetQueryRunRsp extends AbstractModel {

    /**
    * <p>Execution content.</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>Execution duration (ms).</p>
    */
    @SerializedName("CostTime")
    @Expose
    private String CostTime;

    /**
    * <p>Execution start time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Dashboard configuration.</p>
    */
    @SerializedName("DashBoardConf")
    @Expose
    private String DashBoardConf;

    /**
    * <p>Result data.</p>
    */
    @SerializedName("Data")
    @Expose
    private String Data;

    /**
    * <p>Result file path.</p>
    */
    @SerializedName("ResultFilePath")
    @Expose
    private String ResultFilePath;

    /**
    * <p>List of result fields.</p>
    */
    @SerializedName("ResultSchema")
    @Expose
    private QueryResultColumn [] ResultSchema;

    /**
    * <p>Total number of result rows.</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private String TotalCount;

    /**
    * <p>Dashboard configuration.</p>
    */
    @SerializedName("DashboardConf")
    @Expose
    private String DashboardConf;

    /**
     * Get <p>Execution content.</p> 
     * @return Content <p>Execution content.</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>Execution content.</p>
     * @param Content <p>Execution content.</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>Execution duration (ms).</p> 
     * @return CostTime <p>Execution duration (ms).</p>
     */
    public String getCostTime() {
        return this.CostTime;
    }

    /**
     * Set <p>Execution duration (ms).</p>
     * @param CostTime <p>Execution duration (ms).</p>
     */
    public void setCostTime(String CostTime) {
        this.CostTime = CostTime;
    }

    /**
     * Get <p>Execution start time.</p> 
     * @return CreateTime <p>Execution start time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Execution start time.</p>
     * @param CreateTime <p>Execution start time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Dashboard configuration.</p> 
     * @return DashBoardConf <p>Dashboard configuration.</p>
     */
    public String getDashBoardConf() {
        return this.DashBoardConf;
    }

    /**
     * Set <p>Dashboard configuration.</p>
     * @param DashBoardConf <p>Dashboard configuration.</p>
     */
    public void setDashBoardConf(String DashBoardConf) {
        this.DashBoardConf = DashBoardConf;
    }

    /**
     * Get <p>Result data.</p> 
     * @return Data <p>Result data.</p>
     */
    public String getData() {
        return this.Data;
    }

    /**
     * Set <p>Result data.</p>
     * @param Data <p>Result data.</p>
     */
    public void setData(String Data) {
        this.Data = Data;
    }

    /**
     * Get <p>Result file path.</p> 
     * @return ResultFilePath <p>Result file path.</p>
     */
    public String getResultFilePath() {
        return this.ResultFilePath;
    }

    /**
     * Set <p>Result file path.</p>
     * @param ResultFilePath <p>Result file path.</p>
     */
    public void setResultFilePath(String ResultFilePath) {
        this.ResultFilePath = ResultFilePath;
    }

    /**
     * Get <p>List of result fields.</p> 
     * @return ResultSchema <p>List of result fields.</p>
     */
    public QueryResultColumn [] getResultSchema() {
        return this.ResultSchema;
    }

    /**
     * Set <p>List of result fields.</p>
     * @param ResultSchema <p>List of result fields.</p>
     */
    public void setResultSchema(QueryResultColumn [] ResultSchema) {
        this.ResultSchema = ResultSchema;
    }

    /**
     * Get <p>Total number of result rows.</p> 
     * @return TotalCount <p>Total number of result rows.</p>
     */
    public String getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total number of result rows.</p>
     * @param TotalCount <p>Total number of result rows.</p>
     */
    public void setTotalCount(String TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>Dashboard configuration.</p> 
     * @return DashboardConf <p>Dashboard configuration.</p>
     */
    public String getDashboardConf() {
        return this.DashboardConf;
    }

    /**
     * Set <p>Dashboard configuration.</p>
     * @param DashboardConf <p>Dashboard configuration.</p>
     */
    public void setDashboardConf(String DashboardConf) {
        this.DashboardConf = DashboardConf;
    }

    public GetQueryRunRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetQueryRunRsp(GetQueryRunRsp source) {
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.CostTime != null) {
            this.CostTime = new String(source.CostTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.DashBoardConf != null) {
            this.DashBoardConf = new String(source.DashBoardConf);
        }
        if (source.Data != null) {
            this.Data = new String(source.Data);
        }
        if (source.ResultFilePath != null) {
            this.ResultFilePath = new String(source.ResultFilePath);
        }
        if (source.ResultSchema != null) {
            this.ResultSchema = new QueryResultColumn[source.ResultSchema.length];
            for (int i = 0; i < source.ResultSchema.length; i++) {
                this.ResultSchema[i] = new QueryResultColumn(source.ResultSchema[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new String(source.TotalCount);
        }
        if (source.DashboardConf != null) {
            this.DashboardConf = new String(source.DashboardConf);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "CostTime", this.CostTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "DashBoardConf", this.DashBoardConf);
        this.setParamSimple(map, prefix + "Data", this.Data);
        this.setParamSimple(map, prefix + "ResultFilePath", this.ResultFilePath);
        this.setParamArrayObj(map, prefix + "ResultSchema.", this.ResultSchema);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "DashboardConf", this.DashboardConf);

    }
}

