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

public class UpdateTagsRequest extends AbstractModel {

    /**
    * <p>Workspace ID (required)</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of tags to modify (required)</p>
    */
    @SerializedName("Tags")
    @Expose
    private UpdateTagInfo [] Tags;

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
     * Get <p>List of tags to modify (required)</p> 
     * @return Tags <p>List of tags to modify (required)</p>
     */
    public UpdateTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>List of tags to modify (required)</p>
     * @param Tags <p>List of tags to modify (required)</p>
     */
    public void setTags(UpdateTagInfo [] Tags) {
        this.Tags = Tags;
    }

    public UpdateTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateTagsRequest(UpdateTagsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Tags != null) {
            this.Tags = new UpdateTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new UpdateTagInfo(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

