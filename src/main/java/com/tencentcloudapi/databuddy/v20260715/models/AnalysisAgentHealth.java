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

public class AnalysisAgentHealth extends AbstractModel {

    /**
    * Health status. Valid values: NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED
    */
    @SerializedName("HealthStatus")
    @Expose
    private String HealthStatus;

    /**
    * The agent configuration or bound assets have changed after the check, and the result is outdated.
    */
    @SerializedName("Stale")
    @Expose
    private Boolean Stale;

    /**
    * Number of BLOCKER-level conclusions
    */
    @SerializedName("BlockerCount")
    @Expose
    private Long BlockerCount;

    /**
    * Number of SUGGESTION-level conclusions
    */
    @SerializedName("SuggestionCount")
    @Expose
    private Long SuggestionCount;

    /**
    * Number of HINT-level conclusions
    */
    @SerializedName("HintCount")
    @Expose
    private Long HintCount;

    /**
    * Completion time of the last successful check, in milliseconds timestamp; 0 if no check has ever succeeded.
    */
    @SerializedName("LastCheckTime")
    @Expose
    private String LastCheckTime;

    /**
    * ID of the check in progress; An empty string indicates no check is in progress.
    */
    @SerializedName("RunningCheckId")
    @Expose
    private String RunningCheckId;

    /**
     * Get Health status. Valid values: NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED 
     * @return HealthStatus Health status. Valid values: NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED
     */
    public String getHealthStatus() {
        return this.HealthStatus;
    }

    /**
     * Set Health status. Valid values: NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED
     * @param HealthStatus Health status. Valid values: NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED
     */
    public void setHealthStatus(String HealthStatus) {
        this.HealthStatus = HealthStatus;
    }

    /**
     * Get The agent configuration or bound assets have changed after the check, and the result is outdated. 
     * @return Stale The agent configuration or bound assets have changed after the check, and the result is outdated.
     */
    public Boolean getStale() {
        return this.Stale;
    }

    /**
     * Set The agent configuration or bound assets have changed after the check, and the result is outdated.
     * @param Stale The agent configuration or bound assets have changed after the check, and the result is outdated.
     */
    public void setStale(Boolean Stale) {
        this.Stale = Stale;
    }

    /**
     * Get Number of BLOCKER-level conclusions 
     * @return BlockerCount Number of BLOCKER-level conclusions
     */
    public Long getBlockerCount() {
        return this.BlockerCount;
    }

    /**
     * Set Number of BLOCKER-level conclusions
     * @param BlockerCount Number of BLOCKER-level conclusions
     */
    public void setBlockerCount(Long BlockerCount) {
        this.BlockerCount = BlockerCount;
    }

    /**
     * Get Number of SUGGESTION-level conclusions 
     * @return SuggestionCount Number of SUGGESTION-level conclusions
     */
    public Long getSuggestionCount() {
        return this.SuggestionCount;
    }

    /**
     * Set Number of SUGGESTION-level conclusions
     * @param SuggestionCount Number of SUGGESTION-level conclusions
     */
    public void setSuggestionCount(Long SuggestionCount) {
        this.SuggestionCount = SuggestionCount;
    }

    /**
     * Get Number of HINT-level conclusions 
     * @return HintCount Number of HINT-level conclusions
     */
    public Long getHintCount() {
        return this.HintCount;
    }

    /**
     * Set Number of HINT-level conclusions
     * @param HintCount Number of HINT-level conclusions
     */
    public void setHintCount(Long HintCount) {
        this.HintCount = HintCount;
    }

    /**
     * Get Completion time of the last successful check, in milliseconds timestamp; 0 if no check has ever succeeded. 
     * @return LastCheckTime Completion time of the last successful check, in milliseconds timestamp; 0 if no check has ever succeeded.
     */
    public String getLastCheckTime() {
        return this.LastCheckTime;
    }

    /**
     * Set Completion time of the last successful check, in milliseconds timestamp; 0 if no check has ever succeeded.
     * @param LastCheckTime Completion time of the last successful check, in milliseconds timestamp; 0 if no check has ever succeeded.
     */
    public void setLastCheckTime(String LastCheckTime) {
        this.LastCheckTime = LastCheckTime;
    }

    /**
     * Get ID of the check in progress; An empty string indicates no check is in progress. 
     * @return RunningCheckId ID of the check in progress; An empty string indicates no check is in progress.
     */
    public String getRunningCheckId() {
        return this.RunningCheckId;
    }

    /**
     * Set ID of the check in progress; An empty string indicates no check is in progress.
     * @param RunningCheckId ID of the check in progress; An empty string indicates no check is in progress.
     */
    public void setRunningCheckId(String RunningCheckId) {
        this.RunningCheckId = RunningCheckId;
    }

    public AnalysisAgentHealth() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AnalysisAgentHealth(AnalysisAgentHealth source) {
        if (source.HealthStatus != null) {
            this.HealthStatus = new String(source.HealthStatus);
        }
        if (source.Stale != null) {
            this.Stale = new Boolean(source.Stale);
        }
        if (source.BlockerCount != null) {
            this.BlockerCount = new Long(source.BlockerCount);
        }
        if (source.SuggestionCount != null) {
            this.SuggestionCount = new Long(source.SuggestionCount);
        }
        if (source.HintCount != null) {
            this.HintCount = new Long(source.HintCount);
        }
        if (source.LastCheckTime != null) {
            this.LastCheckTime = new String(source.LastCheckTime);
        }
        if (source.RunningCheckId != null) {
            this.RunningCheckId = new String(source.RunningCheckId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "HealthStatus", this.HealthStatus);
        this.setParamSimple(map, prefix + "Stale", this.Stale);
        this.setParamSimple(map, prefix + "BlockerCount", this.BlockerCount);
        this.setParamSimple(map, prefix + "SuggestionCount", this.SuggestionCount);
        this.setParamSimple(map, prefix + "HintCount", this.HintCount);
        this.setParamSimple(map, prefix + "LastCheckTime", this.LastCheckTime);
        this.setParamSimple(map, prefix + "RunningCheckId", this.RunningCheckId);

    }
}

