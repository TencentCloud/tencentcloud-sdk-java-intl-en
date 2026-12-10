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

public class QueryRun extends AbstractModel {

    /**
    * <p>End timestamp (in milliseconds)</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Error message of the execution failure</p>
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * <p>Subquery execution records</p>
    */
    @SerializedName("Executions")
    @Expose
    private QueryRunExecution [] Executions;

    /**
    * <p>SQL script ID</p>
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * <p>Execution record ID</p>
    */
    @SerializedName("RunId")
    @Expose
    private String RunId;

    /**
    * <p>Execution record name</p>
    */
    @SerializedName("RunName")
    @Expose
    private String RunName;

    /**
    * <p>Start timestamp (in milliseconds)</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>Execution status</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Execution duration (in milliseconds)</p>
    */
    @SerializedName("TimeCost")
    @Expose
    private String TimeCost;

    /**
    * <p>SQL syntax tag snapshot: SPARK_SQL-Spark SQL syntax (default), DORIS_SQL-Doris SQL syntax</p><p>Valid values:</p><ul><li>SPARK_SQL: Spark SQL syntax</li><li>DORIS_SQL: Doris SQL syntax</li></ul>
    */
    @SerializedName("SqlSyntax")
    @Expose
    private String SqlSyntax;

    /**
     * Get <p>End timestamp (in milliseconds)</p> 
     * @return EndTime <p>End timestamp (in milliseconds)</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>End timestamp (in milliseconds)</p>
     * @param EndTime <p>End timestamp (in milliseconds)</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Error message of the execution failure</p> 
     * @return ErrorMessage <p>Error message of the execution failure</p>
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set <p>Error message of the execution failure</p>
     * @param ErrorMessage <p>Error message of the execution failure</p>
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get <p>Subquery execution records</p> 
     * @return Executions <p>Subquery execution records</p>
     */
    public QueryRunExecution [] getExecutions() {
        return this.Executions;
    }

    /**
     * Set <p>Subquery execution records</p>
     * @param Executions <p>Subquery execution records</p>
     */
    public void setExecutions(QueryRunExecution [] Executions) {
        this.Executions = Executions;
    }

    /**
     * Get <p>SQL script ID</p> 
     * @return QueryId <p>SQL script ID</p>
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set <p>SQL script ID</p>
     * @param QueryId <p>SQL script ID</p>
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get <p>Execution record ID</p> 
     * @return RunId <p>Execution record ID</p>
     */
    public String getRunId() {
        return this.RunId;
    }

    /**
     * Set <p>Execution record ID</p>
     * @param RunId <p>Execution record ID</p>
     */
    public void setRunId(String RunId) {
        this.RunId = RunId;
    }

    /**
     * Get <p>Execution record name</p> 
     * @return RunName <p>Execution record name</p>
     */
    public String getRunName() {
        return this.RunName;
    }

    /**
     * Set <p>Execution record name</p>
     * @param RunName <p>Execution record name</p>
     */
    public void setRunName(String RunName) {
        this.RunName = RunName;
    }

    /**
     * Get <p>Start timestamp (in milliseconds)</p> 
     * @return StartTime <p>Start timestamp (in milliseconds)</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Start timestamp (in milliseconds)</p>
     * @param StartTime <p>Start timestamp (in milliseconds)</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Execution status</p> 
     * @return Status <p>Execution status</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Execution status</p>
     * @param Status <p>Execution status</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Execution duration (in milliseconds)</p> 
     * @return TimeCost <p>Execution duration (in milliseconds)</p>
     */
    public String getTimeCost() {
        return this.TimeCost;
    }

    /**
     * Set <p>Execution duration (in milliseconds)</p>
     * @param TimeCost <p>Execution duration (in milliseconds)</p>
     */
    public void setTimeCost(String TimeCost) {
        this.TimeCost = TimeCost;
    }

    /**
     * Get <p>SQL syntax tag snapshot: SPARK_SQL-Spark SQL syntax (default), DORIS_SQL-Doris SQL syntax</p><p>Valid values:</p><ul><li>SPARK_SQL: Spark SQL syntax</li><li>DORIS_SQL: Doris SQL syntax</li></ul> 
     * @return SqlSyntax <p>SQL syntax tag snapshot: SPARK_SQL-Spark SQL syntax (default), DORIS_SQL-Doris SQL syntax</p><p>Valid values:</p><ul><li>SPARK_SQL: Spark SQL syntax</li><li>DORIS_SQL: Doris SQL syntax</li></ul>
     */
    public String getSqlSyntax() {
        return this.SqlSyntax;
    }

    /**
     * Set <p>SQL syntax tag snapshot: SPARK_SQL-Spark SQL syntax (default), DORIS_SQL-Doris SQL syntax</p><p>Valid values:</p><ul><li>SPARK_SQL: Spark SQL syntax</li><li>DORIS_SQL: Doris SQL syntax</li></ul>
     * @param SqlSyntax <p>SQL syntax tag snapshot: SPARK_SQL-Spark SQL syntax (default), DORIS_SQL-Doris SQL syntax</p><p>Valid values:</p><ul><li>SPARK_SQL: Spark SQL syntax</li><li>DORIS_SQL: Doris SQL syntax</li></ul>
     */
    public void setSqlSyntax(String SqlSyntax) {
        this.SqlSyntax = SqlSyntax;
    }

    public QueryRun() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryRun(QueryRun source) {
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.Executions != null) {
            this.Executions = new QueryRunExecution[source.Executions.length];
            for (int i = 0; i < source.Executions.length; i++) {
                this.Executions[i] = new QueryRunExecution(source.Executions[i]);
            }
        }
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.RunId != null) {
            this.RunId = new String(source.RunId);
        }
        if (source.RunName != null) {
            this.RunName = new String(source.RunName);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.TimeCost != null) {
            this.TimeCost = new String(source.TimeCost);
        }
        if (source.SqlSyntax != null) {
            this.SqlSyntax = new String(source.SqlSyntax);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamArrayObj(map, prefix + "Executions.", this.Executions);
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "RunId", this.RunId);
        this.setParamSimple(map, prefix + "RunName", this.RunName);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "TimeCost", this.TimeCost);
        this.setParamSimple(map, prefix + "SqlSyntax", this.SqlSyntax);

    }
}

