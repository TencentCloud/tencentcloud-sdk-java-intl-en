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

public class ListQueryRunsRequest extends AbstractModel {

    /**
    * <p>SQL script ID. Required.</p>
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * <p>Workspace ID. Required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>End timestamp in milliseconds. Optional.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>Page number of the requested data. Default value: 1. The value must be greater than or equal to 1.</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Number of data entries displayed per page. Default value: 10. Minimum value: 10. Maximum value: 200.</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>List of run record IDs. Optional. If not specified, all records are returned.</p>
    */
    @SerializedName("RunIds")
    @Expose
    private String [] RunIds;

    /**
    * <p>Start timestamp in milliseconds. Optional. By default, the last 30 days are queried.</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>SQL script version ID. Used to obtain run records of a specified version. Optional.</p>
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
     * Get <p>SQL script ID. Required.</p> 
     * @return QueryId <p>SQL script ID. Required.</p>
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set <p>SQL script ID. Required.</p>
     * @param QueryId <p>SQL script ID. Required.</p>
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get <p>Workspace ID. Required.</p> 
     * @return WorkspaceId <p>Workspace ID. Required.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID. Required.</p>
     * @param WorkspaceId <p>Workspace ID. Required.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>End timestamp in milliseconds. Optional.</p> 
     * @return EndTime <p>End timestamp in milliseconds. Optional.</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>End timestamp in milliseconds. Optional.</p>
     * @param EndTime <p>End timestamp in milliseconds. Optional.</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Page number of the requested data. Default value: 1. The value must be greater than or equal to 1.</p> 
     * @return PageNumber <p>Page number of the requested data. Default value: 1. The value must be greater than or equal to 1.</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>Page number of the requested data. Default value: 1. The value must be greater than or equal to 1.</p>
     * @param PageNumber <p>Page number of the requested data. Default value: 1. The value must be greater than or equal to 1.</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>Number of data entries displayed per page. Default value: 10. Minimum value: 10. Maximum value: 200.</p> 
     * @return PageSize <p>Number of data entries displayed per page. Default value: 10. Minimum value: 10. Maximum value: 200.</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of data entries displayed per page. Default value: 10. Minimum value: 10. Maximum value: 200.</p>
     * @param PageSize <p>Number of data entries displayed per page. Default value: 10. Minimum value: 10. Maximum value: 200.</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>List of run record IDs. Optional. If not specified, all records are returned.</p> 
     * @return RunIds <p>List of run record IDs. Optional. If not specified, all records are returned.</p>
     */
    public String [] getRunIds() {
        return this.RunIds;
    }

    /**
     * Set <p>List of run record IDs. Optional. If not specified, all records are returned.</p>
     * @param RunIds <p>List of run record IDs. Optional. If not specified, all records are returned.</p>
     */
    public void setRunIds(String [] RunIds) {
        this.RunIds = RunIds;
    }

    /**
     * Get <p>Start timestamp in milliseconds. Optional. By default, the last 30 days are queried.</p> 
     * @return StartTime <p>Start timestamp in milliseconds. Optional. By default, the last 30 days are queried.</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Start timestamp in milliseconds. Optional. By default, the last 30 days are queried.</p>
     * @param StartTime <p>Start timestamp in milliseconds. Optional. By default, the last 30 days are queried.</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>SQL script version ID. Used to obtain run records of a specified version. Optional.</p> 
     * @return VersionId <p>SQL script version ID. Used to obtain run records of a specified version. Optional.</p>
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set <p>SQL script version ID. Used to obtain run records of a specified version. Optional.</p>
     * @param VersionId <p>SQL script version ID. Used to obtain run records of a specified version. Optional.</p>
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    public ListQueryRunsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListQueryRunsRequest(ListQueryRunsRequest source) {
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.RunIds != null) {
            this.RunIds = new String[source.RunIds.length];
            for (int i = 0; i < source.RunIds.length; i++) {
                this.RunIds[i] = new String(source.RunIds[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamArraySimple(map, prefix + "RunIds.", this.RunIds);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);

    }
}

