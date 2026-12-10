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

public class CreateTagsRequest extends AbstractModel {

    /**
    * <p>Workspace ID (required)</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of tags to create (required)</p>
    */
    @SerializedName("Tags")
    @Expose
    private CreateTagInfo [] Tags;

    /**
    * <p>Request source (optional, internal identifier, not required for external calls)</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>Whether the tag is shared across tenants (optional, default: false). true = shared across workspaces; false = private to the current workspace</p>
    */
    @SerializedName("Shared")
    @Expose
    private Boolean Shared;

    /**
     * Get <p>Workspace ID (required)</p> 
     * @return WorkspaceId <p>Workspace ID (required)</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID (required)</p>
     * @param WorkspaceId <p>Workspace ID (required)</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>List of tags to create (required)</p> 
     * @return Tags <p>List of tags to create (required)</p>
     */
    public CreateTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>List of tags to create (required)</p>
     * @param Tags <p>List of tags to create (required)</p>
     */
    public void setTags(CreateTagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Request source (optional, internal identifier, not required for external calls)</p> 
     * @return Source <p>Request source (optional, internal identifier, not required for external calls)</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>Request source (optional, internal identifier, not required for external calls)</p>
     * @param Source <p>Request source (optional, internal identifier, not required for external calls)</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>Whether the tag is shared across tenants (optional, default: false). true = shared across workspaces; false = private to the current workspace</p> 
     * @return Shared <p>Whether the tag is shared across tenants (optional, default: false). true = shared across workspaces; false = private to the current workspace</p>
     */
    public Boolean getShared() {
        return this.Shared;
    }

    /**
     * Set <p>Whether the tag is shared across tenants (optional, default: false). true = shared across workspaces; false = private to the current workspace</p>
     * @param Shared <p>Whether the tag is shared across tenants (optional, default: false). true = shared across workspaces; false = private to the current workspace</p>
     */
    public void setShared(Boolean Shared) {
        this.Shared = Shared;
    }

    public CreateTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagsRequest(CreateTagsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Tags != null) {
            this.Tags = new CreateTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new CreateTagInfo(source.Tags[i]);
            }
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.Shared != null) {
            this.Shared = new Boolean(source.Shared);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "Shared", this.Shared);

    }
}

