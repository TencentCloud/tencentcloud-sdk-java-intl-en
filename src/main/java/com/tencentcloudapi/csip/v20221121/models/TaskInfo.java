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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TaskInfo extends AbstractModel {

    /**
    * <p>Detection time</p>
    */
    @SerializedName("ScanTime")
    @Expose
    private String ScanTime;

    /**
    * <p>Task ID</p>
    */
    @SerializedName("TaskID")
    @Expose
    private String TaskID;

    /**
    * <p>Task status.</p><p>Valid values:</p><ul><li>completed: Task completed</li><li>failed: Task failed</li><li>running: Task in progress</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Task progress</p>
    */
    @SerializedName("Progress")
    @Expose
    private Long Progress;

    /**
    * <p>Total number of subtasks</p>
    */
    @SerializedName("SubTaskTotal")
    @Expose
    private Long SubTaskTotal;

    /**
    * <p>Number of completed subtasks</p>
    */
    @SerializedName("SubTaskFinished")
    @Expose
    private Long SubTaskFinished;

    /**
     * Get <p>Detection time</p> 
     * @return ScanTime <p>Detection time</p>
     */
    public String getScanTime() {
        return this.ScanTime;
    }

    /**
     * Set <p>Detection time</p>
     * @param ScanTime <p>Detection time</p>
     */
    public void setScanTime(String ScanTime) {
        this.ScanTime = ScanTime;
    }

    /**
     * Get <p>Task ID</p> 
     * @return TaskID <p>Task ID</p>
     */
    public String getTaskID() {
        return this.TaskID;
    }

    /**
     * Set <p>Task ID</p>
     * @param TaskID <p>Task ID</p>
     */
    public void setTaskID(String TaskID) {
        this.TaskID = TaskID;
    }

    /**
     * Get <p>Task status.</p><p>Valid values:</p><ul><li>completed: Task completed</li><li>failed: Task failed</li><li>running: Task in progress</li></ul> 
     * @return Status <p>Task status.</p><p>Valid values:</p><ul><li>completed: Task completed</li><li>failed: Task failed</li><li>running: Task in progress</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Task status.</p><p>Valid values:</p><ul><li>completed: Task completed</li><li>failed: Task failed</li><li>running: Task in progress</li></ul>
     * @param Status <p>Task status.</p><p>Valid values:</p><ul><li>completed: Task completed</li><li>failed: Task failed</li><li>running: Task in progress</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Task progress</p> 
     * @return Progress <p>Task progress</p>
     */
    public Long getProgress() {
        return this.Progress;
    }

    /**
     * Set <p>Task progress</p>
     * @param Progress <p>Task progress</p>
     */
    public void setProgress(Long Progress) {
        this.Progress = Progress;
    }

    /**
     * Get <p>Total number of subtasks</p> 
     * @return SubTaskTotal <p>Total number of subtasks</p>
     */
    public Long getSubTaskTotal() {
        return this.SubTaskTotal;
    }

    /**
     * Set <p>Total number of subtasks</p>
     * @param SubTaskTotal <p>Total number of subtasks</p>
     */
    public void setSubTaskTotal(Long SubTaskTotal) {
        this.SubTaskTotal = SubTaskTotal;
    }

    /**
     * Get <p>Number of completed subtasks</p> 
     * @return SubTaskFinished <p>Number of completed subtasks</p>
     */
    public Long getSubTaskFinished() {
        return this.SubTaskFinished;
    }

    /**
     * Set <p>Number of completed subtasks</p>
     * @param SubTaskFinished <p>Number of completed subtasks</p>
     */
    public void setSubTaskFinished(Long SubTaskFinished) {
        this.SubTaskFinished = SubTaskFinished;
    }

    public TaskInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TaskInfo(TaskInfo source) {
        if (source.ScanTime != null) {
            this.ScanTime = new String(source.ScanTime);
        }
        if (source.TaskID != null) {
            this.TaskID = new String(source.TaskID);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Progress != null) {
            this.Progress = new Long(source.Progress);
        }
        if (source.SubTaskTotal != null) {
            this.SubTaskTotal = new Long(source.SubTaskTotal);
        }
        if (source.SubTaskFinished != null) {
            this.SubTaskFinished = new Long(source.SubTaskFinished);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ScanTime", this.ScanTime);
        this.setParamSimple(map, prefix + "TaskID", this.TaskID);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Progress", this.Progress);
        this.setParamSimple(map, prefix + "SubTaskTotal", this.SubTaskTotal);
        this.setParamSimple(map, prefix + "SubTaskFinished", this.SubTaskFinished);

    }
}

