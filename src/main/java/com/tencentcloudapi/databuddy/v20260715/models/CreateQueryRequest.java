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

public class CreateQueryRequest extends AbstractModel {

    /**
    * <p>SQL script name, required</p>
    */
    @SerializedName("QueryName")
    @Expose
    private String QueryName;

    /**
    * <p>Workspace ID, required</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Parent folder ID. It is an empty string for the root directory.</p>
    */
    @SerializedName("ParentFolderId")
    @Expose
    private String ParentFolderId;

    /**
     * Get <p>SQL script name, required</p> 
     * @return QueryName <p>SQL script name, required</p>
     */
    public String getQueryName() {
        return this.QueryName;
    }

    /**
     * Set <p>SQL script name, required</p>
     * @param QueryName <p>SQL script name, required</p>
     */
    public void setQueryName(String QueryName) {
        this.QueryName = QueryName;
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

    /**
     * Get <p>Parent folder ID. It is an empty string for the root directory.</p> 
     * @return ParentFolderId <p>Parent folder ID. It is an empty string for the root directory.</p>
     */
    public String getParentFolderId() {
        return this.ParentFolderId;
    }

    /**
     * Set <p>Parent folder ID. It is an empty string for the root directory.</p>
     * @param ParentFolderId <p>Parent folder ID. It is an empty string for the root directory.</p>
     */
    public void setParentFolderId(String ParentFolderId) {
        this.ParentFolderId = ParentFolderId;
    }

    public CreateQueryRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateQueryRequest(CreateQueryRequest source) {
        if (source.QueryName != null) {
            this.QueryName = new String(source.QueryName);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.ParentFolderId != null) {
            this.ParentFolderId = new String(source.ParentFolderId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QueryName", this.QueryName);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "ParentFolderId", this.ParentFolderId);

    }
}

