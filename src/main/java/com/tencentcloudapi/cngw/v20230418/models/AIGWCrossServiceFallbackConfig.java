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

public class AIGWCrossServiceFallbackConfig extends AbstractModel {

    /**
    * <p>Trigger condition.</p><p>Enumeration values:</p><ul><li>ServiceUnavailable: service unavailable</li><li>ConnectionTimeout: connection timed out</li><li>RateLimited: rate limited</li></ul>
    */
    @SerializedName("TriggerConditions")
    @Expose
    private String [] TriggerConditions;

    /**
    * <p>Fallback service chain.</p>
    */
    @SerializedName("FallbackServiceChain")
    @Expose
    private AIGWFallbackServiceItem [] FallbackServiceChain;

    /**
    * <p>Quota downgrade trigger configuration.</p>
    */
    @SerializedName("QuotaFallbackTrigger")
    @Expose
    private AIGWLLMQuotaFallbackTrigger QuotaFallbackTrigger;

    /**
     * Get <p>Trigger condition.</p><p>Enumeration values:</p><ul><li>ServiceUnavailable: service unavailable</li><li>ConnectionTimeout: connection timed out</li><li>RateLimited: rate limited</li></ul> 
     * @return TriggerConditions <p>Trigger condition.</p><p>Enumeration values:</p><ul><li>ServiceUnavailable: service unavailable</li><li>ConnectionTimeout: connection timed out</li><li>RateLimited: rate limited</li></ul>
     */
    public String [] getTriggerConditions() {
        return this.TriggerConditions;
    }

    /**
     * Set <p>Trigger condition.</p><p>Enumeration values:</p><ul><li>ServiceUnavailable: service unavailable</li><li>ConnectionTimeout: connection timed out</li><li>RateLimited: rate limited</li></ul>
     * @param TriggerConditions <p>Trigger condition.</p><p>Enumeration values:</p><ul><li>ServiceUnavailable: service unavailable</li><li>ConnectionTimeout: connection timed out</li><li>RateLimited: rate limited</li></ul>
     */
    public void setTriggerConditions(String [] TriggerConditions) {
        this.TriggerConditions = TriggerConditions;
    }

    /**
     * Get <p>Fallback service chain.</p> 
     * @return FallbackServiceChain <p>Fallback service chain.</p>
     */
    public AIGWFallbackServiceItem [] getFallbackServiceChain() {
        return this.FallbackServiceChain;
    }

    /**
     * Set <p>Fallback service chain.</p>
     * @param FallbackServiceChain <p>Fallback service chain.</p>
     */
    public void setFallbackServiceChain(AIGWFallbackServiceItem [] FallbackServiceChain) {
        this.FallbackServiceChain = FallbackServiceChain;
    }

    /**
     * Get <p>Quota downgrade trigger configuration.</p> 
     * @return QuotaFallbackTrigger <p>Quota downgrade trigger configuration.</p>
     */
    public AIGWLLMQuotaFallbackTrigger getQuotaFallbackTrigger() {
        return this.QuotaFallbackTrigger;
    }

    /**
     * Set <p>Quota downgrade trigger configuration.</p>
     * @param QuotaFallbackTrigger <p>Quota downgrade trigger configuration.</p>
     */
    public void setQuotaFallbackTrigger(AIGWLLMQuotaFallbackTrigger QuotaFallbackTrigger) {
        this.QuotaFallbackTrigger = QuotaFallbackTrigger;
    }

    public AIGWCrossServiceFallbackConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWCrossServiceFallbackConfig(AIGWCrossServiceFallbackConfig source) {
        if (source.TriggerConditions != null) {
            this.TriggerConditions = new String[source.TriggerConditions.length];
            for (int i = 0; i < source.TriggerConditions.length; i++) {
                this.TriggerConditions[i] = new String(source.TriggerConditions[i]);
            }
        }
        if (source.FallbackServiceChain != null) {
            this.FallbackServiceChain = new AIGWFallbackServiceItem[source.FallbackServiceChain.length];
            for (int i = 0; i < source.FallbackServiceChain.length; i++) {
                this.FallbackServiceChain[i] = new AIGWFallbackServiceItem(source.FallbackServiceChain[i]);
            }
        }
        if (source.QuotaFallbackTrigger != null) {
            this.QuotaFallbackTrigger = new AIGWLLMQuotaFallbackTrigger(source.QuotaFallbackTrigger);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "TriggerConditions.", this.TriggerConditions);
        this.setParamArrayObj(map, prefix + "FallbackServiceChain.", this.FallbackServiceChain);
        this.setParamObj(map, prefix + "QuotaFallbackTrigger.", this.QuotaFallbackTrigger);

    }
}

