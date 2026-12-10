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

public class DeleteAnalysisSpaceRequest extends AbstractModel {

    /**
    * <p>Unique analysis space ID. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get <p>Unique analysis space ID. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p> 
     * @return AnalysisSpaceId <p>Unique analysis space ID. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>Unique analysis space ID. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p>
     * @param AnalysisSpaceId <p>Unique analysis space ID. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p> 
     * @return WorkspaceId <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p>
     * @param WorkspaceId <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public DeleteAnalysisSpaceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteAnalysisSpaceRequest(DeleteAnalysisSpaceRequest source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

