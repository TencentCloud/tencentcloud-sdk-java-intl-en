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

public class WorkflowRun extends AbstractModel {

    /**
    * <p>Main account ID</p>
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * <p>Workflow name</p>
    */
    @SerializedName("WorkflowName")
    @Expose
    private String WorkflowName;

    /**
    * <p>Workflow ID</p>
    */
    @SerializedName("WorkflowId")
    @Expose
    private String WorkflowId;

    /**
    * <p>Workflow run ID</p>
    */
    @SerializedName("WorkflowRunId")
    @Expose
    private String WorkflowRunId;

    /**
    * <p>Workspace ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Trigger mode. Valid values: Scheduler, ManualTrigger, and Event (see SchedulerTriggerType).</p>
    */
    @SerializedName("TriggerType")
    @Expose
    private String TriggerType;

    /**
    * <p>Run start time, in milliseconds timestamp.</p>
    */
    @SerializedName("RunStartTime")
    @Expose
    private String RunStartTime;

    /**
    * <p>Start time of the pending state, in milliseconds timestamp.</p>
    */
    @SerializedName("PendingStartTime")
    @Expose
    private String PendingStartTime;

    /**
    * <p>Start time of the queue state, in milliseconds timestamp.</p>
    */
    @SerializedName("QueueStartTime")
    @Expose
    private String QueueStartTime;

    /**
    * <p>Run end time, in milliseconds timestamp.</p>
    */
    @SerializedName("RunEndTime")
    @Expose
    private String RunEndTime;

    /**
    * <p>Time when the run enters the final state, in milliseconds timestamp.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Run duration, in seconds.</p>
    */
    @SerializedName("RunCostTime")
    @Expose
    private String RunCostTime;

    /**
    * <p>Time spent in concurrent queue, in seconds.</p>
    */
    @SerializedName("QueueCostTime")
    @Expose
    private String QueueCostTime;

    /**
    * <p>Time spent waiting for resources, in seconds.</p>
    */
    @SerializedName("PendingCostTime")
    @Expose
    private String PendingCostTime;

    /**
    * <p>Run status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Queued&quot;), PENDING (&quot;Pending&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), and CANCELLED (&quot;Manually canceled&quot;).</p>
    */
    @SerializedName("RunState")
    @Expose
    private String RunState;

    /**
    * <p>Compute resources (set of resource group IDs for the task).</p>
    */
    @SerializedName("ResourceGroupIds")
    @Expose
    private String [] ResourceGroupIds;

    /**
    * <p>UIN of the user who runs the task.</p>
    */
    @SerializedName("RunUserUin")
    @Expose
    private String RunUserUin;

    /**
    * <p>Name of the user who runs the task.</p>
    */
    @SerializedName("RunUserName")
    @Expose
    private String RunUserName;

    /**
    * <p>Error code.</p>
    */
    @SerializedName("ErrorCodeString")
    @Expose
    private String ErrorCodeString;

    /**
    * <p>Run parameters.</p>
    */
    @SerializedName("WorkflowParams")
    @Expose
    private String WorkflowParams;

    /**
    * <p>Workflow version ID.</p>
    */
    @SerializedName("WorkflowVersionId")
    @Expose
    private String WorkflowVersionId;

    /**
    * <p>Indicates whether the current workflow supports rerun.</p>
    */
    @SerializedName("SupportRerun")
    @Expose
    private Boolean SupportRerun;

    /**
    * <p>Creation time of the workflow run, in milliseconds timestamp.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Number of reruns.</p>
    */
    @SerializedName("RerunTimes")
    @Expose
    private Long RerunTimes;

    /**
    * <p>Task scope of the run, which is a list of task IDs.</p>
    */
    @SerializedName("SelectedTaskIds")
    @Expose
    private String [] SelectedTaskIds;

    /**
    * <p>List of resource group information.</p>
    */
    @SerializedName("ResourceGroupInfoList")
    @Expose
    private ResourceGroupInfo [] ResourceGroupInfoList;

