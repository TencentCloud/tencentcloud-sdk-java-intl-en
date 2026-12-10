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

public class QueryRunExecution extends AbstractModel {

    /**
    * Subquery execution content
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * End execution time (seconds)
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * Error message for execution failure
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * Subquery execution ID
    */
    @SerializedName("ExecutionId")
    @Expose
    private String ExecutionId;

    /**
    * Subquery name
    */
    @SerializedName("ExecutionName")
    @Expose
    private String ExecutionName;

    /**
    * Start execution time (seconds)
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * Subquery status. For valid values, see common.exec_job.ExecJobStatus.
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * Execution duration
    */
    @SerializedName("TimeCost")
    @Expose
    private String TimeCost;

    /**
     * Get Subquery execution content 
     * @return Content Subquery execution content
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set Subquery execution content
     * @param Content Subquery execution content
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get End execution time (seconds) 
     * @return EndTime End execution time (seconds)
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set End execution time (seconds)
     * @param EndTime End execution time (seconds)
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get Error message for execution failure 
     * @return ErrorMessage Error message for execution failure
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set Error message for execution failure
     * @param ErrorMessage Error message for execution failure
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get Subquery execution ID 
     * @return ExecutionId Subquery execution ID
     */
    public String getExecutionId() {
        return this.ExecutionId;
    }

    /**
     * Set Subquery execution ID
     * @param ExecutionId Subquery execution ID
     */
    public void setExecutionId(String ExecutionId) {
        this.ExecutionId = ExecutionId;
    }

    /**
     * Get Subquery name 
     * @return ExecutionName Subquery name
     */
    public String getExecutionName() {
        return this.ExecutionName;
    }

    /**
     * Set Subquery name
     * @param ExecutionName Subquery name
     */
    public void setExecutionName(String ExecutionName) {
        this.ExecutionName = ExecutionName;
    }

    /**
     * Get Start execution time (seconds) 
     * @return StartTime Start execution time (seconds)
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set Start execution time (seconds)
     * @param StartTime Start execution time (seconds)
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get Subquery status. For valid values, see common.exec_job.ExecJobStatus. 
     * @return Status Subquery status. For valid values, see common.exec_job.ExecJobStatus.
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set Subquery status. For valid values, see common.exec_job.ExecJobStatus.
     * @param Status Subquery status. For valid values, see common.exec_job.ExecJobStatus.
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get Execution duration 
     * @return TimeCost Execution duration
     */
    public String getTimeCost() {
        return this.TimeCost;
    }

    /**
     * Set Execution duration
     * @param TimeCost Execution duration
     */
    public void setTimeCost(String TimeCost) {
        this.TimeCost = TimeCost;
    }

    public QueryRunExecution() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryRunExecution(QueryRunExecution source) {
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.ExecutionId != null) {
            this.ExecutionId = new String(source.ExecutionId);
        }
        if (source.ExecutionName != null) {
            this.ExecutionName = new String(source.ExecutionName);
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
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamSimple(map, prefix + "ExecutionId", this.ExecutionId);
        this.setParamSimple(map, prefix + "ExecutionName", this.ExecutionName);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "TimeCost", this.TimeCost);

    }
}

