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

public class GetTagsRequest extends AbstractModel {

    /**
    * <p>Workspace ID. Required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of query items. Required. Each item specifies the mapping between TagId and TagValueIds. Source: Items[].TagId and Items[].TagValues[].TagValueId returned by ListTags.</p>
    */
    @SerializedName("QueryItems")
    @Expose
    private TagValueQueryItem [] QueryItems;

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
     * Get <p>List of query items. Required. Each item specifies the mapping between TagId and TagValueIds. Source: Items[].TagId and Items[].TagValues[].TagValueId returned by ListTags.</p> 
     * @return QueryItems <p>List of query items. Required. Each item specifies the mapping between TagId and TagValueIds. Source: Items[].TagId and Items[].TagValues[].TagValueId returned by ListTags.</p>
     */
    public TagValueQueryItem [] getQueryItems() {
        return this.QueryItems;
    }

    /**
     * Set <p>List of query items. Required. Each item specifies the mapping between TagId and TagValueIds. Source: Items[].TagId and Items[].TagValues[].TagValueId returned by ListTags.</p>
     * @param QueryItems <p>List of query items. Required. Each item specifies the mapping between TagId and TagValueIds. Source: Items[].TagId and Items[].TagValues[].TagValueId returned by ListTags.</p>
     */
    public void setQueryItems(TagValueQueryItem [] QueryItems) {
        this.QueryItems = QueryItems;
    }

    public GetTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetTagsRequest(GetTagsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.QueryItems != null) {
            this.QueryItems = new TagValueQueryItem[source.QueryItems.length];
            for (int i = 0; i < source.QueryItems.length; i++) {
                this.QueryItems[i] = new TagValueQueryItem(source.QueryItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArrayObj(map, prefix + "QueryItems.", this.QueryItems);

    }
}

