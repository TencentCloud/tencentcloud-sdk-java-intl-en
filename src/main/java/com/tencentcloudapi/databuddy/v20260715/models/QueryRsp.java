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

public class QueryRsp extends AbstractModel {

    /**
    * <p>Application ID.</p>
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * <p>Creation timestamp (in milliseconds).</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>UIN of the creator of the SQL script.</p>
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * <p>UIN of the owner of the SQL script.</p>
    */
    @SerializedName("InchargeUserUin")
    @Expose
    private String InchargeUserUin;

    /**
    * <p>Parent folder ID. This parameter is empty for the root directory.</p>
    */
    @SerializedName("ParentFolderId")
    @Expose
    private String ParentFolderId;

    /**
    * <p>Full path of the node, consisting of the names of all nodes, for example, /aaa/bbb/ccc.sql.</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>Permission information.</p>
    */
    @SerializedName("Permissions")
    @Expose
    private String Permissions;

    /**
    * <p>SQL script configuration.</p>
    */
    @SerializedName("QueryConfig")
    @Expose
    private QueryConfig QueryConfig;

    /**
    * <p>SQL script ID.</p>
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * <p>SQL script name.</p>
    */
    @SerializedName("QueryName")
    @Expose
    private String QueryName;

    /**
    * <p>Whether it has been published.</p>
    */
    @SerializedName("ReleaseStatus")
    @Expose
    private Boolean ReleaseStatus;

    /**
    * <p>Status: active or deleted.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>SQL script storage information.</p>
    */
    @SerializedName("Storage")
    @Expose
    private QueryStorage Storage;

    /**
    * <p>Update timestamp (in milliseconds).</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>UIN of the user who last operated the SQL script.</p>
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * <p>Workspace ID.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get <p>Application ID.</p> 
     * @return AppId <p>Application ID.</p>
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>Application ID.</p>
     * @param AppId <p>Application ID.</p>
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>Creation timestamp (in milliseconds).</p> 
     * @return CreateTime <p>Creation timestamp (in milliseconds).</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation timestamp (in milliseconds).</p>
     * @param CreateTime <p>Creation timestamp (in milliseconds).</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>UIN of the creator of the SQL script.</p> 
     * @return CreateUserUin <p>UIN of the creator of the SQL script.</p>
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set <p>UIN of the creator of the SQL script.</p>
     * @param CreateUserUin <p>UIN of the creator of the SQL script.</p>
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get <p>UIN of the owner of the SQL script.</p> 
     * @return InchargeUserUin <p>UIN of the owner of the SQL script.</p>
     */
    public String getInchargeUserUin() {
        return this.InchargeUserUin;
    }

    /**
     * Set <p>UIN of the owner of the SQL script.</p>
     * @param InchargeUserUin <p>UIN of the owner of the SQL script.</p>
     */
    public void setInchargeUserUin(String InchargeUserUin) {
        this.InchargeUserUin = InchargeUserUin;
    }

    /**
     * Get <p>Parent folder ID. This parameter is empty for the root directory.</p> 
     * @return ParentFolderId <p>Parent folder ID. This parameter is empty for the root directory.</p>
     */
    public String getParentFolderId() {
        return this.ParentFolderId;
    }

    /**
     * Set <p>Parent folder ID. This parameter is empty for the root directory.</p>
     * @param ParentFolderId <p>Parent folder ID. This parameter is empty for the root directory.</p>
     */
    public void setParentFolderId(String ParentFolderId) {
        this.ParentFolderId = ParentFolderId;
    }

    /**
     * Get <p>Full path of the node, consisting of the names of all nodes, for example, /aaa/bbb/ccc.sql.</p> 
     * @return Path <p>Full path of the node, consisting of the names of all nodes, for example, /aaa/bbb/ccc.sql.</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>Full path of the node, consisting of the names of all nodes, for example, /aaa/bbb/ccc.sql.</p>
     * @param Path <p>Full path of the node, consisting of the names of all nodes, for example, /aaa/bbb/ccc.sql.</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>Permission information.</p> 
     * @return Permissions <p>Permission information.</p>
     */
    public String getPermissions() {
        return this.Permissions;
    }

