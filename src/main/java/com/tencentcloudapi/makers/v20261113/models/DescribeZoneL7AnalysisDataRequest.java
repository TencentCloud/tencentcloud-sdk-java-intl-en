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

public class DescribeZoneL7AnalysisDataRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Start time in ISO 8601 format with a time zone, for example, 2026-12-08T15:00:00+08:00. The maximum span is 32 days.</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>End time in ISO 8601 format with a time zone</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Time granularity: min, 5min, hour, and day</p>
    */
    @SerializedName("Interval")
    @Expose
    private String Interval;

    /**
    * <p>List of metric names, such as l7Flow_flux, l7Flow_request, and l7Flow_bandwidth</p>
    */
    @SerializedName("MetricNames")
    @Expose
    private String [] MetricNames;

    /**
     * Get <p>Makers site ID</p> 
     * @return ZoneId <p>Makers site ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers site ID</p>
     * @param ZoneId <p>Makers site ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Start time in ISO 8601 format with a time zone, for example, 2026-12-08T15:00:00+08:00. The maximum span is 32 days.</p> 
     * @return StartTime <p>Start time in ISO 8601 format with a time zone, for example, 2026-12-08T15:00:00+08:00. The maximum span is 32 days.</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Start time in ISO 8601 format with a time zone, for example, 2026-12-08T15:00:00+08:00. The maximum span is 32 days.</p>
     * @param StartTime <p>Start time in ISO 8601 format with a time zone, for example, 2026-12-08T15:00:00+08:00. The maximum span is 32 days.</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>End time in ISO 8601 format with a time zone</p> 
     * @return EndTime <p>End time in ISO 8601 format with a time zone</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>End time in ISO 8601 format with a time zone</p>
     * @param EndTime <p>End time in ISO 8601 format with a time zone</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Time granularity: min, 5min, hour, and day</p> 
     * @return Interval <p>Time granularity: min, 5min, hour, and day</p>
     */
    public String getInterval() {
        return this.Interval;
    }

    /**
     * Set <p>Time granularity: min, 5min, hour, and day</p>
     * @param Interval <p>Time granularity: min, 5min, hour, and day</p>
     */
    public void setInterval(String Interval) {
        this.Interval = Interval;
    }

    /**
     * Get <p>List of metric names, such as l7Flow_flux, l7Flow_request, and l7Flow_bandwidth</p> 
     * @return MetricNames <p>List of metric names, such as l7Flow_flux, l7Flow_request, and l7Flow_bandwidth</p>
     */
    public String [] getMetricNames() {
        return this.MetricNames;
    }

    /**
     * Set <p>List of metric names, such as l7Flow_flux, l7Flow_request, and l7Flow_bandwidth</p>
     * @param MetricNames <p>List of metric names, such as l7Flow_flux, l7Flow_request, and l7Flow_bandwidth</p>
     */
    public void setMetricNames(String [] MetricNames) {
        this.MetricNames = MetricNames;
    }

    public DescribeZoneL7AnalysisDataRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeZoneL7AnalysisDataRequest(DescribeZoneL7AnalysisDataRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Interval != null) {
            this.Interval = new String(source.Interval);
        }
        if (source.MetricNames != null) {
            this.MetricNames = new String[source.MetricNames.length];
            for (int i = 0; i < source.MetricNames.length; i++) {
                this.MetricNames[i] = new String(source.MetricNames[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Interval", this.Interval);
        this.setParamArraySimple(map, prefix + "MetricNames.", this.MetricNames);

    }
}