    /**
    * <p>Tag list.</p>
    */
    @SerializedName("LabelList")
    @Expose
    private LabelBrief [] LabelList;

    /**
    * <p>Parent workflow run ID. This parameter is unique to runs triggered by nested workflows.</p>
    */
    @SerializedName("ParentWorkflowRunId")
    @Expose
    private String ParentWorkflowRunId;

    /**
    * <p>Parent workflow task run ID. This parameter is unique to runs triggered by nested workflows.</p>
    */
    @SerializedName("ParentWorkflowTaskRunId")
    @Expose
    private String ParentWorkflowTaskRunId;

    /**
    * <p>Parent workflow task run name. This parameter is unique to runs triggered by nested workflows.</p>
    */
    @SerializedName("ParentWorkflowTaskRunName")
    @Expose
    private String ParentWorkflowTaskRunName;

    /**
    * <p>Authorization permission type.<br>PERMISSION_TYPE_UNSPECIFIED: Unspecified permission.<br>MANAGE: Management permission, which includes all operation permissions.<br>RUN: Run permission, which allows executing entities.<br>VIEW: View permission, which allows viewing entity content.</p>
    */
    @SerializedName("Permission")
    @Expose
    private String Permission;

    /**
    * <p>Parameters entered by the user during advanced workflow runtime.</p>
    */
    @SerializedName("AdvancedParameters")
    @Expose
    private AdvancedParameter [] AdvancedParameters;

    /**
    * <p>Scheduled time.</p><p>Parameter format: Millisecond timestamp (UTC).</p>
    */
    @SerializedName("ScheduledTime")
    @Expose
    private String ScheduledTime;

    /**
    * <p>Configuration of the file arrival method for workflow scheduling.</p>
    */
    @SerializedName("FileArrivalConfig")
    @Expose
    private FileArrivalConfig FileArrivalConfig;

    /**
     * Get <p>Main account ID</p> 
     * @return AppId <p>Main account ID</p>
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>Main account ID</p>
     * @param AppId <p>Main account ID</p>
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>Workflow name</p> 
     * @return WorkflowName <p>Workflow name</p>
     */
    public String getWorkflowName() {
        return this.WorkflowName;
    }

    /**
     * Set <p>Workflow name</p>
     * @param WorkflowName <p>Workflow name</p>
     */
    public void setWorkflowName(String WorkflowName) {
        this.WorkflowName = WorkflowName;
    }

    /**
     * Get <p>Workflow ID</p> 
     * @return WorkflowId <p>Workflow ID</p>
     */
    public String getWorkflowId() {
        return this.WorkflowId;
    }

    /**
     * Set <p>Workflow ID</p>
     * @param WorkflowId <p>Workflow ID</p>
     */
    public void setWorkflowId(String WorkflowId) {
        this.WorkflowId = WorkflowId;
    }

    /**
     * Get <p>Workflow run ID</p> 
     * @return WorkflowRunId <p>Workflow run ID</p>
     */
    public String getWorkflowRunId() {
        return this.WorkflowRunId;
    }

    /**
     * Set <p>Workflow run ID</p>
     * @param WorkflowRunId <p>Workflow run ID</p>
     */
    public void setWorkflowRunId(String WorkflowRunId) {
        this.WorkflowRunId = WorkflowRunId;
    }

    /**
     * Get <p>Workspace ID</p> 
     * @return WorkspaceId <p>Workspace ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID</p>
     * @param WorkspaceId <p>Workspace ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Trigger mode. Valid values: Scheduler, ManualTrigger, and Event (see SchedulerTriggerType).</p> 
     * @return TriggerType <p>Trigger mode. Valid values: Scheduler, ManualTrigger, and Event (see SchedulerTriggerType).</p>
     */
    public String getTriggerType() {
        return this.TriggerType;
    }

    /**
     * Set <p>Trigger mode. Valid values: Scheduler, ManualTrigger, and Event (see SchedulerTriggerType).</p>
     * @param TriggerType <p>Trigger mode. Valid values: Scheduler, ManualTrigger, and Event (see SchedulerTriggerType).</p>
     */
    public void setTriggerType(String TriggerType) {
        this.TriggerType = TriggerType;
    }

