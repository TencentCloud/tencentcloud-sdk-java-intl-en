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

public class CloudFunctionErrorRatePoint extends AbstractModel {

    /**
    * <p>Bucket start UTC millisecond timestamp</p>
    */
    @SerializedName("Ts")
    @Expose
    private Long Ts;

    /**
    * <p>Number of error requests</p>
    */
    @SerializedName("ErrorCount")
    @Expose
    private Long ErrorCount;

    /**
    * <p>Total number of requests</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>Error rate (0–1)</p>
    */
    @SerializedName("ErrorRate")
    @Expose
    private Float ErrorRate;

    /**
     * Get <p>Bucket start UTC millisecond timestamp</p> 
     * @return Ts <p>Bucket start UTC millisecond timestamp</p>
     */
    public Long getTs() {
        return this.Ts;
    }

    /**
     * Set <p>Bucket start UTC millisecond timestamp</p>
     * @param Ts <p>Bucket start UTC millisecond timestamp</p>
     */
    public void setTs(Long Ts) {
        this.Ts = Ts;
    }

    /**
     * Get <p>Number of error requests</p> 
     * @return ErrorCount <p>Number of error requests</p>
     */
    public Long getErrorCount() {
        return this.ErrorCount;
    }

    /**
     * Set <p>Number of error requests</p>
     * @param ErrorCount <p>Number of error requests</p>
     */
    public void setErrorCount(Long ErrorCount) {
        this.ErrorCount = ErrorCount;
    }

    /**
     * Get <p>Total number of requests</p> 
     * @return TotalCount <p>Total number of requests</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total number of requests</p>
     * @param TotalCount <p>Total number of requests</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>Error rate (0–1)</p> 
     * @return ErrorRate <p>Error rate (0–1)</p>
     */
    public Float getErrorRate() {
        return this.ErrorRate;
    }

    /**
     * Set <p>Error rate (0–1)</p>
     * @param ErrorRate <p>Error rate (0–1)</p>
     */
    public void setErrorRate(Float ErrorRate) {
        this.ErrorRate = ErrorRate;
    }

    public CloudFunctionErrorRatePoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionErrorRatePoint(CloudFunctionErrorRatePoint source) {
        if (source.Ts != null) {
            this.Ts = new Long(source.Ts);
        }
        if (source.ErrorCount != null) {
            this.ErrorCount = new Long(source.ErrorCount);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.ErrorRate != null) {
            this.ErrorRate = new Float(source.ErrorRate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ts", this.Ts);
        this.setParamSimple(map, prefix + "ErrorCount", this.ErrorCount);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "ErrorRate", this.ErrorRate);

    }
}

