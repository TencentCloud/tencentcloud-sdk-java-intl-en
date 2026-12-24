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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CNAPIGwMCPToolImportTaskResult extends AbstractModel {

    /**
    * <p>Number of failed imports.</p>
    */
    @SerializedName("FailedCount")
    @Expose
    private Long FailedCount;

    /**
    * <p>Total number of processed imported tools.</p>
    */
    @SerializedName("ProcessedCount")
    @Expose
    private Long ProcessedCount;

    /**
    * <p>Number of successfully imported tools.</p>
    */
    @SerializedName("SuccessCount")
    @Expose
    private Long SuccessCount;

    /**
    * <p>Task end time.</p>
    */
    @SerializedName("TaskEndTime")
    @Expose
    private String TaskEndTime;

    /**
    * <p>Task ID</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>Task start time.</p>
    */
    @SerializedName("TaskStartTime")
    @Expose
    private String TaskStartTime;

    /**
    * <p>Task status.</p><p>Enumeration values:</p><ul><li>Running: Running</li><li>End: Ended</li></ul>
    */
    @SerializedName("TaskStatus")
    @Expose
    private String TaskStatus;

    /**
    * <p>Import result details.</p>
    */
    @SerializedName("ToolsImportResult")
    @Expose
    private CNAPIGwMCPToolImportResult [] ToolsImportResult;

    /**
    * <p>Total number of Tools to be imported.</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
     * Get <p>Number of failed imports.</p> 
     * @return FailedCount <p>Number of failed imports.</p>
     */
    public Long getFailedCount() {
        return this.FailedCount;
    }

    /**
     * Set <p>Number of failed imports.</p>
     * @param FailedCount <p>Number of failed imports.</p>
     */
    public void setFailedCount(Long FailedCount) {
        this.FailedCount = FailedCount;
    }

    /**
     * Get <p>Total number of processed imported tools.</p> 
     * @return ProcessedCount <p>Total number of processed imported tools.</p>
     */
    public Long getProcessedCount() {
        return this.ProcessedCount;
    }

    /**
     * Set <p>Total number of processed imported tools.</p>
     * @param ProcessedCount <p>Total number of processed imported tools.</p>
     */
    public void setProcessedCount(Long ProcessedCount) {
        this.ProcessedCount = ProcessedCount;
    }

    /**
     * Get <p>Number of successfully imported tools.</p> 
     * @return SuccessCount <p>Number of successfully imported tools.</p>
     */
    public Long getSuccessCount() {
        return this.SuccessCount;
    }

    /**
     * Set <p>Number of successfully imported tools.</p>
     * @param SuccessCount <p>Number of successfully imported tools.</p>
     */
    public void setSuccessCount(Long SuccessCount) {
        this.SuccessCount = SuccessCount;
    }

    /**
     * Get <p>Task end time.</p> 
     * @return TaskEndTime <p>Task end time.</p>
     */
    public String getTaskEndTime() {
        return this.TaskEndTime;
    }

    /**
     * Set <p>Task end time.</p>
     * @param TaskEndTime <p>Task end time.</p>
     */
    public void setTaskEndTime(String TaskEndTime) {
        this.TaskEndTime = TaskEndTime;
    }

    /**
     * Get <p>Task ID</p> 
     * @return TaskId <p>Task ID</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>Task ID</p>
     * @param TaskId <p>Task ID</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>Task start time.</p> 
     * @return TaskStartTime <p>Task start time.</p>
     */
    public String getTaskStartTime() {
        return this.TaskStartTime;
    }

    /**
     * Set <p>Task start time.</p>
     * @param TaskStartTime <p>Task start time.</p>
     */
    public void setTaskStartTime(String TaskStartTime) {
        this.TaskStartTime = TaskStartTime;
    }

    /**
     * Get <p>Task status.</p><p>Enumeration values:</p><ul><li>Running: Running</li><li>End: Ended</li></ul> 
     * @return TaskStatus <p>Task status.</p><p>Enumeration values:</p><ul><li>Running: Running</li><li>End: Ended</li></ul>
     */
    public String getTaskStatus() {
        return this.TaskStatus;
    }

    /**
     * Set <p>Task status.</p><p>Enumeration values:</p><ul><li>Running: Running</li><li>End: Ended</li></ul>
     * @param TaskStatus <p>Task status.</p><p>Enumeration values:</p><ul><li>Running: Running</li><li>End: Ended</li></ul>
     */
    public void setTaskStatus(String TaskStatus) {
        this.TaskStatus = TaskStatus;
    }

    /**
     * Get <p>Import result details.</p> 
     * @return ToolsImportResult <p>Import result details.</p>
     */
    public CNAPIGwMCPToolImportResult [] getToolsImportResult() {
        return this.ToolsImportResult;
    }

    /**
     * Set <p>Import result details.</p>
     * @param ToolsImportResult <p>Import result details.</p>
     */
    public void setToolsImportResult(CNAPIGwMCPToolImportResult [] ToolsImportResult) {
        this.ToolsImportResult = ToolsImportResult;
    }

    /**
     * Get <p>Total number of Tools to be imported.</p> 
     * @return TotalCount <p>Total number of Tools to be imported.</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total number of Tools to be imported.</p>
     * @param TotalCount <p>Total number of Tools to be imported.</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    public CNAPIGwMCPToolImportTaskResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwMCPToolImportTaskResult(CNAPIGwMCPToolImportTaskResult source) {
        if (source.FailedCount != null) {
            this.FailedCount = new Long(source.FailedCount);
        }
        if (source.ProcessedCount != null) {
            this.ProcessedCount = new Long(source.ProcessedCount);
        }
        if (source.SuccessCount != null) {
            this.SuccessCount = new Long(source.SuccessCount);
        }
        if (source.TaskEndTime != null) {
            this.TaskEndTime = new String(source.TaskEndTime);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskStartTime != null) {
            this.TaskStartTime = new String(source.TaskStartTime);
        }
        if (source.TaskStatus != null) {
            this.TaskStatus = new String(source.TaskStatus);
        }
        if (source.ToolsImportResult != null) {
            this.ToolsImportResult = new CNAPIGwMCPToolImportResult[source.ToolsImportResult.length];
            for (int i = 0; i < source.ToolsImportResult.length; i++) {
                this.ToolsImportResult[i] = new CNAPIGwMCPToolImportResult(source.ToolsImportResult[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FailedCount", this.FailedCount);
        this.setParamSimple(map, prefix + "ProcessedCount", this.ProcessedCount);
        this.setParamSimple(map, prefix + "SuccessCount", this.SuccessCount);
        this.setParamSimple(map, prefix + "TaskEndTime", this.TaskEndTime);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskStartTime", this.TaskStartTime);
        this.setParamSimple(map, prefix + "TaskStatus", this.TaskStatus);
        this.setParamArrayObj(map, prefix + "ToolsImportResult.", this.ToolsImportResult);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);

    }
}

