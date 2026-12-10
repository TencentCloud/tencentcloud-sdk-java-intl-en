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

public class DeleteAnalysisSpaceRsp extends AbstractModel {

    /**
    * Unique ID of the deleted analysis space, consistent with the AnalysisSpaceId in the request.
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * Whether deletion was successful
    */
    @SerializedName("Status")
    @Expose
    private Boolean Status;

    /**
     * Get Unique ID of the deleted analysis space, consistent with the AnalysisSpaceId in the request. 
     * @return AnalysisSpaceId Unique ID of the deleted analysis space, consistent with the AnalysisSpaceId in the request.
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set Unique ID of the deleted analysis space, consistent with the AnalysisSpaceId in the request.
     * @param AnalysisSpaceId Unique ID of the deleted analysis space, consistent with the AnalysisSpaceId in the request.
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get Whether deletion was successful 
     * @return Status Whether deletion was successful
     */
    public Boolean getStatus() {
        return this.Status;
    }

    /**
     * Set Whether deletion was successful
     * @param Status Whether deletion was successful
     */
    public void setStatus(Boolean Status) {
        this.Status = Status;
    }

    public DeleteAnalysisSpaceRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteAnalysisSpaceRsp(DeleteAnalysisSpaceRsp source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.Status != null) {
            this.Status = new Boolean(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

