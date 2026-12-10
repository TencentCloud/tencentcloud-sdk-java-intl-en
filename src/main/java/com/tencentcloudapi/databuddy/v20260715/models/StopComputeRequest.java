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

public class StopComputeRequest extends AbstractModel {

    /**
    * <p>Workspace ID.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Compute resource ID, which can be obtained through the ListComputes API (response field Items[].BasicInfo.ResourceId). This parameter replaces the deprecated ResourceId. During the transition period, at least one of ComputeResourceId and ResourceId must be passed. If both are passed, they must be consistent.</p>
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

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
     * Get <p>Compute resource ID, which can be obtained through the ListComputes API (response field Items[].BasicInfo.ResourceId). This parameter replaces the deprecated ResourceId. During the transition period, at least one of ComputeResourceId and ResourceId must be passed. If both are passed, they must be consistent.</p> 
     * @return ComputeResourceId <p>Compute resource ID, which can be obtained through the ListComputes API (response field Items[].BasicInfo.ResourceId). This parameter replaces the deprecated ResourceId. During the transition period, at least one of ComputeResourceId and ResourceId must be passed. If both are passed, they must be consistent.</p>
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>Compute resource ID, which can be obtained through the ListComputes API (response field Items[].BasicInfo.ResourceId). This parameter replaces the deprecated ResourceId. During the transition period, at least one of ComputeResourceId and ResourceId must be passed. If both are passed, they must be consistent.</p>
     * @param ComputeResourceId <p>Compute resource ID, which can be obtained through the ListComputes API (response field Items[].BasicInfo.ResourceId). This parameter replaces the deprecated ResourceId. During the transition period, at least one of ComputeResourceId and ResourceId must be passed. If both are passed, they must be consistent.</p>
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    public StopComputeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StopComputeRequest(StopComputeRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.ComputeResourceId != null) {
            this.ComputeResourceId = new String(source.ComputeResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);

    }
}

