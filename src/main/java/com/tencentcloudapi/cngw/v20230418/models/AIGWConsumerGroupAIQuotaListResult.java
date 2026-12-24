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

public class AIGWConsumerGroupAIQuotaListResult extends AbstractModel {

    /**
    * <p>Total number of rules after filtering and before pagination.</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>Paginated quota details. An empty result is [].</p>
    */
    @SerializedName("DataList")
    @Expose
    private AIGWQuotaRelationListItem [] DataList;

    /**
    * <p>Alarm statistics after filtering by relationship scope, QuotaType, and PeriodUnit. This is not affected by AlarmLevels or pagination.</p>
    */
    @SerializedName("AlarmStatistics")
    @Expose
    private AIGWQuotaAlarmStatistics AlarmStatistics;

    /**
    * <p>Opaque digest of the current organization directory version. It is for diagnostic purposes only and is not a save parameter or concurrency lock.</p>
    */
    @SerializedName("OrganizationRevision")
    @Expose
    private String OrganizationRevision;

    /**
     * Get <p>Total number of rules after filtering and before pagination.</p> 
     * @return TotalCount <p>Total number of rules after filtering and before pagination.</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total number of rules after filtering and before pagination.</p>
     * @param TotalCount <p>Total number of rules after filtering and before pagination.</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>Paginated quota details. An empty result is [].</p> 
     * @return DataList <p>Paginated quota details. An empty result is [].</p>
     */
    public AIGWQuotaRelationListItem [] getDataList() {
        return this.DataList;
    }

    /**
     * Set <p>Paginated quota details. An empty result is [].</p>
     * @param DataList <p>Paginated quota details. An empty result is [].</p>
     */
    public void setDataList(AIGWQuotaRelationListItem [] DataList) {
        this.DataList = DataList;
    }

    /**
     * Get <p>Alarm statistics after filtering by relationship scope, QuotaType, and PeriodUnit. This is not affected by AlarmLevels or pagination.</p> 
     * @return AlarmStatistics <p>Alarm statistics after filtering by relationship scope, QuotaType, and PeriodUnit. This is not affected by AlarmLevels or pagination.</p>
     */
    public AIGWQuotaAlarmStatistics getAlarmStatistics() {
        return this.AlarmStatistics;
    }

    /**
     * Set <p>Alarm statistics after filtering by relationship scope, QuotaType, and PeriodUnit. This is not affected by AlarmLevels or pagination.</p>
     * @param AlarmStatistics <p>Alarm statistics after filtering by relationship scope, QuotaType, and PeriodUnit. This is not affected by AlarmLevels or pagination.</p>
     */
    public void setAlarmStatistics(AIGWQuotaAlarmStatistics AlarmStatistics) {
        this.AlarmStatistics = AlarmStatistics;
    }

    /**
     * Get <p>Opaque digest of the current organization directory version. It is for diagnostic purposes only and is not a save parameter or concurrency lock.</p> 
     * @return OrganizationRevision <p>Opaque digest of the current organization directory version. It is for diagnostic purposes only and is not a save parameter or concurrency lock.</p>
     */
    public String getOrganizationRevision() {
        return this.OrganizationRevision;
    }

    /**
     * Set <p>Opaque digest of the current organization directory version. It is for diagnostic purposes only and is not a save parameter or concurrency lock.</p>
     * @param OrganizationRevision <p>Opaque digest of the current organization directory version. It is for diagnostic purposes only and is not a save parameter or concurrency lock.</p>
     */
    public void setOrganizationRevision(String OrganizationRevision) {
        this.OrganizationRevision = OrganizationRevision;
    }

    public AIGWConsumerGroupAIQuotaListResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWConsumerGroupAIQuotaListResult(AIGWConsumerGroupAIQuotaListResult source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.DataList != null) {
            this.DataList = new AIGWQuotaRelationListItem[source.DataList.length];
            for (int i = 0; i < source.DataList.length; i++) {
                this.DataList[i] = new AIGWQuotaRelationListItem(source.DataList[i]);
            }
        }
        if (source.AlarmStatistics != null) {
            this.AlarmStatistics = new AIGWQuotaAlarmStatistics(source.AlarmStatistics);
        }
        if (source.OrganizationRevision != null) {
            this.OrganizationRevision = new String(source.OrganizationRevision);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "DataList.", this.DataList);
        this.setParamObj(map, prefix + "AlarmStatistics.", this.AlarmStatistics);
        this.setParamSimple(map, prefix + "OrganizationRevision", this.OrganizationRevision);

    }
}

