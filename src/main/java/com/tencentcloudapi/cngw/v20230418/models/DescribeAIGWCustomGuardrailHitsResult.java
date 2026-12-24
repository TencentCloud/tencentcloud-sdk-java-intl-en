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

public class DescribeAIGWCustomGuardrailHitsResult extends AbstractModel {

    /**
    * <p>Total number of audit logs that match the time range and filter conditions, counted before pagination. It is no longer limited to a maximum of 1,000 entries. Abnormal log entries may fail to be parsed as Hits.</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>Audit records on the current page, in reverse chronological order. Multiple submissions of the same business request generate multiple records, so the number of records cannot be directly treated as the number of business requests.</p>
    */
    @SerializedName("Hits")
    @Expose
    private CustomGuardrailHit [] Hits;

    /**
    * <p>Compatibility field. The current paginated query returns false. Use Offset, Limit, and TotalCount for pagination. The limit of 1,000 entries applies only to export APIs.</p>
    */
    @SerializedName("Truncated")
    @Expose
    private Boolean Truncated;

    /**
     * Get <p>Total number of audit logs that match the time range and filter conditions, counted before pagination. It is no longer limited to a maximum of 1,000 entries. Abnormal log entries may fail to be parsed as Hits.</p> 
     * @return TotalCount <p>Total number of audit logs that match the time range and filter conditions, counted before pagination. It is no longer limited to a maximum of 1,000 entries. Abnormal log entries may fail to be parsed as Hits.</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total number of audit logs that match the time range and filter conditions, counted before pagination. It is no longer limited to a maximum of 1,000 entries. Abnormal log entries may fail to be parsed as Hits.</p>
     * @param TotalCount <p>Total number of audit logs that match the time range and filter conditions, counted before pagination. It is no longer limited to a maximum of 1,000 entries. Abnormal log entries may fail to be parsed as Hits.</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>Audit records on the current page, in reverse chronological order. Multiple submissions of the same business request generate multiple records, so the number of records cannot be directly treated as the number of business requests.</p> 
     * @return Hits <p>Audit records on the current page, in reverse chronological order. Multiple submissions of the same business request generate multiple records, so the number of records cannot be directly treated as the number of business requests.</p>
     */
    public CustomGuardrailHit [] getHits() {
        return this.Hits;
    }

    /**
     * Set <p>Audit records on the current page, in reverse chronological order. Multiple submissions of the same business request generate multiple records, so the number of records cannot be directly treated as the number of business requests.</p>
     * @param Hits <p>Audit records on the current page, in reverse chronological order. Multiple submissions of the same business request generate multiple records, so the number of records cannot be directly treated as the number of business requests.</p>
     */
    public void setHits(CustomGuardrailHit [] Hits) {
        this.Hits = Hits;
    }

    /**
     * Get <p>Compatibility field. The current paginated query returns false. Use Offset, Limit, and TotalCount for pagination. The limit of 1,000 entries applies only to export APIs.</p> 
     * @return Truncated <p>Compatibility field. The current paginated query returns false. Use Offset, Limit, and TotalCount for pagination. The limit of 1,000 entries applies only to export APIs.</p>
     */
    public Boolean getTruncated() {
        return this.Truncated;
    }

    /**
     * Set <p>Compatibility field. The current paginated query returns false. Use Offset, Limit, and TotalCount for pagination. The limit of 1,000 entries applies only to export APIs.</p>
     * @param Truncated <p>Compatibility field. The current paginated query returns false. Use Offset, Limit, and TotalCount for pagination. The limit of 1,000 entries applies only to export APIs.</p>
     */
    public void setTruncated(Boolean Truncated) {
        this.Truncated = Truncated;
    }

    public DescribeAIGWCustomGuardrailHitsResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWCustomGuardrailHitsResult(DescribeAIGWCustomGuardrailHitsResult source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.Hits != null) {
            this.Hits = new CustomGuardrailHit[source.Hits.length];
            for (int i = 0; i < source.Hits.length; i++) {
                this.Hits[i] = new CustomGuardrailHit(source.Hits[i]);
            }
        }
        if (source.Truncated != null) {
            this.Truncated = new Boolean(source.Truncated);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "Hits.", this.Hits);
        this.setParamSimple(map, prefix + "Truncated", this.Truncated);

    }
}

