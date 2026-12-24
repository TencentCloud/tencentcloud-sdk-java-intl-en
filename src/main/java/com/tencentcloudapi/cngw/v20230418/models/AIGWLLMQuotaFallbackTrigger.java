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

public class AIGWLLMQuotaFallbackTrigger extends AbstractModel {

    /**
    * <p>Quota awareness threshold percentage (shared by RPM and TPM).</p><p>Value range: [0, 99].</p>
    */
    @SerializedName("ThresholdPercent")
    @Expose
    private Long ThresholdPercent;

    /**
    * <p>Check dimension policy.</p><p>Enumeration values:</p><ul><li>AnyInsufficient: Triggered when either RPM or TPM is insufficient.</li><li>AllInsufficient: Triggered only when both RPM and TPM are insufficient.</li></ul>
    */
    @SerializedName("CheckDimension")
    @Expose
    private String CheckDimension;

    /**
     * Get <p>Quota awareness threshold percentage (shared by RPM and TPM).</p><p>Value range: [0, 99].</p> 
     * @return ThresholdPercent <p>Quota awareness threshold percentage (shared by RPM and TPM).</p><p>Value range: [0, 99].</p>
     */
    public Long getThresholdPercent() {
        return this.ThresholdPercent;
    }

    /**
     * Set <p>Quota awareness threshold percentage (shared by RPM and TPM).</p><p>Value range: [0, 99].</p>
     * @param ThresholdPercent <p>Quota awareness threshold percentage (shared by RPM and TPM).</p><p>Value range: [0, 99].</p>
     */
    public void setThresholdPercent(Long ThresholdPercent) {
        this.ThresholdPercent = ThresholdPercent;
    }

    /**
     * Get <p>Check dimension policy.</p><p>Enumeration values:</p><ul><li>AnyInsufficient: Triggered when either RPM or TPM is insufficient.</li><li>AllInsufficient: Triggered only when both RPM and TPM are insufficient.</li></ul> 
     * @return CheckDimension <p>Check dimension policy.</p><p>Enumeration values:</p><ul><li>AnyInsufficient: Triggered when either RPM or TPM is insufficient.</li><li>AllInsufficient: Triggered only when both RPM and TPM are insufficient.</li></ul>
     */
    public String getCheckDimension() {
        return this.CheckDimension;
    }

    /**
     * Set <p>Check dimension policy.</p><p>Enumeration values:</p><ul><li>AnyInsufficient: Triggered when either RPM or TPM is insufficient.</li><li>AllInsufficient: Triggered only when both RPM and TPM are insufficient.</li></ul>
     * @param CheckDimension <p>Check dimension policy.</p><p>Enumeration values:</p><ul><li>AnyInsufficient: Triggered when either RPM or TPM is insufficient.</li><li>AllInsufficient: Triggered only when both RPM and TPM are insufficient.</li></ul>
     */
    public void setCheckDimension(String CheckDimension) {
        this.CheckDimension = CheckDimension;
    }

    public AIGWLLMQuotaFallbackTrigger() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMQuotaFallbackTrigger(AIGWLLMQuotaFallbackTrigger source) {
        if (source.ThresholdPercent != null) {
            this.ThresholdPercent = new Long(source.ThresholdPercent);
        }
        if (source.CheckDimension != null) {
            this.CheckDimension = new String(source.CheckDimension);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ThresholdPercent", this.ThresholdPercent);
        this.setParamSimple(map, prefix + "CheckDimension", this.CheckDimension);

    }
}

