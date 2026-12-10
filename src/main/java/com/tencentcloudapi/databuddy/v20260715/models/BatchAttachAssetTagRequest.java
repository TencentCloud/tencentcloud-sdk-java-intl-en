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

public class BatchAttachAssetTagRequest extends AbstractModel {

    /**
    * <p>Workspace ID (required).</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of batch tagging requests. Each item specifies an asset and its tag information.</p>
    */
    @SerializedName("Items")
    @Expose
    private AttachAssetTagItem [] Items;

    /**
     * Get <p>Workspace ID (required).</p> 
     * @return WorkspaceId <p>Workspace ID (required).</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID (required).</p>
     * @param WorkspaceId <p>Workspace ID (required).</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>List of batch tagging requests. Each item specifies an asset and its tag information.</p> 
     * @return Items <p>List of batch tagging requests. Each item specifies an asset and its tag information.</p>
     */
    public AttachAssetTagItem [] getItems() {
        return this.Items;
    }

    /**
     * Set <p>List of batch tagging requests. Each item specifies an asset and its tag information.</p>
     * @param Items <p>List of batch tagging requests. Each item specifies an asset and its tag information.</p>
     */
    public void setItems(AttachAssetTagItem [] Items) {
        this.Items = Items;
    }

    public BatchAttachAssetTagRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BatchAttachAssetTagRequest(BatchAttachAssetTagRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Items != null) {
            this.Items = new AttachAssetTagItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new AttachAssetTagItem(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

