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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UsageStats extends AbstractModel {

    /**
    * <p>[tokens / apikey_usage family] Total tokens within a time period.</p>
    */
    @SerializedName("TotalToken")
    @Expose
    private Long TotalToken;

    /**
    * <p>[tokens / apikey_usage family] Total input tokens within a time period.</p>
    */
    @SerializedName("InputTotalToken")
    @Expose
    private Long InputTotalToken;

    /**
    * <p>[tokens / apikey_usage family] Total output tokens within a time period.</p>
    */
    @SerializedName("OutputTotalToken")
    @Expose
    private Long OutputTotalToken;

    /**
    * <p>[tokens / apikey_usage family] Cumulative read cache tokens within a time period (cache hit part). Note: CacheTotalToken is a subset of InputTotalToken (included).</p>
    */
    @SerializedName("CacheTotalToken")
    @Expose
    private Long CacheTotalToken;

    /**
    * <p>Cumulative online search requests within a time period [search family]</p>
    */
    @SerializedName("SearchRequestCount")
    @Expose
    private Long SearchRequestCount;

    /**
    * <p>Cumulative search engine call count within a time period</p>
    */
    @SerializedName("SearchCount")
    @Expose
    private Long SearchCount;

    /**
    * <p>Cumulative request count within a time period [apikey_usage family]</p>
    */
    @SerializedName("RequestCount")
    @Expose
    private Long RequestCount;

    /**
    * <p>Cumulative failed requests within a time period [apikey_usage family]</p>
    */
    @SerializedName("RequestFailCount")
    @Expose
    private Long RequestFailCount;

    /**
     * Get <p>[tokens / apikey_usage family] Total tokens within a time period.</p> 
     * @return TotalToken <p>[tokens / apikey_usage family] Total tokens within a time period.</p>
     */
    public Long getTotalToken() {
        return this.TotalToken;
    }

    /**
     * Set <p>[tokens / apikey_usage family] Total tokens within a time period.</p>
     * @param TotalToken <p>[tokens / apikey_usage family] Total tokens within a time period.</p>
     */
    public void setTotalToken(Long TotalToken) {
        this.TotalToken = TotalToken;
    }

    /**
     * Get <p>[tokens / apikey_usage family] Total input tokens within a time period.</p> 
     * @return InputTotalToken <p>[tokens / apikey_usage family] Total input tokens within a time period.</p>
     */
    public Long getInputTotalToken() {
        return this.InputTotalToken;
    }

    /**
     * Set <p>[tokens / apikey_usage family] Total input tokens within a time period.</p>
     * @param InputTotalToken <p>[tokens / apikey_usage family] Total input tokens within a time period.</p>
     */
    public void setInputTotalToken(Long InputTotalToken) {
        this.InputTotalToken = InputTotalToken;
    }

    /**
     * Get <p>[tokens / apikey_usage family] Total output tokens within a time period.</p> 
     * @return OutputTotalToken <p>[tokens / apikey_usage family] Total output tokens within a time period.</p>
     */
    public Long getOutputTotalToken() {
        return this.OutputTotalToken;
    }

    /**
     * Set <p>[tokens / apikey_usage family] Total output tokens within a time period.</p>
     * @param OutputTotalToken <p>[tokens / apikey_usage family] Total output tokens within a time period.</p>
     */
    public void setOutputTotalToken(Long OutputTotalToken) {
        this.OutputTotalToken = OutputTotalToken;
    }

    /**
     * Get <p>[tokens / apikey_usage family] Cumulative read cache tokens within a time period (cache hit part). Note: CacheTotalToken is a subset of InputTotalToken (included).</p> 
     * @return CacheTotalToken <p>[tokens / apikey_usage family] Cumulative read cache tokens within a time period (cache hit part). Note: CacheTotalToken is a subset of InputTotalToken (included).</p>
     */
    public Long getCacheTotalToken() {
        return this.CacheTotalToken;
    }

    /**
     * Set <p>[tokens / apikey_usage family] Cumulative read cache tokens within a time period (cache hit part). Note: CacheTotalToken is a subset of InputTotalToken (included).</p>
     * @param CacheTotalToken <p>[tokens / apikey_usage family] Cumulative read cache tokens within a time period (cache hit part). Note: CacheTotalToken is a subset of InputTotalToken (included).</p>
     */
    public void setCacheTotalToken(Long CacheTotalToken) {
        this.CacheTotalToken = CacheTotalToken;
    }

    /**
     * Get <p>Cumulative online search requests within a time period [search family]</p> 
     * @return SearchRequestCount <p>Cumulative online search requests within a time period [search family]</p>
     */
    public Long getSearchRequestCount() {
        return this.SearchRequestCount;
    }

    /**
     * Set <p>Cumulative online search requests within a time period [search family]</p>
     * @param SearchRequestCount <p>Cumulative online search requests within a time period [search family]</p>
     */
    public void setSearchRequestCount(Long SearchRequestCount) {
        this.SearchRequestCount = SearchRequestCount;
    }

    /**
     * Get <p>Cumulative search engine call count within a time period</p> 
     * @return SearchCount <p>Cumulative search engine call count within a time period</p>
     */
    public Long getSearchCount() {
        return this.SearchCount;
    }

    /**
     * Set <p>Cumulative search engine call count within a time period</p>
     * @param SearchCount <p>Cumulative search engine call count within a time period</p>
     */
    public void setSearchCount(Long SearchCount) {
        this.SearchCount = SearchCount;
    }

    /**
     * Get <p>Cumulative request count within a time period [apikey_usage family]</p> 
     * @return RequestCount <p>Cumulative request count within a time period [apikey_usage family]</p>
     */
    public Long getRequestCount() {
        return this.RequestCount;
    }

    /**
     * Set <p>Cumulative request count within a time period [apikey_usage family]</p>
     * @param RequestCount <p>Cumulative request count within a time period [apikey_usage family]</p>
     */
    public void setRequestCount(Long RequestCount) {
        this.RequestCount = RequestCount;
    }

    /**
     * Get <p>Cumulative failed requests within a time period [apikey_usage family]</p> 
     * @return RequestFailCount <p>Cumulative failed requests within a time period [apikey_usage family]</p>
     */
    public Long getRequestFailCount() {
        return this.RequestFailCount;
    }

    /**
     * Set <p>Cumulative failed requests within a time period [apikey_usage family]</p>
     * @param RequestFailCount <p>Cumulative failed requests within a time period [apikey_usage family]</p>
     */
    public void setRequestFailCount(Long RequestFailCount) {
        this.RequestFailCount = RequestFailCount;
    }

    public UsageStats() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UsageStats(UsageStats source) {
        if (source.TotalToken != null) {
            this.TotalToken = new Long(source.TotalToken);
        }
        if (source.InputTotalToken != null) {
            this.InputTotalToken = new Long(source.InputTotalToken);
        }
        if (source.OutputTotalToken != null) {
            this.OutputTotalToken = new Long(source.OutputTotalToken);
        }
        if (source.CacheTotalToken != null) {
            this.CacheTotalToken = new Long(source.CacheTotalToken);
        }
        if (source.SearchRequestCount != null) {
            this.SearchRequestCount = new Long(source.SearchRequestCount);
        }
        if (source.SearchCount != null) {
            this.SearchCount = new Long(source.SearchCount);
        }
        if (source.RequestCount != null) {
            this.RequestCount = new Long(source.RequestCount);
        }
        if (source.RequestFailCount != null) {
            this.RequestFailCount = new Long(source.RequestFailCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalToken", this.TotalToken);
        this.setParamSimple(map, prefix + "InputTotalToken", this.InputTotalToken);
        this.setParamSimple(map, prefix + "OutputTotalToken", this.OutputTotalToken);
        this.setParamSimple(map, prefix + "CacheTotalToken", this.CacheTotalToken);
        this.setParamSimple(map, prefix + "SearchRequestCount", this.SearchRequestCount);
        this.setParamSimple(map, prefix + "SearchCount", this.SearchCount);
        this.setParamSimple(map, prefix + "RequestCount", this.RequestCount);
        this.setParamSimple(map, prefix + "RequestFailCount", this.RequestFailCount);

    }
}

