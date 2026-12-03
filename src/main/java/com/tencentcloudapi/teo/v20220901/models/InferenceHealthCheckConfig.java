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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InferenceHealthCheckConfig extends AbstractModel {

    /**
    * <p>Startup probe.</p><p>If not specified, no startup probe check is configured.</p>
    */
    @SerializedName("StartupProbe")
    @Expose
    private InferenceProbe StartupProbe;

    /**
    * <p>Liveness probe.</p><p>If not specified, no liveness probe check is configured.</p>
    */
    @SerializedName("LivenessProbe")
    @Expose
    private InferenceProbe LivenessProbe;

    /**
    * <p>Readiness probe.</p><p>If not specified, no readiness probe check is configured.</p>
    */
    @SerializedName("ReadinessProbe")
    @Expose
    private InferenceProbe ReadinessProbe;

    /**
     * Get <p>Startup probe.</p><p>If not specified, no startup probe check is configured.</p> 
     * @return StartupProbe <p>Startup probe.</p><p>If not specified, no startup probe check is configured.</p>
     */
    public InferenceProbe getStartupProbe() {
        return this.StartupProbe;
    }

    /**
     * Set <p>Startup probe.</p><p>If not specified, no startup probe check is configured.</p>
     * @param StartupProbe <p>Startup probe.</p><p>If not specified, no startup probe check is configured.</p>
     */
    public void setStartupProbe(InferenceProbe StartupProbe) {
        this.StartupProbe = StartupProbe;
    }

    /**
     * Get <p>Liveness probe.</p><p>If not specified, no liveness probe check is configured.</p> 
     * @return LivenessProbe <p>Liveness probe.</p><p>If not specified, no liveness probe check is configured.</p>
     */
    public InferenceProbe getLivenessProbe() {
        return this.LivenessProbe;
    }

    /**
     * Set <p>Liveness probe.</p><p>If not specified, no liveness probe check is configured.</p>
     * @param LivenessProbe <p>Liveness probe.</p><p>If not specified, no liveness probe check is configured.</p>
     */
    public void setLivenessProbe(InferenceProbe LivenessProbe) {
        this.LivenessProbe = LivenessProbe;
    }

    /**
     * Get <p>Readiness probe.</p><p>If not specified, no readiness probe check is configured.</p> 
     * @return ReadinessProbe <p>Readiness probe.</p><p>If not specified, no readiness probe check is configured.</p>
     */
    public InferenceProbe getReadinessProbe() {
        return this.ReadinessProbe;
    }

    /**
     * Set <p>Readiness probe.</p><p>If not specified, no readiness probe check is configured.</p>
     * @param ReadinessProbe <p>Readiness probe.</p><p>If not specified, no readiness probe check is configured.</p>
     */
    public void setReadinessProbe(InferenceProbe ReadinessProbe) {
        this.ReadinessProbe = ReadinessProbe;
    }

    public InferenceHealthCheckConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InferenceHealthCheckConfig(InferenceHealthCheckConfig source) {
        if (source.StartupProbe != null) {
            this.StartupProbe = new InferenceProbe(source.StartupProbe);
        }
        if (source.LivenessProbe != null) {
            this.LivenessProbe = new InferenceProbe(source.LivenessProbe);
        }
        if (source.ReadinessProbe != null) {
            this.ReadinessProbe = new InferenceProbe(source.ReadinessProbe);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "StartupProbe.", this.StartupProbe);
        this.setParamObj(map, prefix + "LivenessProbe.", this.LivenessProbe);
        this.setParamObj(map, prefix + "ReadinessProbe.", this.ReadinessProbe);

    }
}

