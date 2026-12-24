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

public class AIGWLatencyPriorityConfig extends AbstractModel {

    /**
    * <p>List of route rules.</p>
    */
    @SerializedName("Rules")
    @Expose
    private AIGWLatencyPriorityRouteRule [] Rules;

    /**
    * <p>Latency metrics.</p><p>Enumeration values:</p><ul><li>LLMLatency: LLM latency</li><li>NetworkLatency: network latency</li></ul>
    */
    @SerializedName("LatencyMetric")
    @Expose
    private String LatencyMetric;

    /**
    * <p>Routing policy.</p><p>Valid values:</p><ul><li>FastMode: fast mode</li><li>BalanceMode: balanced mode</li></ul>
    */
    @SerializedName("RouteMode")
    @Expose
    private String RouteMode;

    /**
     * Get <p>List of route rules.</p> 
     * @return Rules <p>List of route rules.</p>
     */
    public AIGWLatencyPriorityRouteRule [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>List of route rules.</p>
     * @param Rules <p>List of route rules.</p>
     */
    public void setRules(AIGWLatencyPriorityRouteRule [] Rules) {
        this.Rules = Rules;
    }

    /**
     * Get <p>Latency metrics.</p><p>Enumeration values:</p><ul><li>LLMLatency: LLM latency</li><li>NetworkLatency: network latency</li></ul> 
     * @return LatencyMetric <p>Latency metrics.</p><p>Enumeration values:</p><ul><li>LLMLatency: LLM latency</li><li>NetworkLatency: network latency</li></ul>
     */
    public String getLatencyMetric() {
        return this.LatencyMetric;
    }

    /**
     * Set <p>Latency metrics.</p><p>Enumeration values:</p><ul><li>LLMLatency: LLM latency</li><li>NetworkLatency: network latency</li></ul>
     * @param LatencyMetric <p>Latency metrics.</p><p>Enumeration values:</p><ul><li>LLMLatency: LLM latency</li><li>NetworkLatency: network latency</li></ul>
     */
    public void setLatencyMetric(String LatencyMetric) {
        this.LatencyMetric = LatencyMetric;
    }

    /**
     * Get <p>Routing policy.</p><p>Valid values:</p><ul><li>FastMode: fast mode</li><li>BalanceMode: balanced mode</li></ul> 
     * @return RouteMode <p>Routing policy.</p><p>Valid values:</p><ul><li>FastMode: fast mode</li><li>BalanceMode: balanced mode</li></ul>
     */
    public String getRouteMode() {
        return this.RouteMode;
    }

    /**
     * Set <p>Routing policy.</p><p>Valid values:</p><ul><li>FastMode: fast mode</li><li>BalanceMode: balanced mode</li></ul>
     * @param RouteMode <p>Routing policy.</p><p>Valid values:</p><ul><li>FastMode: fast mode</li><li>BalanceMode: balanced mode</li></ul>
     */
    public void setRouteMode(String RouteMode) {
        this.RouteMode = RouteMode;
    }

    public AIGWLatencyPriorityConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLatencyPriorityConfig(AIGWLatencyPriorityConfig source) {
        if (source.Rules != null) {
            this.Rules = new AIGWLatencyPriorityRouteRule[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new AIGWLatencyPriorityRouteRule(source.Rules[i]);
            }
        }
        if (source.LatencyMetric != null) {
            this.LatencyMetric = new String(source.LatencyMetric);
        }
        if (source.RouteMode != null) {
            this.RouteMode = new String(source.RouteMode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);
        this.setParamSimple(map, prefix + "LatencyMetric", this.LatencyMetric);
        this.setParamSimple(map, prefix + "RouteMode", this.RouteMode);

    }
}

