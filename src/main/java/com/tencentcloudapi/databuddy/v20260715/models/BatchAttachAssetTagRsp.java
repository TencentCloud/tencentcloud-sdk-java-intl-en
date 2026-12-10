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

public class BatchAttachAssetTagRsp extends AbstractModel {

    /**
    * Number of assets successfully tagged
    */
    @SerializedName("SuccessCount")
    @Expose
    private Long SuccessCount;

    /**
    * Number of assets that failed to be tagged
    */
    @SerializedName("FailureCount")
    @Expose
    private Long FailureCount;

    /**
    * Detailed tagging result of each asset, corresponding to the order of the input parameter Items.
    */
    @SerializedName("Results")
    @Expose
    private AttachAssetTagResult [] Results;

    /**
     * Get Number of assets successfully tagged 
     * @return SuccessCount Number of assets successfully tagged
     */
    public Long getSuccessCount() {
        return this.SuccessCount;
    }

    /**
     * Set Number of assets successfully tagged
     * @param SuccessCount Number of assets successfully tagged
     */
    public void setSuccessCount(Long SuccessCount) {
        this.SuccessCount = SuccessCount;
    }

    /**
     * Get Number of assets that failed to be tagged 
     * @return FailureCount Number of assets that failed to be tagged
     */
    public Long getFailureCount() {
        return this.FailureCount;
    }

    /**
     * Set Number of assets that failed to be tagged
     * @param FailureCount Number of assets that failed to be tagged
     */
    public void setFailureCount(Long FailureCount) {
        this.FailureCount = FailureCount;
    }

    /**
     * Get Detailed tagging result of each asset, corresponding to the order of the input parameter Items. 
     * @return Results Detailed tagging result of each asset, corresponding to the order of the input parameter Items.
     */
    public AttachAssetTagResult [] getResults() {
        return this.Results;
    }

    /**
     * Set Detailed tagging result of each asset, corresponding to the order of the input parameter Items.
     * @param Results Detailed tagging result of each asset, corresponding to the order of the input parameter Items.
     */
    public void setResults(AttachAssetTagResult [] Results) {
        this.Results = Results;
    }

    public BatchAttachAssetTagRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BatchAttachAssetTagRsp(BatchAttachAssetTagRsp source) {
        if (source.SuccessCount != null) {
            this.SuccessCount = new Long(source.SuccessCount);
        }
        if (source.FailureCount != null) {
            this.FailureCount = new Long(source.FailureCount);
        }
        if (source.Results != null) {
            this.Results = new AttachAssetTagResult[source.Results.length];
            for (int i = 0; i < source.Results.length; i++) {
                this.Results[i] = new AttachAssetTagResult(source.Results[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SuccessCount", this.SuccessCount);
        this.setParamSimple(map, prefix + "FailureCount", this.FailureCount);
        this.setParamArrayObj(map, prefix + "Results.", this.Results);

    }
}

