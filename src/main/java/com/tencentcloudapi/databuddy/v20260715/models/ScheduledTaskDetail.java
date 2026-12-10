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

public class ScheduledTaskDetail extends AbstractModel {

    /**
    * <p>Unique identifier of the scheduled task.</p>
    */
    @SerializedName("ScheduledTaskId")
    @Expose
    private String ScheduledTaskId;

    /**
    * <p>Task name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Task prompt.</p>
    */
    @SerializedName("Prompt")
    @Expose
    private String Prompt;

    /**
    * <p>Six-field cron expression.</p>
    */
    @SerializedName("Schedule")
    @Expose
    private String Schedule;

    /**
    * <p>Task status: 1=ACTIVE, 2=PAUSED.</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>Session type: 1=data analysis, 2=data engineering.</p>
    */
    @SerializedName("SessionType")
    @Expose
    private Long SessionType;

    /**
    * <p>Analytic space ID.</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>Workspace ID.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Creator UIN.</p>
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * <p>Creation time, a millisecond Unix timestamp string.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Last modification time, a millisecond Unix timestamp string.</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>Effective start time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>Effective end time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>List of skill IDs.</p>
    */
    @SerializedName("SkillIds")
    @Expose
    private String SkillIds;

    /**
    * <p>Model ID.</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>Scheduling type: 1=daily, 2=interval, 3=once.</p>
    */
    @SerializedName("ScheduleType")
    @Expose
    private Long ScheduleType;

    /**
    * <p>Last modified by UIN.</p>
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * <p>List of mcpIds (comma-separated).</p>
    */
    @SerializedName("MCPIds")
    @Expose
    private String MCPIds;

    /**
     * Get <p>Unique identifier of the scheduled task.</p> 
     * @return ScheduledTaskId <p>Unique identifier of the scheduled task.</p>
     */
    public String getScheduledTaskId() {
        return this.ScheduledTaskId;
    }

    /**
     * Set <p>Unique identifier of the scheduled task.</p>
     * @param ScheduledTaskId <p>Unique identifier of the scheduled task.</p>
     */
    public void setScheduledTaskId(String ScheduledTaskId) {
        this.ScheduledTaskId = ScheduledTaskId;
    }

    /**
     * Get <p>Task name.</p> 
     * @return Name <p>Task name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Task name.</p>
     * @param Name <p>Task name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Task prompt.</p> 
     * @return Prompt <p>Task prompt.</p>
     */
    public String getPrompt() {
        return this.Prompt;
    }

    /**
     * Set <p>Task prompt.</p>
     * @param Prompt <p>Task prompt.</p>
     */
    public void setPrompt(String Prompt) {
        this.Prompt = Prompt;
    }

    /**
     * Get <p>Six-field cron expression.</p> 
     * @return Schedule <p>Six-field cron expression.</p>
     */
    public String getSchedule() {
        return this.Schedule;
    }

    /**
     * Set <p>Six-field cron expression.</p>
     * @param Schedule <p>Six-field cron expression.</p>
     */
    public void setSchedule(String Schedule) {
        this.Schedule = Schedule;
    }

    /**
     * Get <p>Task status: 1=ACTIVE, 2=PAUSED.</p> 
     * @return Status <p>Task status: 1=ACTIVE, 2=PAUSED.</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Task status: 1=ACTIVE, 2=PAUSED.</p>
     * @param Status <p>Task status: 1=ACTIVE, 2=PAUSED.</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Session type: 1=data analysis, 2=data engineering.</p> 
     * @return SessionType <p>Session type: 1=data analysis, 2=data engineering.</p>
     */
    public Long getSessionType() {
        return this.SessionType;
    }

    /**
     * Set <p>Session type: 1=data analysis, 2=data engineering.</p>
     * @param SessionType <p>Session type: 1=data analysis, 2=data engineering.</p>
     */
    public void setSessionType(Long SessionType) {
        this.SessionType = SessionType;
    }