    /**
     * Get <p>Run start time, in milliseconds timestamp.</p> 
     * @return RunStartTime <p>Run start time, in milliseconds timestamp.</p>
     */
    public String getRunStartTime() {
        return this.RunStartTime;
    }

    /**
     * Set <p>Run start time, in milliseconds timestamp.</p>
     * @param RunStartTime <p>Run start time, in milliseconds timestamp.</p>
     */
    public void setRunStartTime(String RunStartTime) {
        this.RunStartTime = RunStartTime;
    }

    /**
     * Get <p>Start time of the pending state, in milliseconds timestamp.</p> 
     * @return PendingStartTime <p>Start time of the pending state, in milliseconds timestamp.</p>
     */
    public String getPendingStartTime() {
        return this.PendingStartTime;
    }

    /**
     * Set <p>Start time of the pending state, in milliseconds timestamp.</p>
     * @param PendingStartTime <p>Start time of the pending state, in milliseconds timestamp.</p>
     */
    public void setPendingStartTime(String PendingStartTime) {
        this.PendingStartTime = PendingStartTime;
    }

    /**
     * Get <p>Start time of the queue state, in milliseconds timestamp.</p> 
     * @return QueueStartTime <p>Start time of the queue state, in milliseconds timestamp.</p>
     */
    public String getQueueStartTime() {
        return this.QueueStartTime;
    }

    /**
     * Set <p>Start time of the queue state, in milliseconds timestamp.</p>
     * @param QueueStartTime <p>Start time of the queue state, in milliseconds timestamp.</p>
     */
    public void setQueueStartTime(String QueueStartTime) {
        this.QueueStartTime = QueueStartTime;
    }

    /**
     * Get <p>Run end time, in milliseconds timestamp.</p> 
     * @return RunEndTime <p>Run end time, in milliseconds timestamp.</p>
     */
    public String getRunEndTime() {
        return this.RunEndTime;
    }

    /**
     * Set <p>Run end time, in milliseconds timestamp.</p>
     * @param RunEndTime <p>Run end time, in milliseconds timestamp.</p>
     */
    public void setRunEndTime(String RunEndTime) {
        this.RunEndTime = RunEndTime;
    }

    /**
     * Get <p>Time when the run enters the final state, in milliseconds timestamp.</p> 
     * @return EndTime <p>Time when the run enters the final state, in milliseconds timestamp.</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Time when the run enters the final state, in milliseconds timestamp.</p>
     * @param EndTime <p>Time when the run enters the final state, in milliseconds timestamp.</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Run duration, in seconds.</p> 
     * @return RunCostTime <p>Run duration, in seconds.</p>
     */
    public String getRunCostTime() {
        return this.RunCostTime;
    }

    /**
     * Set <p>Run duration, in seconds.</p>
     * @param RunCostTime <p>Run duration, in seconds.</p>
     */
    public void setRunCostTime(String RunCostTime) {
        this.RunCostTime = RunCostTime;
    }

    /**
     * Get <p>Time spent in concurrent queue, in seconds.</p> 
     * @return QueueCostTime <p>Time spent in concurrent queue, in seconds.</p>
     */
    public String getQueueCostTime() {
        return this.QueueCostTime;
    }

    /**
     * Set <p>Time spent in concurrent queue, in seconds.</p>
     * @param QueueCostTime <p>Time spent in concurrent queue, in seconds.</p>
     */
    public void setQueueCostTime(String QueueCostTime) {
        this.QueueCostTime = QueueCostTime;
    }

    /**
     * Get <p>Time spent waiting for resources, in seconds.</p> 
     * @return PendingCostTime <p>Time spent waiting for resources, in seconds.</p>
     */
    public String getPendingCostTime() {
        return this.PendingCostTime;
    }

