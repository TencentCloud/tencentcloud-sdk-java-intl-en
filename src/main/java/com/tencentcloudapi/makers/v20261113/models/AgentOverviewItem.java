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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AgentOverviewItem extends AbstractModel {

    /**
    * <p>Metric identifier, such as agent_call, model_call, model_error_rate, model_avg_latency, token_total, and avg_token_per_model</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>Metric display name</p>
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * <p>Metric value</p>
    */
    @SerializedName("Value")
    @Expose
    private Float Value;

    /**
    * <p>Unit, such as % and s</p>
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * <p>Percentage change compared to the previous period or the same period last year</p>
    */
    @SerializedName("Yoy")
    @Expose
    private Float Yoy;

    /**
    * <p>Change semantics: higherIsBetter or lowerIsBetter</p>
    */
    @SerializedName("DeltaSemantic")
    @Expose
    private String DeltaSemantic;

    /**
     * Get <p>Metric identifier, such as agent_call, model_call, model_error_rate, model_avg_latency, token_total, and avg_token_per_model</p> 
     * @return Key <p>Metric identifier, such as agent_call, model_call, model_error_rate, model_avg_latency, token_total, and avg_token_per_model</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>Metric identifier, such as agent_call, model_call, model_error_rate, model_avg_latency, token_total, and avg_token_per_model</p>
     * @param Key <p>Metric identifier, such as agent_call, model_call, model_error_rate, model_avg_latency, token_total, and avg_token_per_model</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>Metric display name</p> 
     * @return Label <p>Metric display name</p>
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>Metric display name</p>
     * @param Label <p>Metric display name</p>
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get <p>Metric value</p> 
     * @return Value <p>Metric value</p>
     */
    public Float getValue() {
        return this.Value;
    }

    /**
     * Set <p>Metric value</p>
     * @param Value <p>Metric value</p>
     */
    public void setValue(Float Value) {
        this.Value = Value;
    }

    /**
     * Get <p>Unit, such as % and s</p> 
     * @return Unit <p>Unit, such as % and s</p>
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>Unit, such as % and s</p>
     * @param Unit <p>Unit, such as % and s</p>
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get <p>Percentage change compared to the previous period or the same period last year</p> 
     * @return Yoy <p>Percentage change compared to the previous period or the same period last year</p>
     */
    public Float getYoy() {
        return this.Yoy;
    }

    /**
     * Set <p>Percentage change compared to the previous period or the same period last year</p>
     * @param Yoy <p>Percentage change compared to the previous period or the same period last year</p>
     */
    public void setYoy(Float Yoy) {
        this.Yoy = Yoy;
    }

    /**
     * Get <p>Change semantics: higherIsBetter or lowerIsBetter</p> 
     * @return DeltaSemantic <p>Change semantics: higherIsBetter or lowerIsBetter</p>
     */
    public String getDeltaSemantic() {
        return this.DeltaSemantic;
    }

    /**
     * Set <p>Change semantics: higherIsBetter or lowerIsBetter</p>
     * @param DeltaSemantic <p>Change semantics: higherIsBetter or lowerIsBetter</p>
     */
    public void setDeltaSemantic(String DeltaSemantic) {
        this.DeltaSemantic = DeltaSemantic;
    }

    public AgentOverviewItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AgentOverviewItem(AgentOverviewItem source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Value != null) {
            this.Value = new Float(source.Value);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
        if (source.Yoy != null) {
            this.Yoy = new Float(source.Yoy);
        }
        if (source.DeltaSemantic != null) {
            this.DeltaSemantic = new String(source.DeltaSemantic);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "Yoy", this.Yoy);
        this.setParamSimple(map, prefix + "DeltaSemantic", this.DeltaSemantic);

    }
}

