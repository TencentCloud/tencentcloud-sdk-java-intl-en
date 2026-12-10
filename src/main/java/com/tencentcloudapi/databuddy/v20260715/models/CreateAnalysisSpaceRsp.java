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

public class CreateAnalysisSpaceRsp extends AbstractModel {

    /**
    * Unique identifier of the created analysis space. Save this value for subsequent calls to GetAnalysisSpace, UpdateAnalysisSpace, DeleteAnalysisSpace, and resource binding APIs.
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>Data asset preparation status. Valid values: READY (synchronous execution) and PREPARING (background preparation).</p>
    */
    @SerializedName("PrepareStatus")
    @Expose
    private String PrepareStatus;

    /**
     * Get Unique identifier of the created analysis space. Save this value for subsequent calls to GetAnalysisSpace, UpdateAnalysisSpace, DeleteAnalysisSpace, and resource binding APIs. 
     * @return AnalysisSpaceId Unique identifier of the created analysis space. Save this value for subsequent calls to GetAnalysisSpace, UpdateAnalysisSpace, DeleteAnalysisSpace, and resource binding APIs.
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set Unique identifier of the created analysis space. Save this value for subsequent calls to GetAnalysisSpace, UpdateAnalysisSpace, DeleteAnalysisSpace, and resource binding APIs.
     * @param AnalysisSpaceId Unique identifier of the created analysis space. Save this value for subsequent calls to GetAnalysisSpace, UpdateAnalysisSpace, DeleteAnalysisSpace, and resource binding APIs.
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>Data asset preparation status. Valid values: READY (synchronous execution) and PREPARING (background preparation).</p> 
     * @return PrepareStatus <p>Data asset preparation status. Valid values: READY (synchronous execution) and PREPARING (background preparation).</p>
     */
    public String getPrepareStatus() {
        return this.PrepareStatus;
    }

    /**
     * Set <p>Data asset preparation status. Valid values: READY (synchronous execution) and PREPARING (background preparation).</p>
     * @param PrepareStatus <p>Data asset preparation status. Valid values: READY (synchronous execution) and PREPARING (background preparation).</p>
     */
    public void setPrepareStatus(String PrepareStatus) {
        this.PrepareStatus = PrepareStatus;
    }

    public CreateAnalysisSpaceRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAnalysisSpaceRsp(CreateAnalysisSpaceRsp source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.PrepareStatus != null) {
            this.PrepareStatus = new String(source.PrepareStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "PrepareStatus", this.PrepareStatus);

    }
}

