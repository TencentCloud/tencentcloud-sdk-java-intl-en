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

public class CreateScheduledTaskRequest extends AbstractModel {

    /**
    * <p>Workspace ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Task name, up to 256 characters</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Task prompt</p>
    */
    @SerializedName("Prompt")
    @Expose
    private String Prompt;

    /**
    * <p>Six-field cron expression</p>
    */
    @SerializedName("Schedule")
    @Expose
    private String Schedule;

    /**
    * <p>Session type: 1=data analysis, 2=data engineering</p>
    */
    @SerializedName("SessionType")
    @Expose
    private Long SessionType;

    /**
    * <p>Scheduling type: 1=daily, 2=interval, 3=once</p>
    */
    @SerializedName("ScheduleType")
    @Expose
    private Long ScheduleType;

    /**
    * <p>Analysis space ID associated with the data analysis task</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>List of skill IDs</p>
    */
    @SerializedName("SkillIds")
    @Expose
    private String SkillIds;

    /**
    * <p>Model ID</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>List of MCP IDs (mcpconnectionid)</p>
    */
    @SerializedName("MCPIds")
    @Expose
    private String MCPIds;

    /**
    * <p>List of files newly uploaded this time, referenced in the Prompt through the placeholder [file:FileId/Name]; Written once to the task sandbox /root/uploads/{FileId}/{Name} upon creation, and not stored in the database.</p>
    */
    @SerializedName("Files")
    @Expose
    private ScheduledTaskFile [] Files;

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
     * Get <p>Task name, up to 256 characters</p> 
     * @return Name <p>Task name, up to 256 characters</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Task name, up to 256 characters</p>
     * @param Name <p>Task name, up to 256 characters</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Task prompt</p> 
     * @return Prompt <p>Task prompt</p>
     */
    public String getPrompt() {
        return this.Prompt;
    }

    /**
     * Set <p>Task prompt</p>
     * @param Prompt <p>Task prompt</p>
     */
    public void setPrompt(String Prompt) {
        this.Prompt = Prompt;
    }

    /**
     * Get <p>Six-field cron expression</p> 
     * @return Schedule <p>Six-field cron expression</p>
     */
    public String getSchedule() {
        return this.Schedule;
    }

    /**
     * Set <p>Six-field cron expression</p>
     * @param Schedule <p>Six-field cron expression</p>
     */
    public void setSchedule(String Schedule) {
        this.Schedule = Schedule;
    }

    /**
     * Get <p>Session type: 1=data analysis, 2=data engineering</p> 
     * @return SessionType <p>Session type: 1=data analysis, 2=data engineering</p>
     */
    public Long getSessionType() {
        return this.SessionType;
    }

    /**
     * Set <p>Session type: 1=data analysis, 2=data engineering</p>
     * @param SessionType <p>Session type: 1=data analysis, 2=data engineering</p>
     */
    public void setSessionType(Long SessionType) {
        this.SessionType = SessionType;
    }

    /**
     * Get <p>Scheduling type: 1=daily, 2=interval, 3=once</p> 
     * @return ScheduleType <p>Scheduling type: 1=daily, 2=interval, 3=once</p>
     */
    public Long getScheduleType() {
        return this.ScheduleType;
    }

    /**
     * Set <p>Scheduling type: 1=daily, 2=interval, 3=once</p>
     * @param ScheduleType <p>Scheduling type: 1=daily, 2=interval, 3=once</p>
     */
    public void setScheduleType(Long ScheduleType) {
        this.ScheduleType = ScheduleType;
    }

    /**
     * Get <p>Analysis space ID associated with the data analysis task</p> 
     * @return AnalysisSpaceId <p>Analysis space ID associated with the data analysis task</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>Analysis space ID associated with the data analysis task</p>
     * @param AnalysisSpaceId <p>Analysis space ID associated with the data analysis task</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>List of skill IDs</p> 
     * @return SkillIds <p>List of skill IDs</p>
     */
    public String getSkillIds() {
        return this.SkillIds;
    }

    /**
     * Set <p>List of skill IDs</p>
     * @param SkillIds <p>List of skill IDs</p>
     */
    public void setSkillIds(String SkillIds) {
        this.SkillIds = SkillIds;
    }

    /**
     * Get <p>Model ID</p> 
     * @return ModelId <p>Model ID</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>Model ID</p>
     * @param ModelId <p>Model ID</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p> 
     * @return StartTime <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p>
     * @param StartTime <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p> 
     * @return EndTime <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p>
     * @param EndTime <p>Millisecond timestamp string of local midnight in the Shanghai time zone; 0 means not passed</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>List of MCP IDs (mcpconnectionid)</p> 
     * @return MCPIds <p>List of MCP IDs (mcpconnectionid)</p>
     */
    public String getMCPIds() {
        return this.MCPIds;
    }

    /**
     * Set <p>List of MCP IDs (mcpconnectionid)</p>
     * @param MCPIds <p>List of MCP IDs (mcpconnectionid)</p>
     */
    public void setMCPIds(String MCPIds) {
        this.MCPIds = MCPIds;
    }

    /**
     * Get <p>List of files newly uploaded this time, referenced in the Prompt through the placeholder [file:FileId/Name]; Written once to the task sandbox /root/uploads/{FileId}/{Name} upon creation, and not stored in the database.</p> 
     * @return Files <p>List of files newly uploaded this time, referenced in the Prompt through the placeholder [file:FileId/Name]; Written once to the task sandbox /root/uploads/{FileId}/{Name} upon creation, and not stored in the database.</p>
     */
    public ScheduledTaskFile [] getFiles() {
        return this.Files;
    }

    /**
     * Set <p>List of files newly uploaded this time, referenced in the Prompt through the placeholder [file:FileId/Name]; Written once to the task sandbox /root/uploads/{FileId}/{Name} upon creation, and not stored in the database.</p>
     * @param Files <p>List of files newly uploaded this time, referenced in the Prompt through the placeholder [file:FileId/Name]; Written once to the task sandbox /root/uploads/{FileId}/{Name} upon creation, and not stored in the database.</p>
     */
    public void setFiles(ScheduledTaskFile [] Files) {
        this.Files = Files;
    }

    public CreateScheduledTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateScheduledTaskRequest(CreateScheduledTaskRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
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
        if (source.SessionType != null) {
            this.SessionType = new Long(source.SessionType);
        }
        if (source.ScheduleType != null) {
            this.ScheduleType = new Long(source.ScheduleType);
        }
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.SkillIds != null) {
            this.SkillIds = new String(source.SkillIds);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.MCPIds != null) {
            this.MCPIds = new String(source.MCPIds);
        }
        if (source.Files != null) {
            this.Files = new ScheduledTaskFile[source.Files.length];
            for (int i = 0; i < source.Files.length; i++) {
                this.Files[i] = new ScheduledTaskFile(source.Files[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Prompt", this.Prompt);
        this.setParamSimple(map, prefix + "Schedule", this.Schedule);
        this.setParamSimple(map, prefix + "SessionType", this.SessionType);
        this.setParamSimple(map, prefix + "ScheduleType", this.ScheduleType);
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "SkillIds", this.SkillIds);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "MCPIds", this.MCPIds);
        this.setParamArrayObj(map, prefix + "Files.", this.Files);

    }
}

