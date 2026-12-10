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

public class UpdateWorkspaceUsersTagsRequest extends AbstractModel {

    /**
    * <p>Required. List of user UINs. A maximum of 100 UINs can be specified at a time.</p>
    */
    @SerializedName("UserUins")
    @Expose
    private String [] UserUins;

    /**
    * <p>Required. Workspace ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Set of tags to update (tag dimensions and tag values are specified by ID). Overwrite semantics: After being passed in, it overwrites all directly bound tags of the target user. If not passed in or an empty array is passed in, all directly bound tags of the target user are cleared. In each element, TagId is required, and Values[].TagValueId is required. The passed-in TagValue, Source, and GroupNames are not read by the server and do not need to be passed in. Tag dimensions and tag values can be created through CreateTags / CreateTagValues first, and then their IDs can be obtained through ListTags (TagId is from Items[].TagId, and TagValueId is from Items[].TagValues[].TagValueId).</p>
    */
    @SerializedName("Tags")
    @Expose
    private UserTagInfo [] Tags;

    /**
     * Get <p>Required. List of user UINs. A maximum of 100 UINs can be specified at a time.</p> 
     * @return UserUins <p>Required. List of user UINs. A maximum of 100 UINs can be specified at a time.</p>
     */
    public String [] getUserUins() {
        return this.UserUins;
    }

    /**
     * Set <p>Required. List of user UINs. A maximum of 100 UINs can be specified at a time.</p>
     * @param UserUins <p>Required. List of user UINs. A maximum of 100 UINs can be specified at a time.</p>
     */
    public void setUserUins(String [] UserUins) {
        this.UserUins = UserUins;
    }

    /**
     * Get <p>Required. Workspace ID</p> 
     * @return WorkspaceId <p>Required. Workspace ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Required. Workspace ID</p>
     * @param WorkspaceId <p>Required. Workspace ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Set of tags to update (tag dimensions and tag values are specified by ID). Overwrite semantics: After being passed in, it overwrites all directly bound tags of the target user. If not passed in or an empty array is passed in, all directly bound tags of the target user are cleared. In each element, TagId is required, and Values[].TagValueId is required. The passed-in TagValue, Source, and GroupNames are not read by the server and do not need to be passed in. Tag dimensions and tag values can be created through CreateTags / CreateTagValues first, and then their IDs can be obtained through ListTags (TagId is from Items[].TagId, and TagValueId is from Items[].TagValues[].TagValueId).</p> 
     * @return Tags <p>Set of tags to update (tag dimensions and tag values are specified by ID). Overwrite semantics: After being passed in, it overwrites all directly bound tags of the target user. If not passed in or an empty array is passed in, all directly bound tags of the target user are cleared. In each element, TagId is required, and Values[].TagValueId is required. The passed-in TagValue, Source, and GroupNames are not read by the server and do not need to be passed in. Tag dimensions and tag values can be created through CreateTags / CreateTagValues first, and then their IDs can be obtained through ListTags (TagId is from Items[].TagId, and TagValueId is from Items[].TagValues[].TagValueId).</p>
     */
    public UserTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Set of tags to update (tag dimensions and tag values are specified by ID). Overwrite semantics: After being passed in, it overwrites all directly bound tags of the target user. If not passed in or an empty array is passed in, all directly bound tags of the target user are cleared. In each element, TagId is required, and Values[].TagValueId is required. The passed-in TagValue, Source, and GroupNames are not read by the server and do not need to be passed in. Tag dimensions and tag values can be created through CreateTags / CreateTagValues first, and then their IDs can be obtained through ListTags (TagId is from Items[].TagId, and TagValueId is from Items[].TagValues[].TagValueId).</p>
     * @param Tags <p>Set of tags to update (tag dimensions and tag values are specified by ID). Overwrite semantics: After being passed in, it overwrites all directly bound tags of the target user. If not passed in or an empty array is passed in, all directly bound tags of the target user are cleared. In each element, TagId is required, and Values[].TagValueId is required. The passed-in TagValue, Source, and GroupNames are not read by the server and do not need to be passed in. Tag dimensions and tag values can be created through CreateTags / CreateTagValues first, and then their IDs can be obtained through ListTags (TagId is from Items[].TagId, and TagValueId is from Items[].TagValues[].TagValueId).</p>
     */
    public void setTags(UserTagInfo [] Tags) {
        this.Tags = Tags;
    }

    public UpdateWorkspaceUsersTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateWorkspaceUsersTagsRequest(UpdateWorkspaceUsersTagsRequest source) {
        if (source.UserUins != null) {
            this.UserUins = new String[source.UserUins.length];
            for (int i = 0; i < source.UserUins.length; i++) {
                this.UserUins[i] = new String(source.UserUins[i]);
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
        this.setParamArraySimple(map, prefix + "UserUins.", this.UserUins);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

