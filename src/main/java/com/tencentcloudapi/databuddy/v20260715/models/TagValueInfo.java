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

public class TagValueInfo extends AbstractModel {

    /**
    * <p>Tag value ID. Required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags). It can be obtained from the TagValues[].TagValueId output parameter of the ListTags API, or after creating tag values through CreateTagValues. It is not required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is returned in query API outputs. If the ID does not exist or has been deleted, the API reports an error: TagValueNotExist.</p>
    */
    @SerializedName("TagValueId")
    @Expose
    private String TagValueId;

    /**
    * <p>Tag value content. Required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is not required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags) and is ignored by the server. It is returned in query API outputs.</p>
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * <p>Tag source. Valid values: 0=unspecified, 1=directly bound to user, 2=inherited from user group, 3=both. This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p>
    */
    @SerializedName("Source")
    @Expose
    private Long Source;

    /**
    * <p>List of user group names from which the tag is inherited (empty when Source=1, indicating the tag is directly bound to the user). This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p>
    */
    @SerializedName("GroupNames")
    @Expose
    private String [] GroupNames;

    /**
     * Get <p>Tag value ID. Required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags). It can be obtained from the TagValues[].TagValueId output parameter of the ListTags API, or after creating tag values through CreateTagValues. It is not required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is returned in query API outputs. If the ID does not exist or has been deleted, the API reports an error: TagValueNotExist.</p> 
     * @return TagValueId <p>Tag value ID. Required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags). It can be obtained from the TagValues[].TagValueId output parameter of the ListTags API, or after creating tag values through CreateTagValues. It is not required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is returned in query API outputs. If the ID does not exist or has been deleted, the API reports an error: TagValueNotExist.</p>
     */
    public String getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set <p>Tag value ID. Required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags). It can be obtained from the TagValues[].TagValueId output parameter of the ListTags API, or after creating tag values through CreateTagValues. It is not required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is returned in query API outputs. If the ID does not exist or has been deleted, the API reports an error: TagValueNotExist.</p>
     * @param TagValueId <p>Tag value ID. Required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags). It can be obtained from the TagValues[].TagValueId output parameter of the ListTags API, or after creating tag values through CreateTagValues. It is not required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is returned in query API outputs. If the ID does not exist or has been deleted, the API reports an error: TagValueNotExist.</p>
     */
    public void setTagValueId(String TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get <p>Tag value content. Required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is not required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags) and is ignored by the server. It is returned in query API outputs.</p> 
     * @return TagValue <p>Tag value content. Required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is not required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags) and is ignored by the server. It is returned in query API outputs.</p>
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set <p>Tag value content. Required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is not required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags) and is ignored by the server. It is returned in query API outputs.</p>
     * @param TagValue <p>Tag value content. Required in name-mode APIs (AttachWorkspaceUserTags / DetachWorkspaceUserTags). It is not required in ID-mode write APIs (UpdateWorkspaceUsersTags / UpdateWorkspaceGroupsTags) and is ignored by the server. It is returned in query API outputs.</p>
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get <p>Tag source. Valid values: 0=unspecified, 1=directly bound to user, 2=inherited from user group, 3=both. This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p> 
     * @return Source <p>Tag source. Valid values: 0=unspecified, 1=directly bound to user, 2=inherited from user group, 3=both. This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p>
     */
    public Long getSource() {
        return this.Source;
    }

    /**
     * Set <p>Tag source. Valid values: 0=unspecified, 1=directly bound to user, 2=inherited from user group, 3=both. This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p>
     * @param Source <p>Tag source. Valid values: 0=unspecified, 1=directly bound to user, 2=inherited from user group, 3=both. This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p>
     */
    public void setSource(Long Source) {
        this.Source = Source;
    }

    /**
     * Get <p>List of user group names from which the tag is inherited (empty when Source=1, indicating the tag is directly bound to the user). This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p> 
     * @return GroupNames <p>List of user group names from which the tag is inherited (empty when Source=1, indicating the tag is directly bound to the user). This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p>
     */
    public String [] getGroupNames() {
        return this.GroupNames;
    }

    /**
     * Set <p>List of user group names from which the tag is inherited (empty when Source=1, indicating the tag is directly bound to the user). This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p>
     * @param GroupNames <p>List of user group names from which the tag is inherited (empty when Source=1, indicating the tag is directly bound to the user). This parameter is returned only in query API outputs. It is not required in any write APIs and is ignored by the server.</p>
     */
    public void setGroupNames(String [] GroupNames) {
        this.GroupNames = GroupNames;
    }

    public TagValueInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagValueInfo(TagValueInfo source) {
        if (source.TagValueId != null) {
            this.TagValueId = new String(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.Source != null) {
            this.Source = new Long(source.Source);
        }
        if (source.GroupNames != null) {
            this.GroupNames = new String[source.GroupNames.length];
            for (int i = 0; i < source.GroupNames.length; i++) {
                this.GroupNames[i] = new String(source.GroupNames[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamArraySimple(map, prefix + "GroupNames.", this.GroupNames);

    }
}

