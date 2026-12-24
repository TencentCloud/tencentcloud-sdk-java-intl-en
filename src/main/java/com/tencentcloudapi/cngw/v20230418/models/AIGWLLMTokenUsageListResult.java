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

public class AIGWLLMTokenUsageListResult extends AbstractModel {

    /**
    * <p>List of Token usage details return results.</p>
    */
    @SerializedName("DataList")
    @Expose
    private AIGWLLMTokenUsageItem [] DataList;

    /**
    * <p>Total number of results.</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p>
    */
    @SerializedName("OrgAttributionIncomplete")
    @Expose
    private Boolean OrgAttributionIncomplete;

    /**
     * Get <p>List of Token usage details return results.</p> 
     * @return DataList <p>List of Token usage details return results.</p>
     */
    public AIGWLLMTokenUsageItem [] getDataList() {
        return this.DataList;
    }

    /**
     * Set <p>List of Token usage details return results.</p>
     * @param DataList <p>List of Token usage details return results.</p>
     */
    public void setDataList(AIGWLLMTokenUsageItem [] DataList) {
        this.DataList = DataList;
    }

    /**
     * Get <p>Total number of results.</p> 
     * @return TotalCount <p>Total number of results.</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total number of results.</p>
     * @param TotalCount <p>Total number of results.</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p> 
     * @return OrgAttributionIncomplete <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p>
     */
    public Boolean getOrgAttributionIncomplete() {
        return this.OrgAttributionIncomplete;
    }

    /**
     * Set <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p>
     * @param OrgAttributionIncomplete <p>Indicates whether the organization attribution is incomplete. Returned when the gateway version is 3.9.8 or later and the ConsumerGroup dimension or ConsumerGroupId/ConsumerGroupName filter is used. Omitted for other requests. true indicates that logs with unknown group attribution exist within the time and business filter range. The check is not affected by group filter conditions and is performed even when the result is empty. Group-scoped statistics include only attributable logs.</p>
     */
    public void setOrgAttributionIncomplete(Boolean OrgAttributionIncomplete) {
        this.OrgAttributionIncomplete = OrgAttributionIncomplete;
    }

    public AIGWLLMTokenUsageListResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMTokenUsageListResult(AIGWLLMTokenUsageListResult source) {
        if (source.DataList != null) {
            this.DataList = new AIGWLLMTokenUsageItem[source.DataList.length];
            for (int i = 0; i < source.DataList.length; i++) {
                this.DataList[i] = new AIGWLLMTokenUsageItem(source.DataList[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.OrgAttributionIncomplete != null) {
            this.OrgAttributionIncomplete = new Boolean(source.OrgAttributionIncomplete);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "DataList.", this.DataList);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "OrgAttributionIncomplete", this.OrgAttributionIncomplete);

    }
}

