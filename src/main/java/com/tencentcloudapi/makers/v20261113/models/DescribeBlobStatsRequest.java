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

public class DescribeBlobStatsRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Aggregation granularity: 5min, 1hour, or 1day</p>
    */
    @SerializedName("Granularity")
    @Expose
    private String Granularity;

    /**
    * <p>UTC start time in the format of YYYY-MM-DD HH:mm:ss</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>UTC end time in the format of YYYY-MM-DD HH:mm:ss</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Project ID. If not specified, data is aggregated by site.</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Timezone offset in minutes. Positive values indicate east of UTC. For example, the offset for UTC+8 is 480.</p>
    */
    @SerializedName("TimezoneOffset")
    @Expose
    private Long TimezoneOffset;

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
     * Get <p>Aggregation granularity: 5min, 1hour, or 1day</p> 
     * @return Granularity <p>Aggregation granularity: 5min, 1hour, or 1day</p>
     */
    public String getGranularity() {
        return this.Granularity;
    }

    /**
     * Set <p>Aggregation granularity: 5min, 1hour, or 1day</p>
     * @param Granularity <p>Aggregation granularity: 5min, 1hour, or 1day</p>
     */
    public void setGranularity(String Granularity) {
        this.Granularity = Granularity;
    }

    /**
     * Get <p>UTC start time in the format of YYYY-MM-DD HH:mm:ss</p> 
     * @return StartTime <p>UTC start time in the format of YYYY-MM-DD HH:mm:ss</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>UTC start time in the format of YYYY-MM-DD HH:mm:ss</p>
     * @param StartTime <p>UTC start time in the format of YYYY-MM-DD HH:mm:ss</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>UTC end time in the format of YYYY-MM-DD HH:mm:ss</p> 
     * @return EndTime <p>UTC end time in the format of YYYY-MM-DD HH:mm:ss</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>UTC end time in the format of YYYY-MM-DD HH:mm:ss</p>
     * @param EndTime <p>UTC end time in the format of YYYY-MM-DD HH:mm:ss</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Project ID. If not specified, data is aggregated by site.</p> 
     * @return ProjectId <p>Project ID. If not specified, data is aggregated by site.</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>Project ID. If not specified, data is aggregated by site.</p>
     * @param ProjectId <p>Project ID. If not specified, data is aggregated by site.</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Timezone offset in minutes. Positive values indicate east of UTC. For example, the offset for UTC+8 is 480.</p> 
     * @return TimezoneOffset <p>Timezone offset in minutes. Positive values indicate east of UTC. For example, the offset for UTC+8 is 480.</p>
     */
    public Long getTimezoneOffset() {
        return this.TimezoneOffset;
    }

    /**
     * Set <p>Timezone offset in minutes. Positive values indicate east of UTC. For example, the offset for UTC+8 is 480.</p>
     * @param TimezoneOffset <p>Timezone offset in minutes. Positive values indicate east of UTC. For example, the offset for UTC+8 is 480.</p>
     */
    public void setTimezoneOffset(Long TimezoneOffset) {
        this.TimezoneOffset = TimezoneOffset;
    }

    public DescribeBlobStatsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBlobStatsRequest(DescribeBlobStatsRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.Granularity != null) {
            this.Granularity = new String(source.Granularity);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.TimezoneOffset != null) {
            this.TimezoneOffset = new Long(source.TimezoneOffset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "Granularity", this.Granularity);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "TimezoneOffset", this.TimezoneOffset);

    }
}

