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

public class AIGWConsumerGroupAIQuotaAllocationResult extends AbstractModel {

    /**
    * <p>Total of the effective organization quotas of subordinate branches and the enabled quota configurations of all direct members of the current group. Neither custom nor synchronized organizations are filtered by IsPrimary. The total is accumulated based on the first-level effective budget boundary of each branch. If an intermediate node has no effective quota, the expansion continues downward. The same resource rule is counted only once. This does not include the rules of the current group itself and is not the actual usage.</p>
    */
    @SerializedName("AllocatedQuota")
    @Expose
    private Long AllocatedQuota;

    /**
    * <p>Recommended total configurable quota. For both custom and synchronized organizations, the nearest effective quota ancestor of the same type and period is searched along all parent paths. After deducting the effective allocations of other branches and direct members of each ancestor, the minimum recommended value among all paths is used. The original occupancy of the current subtree is excluded, and shared resources that can still be reached from other branches continue to be counted and deduplicated. This field is omitted when no effective ancestor quota exists on any parent path, indicating that there is no upper-level quota constraint. 0 indicates that the recommended space is exhausted. This is not the additional amount that can be allocated and is not used for save validation.</p>
    */
    @SerializedName("SuggestedQuotaLimit")
    @Expose
    private Long SuggestedQuotaLimit;

    /**
     * Get <p>Total of the effective organization quotas of subordinate branches and the enabled quota configurations of all direct members of the current group. Neither custom nor synchronized organizations are filtered by IsPrimary. The total is accumulated based on the first-level effective budget boundary of each branch. If an intermediate node has no effective quota, the expansion continues downward. The same resource rule is counted only once. This does not include the rules of the current group itself and is not the actual usage.</p> 
     * @return AllocatedQuota <p>Total of the effective organization quotas of subordinate branches and the enabled quota configurations of all direct members of the current group. Neither custom nor synchronized organizations are filtered by IsPrimary. The total is accumulated based on the first-level effective budget boundary of each branch. If an intermediate node has no effective quota, the expansion continues downward. The same resource rule is counted only once. This does not include the rules of the current group itself and is not the actual usage.</p>
     */
    public Long getAllocatedQuota() {
        return this.AllocatedQuota;
    }

    /**
     * Set <p>Total of the effective organization quotas of subordinate branches and the enabled quota configurations of all direct members of the current group. Neither custom nor synchronized organizations are filtered by IsPrimary. The total is accumulated based on the first-level effective budget boundary of each branch. If an intermediate node has no effective quota, the expansion continues downward. The same resource rule is counted only once. This does not include the rules of the current group itself and is not the actual usage.</p>
     * @param AllocatedQuota <p>Total of the effective organization quotas of subordinate branches and the enabled quota configurations of all direct members of the current group. Neither custom nor synchronized organizations are filtered by IsPrimary. The total is accumulated based on the first-level effective budget boundary of each branch. If an intermediate node has no effective quota, the expansion continues downward. The same resource rule is counted only once. This does not include the rules of the current group itself and is not the actual usage.</p>
     */
    public void setAllocatedQuota(Long AllocatedQuota) {
        this.AllocatedQuota = AllocatedQuota;
    }

    /**
     * Get <p>Recommended total configurable quota. For both custom and synchronized organizations, the nearest effective quota ancestor of the same type and period is searched along all parent paths. After deducting the effective allocations of other branches and direct members of each ancestor, the minimum recommended value among all paths is used. The original occupancy of the current subtree is excluded, and shared resources that can still be reached from other branches continue to be counted and deduplicated. This field is omitted when no effective ancestor quota exists on any parent path, indicating that there is no upper-level quota constraint. 0 indicates that the recommended space is exhausted. This is not the additional amount that can be allocated and is not used for save validation.</p> 
     * @return SuggestedQuotaLimit <p>Recommended total configurable quota. For both custom and synchronized organizations, the nearest effective quota ancestor of the same type and period is searched along all parent paths. After deducting the effective allocations of other branches and direct members of each ancestor, the minimum recommended value among all paths is used. The original occupancy of the current subtree is excluded, and shared resources that can still be reached from other branches continue to be counted and deduplicated. This field is omitted when no effective ancestor quota exists on any parent path, indicating that there is no upper-level quota constraint. 0 indicates that the recommended space is exhausted. This is not the additional amount that can be allocated and is not used for save validation.</p>
     */
    public Long getSuggestedQuotaLimit() {
        return this.SuggestedQuotaLimit;
    }

    /**
     * Set <p>Recommended total configurable quota. For both custom and synchronized organizations, the nearest effective quota ancestor of the same type and period is searched along all parent paths. After deducting the effective allocations of other branches and direct members of each ancestor, the minimum recommended value among all paths is used. The original occupancy of the current subtree is excluded, and shared resources that can still be reached from other branches continue to be counted and deduplicated. This field is omitted when no effective ancestor quota exists on any parent path, indicating that there is no upper-level quota constraint. 0 indicates that the recommended space is exhausted. This is not the additional amount that can be allocated and is not used for save validation.</p>
     * @param SuggestedQuotaLimit <p>Recommended total configurable quota. For both custom and synchronized organizations, the nearest effective quota ancestor of the same type and period is searched along all parent paths. After deducting the effective allocations of other branches and direct members of each ancestor, the minimum recommended value among all paths is used. The original occupancy of the current subtree is excluded, and shared resources that can still be reached from other branches continue to be counted and deduplicated. This field is omitted when no effective ancestor quota exists on any parent path, indicating that there is no upper-level quota constraint. 0 indicates that the recommended space is exhausted. This is not the additional amount that can be allocated and is not used for save validation.</p>
     */
    public void setSuggestedQuotaLimit(Long SuggestedQuotaLimit) {
        this.SuggestedQuotaLimit = SuggestedQuotaLimit;
    }

    public AIGWConsumerGroupAIQuotaAllocationResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWConsumerGroupAIQuotaAllocationResult(AIGWConsumerGroupAIQuotaAllocationResult source) {
        if (source.AllocatedQuota != null) {
            this.AllocatedQuota = new Long(source.AllocatedQuota);
        }
        if (source.SuggestedQuotaLimit != null) {
            this.SuggestedQuotaLimit = new Long(source.SuggestedQuotaLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AllocatedQuota", this.AllocatedQuota);
        this.setParamSimple(map, prefix + "SuggestedQuotaLimit", this.SuggestedQuotaLimit);

    }
}