    /**
     * Set <p>Time spent waiting for resources, in seconds.</p>
     * @param PendingCostTime <p>Time spent waiting for resources, in seconds.</p>
     */
    public void setPendingCostTime(String PendingCostTime) {
        this.PendingCostTime = PendingCostTime;
    }

    /**
     * Get <p>Run status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Queued&quot;), PENDING (&quot;Pending&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), and CANCELLED (&quot;Manually canceled&quot;).</p> 
     * @return RunState <p>Run status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Queued&quot;), PENDING (&quot;Pending&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), and CANCELLED (&quot;Manually canceled&quot;).</p>
     */
    public String getRunState() {
        return this.RunState;
    }

    /**
     * Set <p>Run status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Queued&quot;), PENDING (&quot;Pending&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), and CANCELLED (&quot;Manually canceled&quot;).</p>
     * @param RunState <p>Run status. Valid values: CREATE (&quot;Initializing&quot;), QUEUED (&quot;Queued&quot;), PENDING (&quot;Pending&quot;), RUNNING (&quot;Running&quot;), SKIPPED (&quot;Skipped&quot;), SUCCESS (&quot;Succeeded&quot;), FAILED (&quot;Failed&quot;), TERMINATING (&quot;Terminating&quot;), TERMINATED (&quot;Terminated&quot;), and CANCELLED (&quot;Manually canceled&quot;).</p>
     */
    public void setRunState(String RunState) {
        this.RunState = RunState;
    }

    /**
     * Get <p>Compute resources (set of resource group IDs for the task).</p> 
     * @return ResourceGroupIds <p>Compute resources (set of resource group IDs for the task).</p>
     */
    public String [] getResourceGroupIds() {
        return this.ResourceGroupIds;
    }

    /**
     * Set <p>Compute resources (set of resource group IDs for the task).</p>
     * @param ResourceGroupIds <p>Compute resources (set of resource group IDs for the task).</p>
     */
    public void setResourceGroupIds(String [] ResourceGroupIds) {
        this.ResourceGroupIds = ResourceGroupIds;
    }

    /**
     * Get <p>UIN of the user who runs the task.</p> 
     * @return RunUserUin <p>UIN of the user who runs the task.</p>
     */
    public String getRunUserUin() {
        return this.RunUserUin;
    }

    /**
     * Set <p>UIN of the user who runs the task.</p>
     * @param RunUserUin <p>UIN of the user who runs the task.</p>
     */
    public void setRunUserUin(String RunUserUin) {
        this.RunUserUin = RunUserUin;
    }

    /**
     * Get <p>Name of the user who runs the task.</p> 
     * @return RunUserName <p>Name of the user who runs the task.</p>
     */
    public String getRunUserName() {
        return this.RunUserName;
    }

    /**
     * Set <p>Name of the user who runs the task.</p>
     * @param RunUserName <p>Name of the user who runs the task.</p>
     */
    public void setRunUserName(String RunUserName) {
        this.RunUserName = RunUserName;
    }

    /**
     * Get <p>Error code.</p> 
     * @return ErrorCodeString <p>Error code.</p>
     */
    public String getErrorCodeString() {
        return this.ErrorCodeString;
    }

    /**
     * Set <p>Error code.</p>
     * @param ErrorCodeString <p>Error code.</p>
     */
    public void setErrorCodeString(String ErrorCodeString) {
        this.ErrorCodeString = ErrorCodeString;
    }

    /**
     * Get <p>Run parameters.</p> 
     * @return WorkflowParams <p>Run parameters.</p>
     */
    public String getWorkflowParams() {
        return this.WorkflowParams;
    }

    /**
     * Set <p>Run parameters.</p>
     * @param WorkflowParams <p>Run parameters.</p>
     */
    public void setWorkflowParams(String WorkflowParams) {
        this.WorkflowParams = WorkflowParams;
    }

    /**
     * Get <p>Workflow version ID.</p> 
     * @return WorkflowVersionId <p>Workflow version ID.</p>
     */
    public String getWorkflowVersionId() {
        return this.WorkflowVersionId;
    }

