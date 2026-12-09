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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeInstanceLogDetailRequest extends AbstractModel {

    /**
    * <p>Project ID</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Task ID.</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>Data time</p>
    */
    @SerializedName("CurRunDate")
    @Expose
    private String CurRunDate;

    /**
    * <p>Log level. Valid values: Info/Debug/Warn/Error/All</p>
    */
    @SerializedName("LogLevelType")
    @Expose
    private String LogLevelType;

    /**
    * <p>File type. Valid values: Log/Code</p>
    */
    @SerializedName("ExecutionFileType")
    @Expose
    private String ExecutionFileType;

    /**
    * <p>Execution id of the unified execution platform. Note: Either ExecutionJobId or "BrokerIp+OriginFileName" must be non-empty.</p>
    */
    @SerializedName("ExecutionJobId")
    @Expose
    private String ExecutionJobId;

    /**
    * <p>Server Ip. Note: Either "BrokerIp+OriginFileName" or ExecutionJobId must be non-empty.</p>
    */
    @SerializedName("BrokerIp")
    @Expose
    private String BrokerIp;

    /**
    * <p>File Name. Note: Either &quot;BrokerIp+OriginFileName&quot; or ExecutionJobId must be non-empty.</p>
    */
    @SerializedName("OriginFileName")
    @Expose
    private String OriginFileName;

    /**
    * <p>Start line</p>
    */
    @SerializedName("StartCount")
    @Expose
    private Long StartCount;

    /**
    * <p>Number of lines per query</p>
    */
    @SerializedName("LineCount")
    @Expose
    private Long LineCount;

    /**
    * <p>Extended log query information. It is required when querying logs by page through the unified execution platform API, and is null for the first page.</p>
    */
    @SerializedName("ExtInfo")
    @Expose
    private String ExtInfo;

    /**
    * Request source. Valid values: WEB (frontend) and CLIENT (client).
    */
    @SerializedName("RequestFromSource")
    @Expose
    private String RequestFromSource;

    /**
    * <p>Matches logs based on lifecycle basic data.Note: Required when Dynamic is true.</p>
    */
    @SerializedName("InstanceLifeDetailDtoList")
    @Expose
    private InstanceLifeDetailDto [] InstanceLifeDetailDtoList;

    /**
    * <p>Current lifecycle</p>
    */
    @SerializedName("CurrentLifeRound")
    @Expose
    private Long CurrentLifeRound;

    /**
    * <p>Total number of lifecycles</p>
    */
    @SerializedName("MaxLifeRound")
    @Expose
    private Long MaxLifeRound;

    /**
    * <p>Number of retries for the current lifecycle</p>
    */
    @SerializedName("Tries")
    @Expose
    private Long Tries;

    /**
    * <p>Dynamically load logs; When Dynamic is true, InstanceLifeDetailDtoList must be passed and cannot be empty.</p>
    */
    @SerializedName("Dynamic")
    @Expose
    private Boolean Dynamic;

    /**
     * Get <p>Project ID</p> 
     * @return ProjectId <p>Project ID</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>Project ID</p>
     * @param ProjectId <p>Project ID</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Task ID.</p> 
     * @return TaskId <p>Task ID.</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>Task ID.</p>
     * @param TaskId <p>Task ID.</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>Data time</p> 
     * @return CurRunDate <p>Data time</p>
     */
    public String getCurRunDate() {
        return this.CurRunDate;
    }

    /**
     * Set <p>Data time</p>
     * @param CurRunDate <p>Data time</p>
     */
    public void setCurRunDate(String CurRunDate) {
        this.CurRunDate = CurRunDate;
    }

    /**
     * Get <p>Log level. Valid values: Info/Debug/Warn/Error/All</p> 
     * @return LogLevelType <p>Log level. Valid values: Info/Debug/Warn/Error/All</p>
     */
    public String getLogLevelType() {
        return this.LogLevelType;
    }

    /**
     * Set <p>Log level. Valid values: Info/Debug/Warn/Error/All</p>
     * @param LogLevelType <p>Log level. Valid values: Info/Debug/Warn/Error/All</p>
     */
    public void setLogLevelType(String LogLevelType) {
        this.LogLevelType = LogLevelType;
    }

    /**
     * Get <p>File type. Valid values: Log/Code</p> 
     * @return ExecutionFileType <p>File type. Valid values: Log/Code</p>
     */
    public String getExecutionFileType() {
        return this.ExecutionFileType;
    }

    /**
     * Set <p>File type. Valid values: Log/Code</p>
     * @param ExecutionFileType <p>File type. Valid values: Log/Code</p>
     */
    public void setExecutionFileType(String ExecutionFileType) {
        this.ExecutionFileType = ExecutionFileType;
    }

    /**
     * Get <p>Execution id of the unified execution platform. Note: Either ExecutionJobId or "BrokerIp+OriginFileName" must be non-empty.</p> 
     * @return ExecutionJobId <p>Execution id of the unified execution platform. Note: Either ExecutionJobId or "BrokerIp+OriginFileName" must be non-empty.</p>
     */
    public String getExecutionJobId() {
        return this.ExecutionJobId;
    }

    /**
     * Set <p>Execution id of the unified execution platform. Note: Either ExecutionJobId or "BrokerIp+OriginFileName" must be non-empty.</p>
     * @param ExecutionJobId <p>Execution id of the unified execution platform. Note: Either ExecutionJobId or "BrokerIp+OriginFileName" must be non-empty.</p>
     */
    public void setExecutionJobId(String ExecutionJobId) {
        this.ExecutionJobId = ExecutionJobId;
    }

    /**
     * Get <p>Server Ip. Note: Either "BrokerIp+OriginFileName" or ExecutionJobId must be non-empty.</p> 
     * @return BrokerIp <p>Server Ip. Note: Either "BrokerIp+OriginFileName" or ExecutionJobId must be non-empty.</p>
     */
    public String getBrokerIp() {
        return this.BrokerIp;
    }

    /**
     * Set <p>Server Ip. Note: Either "BrokerIp+OriginFileName" or ExecutionJobId must be non-empty.</p>
     * @param BrokerIp <p>Server Ip. Note: Either "BrokerIp+OriginFileName" or ExecutionJobId must be non-empty.</p>
     */
    public void setBrokerIp(String BrokerIp) {
        this.BrokerIp = BrokerIp;
    }

    /**
     * Get <p>File Name. Note: Either &quot;BrokerIp+OriginFileName&quot; or ExecutionJobId must be non-empty.</p> 
     * @return OriginFileName <p>File Name. Note: Either &quot;BrokerIp+OriginFileName&quot; or ExecutionJobId must be non-empty.</p>
     */
    public String getOriginFileName() {
        return this.OriginFileName;
    }

    /**
     * Set <p>File Name. Note: Either &quot;BrokerIp+OriginFileName&quot; or ExecutionJobId must be non-empty.</p>
     * @param OriginFileName <p>File Name. Note: Either &quot;BrokerIp+OriginFileName&quot; or ExecutionJobId must be non-empty.</p>
     */
    public void setOriginFileName(String OriginFileName) {
        this.OriginFileName = OriginFileName;
    }

    /**
     * Get <p>Start line</p> 
     * @return StartCount <p>Start line</p>
     */
    public Long getStartCount() {
        return this.StartCount;
    }

    /**
     * Set <p>Start line</p>
     * @param StartCount <p>Start line</p>
     */
    public void setStartCount(Long StartCount) {
        this.StartCount = StartCount;
    }

    /**
     * Get <p>Number of lines per query</p> 
     * @return LineCount <p>Number of lines per query</p>
     */
    public Long getLineCount() {
        return this.LineCount;
    }

    /**
     * Set <p>Number of lines per query</p>
     * @param LineCount <p>Number of lines per query</p>
     */
    public void setLineCount(Long LineCount) {
        this.LineCount = LineCount;
    }

    /**
     * Get <p>Extended log query information. It is required when querying logs by page through the unified execution platform API, and is null for the first page.</p> 
     * @return ExtInfo <p>Extended log query information. It is required when querying logs by page through the unified execution platform API, and is null for the first page.</p>
     */
    public String getExtInfo() {
        return this.ExtInfo;
    }

    /**
     * Set <p>Extended log query information. It is required when querying logs by page through the unified execution platform API, and is null for the first page.</p>
     * @param ExtInfo <p>Extended log query information. It is required when querying logs by page through the unified execution platform API, and is null for the first page.</p>
     */
    public void setExtInfo(String ExtInfo) {
        this.ExtInfo = ExtInfo;
    }

    /**
     * Get Request source. Valid values: WEB (frontend) and CLIENT (client). 
     * @return RequestFromSource Request source. Valid values: WEB (frontend) and CLIENT (client).
     */
    public String getRequestFromSource() {
        return this.RequestFromSource;
    }

    /**
     * Set Request source. Valid values: WEB (frontend) and CLIENT (client).
     * @param RequestFromSource Request source. Valid values: WEB (frontend) and CLIENT (client).
     */
    public void setRequestFromSource(String RequestFromSource) {
        this.RequestFromSource = RequestFromSource;
    }

    /**
     * Get <p>Matches logs based on lifecycle basic data.Note: Required when Dynamic is true.</p> 
     * @return InstanceLifeDetailDtoList <p>Matches logs based on lifecycle basic data.Note: Required when Dynamic is true.</p>
     */
    public InstanceLifeDetailDto [] getInstanceLifeDetailDtoList() {
        return this.InstanceLifeDetailDtoList;
    }

    /**
     * Set <p>Matches logs based on lifecycle basic data.Note: Required when Dynamic is true.</p>
     * @param InstanceLifeDetailDtoList <p>Matches logs based on lifecycle basic data.Note: Required when Dynamic is true.</p>
     */
    public void setInstanceLifeDetailDtoList(InstanceLifeDetailDto [] InstanceLifeDetailDtoList) {
        this.InstanceLifeDetailDtoList = InstanceLifeDetailDtoList;
    }

    /**
     * Get <p>Current lifecycle</p> 
     * @return CurrentLifeRound <p>Current lifecycle</p>
     */
    public Long getCurrentLifeRound() {
        return this.CurrentLifeRound;
    }

    /**
     * Set <p>Current lifecycle</p>
     * @param CurrentLifeRound <p>Current lifecycle</p>
     */
    public void setCurrentLifeRound(Long CurrentLifeRound) {
        this.CurrentLifeRound = CurrentLifeRound;
    }

    /**
     * Get <p>Total number of lifecycles</p> 
     * @return MaxLifeRound <p>Total number of lifecycles</p>
     */
    public Long getMaxLifeRound() {
        return this.MaxLifeRound;
    }

    /**
     * Set <p>Total number of lifecycles</p>
     * @param MaxLifeRound <p>Total number of lifecycles</p>
     */
    public void setMaxLifeRound(Long MaxLifeRound) {
        this.MaxLifeRound = MaxLifeRound;
    }

    /**
     * Get <p>Number of retries for the current lifecycle</p> 
     * @return Tries <p>Number of retries for the current lifecycle</p>
     */
    public Long getTries() {
        return this.Tries;
    }

    /**
     * Set <p>Number of retries for the current lifecycle</p>
     * @param Tries <p>Number of retries for the current lifecycle</p>
     */
    public void setTries(Long Tries) {
        this.Tries = Tries;
    }

    /**
     * Get <p>Dynamically load logs; When Dynamic is true, InstanceLifeDetailDtoList must be passed and cannot be empty.</p> 
     * @return Dynamic <p>Dynamically load logs; When Dynamic is true, InstanceLifeDetailDtoList must be passed and cannot be empty.</p>
     */
    public Boolean getDynamic() {
        return this.Dynamic;
    }

    /**
     * Set <p>Dynamically load logs; When Dynamic is true, InstanceLifeDetailDtoList must be passed and cannot be empty.</p>
     * @param Dynamic <p>Dynamically load logs; When Dynamic is true, InstanceLifeDetailDtoList must be passed and cannot be empty.</p>
     */
    public void setDynamic(Boolean Dynamic) {
        this.Dynamic = Dynamic;
    }

    public DescribeInstanceLogDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeInstanceLogDetailRequest(DescribeInstanceLogDetailRequest source) {
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.CurRunDate != null) {
            this.CurRunDate = new String(source.CurRunDate);
        }
        if (source.LogLevelType != null) {
            this.LogLevelType = new String(source.LogLevelType);
        }
        if (source.ExecutionFileType != null) {
            this.ExecutionFileType = new String(source.ExecutionFileType);
        }
        if (source.ExecutionJobId != null) {
            this.ExecutionJobId = new String(source.ExecutionJobId);
        }
        if (source.BrokerIp != null) {
            this.BrokerIp = new String(source.BrokerIp);
        }
        if (source.OriginFileName != null) {
            this.OriginFileName = new String(source.OriginFileName);
        }
        if (source.StartCount != null) {
            this.StartCount = new Long(source.StartCount);
        }
        if (source.LineCount != null) {
            this.LineCount = new Long(source.LineCount);
        }
        if (source.ExtInfo != null) {
            this.ExtInfo = new String(source.ExtInfo);
        }
        if (source.RequestFromSource != null) {
            this.RequestFromSource = new String(source.RequestFromSource);
        }
        if (source.InstanceLifeDetailDtoList != null) {
            this.InstanceLifeDetailDtoList = new InstanceLifeDetailDto[source.InstanceLifeDetailDtoList.length];
            for (int i = 0; i < source.InstanceLifeDetailDtoList.length; i++) {
                this.InstanceLifeDetailDtoList[i] = new InstanceLifeDetailDto(source.InstanceLifeDetailDtoList[i]);
            }
        }
        if (source.CurrentLifeRound != null) {
            this.CurrentLifeRound = new Long(source.CurrentLifeRound);
        }
        if (source.MaxLifeRound != null) {
            this.MaxLifeRound = new Long(source.MaxLifeRound);
        }
        if (source.Tries != null) {
            this.Tries = new Long(source.Tries);
        }
        if (source.Dynamic != null) {
            this.Dynamic = new Boolean(source.Dynamic);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "CurRunDate", this.CurRunDate);
        this.setParamSimple(map, prefix + "LogLevelType", this.LogLevelType);
        this.setParamSimple(map, prefix + "ExecutionFileType", this.ExecutionFileType);
        this.setParamSimple(map, prefix + "ExecutionJobId", this.ExecutionJobId);
        this.setParamSimple(map, prefix + "BrokerIp", this.BrokerIp);
        this.setParamSimple(map, prefix + "OriginFileName", this.OriginFileName);
        this.setParamSimple(map, prefix + "StartCount", this.StartCount);
        this.setParamSimple(map, prefix + "LineCount", this.LineCount);
        this.setParamSimple(map, prefix + "ExtInfo", this.ExtInfo);
        this.setParamSimple(map, prefix + "RequestFromSource", this.RequestFromSource);
        this.setParamArrayObj(map, prefix + "InstanceLifeDetailDtoList.", this.InstanceLifeDetailDtoList);
        this.setParamSimple(map, prefix + "CurrentLifeRound", this.CurrentLifeRound);
        this.setParamSimple(map, prefix + "MaxLifeRound", this.MaxLifeRound);
        this.setParamSimple(map, prefix + "Tries", this.Tries);
        this.setParamSimple(map, prefix + "Dynamic", this.Dynamic);

    }
}

