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

public class PublishQueryRequest extends AbstractModel {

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
    * <p>SQL script configuration. Optional.</p>
    */
    @SerializedName("QueryConfig")
    @Expose
    private QueryConfig QueryConfig;

    /**
    * <p>SQL script storage information (including script content). Optional.</p>
    */
    @SerializedName("Storage")
    @Expose
    private QueryStorage Storage;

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
     * Get <p>SQL script configuration. Optional.</p> 
     * @return QueryConfig <p>SQL script configuration. Optional.</p>
     */
    public QueryConfig getQueryConfig() {
        return this.QueryConfig;
    }

    /**
     * Set <p>SQL script configuration. Optional.</p>
     * @param QueryConfig <p>SQL script configuration. Optional.</p>
     */
    public void setQueryConfig(QueryConfig QueryConfig) {
        this.QueryConfig = QueryConfig;
    }

    /**
     * Get <p>SQL script storage information (including script content). Optional.</p> 
     * @return Storage <p>SQL script storage information (including script content). Optional.</p>
     */
    public QueryStorage getStorage() {
        return this.Storage;
    }

    /**
     * Set <p>SQL script storage information (including script content). Optional.</p>
     * @param Storage <p>SQL script storage information (including script content). Optional.</p>
     */
    public void setStorage(QueryStorage Storage) {
        this.Storage = Storage;
    }

    public PublishQueryRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PublishQueryRequest(PublishQueryRequest source) {
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.QueryConfig != null) {
            this.QueryConfig = new QueryConfig(source.QueryConfig);
        }
        if (source.Storage != null) {
            this.Storage = new QueryStorage(source.Storage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamObj(map, prefix + "QueryConfig.", this.QueryConfig);
        this.setParamObj(map, prefix + "Storage.", this.Storage);

    }
}