    /**
     * Set <p>Workflow version ID.</p>
     * @param WorkflowVersionId <p>Workflow version ID.</p>
     */
    public void setWorkflowVersionId(String WorkflowVersionId) {
        this.WorkflowVersionId = WorkflowVersionId;
    }

    /**
     * Get <p>Indicates whether the current workflow supports rerun.</p> 
     * @return SupportRerun <p>Indicates whether the current workflow supports rerun.</p>
     */
    public Boolean getSupportRerun() {
        return this.SupportRerun;
    }

    /**
     * Set <p>Indicates whether the current workflow supports rerun.</p>
     * @param SupportRerun <p>Indicates whether the current workflow supports rerun.</p>
     */
    public void setSupportRerun(Boolean SupportRerun) {
        this.SupportRerun = SupportRerun;
    }

    /**
     * Get <p>Creation time of the workflow run, in milliseconds timestamp.</p> 
     * @return CreateTime <p>Creation time of the workflow run, in milliseconds timestamp.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time of the workflow run, in milliseconds timestamp.</p>
     * @param CreateTime <p>Creation time of the workflow run, in milliseconds timestamp.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Number of reruns.</p> 
     * @return RerunTimes <p>Number of reruns.</p>
     */
    public Long getRerunTimes() {
        return this.RerunTimes;
    }

    /**
     * Set <p>Number of reruns.</p>
     * @param RerunTimes <p>Number of reruns.</p>
     */
    public void setRerunTimes(Long RerunTimes) {
        this.RerunTimes = RerunTimes;
    }

    /**
     * Get <p>Task scope of the run, which is a list of task IDs.</p> 
     * @return SelectedTaskIds <p>Task scope of the run, which is a list of task IDs.</p>
     */
    public String [] getSelectedTaskIds() {
        return this.SelectedTaskIds;
    }

    /**
     * Set <p>Task scope of the run, which is a list of task IDs.</p>
     * @param SelectedTaskIds <p>Task scope of the run, which is a list of task IDs.</p>
     */
    public void setSelectedTaskIds(String [] SelectedTaskIds) {
        this.SelectedTaskIds = SelectedTaskIds;
    }

    /**
     * Get <p>List of resource group information.</p> 
     * @return ResourceGroupInfoList <p>List of resource group information.</p>
     */
    public ResourceGroupInfo [] getResourceGroupInfoList() {
        return this.ResourceGroupInfoList;
    }

    /**
     * Set <p>List of resource group information.</p>
     * @param ResourceGroupInfoList <p>List of resource group information.</p>
     */
    public void setResourceGroupInfoList(ResourceGroupInfo [] ResourceGroupInfoList) {
        this.ResourceGroupInfoList = ResourceGroupInfoList;
    }

    /**
     * Get <p>Tag list.</p> 
     * @return LabelList <p>Tag list.</p>
     */
    public LabelBrief [] getLabelList() {
        return this.LabelList;
    }

    /**
     * Set <p>Tag list.</p>
     * @param LabelList <p>Tag list.</p>
     */
    public void setLabelList(LabelBrief [] LabelList) {
        this.LabelList = LabelList;
    }

    /**
     * Get <p>Parent workflow run ID. This parameter is unique to runs triggered by nested workflows.</p> 
     * @return ParentWorkflowRunId <p>Parent workflow run ID. This parameter is unique to runs triggered by nested workflows.</p>
     */
    public String getParentWorkflowRunId() {
        return this.ParentWorkflowRunId;
    }

    /**
     * Set <p>Parent workflow run ID. This parameter is unique to runs triggered by nested workflows.</p>
     * @param ParentWorkflowRunId <p>Parent workflow run ID. This parameter is unique to runs triggered by nested workflows.</p>
     */
    public void setParentWorkflowRunId(String ParentWorkflowRunId) {
        this.ParentWorkflowRunId = ParentWorkflowRunId;
    }