    /**
     * Set <p>Permission information.</p>
     * @param Permissions <p>Permission information.</p>
     */
    public void setPermissions(String Permissions) {
        this.Permissions = Permissions;
    }

    /**
     * Get <p>SQL script configuration.</p> 
     * @return QueryConfig <p>SQL script configuration.</p>
     */
    public QueryConfig getQueryConfig() {
        return this.QueryConfig;
    }

    /**
     * Set <p>SQL script configuration.</p>
     * @param QueryConfig <p>SQL script configuration.</p>
     */
    public void setQueryConfig(QueryConfig QueryConfig) {
        this.QueryConfig = QueryConfig;
    }

    /**
     * Get <p>SQL script ID.</p> 
     * @return QueryId <p>SQL script ID.</p>
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set <p>SQL script ID.</p>
     * @param QueryId <p>SQL script ID.</p>
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get <p>SQL script name.</p> 
     * @return QueryName <p>SQL script name.</p>
     */
    public String getQueryName() {
        return this.QueryName;
    }

    /**
     * Set <p>SQL script name.</p>
     * @param QueryName <p>SQL script name.</p>
     */
    public void setQueryName(String QueryName) {
        this.QueryName = QueryName;
    }

    /**
     * Get <p>Whether it has been published.</p> 
     * @return ReleaseStatus <p>Whether it has been published.</p>
     */
    public Boolean getReleaseStatus() {
        return this.ReleaseStatus;
    }

    /**
     * Set <p>Whether it has been published.</p>
     * @param ReleaseStatus <p>Whether it has been published.</p>
     */
    public void setReleaseStatus(Boolean ReleaseStatus) {
        this.ReleaseStatus = ReleaseStatus;
    }

    /**
     * Get <p>Status: active or deleted.</p> 
     * @return Status <p>Status: active or deleted.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status: active or deleted.</p>
     * @param Status <p>Status: active or deleted.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>SQL script storage information.</p> 
     * @return Storage <p>SQL script storage information.</p>
     */
    public QueryStorage getStorage() {
        return this.Storage;
    }

    /**
     * Set <p>SQL script storage information.</p>
     * @param Storage <p>SQL script storage information.</p>
     */
    public void setStorage(QueryStorage Storage) {
        this.Storage = Storage;
    }

    /**
     * Get <p>Update timestamp (in milliseconds).</p> 
     * @return UpdateTime <p>Update timestamp (in milliseconds).</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update timestamp (in milliseconds).</p>
     * @param UpdateTime <p>Update timestamp (in milliseconds).</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>UIN of the user who last operated the SQL script.</p> 
     * @return UpdateUserUin <p>UIN of the user who last operated the SQL script.</p>
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set <p>UIN of the user who last operated the SQL script.</p>
     * @param UpdateUserUin <p>UIN of the user who last operated the SQL script.</p>
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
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

    public QueryRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryRsp(QueryRsp source) {
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.InchargeUserUin != null) {
            this.InchargeUserUin = new String(source.InchargeUserUin);
        }
        if (source.ParentFolderId != null) {
            this.ParentFolderId = new String(source.ParentFolderId);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Permissions != null) {
            this.Permissions = new String(source.Permissions);
        }
        if (source.QueryConfig != null) {
            this.QueryConfig = new QueryConfig(source.QueryConfig);
        }
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.QueryName != null) {
            this.QueryName = new String(source.QueryName);
        }
        if (source.ReleaseStatus != null) {
            this.ReleaseStatus = new Boolean(source.ReleaseStatus);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Storage != null) {
            this.Storage = new QueryStorage(source.Storage);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "InchargeUserUin", this.InchargeUserUin);
        this.setParamSimple(map, prefix + "ParentFolderId", this.ParentFolderId);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Permissions", this.Permissions);
        this.setParamObj(map, prefix + "QueryConfig.", this.QueryConfig);
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "QueryName", this.QueryName);
        this.setParamSimple(map, prefix + "ReleaseStatus", this.ReleaseStatus);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamObj(map, prefix + "Storage.", this.Storage);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

