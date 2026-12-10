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

public class DescribeAgentMetricsByZoneRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Start time in Unix seconds (used together with EndTime; if not specified, TimeRange takes effect)</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>End time in Unix seconds</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>Quick time range: 15min, 30min, 1hour, 6hour, 24hour, 3day, 7day, 14day, 30day. Default: 24hour</p>
    */
    @SerializedName("TimeRange")
    @Expose
    private String TimeRange;

    /**
    * <p>Environment filter: all, production, preview. Default: all</p>
    */
    @SerializedName("Environment")
    @Expose
    private String Environment;

    /**
    * <p>Page number (starting from 0; Skipped records = Offset × Limit). Applies only to Projects details</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Maximum number of projects per page (1–100, default: 10). Applies only to Projects details</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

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
     * Get <p>Start time in Unix seconds (used together with EndTime; if not specified, TimeRange takes effect)</p> 
     * @return StartTime <p>Start time in Unix seconds (used together with EndTime; if not specified, TimeRange takes effect)</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Start time in Unix seconds (used together with EndTime; if not specified, TimeRange takes effect)</p>
     * @param StartTime <p>Start time in Unix seconds (used together with EndTime; if not specified, TimeRange takes effect)</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>End time in Unix seconds</p> 
     * @return EndTime <p>End time in Unix seconds</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>End time in Unix seconds</p>
     * @param EndTime <p>End time in Unix seconds</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Quick time range: 15min, 30min, 1hour, 6hour, 24hour, 3day, 7day, 14day, 30day. Default: 24hour</p> 
     * @return TimeRange <p>Quick time range: 15min, 30min, 1hour, 6hour, 24hour, 3day, 7day, 14day, 30day. Default: 24hour</p>
     */
    public String getTimeRange() {
        return this.TimeRange;
    }

    /**
     * Set <p>Quick time range: 15min, 30min, 1hour, 6hour, 24hour, 3day, 7day, 14day, 30day. Default: 24hour</p>
     * @param TimeRange <p>Quick time range: 15min, 30min, 1hour, 6hour, 24hour, 3day, 7day, 14day, 30day. Default: 24hour</p>
     */
    public void setTimeRange(String TimeRange) {
        this.TimeRange = TimeRange;
    }

    /**
     * Get <p>Environment filter: all, production, preview. Default: all</p> 
     * @return Environment <p>Environment filter: all, production, preview. Default: all</p>
     */
    public String getEnvironment() {
        return this.Environment;
    }

    /**
     * Set <p>Environment filter: all, production, preview. Default: all</p>
     * @param Environment <p>Environment filter: all, production, preview. Default: all</p>
     */
    public void setEnvironment(String Environment) {
        this.Environment = Environment;
    }

    /**
     * Get <p>Page number (starting from 0; Skipped records = Offset × Limit). Applies only to Projects details</p> 
     * @return Offset <p>Page number (starting from 0; Skipped records = Offset × Limit). Applies only to Projects details</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Page number (starting from 0; Skipped records = Offset × Limit). Applies only to Projects details</p>
     * @param Offset <p>Page number (starting from 0; Skipped records = Offset × Limit). Applies only to Projects details</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Maximum number of projects per page (1–100, default: 10). Applies only to Projects details</p> 
     * @return Limit <p>Maximum number of projects per page (1–100, default: 10). Applies only to Projects details</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of projects per page (1–100, default: 10). Applies only to Projects details</p>
     * @param Limit <p>Maximum number of projects per page (1–100, default: 10). Applies only to Projects details</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeAgentMetricsByZoneRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentMetricsByZoneRequest(DescribeAgentMetricsByZoneRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.TimeRange != null) {
            this.TimeRange = new String(source.TimeRange);
        }
        if (source.Environment != null) {
            this.Environment = new String(source.Environment);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "TimeRange", this.TimeRange);
        this.setParamSimple(map, prefix + "Environment", this.Environment);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