    /**
     * Get <p>Parent workflow task run ID. This parameter is unique to runs triggered by nested workflows.</p> 
     * @return ParentWorkflowTaskRunId <p>Parent workflow task run ID. This parameter is unique to runs triggered by nested workflows.</p>
     */
    public String getParentWorkflowTaskRunId() {
        return this.ParentWorkflowTaskRunId;
    }

    /**
     * Set <p>Parent workflow task run ID. This parameter is unique to runs triggered by nested workflows.</p>
     * @param ParentWorkflowTaskRunId <p>Parent workflow task run ID. This parameter is unique to runs triggered by nested workflows.</p>
     */
    public void setParentWorkflowTaskRunId(String ParentWorkflowTaskRunId) {
        this.ParentWorkflowTaskRunId = ParentWorkflowTaskRunId;
    }

    /**
     * Get <p>Parent workflow task run name. This parameter is unique to runs triggered by nested workflows.</p> 
     * @return ParentWorkflowTaskRunName <p>Parent workflow task run name. This parameter is unique to runs triggered by nested workflows.</p>
     */
    public String getParentWorkflowTaskRunName() {
        return this.ParentWorkflowTaskRunName;
    }

    /**
     * Set <p>Parent workflow task run name. This parameter is unique to runs triggered by nested workflows.</p>
     * @param ParentWorkflowTaskRunName <p>Parent workflow task run name. This parameter is unique to runs triggered by nested workflows.</p>
     */
    public void setParentWorkflowTaskRunName(String ParentWorkflowTaskRunName) {
        this.ParentWorkflowTaskRunName = ParentWorkflowTaskRunName;
    }

    /**
     * Get <p>Authorization permission type.<br>PERMISSION_TYPE_UNSPECIFIED: Unspecified permission.<br>MANAGE: Management permission, which includes all operation permissions.<br>RUN: Run permission, which allows executing entities.<br>VIEW: View permission, which allows viewing entity content.</p> 
     * @return Permission <p>Authorization permission type.<br>PERMISSION_TYPE_UNSPECIFIED: Unspecified permission.<br>MANAGE: Management permission, which includes all operation permissions.<br>RUN: Run permission, which allows executing entities.<br>VIEW: View permission, which allows viewing entity content.</p>
     */
    public String getPermission() {
        return this.Permission;
    }

    /**
     * Set <p>Authorization permission type.<br>PERMISSION_TYPE_UNSPECIFIED: Unspecified permission.<br>MANAGE: Management permission, which includes all operation permissions.<br>RUN: Run permission, which allows executing entities.<br>VIEW: View permission, which allows viewing entity content.</p>
     * @param Permission <p>Authorization permission type.<br>PERMISSION_TYPE_UNSPECIFIED: Unspecified permission.<br>MANAGE: Management permission, which includes all operation permissions.<br>RUN: Run permission, which allows executing entities.<br>VIEW: View permission, which allows viewing entity content.</p>
     */
    public void setPermission(String Permission) {
        this.Permission = Permission;
    }

    /**
     * Get <p>Parameters entered by the user during advanced workflow runtime.</p> 
     * @return AdvancedParameters <p>Parameters entered by the user during advanced workflow runtime.</p>
     */
    public AdvancedParameter [] getAdvancedParameters() {
        return this.AdvancedParameters;
    }

    /**
     * Set <p>Parameters entered by the user during advanced workflow runtime.</p>
     * @param AdvancedParameters <p>Parameters entered by the user during advanced workflow runtime.</p>
     */
    public void setAdvancedParameters(AdvancedParameter [] AdvancedParameters) {
        this.AdvancedParameters = AdvancedParameters;
    }

    /**
     * Get <p>Scheduled time.</p><p>Parameter format: Millisecond timestamp (UTC).</p> 
     * @return ScheduledTime <p>Scheduled time.</p><p>Parameter format: Millisecond timestamp (UTC).</p>
     */
    public String getScheduledTime() {
        return this.ScheduledTime;
    }

