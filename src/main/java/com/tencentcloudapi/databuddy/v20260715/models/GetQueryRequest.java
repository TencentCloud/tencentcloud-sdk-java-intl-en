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

public class GetQueryRequest extends AbstractModel {

    /**
    * <p>Workspace ID. This parameter is required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Specifies whether to return the SQL script content. true: return; false: do not return. The default value is false.</p>
    */
    @SerializedName("IncludeContent")
    @Expose
    private Boolean IncludeContent;

    /**
    * <p>SQL script ID. Specify either this parameter or QueryPath.</p>
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * <p>SQL script path. Specify either this parameter or QueryId.</p>
    */
    @SerializedName("QueryPath")
    @Expose
    private String QueryPath;

    /**
    * <p>Version id. If this parameter is not specified, the current version is read.</p>
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
     * Get <p>Workspace ID. This parameter is required.</p> 
     * @return WorkspaceId <p>Workspace ID. This parameter is required.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID. This parameter is required.</p>
     * @param WorkspaceId <p>Workspace ID. This parameter is required.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Specifies whether to return the SQL script content. true: return; false: do not return. The default value is false.</p> 
     * @return IncludeContent <p>Specifies whether to return the SQL script content. true: return; false: do not return. The default value is false.</p>
     */
    public Boolean getIncludeContent() {
        return this.IncludeContent;
    }

    /**
     * Set <p>Specifies whether to return the SQL script content. true: return; false: do not return. The default value is false.</p>
     * @param IncludeContent <p>Specifies whether to return the SQL script content. true: return; false: do not return. The default value is false.</p>
     */
    public void setIncludeContent(Boolean IncludeContent) {
        this.IncludeContent = IncludeContent;
    }

    /**
     * Get <p>SQL script ID. Specify either this parameter or QueryPath.</p> 
     * @return QueryId <p>SQL script ID. Specify either this parameter or QueryPath.</p>
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set <p>SQL script ID. Specify either this parameter or QueryPath.</p>
     * @param QueryId <p>SQL script ID. Specify either this parameter or QueryPath.</p>
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get <p>SQL script path. Specify either this parameter or QueryId.</p> 
     * @return QueryPath <p>SQL script path. Specify either this parameter or QueryId.</p>
     */
    public String getQueryPath() {
        return this.QueryPath;
    }

    /**
     * Set <p>SQL script path. Specify either this parameter or QueryId.</p>
     * @param QueryPath <p>SQL script path. Specify either this parameter or QueryId.</p>
     */
    public void setQueryPath(String QueryPath) {
        this.QueryPath = QueryPath;
    }

    /**
     * Get <p>Version id. If this parameter is not specified, the current version is read.</p> 
     * @return VersionId <p>Version id. If this parameter is not specified, the current version is read.</p>
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set <p>Version id. If this parameter is not specified, the current version is read.</p>
     * @param VersionId <p>Version id. If this parameter is not specified, the current version is read.</p>
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    public GetQueryRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetQueryRequest(GetQueryRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.IncludeContent != null) {
            this.IncludeContent = new Boolean(source.IncludeContent);
        }
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.QueryPath != null) {
            this.QueryPath = new String(source.QueryPath);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "IncludeContent", this.IncludeContent);
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "QueryPath", this.QueryPath);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);

    }
}

