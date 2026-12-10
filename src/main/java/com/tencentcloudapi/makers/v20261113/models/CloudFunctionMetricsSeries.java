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

public class CloudFunctionMetricsSeries extends AbstractModel {

    /**
    * <p>Invocation count time series</p>
    */
    @SerializedName("RequestCount")
    @Expose
    private CloudFunctionRequestCountPoint [] RequestCount;

    /**
    * <p>Execution duration (ms) time series</p>
    */
    @SerializedName("Duration")
    @Expose
    private CloudFunctionMaxAvgPoint [] Duration;

    /**
    * <p>Memory usage time series</p>
    */
    @SerializedName("MemUsage")
    @Expose
    private CloudFunctionMaxAvgPoint [] MemUsage;

    /**
    * <p>Resource usage time series</p>
    */
    @SerializedName("MemDuration")
    @Expose
    private CloudFunctionMemDurationPoint [] MemDuration;

    /**
    * <p>Status code distribution time series</p>
    */
    @SerializedName("StatusCode")
    @Expose
    private CloudFunctionStatusCodePoint [] StatusCode;

    /**
    * <p>Top list of request paths</p>
    */
    @SerializedName("PathTop")
    @Expose
    private CloudFunctionPathTopItem [] PathTop;

    /**
    * <p>Error rate time series</p>
    */
    @SerializedName("ErrorRate")
    @Expose
    private CloudFunctionErrorRatePoint [] ErrorRate;

    /**
     * Get <p>Invocation count time series</p> 
     * @return RequestCount <p>Invocation count time series</p>
     */
    public CloudFunctionRequestCountPoint [] getRequestCount() {
        return this.RequestCount;
    }

    /**
     * Set <p>Invocation count time series</p>
     * @param RequestCount <p>Invocation count time series</p>
     */
    public void setRequestCount(CloudFunctionRequestCountPoint [] RequestCount) {
        this.RequestCount = RequestCount;
    }

    /**
     * Get <p>Execution duration (ms) time series</p> 
     * @return Duration <p>Execution duration (ms) time series</p>
     */
    public CloudFunctionMaxAvgPoint [] getDuration() {
        return this.Duration;
    }

    /**
     * Set <p>Execution duration (ms) time series</p>
     * @param Duration <p>Execution duration (ms) time series</p>
     */
    public void setDuration(CloudFunctionMaxAvgPoint [] Duration) {
        this.Duration = Duration;
    }

    /**
     * Get <p>Memory usage time series</p> 
     * @return MemUsage <p>Memory usage time series</p>
     */
    public CloudFunctionMaxAvgPoint [] getMemUsage() {
        return this.MemUsage;
    }

    /**
     * Set <p>Memory usage time series</p>
     * @param MemUsage <p>Memory usage time series</p>
     */
    public void setMemUsage(CloudFunctionMaxAvgPoint [] MemUsage) {
        this.MemUsage = MemUsage;
    }

    /**
     * Get <p>Resource usage time series</p> 
     * @return MemDuration <p>Resource usage time series</p>
     */
    public CloudFunctionMemDurationPoint [] getMemDuration() {
        return this.MemDuration;
    }

    /**
     * Set <p>Resource usage time series</p>
     * @param MemDuration <p>Resource usage time series</p>
     */
    public void setMemDuration(CloudFunctionMemDurationPoint [] MemDuration) {
        this.MemDuration = MemDuration;
    }

    /**
     * Get <p>Status code distribution time series</p> 
     * @return StatusCode <p>Status code distribution time series</p>
     */
    public CloudFunctionStatusCodePoint [] getStatusCode() {
        return this.StatusCode;
    }

    /**
     * Set <p>Status code distribution time series</p>
     * @param StatusCode <p>Status code distribution time series</p>
     */
    public void setStatusCode(CloudFunctionStatusCodePoint [] StatusCode) {
        this.StatusCode = StatusCode;
    }

    /**
     * Get <p>Top list of request paths</p> 
     * @return PathTop <p>Top list of request paths</p>
     */
    public CloudFunctionPathTopItem [] getPathTop() {
        return this.PathTop;
    }

    /**
     * Set <p>Top list of request paths</p>
     * @param PathTop <p>Top list of request paths</p>
     */
    public void setPathTop(CloudFunctionPathTopItem [] PathTop) {
        this.PathTop = PathTop;
    }

    /**
     * Get <p>Error rate time series</p> 
     * @return ErrorRate <p>Error rate time series</p>
     */
    public CloudFunctionErrorRatePoint [] getErrorRate() {
        return this.ErrorRate;
    }

    /**
     * Set <p>Error rate time series</p>
     * @param ErrorRate <p>Error rate time series</p>
     */
    public void setErrorRate(CloudFunctionErrorRatePoint [] ErrorRate) {
        this.ErrorRate = ErrorRate;
    }

    public CloudFunctionMetricsSeries() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionMetricsSeries(CloudFunctionMetricsSeries source) {
        if (source.RequestCount != null) {
            this.RequestCount = new CloudFunctionRequestCountPoint[source.RequestCount.length];
            for (int i = 0; i < source.RequestCount.length; i++) {
                this.RequestCount[i] = new CloudFunctionRequestCountPoint(source.RequestCount[i]);
            }
        }
        if (source.Duration != null) {
            this.Duration = new CloudFunctionMaxAvgPoint[source.Duration.length];
            for (int i = 0; i < source.Duration.length; i++) {
                this.Duration[i] = new CloudFunctionMaxAvgPoint(source.Duration[i]);
            }
        }
        if (source.MemUsage != null) {
            this.MemUsage = new CloudFunctionMaxAvgPoint[source.MemUsage.length];
            for (int i = 0; i < source.MemUsage.length; i++) {
                this.MemUsage[i] = new CloudFunctionMaxAvgPoint(source.MemUsage[i]);
            }
        }
        if (source.MemDuration != null) {
            this.MemDuration = new CloudFunctionMemDurationPoint[source.MemDuration.length];
            for (int i = 0; i < source.MemDuration.length; i++) {
                this.MemDuration[i] = new CloudFunctionMemDurationPoint(source.MemDuration[i]);
            }
        }
        if (source.StatusCode != null) {
            this.StatusCode = new CloudFunctionStatusCodePoint[source.StatusCode.length];
            for (int i = 0; i < source.StatusCode.length; i++) {
                this.StatusCode[i] = new CloudFunctionStatusCodePoint(source.StatusCode[i]);
            }
        }
        if (source.PathTop != null) {
            this.PathTop = new CloudFunctionPathTopItem[source.PathTop.length];
            for (int i = 0; i < source.PathTop.length; i++) {
                this.PathTop[i] = new CloudFunctionPathTopItem(source.PathTop[i]);
            }
        }
        if (source.ErrorRate != null) {
            this.ErrorRate = new CloudFunctionErrorRatePoint[source.ErrorRate.length];
            for (int i = 0; i < source.ErrorRate.length; i++) {
                this.ErrorRate[i] = new CloudFunctionErrorRatePoint(source.ErrorRate[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "RequestCount.", this.RequestCount);
        this.setParamArrayObj(map, prefix + "Duration.", this.Duration);
        this.setParamArrayObj(map, prefix + "MemUsage.", this.MemUsage);
        this.setParamArrayObj(map, prefix + "MemDuration.", this.MemDuration);
        this.setParamArrayObj(map, prefix + "StatusCode.", this.StatusCode);
        this.setParamArrayObj(map, prefix + "PathTop.", this.PathTop);
        this.setParamArrayObj(map, prefix + "ErrorRate.", this.ErrorRate);

    }
}

