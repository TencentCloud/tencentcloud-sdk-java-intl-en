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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeleteAIGWCustomGuardrailPolicyResult extends AbstractModel {

    /**
    * <p>Whether plugin projection cleanup is completed and the policy is deleted. If false, the policy is retained for retry, and FailedResources should be checked.</p>
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * <p>Business resources that failed projection cleanup.</p>
    */
    @SerializedName("FailedResources")
    @Expose
    private CustomGuardrailSyncFailure [] FailedResources;

    /**
     * Get <p>Whether plugin projection cleanup is completed and the policy is deleted. If false, the policy is retained for retry, and FailedResources should be checked.</p> 
     * @return Success <p>Whether plugin projection cleanup is completed and the policy is deleted. If false, the policy is retained for retry, and FailedResources should be checked.</p>
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set <p>Whether plugin projection cleanup is completed and the policy is deleted. If false, the policy is retained for retry, and FailedResources should be checked.</p>
     * @param Success <p>Whether plugin projection cleanup is completed and the policy is deleted. If false, the policy is retained for retry, and FailedResources should be checked.</p>
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get <p>Business resources that failed projection cleanup.</p> 
     * @return FailedResources <p>Business resources that failed projection cleanup.</p>
     */
    public CustomGuardrailSyncFailure [] getFailedResources() {
        return this.FailedResources;
    }

    /**
     * Set <p>Business resources that failed projection cleanup.</p>
     * @param FailedResources <p>Business resources that failed projection cleanup.</p>
     */
    public void setFailedResources(CustomGuardrailSyncFailure [] FailedResources) {
        this.FailedResources = FailedResources;
    }

    public DeleteAIGWCustomGuardrailPolicyResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteAIGWCustomGuardrailPolicyResult(DeleteAIGWCustomGuardrailPolicyResult source) {
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.FailedResources != null) {
            this.FailedResources = new CustomGuardrailSyncFailure[source.FailedResources.length];
            for (int i = 0; i < source.FailedResources.length; i++) {
                this.FailedResources[i] = new CustomGuardrailSyncFailure(source.FailedResources[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamArrayObj(map, prefix + "FailedResources.", this.FailedResources);

    }
}

