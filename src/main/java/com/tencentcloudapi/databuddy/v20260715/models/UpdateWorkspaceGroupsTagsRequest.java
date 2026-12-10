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

public class UpdateWorkspaceGroupsTagsRequest extends AbstractModel {

    /**
    * <p>Required. List of user group IDs, with a maximum of 100 per request. You can obtain the IDs through the ListWorkspaceGroups API.</p>
    */
    @SerializedName("GroupIds")
    @Expose
    private String [] GroupIds;

    /**
    * <p>Required. Workspace ID.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Tag list. Overwrites the tags of the user group. If this parameter is specified, tags are overwritten. If it is not specified or is empty, all tags are cleared.</p>
    */
    @SerializedName("Tags")
    @Expose
    private UserTagInfo [] Tags;

    /**
     * Get <p>Required. List of user group IDs, with a maximum of 100 per request. You can obtain the IDs through the ListWorkspaceGroups API.</p> 
     * @return GroupIds <p>Required. List of user group IDs, with a maximum of 100 per request. You can obtain the IDs through the ListWorkspaceGroups API.</p>
     */
    public String [] getGroupIds() {
        return this.GroupIds;
    }

    /**
     * Set <p>Required. List of user group IDs, with a maximum of 100 per request. You can obtain the IDs through the ListWorkspaceGroups API.</p>
     * @param GroupIds <p>Required. List of user group IDs, with a maximum of 100 per request. You can obtain the IDs through the ListWorkspaceGroups API.</p>
     */
    public void setGroupIds(String [] GroupIds) {
        this.GroupIds = GroupIds;
    }

    /**
     * Get <p>Required. Workspace ID.</p> 
     * @return WorkspaceId <p>Required. Workspace ID.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Required. Workspace ID.</p>
     * @param WorkspaceId <p>Required. Workspace ID.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Tag list. Overwrites the tags of the user group. If this parameter is specified, tags are overwritten. If it is not specified or is empty, all tags are cleared.</p> 
     * @return Tags <p>Tag list. Overwrites the tags of the user group. If this parameter is specified, tags are overwritten. If it is not specified or is empty, all tags are cleared.</p>
     */
    public UserTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Tag list. Overwrites the tags of the user group. If this parameter is specified, tags are overwritten. If it is not specified or is empty, all tags are cleared.</p>
     * @param Tags <p>Tag list. Overwrites the tags of the user group. If this parameter is specified, tags are overwritten. If it is not specified or is empty, all tags are cleared.</p>
     */
    public void setTags(UserTagInfo [] Tags) {
        this.Tags = Tags;
    }

    public UpdateWorkspaceGroupsTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateWorkspaceGroupsTagsRequest(UpdateWorkspaceGroupsTagsRequest source) {
        if (source.GroupIds != null) {
            this.GroupIds = new String[source.GroupIds.length];
            for (int i = 0; i < source.GroupIds.length; i++) {
                this.GroupIds[i] = new String(source.GroupIds[i]);
            }
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Tags != null) {
            this.Tags = new UserTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new UserTagInfo(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "GroupIds.", this.GroupIds);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

