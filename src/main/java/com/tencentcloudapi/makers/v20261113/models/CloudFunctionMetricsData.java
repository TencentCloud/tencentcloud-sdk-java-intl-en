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

public class CloudFunctionMetricsData extends AbstractModel {

    /**
    * <p>Aggregation granularity: 5min, hour, and day</p>
    */
    @SerializedName("Interval")
    @Expose
    private String Interval;

    /**
    * <p>Site region: mainland or intl</p>
    */
    @SerializedName("Site")
    @Expose
    private String Site;

    /**
    * <p>Project type echo: cloud_function or agent. If not passed, the value is null</p>
    */
    @SerializedName("ProjectType")
    @Expose
    private String ProjectType;

    /**
    * <p>Query scope</p>
    */
    @SerializedName("Scope")
    @Expose
    private CloudFunctionMetricsScope Scope;

    /**
    * <p>Aligned query start UTC millisecond timestamp</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>Aligned query end UTC millisecond timestamp</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>Time series data of each metric</p>
    */
    @SerializedName("Series")
    @Expose
    private CloudFunctionMetricsSeries Series;

    /**
     * Get <p>Aggregation granularity: 5min, hour, and day</p> 
     * @return Interval <p>Aggregation granularity: 5min, hour, and day</p>
     */
    public String getInterval() {
        return this.Interval;
    }

    /**
     * Set <p>Aggregation granularity: 5min, hour, and day</p>
     * @param Interval <p>Aggregation granularity: 5min, hour, and day</p>
     */
    public void setInterval(String Interval) {
        this.Interval = Interval;
    }

    /**
     * Get <p>Site region: mainland or intl</p> 
     * @return Site <p>Site region: mainland or intl</p>
     */
    public String getSite() {
        return this.Site;
    }

    /**
     * Set <p>Site region: mainland or intl</p>
     * @param Site <p>Site region: mainland or intl</p>
     */
    public void setSite(String Site) {
        this.Site = Site;
    }

    /**
     * Get <p>Project type echo: cloud_function or agent. If not passed, the value is null</p> 
     * @return ProjectType <p>Project type echo: cloud_function or agent. If not passed, the value is null</p>
     */
    public String getProjectType() {
        return this.ProjectType;
    }

    /**
     * Set <p>Project type echo: cloud_function or agent. If not passed, the value is null</p>
     * @param ProjectType <p>Project type echo: cloud_function or agent. If not passed, the value is null</p>
     */
    public void setProjectType(String ProjectType) {
        this.ProjectType = ProjectType;
    }

    /**
     * Get <p>Query scope</p> 
     * @return Scope <p>Query scope</p>
     */
    public CloudFunctionMetricsScope getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Query scope</p>
     * @param Scope <p>Query scope</p>
     */
    public void setScope(CloudFunctionMetricsScope Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>Aligned query start UTC millisecond timestamp</p> 
     * @return StartTime <p>Aligned query start UTC millisecond timestamp</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Aligned query start UTC millisecond timestamp</p>
     * @param StartTime <p>Aligned query start UTC millisecond timestamp</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Aligned query end UTC millisecond timestamp</p> 
     * @return EndTime <p>Aligned query end UTC millisecond timestamp</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Aligned query end UTC millisecond timestamp</p>
     * @param EndTime <p>Aligned query end UTC millisecond timestamp</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Time series data of each metric</p> 
     * @return Series <p>Time series data of each metric</p>
     */
    public CloudFunctionMetricsSeries getSeries() {
        return this.Series;
    }

    /**
     * Set <p>Time series data of each metric</p>
     * @param Series <p>Time series data of each metric</p>
     */
    public void setSeries(CloudFunctionMetricsSeries Series) {
        this.Series = Series;
    }

    public CloudFunctionMetricsData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionMetricsData(CloudFunctionMetricsData source) {
        if (source.Interval != null) {
            this.Interval = new String(source.Interval);
        }
        if (source.Site != null) {
            this.Site = new String(source.Site);
        }
        if (source.ProjectType != null) {
            this.ProjectType = new String(source.ProjectType);
        }
        if (source.Scope != null) {
            this.Scope = new CloudFunctionMetricsScope(source.Scope);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.Series != null) {
            this.Series = new CloudFunctionMetricsSeries(source.Series);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Interval", this.Interval);
        this.setParamSimple(map, prefix + "Site", this.Site);
        this.setParamSimple(map, prefix + "ProjectType", this.ProjectType);
        this.setParamObj(map, prefix + "Scope.", this.Scope);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamObj(map, prefix + "Series.", this.Series);

    }
}

