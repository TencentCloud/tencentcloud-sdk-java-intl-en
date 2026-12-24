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

public class AIGWLLMQuotaLimit extends AbstractModel {

    /**
    * <p>Maximum number of requests per minute for this ModelService. 0 indicates no limit are imposed on this dimension.</p>
    */
    @SerializedName("RPMLimit")
    @Expose
    private Long RPMLimit;

    /**
    * <p>Maximum number of tokens per minute for this ModelService. The value 0 indicates no limit is imposed from this dimension.</p>
    */
    @SerializedName("TPMLimit")
    @Expose
    private Long TPMLimit;

    /**
    * <p>Concurrency rate limiting.</p>
    */
    @SerializedName("ConcurrentCountLimit")
    @Expose
    private Long ConcurrentCountLimit;

    /**
     * Get <p>Maximum number of requests per minute for this ModelService. 0 indicates no limit are imposed on this dimension.</p> 
     * @return RPMLimit <p>Maximum number of requests per minute for this ModelService. 0 indicates no limit are imposed on this dimension.</p>
     */
    public Long getRPMLimit() {
        return this.RPMLimit;
    }

    /**
     * Set <p>Maximum number of requests per minute for this ModelService. 0 indicates no limit are imposed on this dimension.</p>
     * @param RPMLimit <p>Maximum number of requests per minute for this ModelService. 0 indicates no limit are imposed on this dimension.</p>
     */
    public void setRPMLimit(Long RPMLimit) {
        this.RPMLimit = RPMLimit;
    }

    /**
     * Get <p>Maximum number of tokens per minute for this ModelService. The value 0 indicates no limit is imposed from this dimension.</p> 
     * @return TPMLimit <p>Maximum number of tokens per minute for this ModelService. The value 0 indicates no limit is imposed from this dimension.</p>
     */
    public Long getTPMLimit() {
        return this.TPMLimit;
    }

    /**
     * Set <p>Maximum number of tokens per minute for this ModelService. The value 0 indicates no limit is imposed from this dimension.</p>
     * @param TPMLimit <p>Maximum number of tokens per minute for this ModelService. The value 0 indicates no limit is imposed from this dimension.</p>
     */
    public void setTPMLimit(Long TPMLimit) {
        this.TPMLimit = TPMLimit;
    }

    /**
     * Get <p>Concurrency rate limiting.</p> 
     * @return ConcurrentCountLimit <p>Concurrency rate limiting.</p>
     */
    public Long getConcurrentCountLimit() {
        return this.ConcurrentCountLimit;
    }

    /**
     * Set <p>Concurrency rate limiting.</p>
     * @param ConcurrentCountLimit <p>Concurrency rate limiting.</p>
     */
    public void setConcurrentCountLimit(Long ConcurrentCountLimit) {
        this.ConcurrentCountLimit = ConcurrentCountLimit;
    }

    public AIGWLLMQuotaLimit() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMQuotaLimit(AIGWLLMQuotaLimit source) {
        if (source.RPMLimit != null) {
            this.RPMLimit = new Long(source.RPMLimit);
        }
        if (source.TPMLimit != null) {
            this.TPMLimit = new Long(source.TPMLimit);
        }
        if (source.ConcurrentCountLimit != null) {
            this.ConcurrentCountLimit = new Long(source.ConcurrentCountLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RPMLimit", this.RPMLimit);
        this.setParamSimple(map, prefix + "TPMLimit", this.TPMLimit);
        this.setParamSimple(map, prefix + "ConcurrentCountLimit", this.ConcurrentCountLimit);

    }
}