    /**
     * Set <p>Scheduled time.</p><p>Parameter format: Millisecond timestamp (UTC).</p>
     * @param ScheduledTime <p>Scheduled time.</p><p>Parameter format: Millisecond timestamp (UTC).</p>
     */
    public void setScheduledTime(String ScheduledTime) {
        this.ScheduledTime = ScheduledTime;
    }

    /**
     * Get <p>Configuration of the file arrival method for workflow scheduling.</p> 
     * @return FileArrivalConfig <p>Configuration of the file arrival method for workflow scheduling.</p>
     */
    public FileArrivalConfig getFileArrivalConfig() {
        return this.FileArrivalConfig;
    }

    /**
     * Set <p>Configuration of the file arrival method for workflow scheduling.</p>
     * @param FileArrivalConfig <p>Configuration of the file arrival method for workflow scheduling.</p>
     */
    public void setFileArrivalConfig(FileArrivalConfig FileArrivalConfig) {
        this.FileArrivalConfig = FileArrivalConfig;
    }

    public WorkflowRun() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WorkflowRun(WorkflowRun source) {
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.WorkflowName != null) {
            this.WorkflowName = new String(source.WorkflowName);
        }
        if (source.WorkflowId != null) {
            this.WorkflowId = new String(source.WorkflowId);
        }
        if (source.WorkflowRunId != null) {
            this.WorkflowRunId = new String(source.WorkflowRunId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.TriggerType != null) {
            this.TriggerType = new String(source.TriggerType);
        }
        if (source.RunStartTime != null) {
            this.RunStartTime = new String(source.RunStartTime);
        }
        if (source.PendingStartTime != null) {
            this.PendingStartTime = new String(source.PendingStartTime);
        }
        if (source.QueueStartTime != null) {
            this.QueueStartTime = new String(source.QueueStartTime);
        }
        if (source.RunEndTime != null) {
            this.RunEndTime = new String(source.RunEndTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.RunCostTime != null) {
            this.RunCostTime = new String(source.RunCostTime);
        }
        if (source.QueueCostTime != null) {
            this.QueueCostTime = new String(source.QueueCostTime);
        }
        if (source.PendingCostTime != null) {
            this.PendingCostTime = new String(source.PendingCostTime);
        }
        if (source.RunState != null) {
            this.RunState = new String(source.RunState);
        }
        if (source.ResourceGroupIds != null) {
            this.ResourceGroupIds = new String[source.ResourceGroupIds.length];
            for (int i = 0; i < source.ResourceGroupIds.length; i++) {
                this.ResourceGroupIds[i] = new String(source.ResourceGroupIds[i]);
            }
        }
        if (source.RunUserUin != null) {
            this.RunUserUin = new String(source.RunUserUin);
        }
        if (source.RunUserName != null) {
            this.RunUserName = new String(source.RunUserName);
        }
        if (source.ErrorCodeString != null) {
            this.ErrorCodeString = new String(source.ErrorCodeString);
        }
        if (source.WorkflowParams != null) {
            this.WorkflowParams = new String(source.WorkflowParams);
        }
        if (source.WorkflowVersionId != null) {
            this.WorkflowVersionId = new String(source.WorkflowVersionId);
        }
        if (source.SupportRerun != null) {
            this.SupportRerun = new Boolean(source.SupportRerun);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.RerunTimes != null) {
            this.RerunTimes = new Long(source.RerunTimes);
        }
        if (source.SelectedTaskIds != null) {
            this.SelectedTaskIds = new String[source.SelectedTaskIds.length];
            for (int i = 0; i < source.SelectedTaskIds.length; i++) {
                this.SelectedTaskIds[i] = new String(source.SelectedTaskIds[i]);
            }
        }
        if (source.ResourceGroupInfoList != null) {
            this.ResourceGroupInfoList = new ResourceGroupInfo[source.ResourceGroupInfoList.length];
            for (int i = 0; i < source.ResourceGroupInfoList.length; i++) {
                this.ResourceGroupInfoList[i] = new ResourceGroupInfo(source.ResourceGroupInfoList[i]);
            }
        }
        if (source.LabelList != null) {
            this.LabelList = new LabelBrief[source.LabelList.length];
            for (int i = 0; i < source.LabelList.length; i++) {
                this.LabelList[i] = new LabelBrief(source.LabelList[i]);
            }
        }
        if (source.ParentWorkflowRunId != null) {
            this.ParentWorkflowRunId = new String(source.ParentWorkflowRunId);
        }
        if (source.ParentWorkflowTaskRunId != null) {
            this.ParentWorkflowTaskRunId = new String(source.ParentWorkflowTaskRunId);
        }
        if (source.ParentWorkflowTaskRunName != null) {
            this.ParentWorkflowTaskRunName = new String(source.ParentWorkflowTaskRunName);
        }
        if (source.Permission != null) {
            this.Permission = new String(source.Permission);
        }
        if (source.AdvancedParameters != null) {
            this.AdvancedParameters = new AdvancedParameter[source.AdvancedParameters.length];
            for (int i = 0; i < source.AdvancedParameters.length; i++) {
                this.AdvancedParameters[i] = new AdvancedParameter(source.AdvancedParameters[i]);
            }
        }
        if (source.ScheduledTime != null) {
            this.ScheduledTime = new String(source.ScheduledTime);
        }
        if (source.FileArrivalConfig != null) {
            this.FileArrivalConfig = new FileArrivalConfig(source.FileArrivalConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "WorkflowName", this.WorkflowName);
        this.setParamSimple(map, prefix + "WorkflowId", this.WorkflowId);
        this.setParamSimple(map, prefix + "WorkflowRunId", this.WorkflowRunId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "TriggerType", this.TriggerType);
        this.setParamSimple(map, prefix + "RunStartTime", this.RunStartTime);
        this.setParamSimple(map, prefix + "PendingStartTime", this.PendingStartTime);
        this.setParamSimple(map, prefix + "QueueStartTime", this.QueueStartTime);
        this.setParamSimple(map, prefix + "RunEndTime", this.RunEndTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "RunCostTime", this.RunCostTime);
        this.setParamSimple(map, prefix + "QueueCostTime", this.QueueCostTime);
        this.setParamSimple(map, prefix + "PendingCostTime", this.PendingCostTime);
        this.setParamSimple(map, prefix + "RunState", this.RunState);
        this.setParamArraySimple(map, prefix + "ResourceGroupIds.", this.ResourceGroupIds);
        this.setParamSimple(map, prefix + "RunUserUin", this.RunUserUin);
        this.setParamSimple(map, prefix + "RunUserName", this.RunUserName);
        this.setParamSimple(map, prefix + "ErrorCodeString", this.ErrorCodeString);
        this.setParamSimple(map, prefix + "WorkflowParams", this.WorkflowParams);
        this.setParamSimple(map, prefix + "WorkflowVersionId", this.WorkflowVersionId);
        this.setParamSimple(map, prefix + "SupportRerun", this.SupportRerun);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "RerunTimes", this.RerunTimes);
        this.setParamArraySimple(map, prefix + "SelectedTaskIds.", this.SelectedTaskIds);
        this.setParamArrayObj(map, prefix + "ResourceGroupInfoList.", this.ResourceGroupInfoList);
        this.setParamArrayObj(map, prefix + "LabelList.", this.LabelList);
        this.setParamSimple(map, prefix + "ParentWorkflowRunId", this.ParentWorkflowRunId);
        this.setParamSimple(map, prefix + "ParentWorkflowTaskRunId", this.ParentWorkflowTaskRunId);
        this.setParamSimple(map, prefix + "ParentWorkflowTaskRunName", this.ParentWorkflowTaskRunName);
        this.setParamSimple(map, prefix + "Permission", this.Permission);
        this.setParamArrayObj(map, prefix + "AdvancedParameters.", this.AdvancedParameters);
        this.setParamSimple(map, prefix + "ScheduledTime", this.ScheduledTime);
        this.setParamObj(map, prefix + "FileArrivalConfig.", this.FileArrivalConfig);

    }
}

