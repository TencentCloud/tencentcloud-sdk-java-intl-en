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

public class UpdatePolicyAttaching extends AbstractModel {

    /**
    * Target policy ID. Non-empty = associate or replace; empty string = unbind. Source: Items[].PolicyId returned by ListDataMaskPolicies. A masking tag can be associated with only one masking policy at a time.
    */
    @SerializedName("PolicyId")
    @Expose
    private String PolicyId;

    /**
    * Workspace ID of the associated caller. Required in associate/replace scenarios, and "all" is not allowed. Optional in unbind scenarios.
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get Target policy ID. Non-empty = associate or replace; empty string = unbind. Source: Items[].PolicyId returned by ListDataMaskPolicies. A masking tag can be associated with only one masking policy at a time. 
     * @return PolicyId Target policy ID. Non-empty = associate or replace; empty string = unbind. Source: Items[].PolicyId returned by ListDataMaskPolicies. A masking tag can be associated with only one masking policy at a time.
     */
    public String getPolicyId() {
        return this.PolicyId;
    }

    /**
     * Set Target policy ID. Non-empty = associate or replace; empty string = unbind. Source: Items[].PolicyId returned by ListDataMaskPolicies. A masking tag can be associated with only one masking policy at a time.
     * @param PolicyId Target policy ID. Non-empty = associate or replace; empty string = unbind. Source: Items[].PolicyId returned by ListDataMaskPolicies. A masking tag can be associated with only one masking policy at a time.
     */
    public void setPolicyId(String PolicyId) {
        this.PolicyId = PolicyId;
    }

    /**
     * Get Workspace ID of the associated caller. Required in associate/replace scenarios, and "all" is not allowed. Optional in unbind scenarios. 
     * @return WorkspaceId Workspace ID of the associated caller. Required in associate/replace scenarios, and "all" is not allowed. Optional in unbind scenarios.
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set Workspace ID of the associated caller. Required in associate/replace scenarios, and "all" is not allowed. Optional in unbind scenarios.
     * @param WorkspaceId Workspace ID of the associated caller. Required in associate/replace scenarios, and "all" is not allowed. Optional in unbind scenarios.
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public UpdatePolicyAttaching() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdatePolicyAttaching(UpdatePolicyAttaching source) {
        if (source.PolicyId != null) {
            this.PolicyId = new String(source.PolicyId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

