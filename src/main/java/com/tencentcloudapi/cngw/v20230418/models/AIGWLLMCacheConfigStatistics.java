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

public class AIGWLLMCacheConfigStatistics extends AbstractModel {

    /**
    * <p>Total number of enabled items.</p>
    */
    @SerializedName("EnabledCount")
    @Expose
    private Long EnabledCount;

    /**
    * <p>Number of precise caches.</p>
    */
    @SerializedName("ExactCacheCount")
    @Expose
    private Long ExactCacheCount;

    /**
    * <p>Number of semantic caches.</p>
    */
    @SerializedName("SemanticCacheCount")
    @Expose
    private Long SemanticCacheCount;

    /**
    * <p>Total number of cache configurations.</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
     * Get <p>Total number of enabled items.</p> 
     * @return EnabledCount <p>Total number of enabled items.</p>
     */
    public Long getEnabledCount() {
        return this.EnabledCount;
    }

    /**
     * Set <p>Total number of enabled items.</p>
     * @param EnabledCount <p>Total number of enabled items.</p>
     */
    public void setEnabledCount(Long EnabledCount) {
        this.EnabledCount = EnabledCount;
    }

    /**
     * Get <p>Number of precise caches.</p> 
     * @return ExactCacheCount <p>Number of precise caches.</p>
     */
    public Long getExactCacheCount() {
        return this.ExactCacheCount;
    }

    /**
     * Set <p>Number of precise caches.</p>
     * @param ExactCacheCount <p>Number of precise caches.</p>
     */
    public void setExactCacheCount(Long ExactCacheCount) {
        this.ExactCacheCount = ExactCacheCount;
    }

    /**
     * Get <p>Number of semantic caches.</p> 
     * @return SemanticCacheCount <p>Number of semantic caches.</p>
     */
    public Long getSemanticCacheCount() {
        return this.SemanticCacheCount;
    }

    /**
     * Set <p>Number of semantic caches.</p>
     * @param SemanticCacheCount <p>Number of semantic caches.</p>
     */
    public void setSemanticCacheCount(Long SemanticCacheCount) {
        this.SemanticCacheCount = SemanticCacheCount;
    }

    /**
     * Get <p>Total number of cache configurations.</p> 
     * @return TotalCount <p>Total number of cache configurations.</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total number of cache configurations.</p>
     * @param TotalCount <p>Total number of cache configurations.</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    public AIGWLLMCacheConfigStatistics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMCacheConfigStatistics(AIGWLLMCacheConfigStatistics source) {
        if (source.EnabledCount != null) {
            this.EnabledCount = new Long(source.EnabledCount);
        }
        if (source.ExactCacheCount != null) {
            this.ExactCacheCount = new Long(source.ExactCacheCount);
        }
        if (source.SemanticCacheCount != null) {
            this.SemanticCacheCount = new Long(source.SemanticCacheCount);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnabledCount", this.EnabledCount);
        this.setParamSimple(map, prefix + "ExactCacheCount", this.ExactCacheCount);
        this.setParamSimple(map, prefix + "SemanticCacheCount", this.SemanticCacheCount);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);

    }
}

