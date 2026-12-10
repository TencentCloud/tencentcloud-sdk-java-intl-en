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

public class GetQueryRunRequest extends AbstractModel {

    /**
    * <p>Subquery execution ID (corresponding to the underlying JobExecutionId), required</p>
    */
    @SerializedName("ExecutionId")
    @Expose
    private String ExecutionId;

    /**
    * <p>Run record ID (corresponding to the underlying JobId), required</p>
    */
    @SerializedName("RunId")
    @Expose
    private String RunId;

    /**
    * <p>Workspace ID, required</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get <p>Subquery execution ID (corresponding to the underlying JobExecutionId), required</p> 
     * @return ExecutionId <p>Subquery execution ID (corresponding to the underlying JobExecutionId), required</p>
     */
    public String getExecutionId() {
        return this.ExecutionId;
    }

    /**
     * Set <p>Subquery execution ID (corresponding to the underlying JobExecutionId), required</p>
     * @param ExecutionId <p>Subquery execution ID (corresponding to the underlying JobExecutionId), required</p>
     */
    public void setExecutionId(String ExecutionId) {
        this.ExecutionId = ExecutionId;
    }

    /**
     * Get <p>Run record ID (corresponding to the underlying JobId), required</p> 
     * @return RunId <p>Run record ID (corresponding to the underlying JobId), required</p>
     */
    public String getRunId() {
        return this.RunId;
    }

    /**
     * Set <p>Run record ID (corresponding to the underlying JobId), required</p>
     * @param RunId <p>Run record ID (corresponding to the underlying JobId), required</p>
     */
    public void setRunId(String RunId) {
        this.RunId = RunId;
    }

    /**
     * Get <p>Workspace ID, required</p> 
     * @return WorkspaceId <p>Workspace ID, required</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID, required</p>
     * @param WorkspaceId <p>Workspace ID, required</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public GetQueryRunRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetQueryRunRequest(GetQueryRunRequest source) {
        if (source.ExecutionId != null) {
            this.ExecutionId = new String(source.ExecutionId);
        }
        if (source.RunId != null) {
            this.RunId = new String(source.RunId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ExecutionId", this.ExecutionId);
        this.setParamSimple(map, prefix + "RunId", this.RunId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