    /**
     * Get <p>Analytic space ID.</p> 
     * @return AnalysisSpaceId <p>Analytic space ID.</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>Analytic space ID.</p>
     * @param AnalysisSpaceId <p>Analytic space ID.</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>Workspace ID.</p> 
     * @return WorkspaceId <p>Workspace ID.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID.</p>
     * @param WorkspaceId <p>Workspace ID.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Creator UIN.</p> 
     * @return CreateUserUin <p>Creator UIN.</p>
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set <p>Creator UIN.</p>
     * @param CreateUserUin <p>Creator UIN.</p>
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get <p>Creation time, a millisecond Unix timestamp string.</p> 
     * @return CreateTime <p>Creation time, a millisecond Unix timestamp string.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time, a millisecond Unix timestamp string.</p>
     * @param CreateTime <p>Creation time, a millisecond Unix timestamp string.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Last modification time, a millisecond Unix timestamp string.</p> 
     * @return ModifyTime <p>Last modification time, a millisecond Unix timestamp string.</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>Last modification time, a millisecond Unix timestamp string.</p>
     * @param ModifyTime <p>Last modification time, a millisecond Unix timestamp string.</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>Effective start time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p> 
     * @return StartTime <p>Effective start time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Effective start time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p>
     * @param StartTime <p>Effective start time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Effective end time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p> 
     * @return EndTime <p>Effective end time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Effective end time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p>
     * @param EndTime <p>Effective end time, a millisecond timestamp string of local midnight in the Shanghai time zone; 0 indicates not passing this parameter.</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>List of skill IDs.</p> 
     * @return SkillIds <p>List of skill IDs.</p>
     */
    public String getSkillIds() {
        return this.SkillIds;
    }

    /**
     * Set <p>List of skill IDs.</p>
     * @param SkillIds <p>List of skill IDs.</p>
     */
    public void setSkillIds(String SkillIds) {
        this.SkillIds = SkillIds;
    }

    /**
     * Get <p>Model ID.</p> 
     * @return ModelId <p>Model ID.</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>Model ID.</p>
     * @param ModelId <p>Model ID.</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>Scheduling type: 1=daily, 2=interval, 3=once.</p> 
     * @return ScheduleType <p>Scheduling type: 1=daily, 2=interval, 3=once.</p>
     */
    public Long getScheduleType() {
        return this.ScheduleType;
    }

    /**
     * Set <p>Scheduling type: 1=daily, 2=interval, 3=once.</p>
     * @param ScheduleType <p>Scheduling type: 1=daily, 2=interval, 3=once.</p>
     */
    public void setScheduleType(Long ScheduleType) {
        this.ScheduleType = ScheduleType;
    }

    /**
     * Get <p>Last modified by UIN.</p> 
     * @return UpdateUserUin <p>Last modified by UIN.</p>
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set <p>Last modified by UIN.</p>
     * @param UpdateUserUin <p>Last modified by UIN.</p>
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get <p>List of mcpIds (comma-separated).</p> 
     * @return MCPIds <p>List of mcpIds (comma-separated).</p>
     */
    public String getMCPIds() {
        return this.MCPIds;
    }

    /**
     * Set <p>List of mcpIds (comma-separated).</p>
     * @param MCPIds <p>List of mcpIds (comma-separated).</p>
     */
    public void setMCPIds(String MCPIds) {
        this.MCPIds = MCPIds;
    }

    public ScheduledTaskDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ScheduledTaskDetail(ScheduledTaskDetail source) {
        if (source.ScheduledTaskId != null) {
            this.ScheduledTaskId = new String(source.ScheduledTaskId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Prompt != null) {
            this.Prompt = new String(source.Prompt);
        }
        if (source.Schedule != null) {
            this.Schedule = new String(source.Schedule);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.SessionType != null) {
            this.SessionType = new Long(source.SessionType);
        }
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.SkillIds != null) {
            this.SkillIds = new String(source.SkillIds);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.ScheduleType != null) {
            this.ScheduleType = new Long(source.ScheduleType);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.MCPIds != null) {
            this.MCPIds = new String(source.MCPIds);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ScheduledTaskId", this.ScheduledTaskId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Prompt", this.Prompt);
        this.setParamSimple(map, prefix + "Schedule", this.Schedule);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "SessionType", this.SessionType);
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "SkillIds", this.SkillIds);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamSimple(map, prefix + "ScheduleType", this.ScheduleType);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "MCPIds", this.MCPIds);

    }
}

