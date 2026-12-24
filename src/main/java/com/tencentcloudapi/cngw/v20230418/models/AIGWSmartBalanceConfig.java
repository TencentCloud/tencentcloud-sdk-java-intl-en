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

public class AIGWSmartBalanceConfig extends AbstractModel {

    /**
    * <p>Load balancing type.</p><p>Valid values:</p><ul><li>LeastRequests: least running requests</li><li>LeastQueued: least queued requests</li><li>LeastTTFT: least TTFT</li><li>LeastTPOT: least TPOT</li></ul>
    */
    @SerializedName("Algorithm")
    @Expose
    private String Algorithm;

    /**
     * Get <p>Load balancing type.</p><p>Valid values:</p><ul><li>LeastRequests: least running requests</li><li>LeastQueued: least queued requests</li><li>LeastTTFT: least TTFT</li><li>LeastTPOT: least TPOT</li></ul> 
     * @return Algorithm <p>Load balancing type.</p><p>Valid values:</p><ul><li>LeastRequests: least running requests</li><li>LeastQueued: least queued requests</li><li>LeastTTFT: least TTFT</li><li>LeastTPOT: least TPOT</li></ul>
     */
    public String getAlgorithm() {
        return this.Algorithm;
    }

    /**
     * Set <p>Load balancing type.</p><p>Valid values:</p><ul><li>LeastRequests: least running requests</li><li>LeastQueued: least queued requests</li><li>LeastTTFT: least TTFT</li><li>LeastTPOT: least TPOT</li></ul>
     * @param Algorithm <p>Load balancing type.</p><p>Valid values:</p><ul><li>LeastRequests: least running requests</li><li>LeastQueued: least queued requests</li><li>LeastTTFT: least TTFT</li><li>LeastTPOT: least TPOT</li></ul>
     */
    public void setAlgorithm(String Algorithm) {
        this.Algorithm = Algorithm;
    }

    public AIGWSmartBalanceConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWSmartBalanceConfig(AIGWSmartBalanceConfig source) {
        if (source.Algorithm != null) {
            this.Algorithm = new String(source.Algorithm);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Algorithm", this.Algorithm);

    }
}

