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

public class WorkflowRunBrief extends AbstractModel {

    /**
    * Workflow run ID.
    */
    @SerializedName("WorkflowRunId")
    @Expose
    private String WorkflowRunId;

    /**
    * Run start time, in milliseconds timestamp.
    */
    @SerializedName("RunStartTime")
    @Expose
    private String RunStartTime;

    /**
    * <p>Running status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Waiting&quot;), PENDING (&quot;Preparing&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), CANCELLED (&quot;Manually canceled&quot;), and so on.</p>
    */
    @SerializedName("RunState")
    @Expose
    private String RunState;

    /**
    * Run error code.
    */
    @SerializedName("ErrorCodeString")
    @Expose
    private String ErrorCodeString;

    /**
     * Get Workflow run ID. 
     * @return WorkflowRunId Workflow run ID.
     */
    public String getWorkflowRunId() {
        return this.WorkflowRunId;
    }

    /**
     * Set Workflow run ID.
     * @param WorkflowRunId Workflow run ID.
     */
    public void setWorkflowRunId(String WorkflowRunId) {
        this.WorkflowRunId = WorkflowRunId;
    }

    /**
     * Get Run start time, in milliseconds timestamp. 
     * @return RunStartTime Run start time, in milliseconds timestamp.
     */
    public String getRunStartTime() {
        return this.RunStartTime;
    }

    /**
     * Set Run start time, in milliseconds timestamp.
     * @param RunStartTime Run start time, in milliseconds timestamp.
     */
    public void setRunStartTime(String RunStartTime) {
        this.RunStartTime = RunStartTime;
    }

    /**
     * Get <p>Running status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Waiting&quot;), PENDING (&quot;Preparing&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), CANCELLED (&quot;Manually canceled&quot;), and so on.</p> 
     * @return RunState <p>Running status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Waiting&quot;), PENDING (&quot;Preparing&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), CANCELLED (&quot;Manually canceled&quot;), and so on.</p>
     */
    public String getRunState() {
        return this.RunState;
    }

    /**
     * Set <p>Running status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Waiting&quot;), PENDING (&quot;Preparing&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), CANCELLED (&quot;Manually canceled&quot;), and so on.</p>
     * @param RunState <p>Running status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Waiting&quot;), PENDING (&quot;Preparing&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), CANCELLED (&quot;Manually canceled&quot;), and so on.</p>
     */
    public void setRunState(String RunState) {
        this.RunState = RunState;
    }

    /**
     * Get Run error code. 
     * @return ErrorCodeString Run error code.
     */
    public String getErrorCodeString() {
        return this.ErrorCodeString;
    }

    /**
     * Set Run error code.
     * @param ErrorCodeString Run error code.
     */
    public void setErrorCodeString(String ErrorCodeString) {
        this.ErrorCodeString = ErrorCodeString;
    }

    public WorkflowRunBrief() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WorkflowRunBrief(WorkflowRunBrief source) {
        if (source.WorkflowRunId != null) {
            this.WorkflowRunId = new String(source.WorkflowRunId);
        }
        if (source.RunStartTime != null) {
            this.RunStartTime = new String(source.RunStartTime);
        }
        if (source.RunState != null) {
            this.RunState = new String(source.RunState);
        }
        if (source.ErrorCodeString != null) {
            this.ErrorCodeString = new String(source.ErrorCodeString);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkflowRunId", this.WorkflowRunId);
        this.setParamSimple(map, prefix + "RunStartTime", this.RunStartTime);
        this.setParamSimple(map, prefix + "RunState", this.RunState);
        this.setParamSimple(map, prefix + "ErrorCodeString", this.ErrorCodeString);

    }
}

