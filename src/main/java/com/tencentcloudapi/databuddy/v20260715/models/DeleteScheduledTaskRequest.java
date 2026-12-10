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

public class DeleteScheduledTaskRequest extends AbstractModel {

    /**
    * <p>Workspace ID.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Unique scheduled task ID, which is obtained from the Task.ScheduledTaskId returned by the creation API.</p>
    */
    @SerializedName("ScheduledTaskId")
    @Expose
    private String ScheduledTaskId;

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
     * Get <p>Unique scheduled task ID, which is obtained from the Task.ScheduledTaskId returned by the creation API.</p> 
     * @return ScheduledTaskId <p>Unique scheduled task ID, which is obtained from the Task.ScheduledTaskId returned by the creation API.</p>
     */
    public String getScheduledTaskId() {
        return this.ScheduledTaskId;
    }

    /**
     * Set <p>Unique scheduled task ID, which is obtained from the Task.ScheduledTaskId returned by the creation API.</p>
     * @param ScheduledTaskId <p>Unique scheduled task ID, which is obtained from the Task.ScheduledTaskId returned by the creation API.</p>
     */
    public void setScheduledTaskId(String ScheduledTaskId) {
        this.ScheduledTaskId = ScheduledTaskId;
    }

    public DeleteScheduledTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteScheduledTaskRequest(DeleteScheduledTaskRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.ScheduledTaskId != null) {
            this.ScheduledTaskId = new String(source.ScheduledTaskId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "ScheduledTaskId", this.ScheduledTaskId);

    }
}

