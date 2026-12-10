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

public class DescribeTimingFunctionRequestCountDataRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Start time in ISO 8601 format with timezone</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>End time in ISO 8601 format with timezone</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Time granularity: min, 5min, hour, day</p>
    */
    @SerializedName("Interval")
    @Expose
    private String Interval;

    /**
    * <p>Statistical region: global, mainland, overseas</p>
    */
    @SerializedName("Area")
    @Expose
    private String Area;

    /**
    * <p>Project ID</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Deployment environment slug</p>
    */
    @SerializedName("Env")
    @Expose
    private String Env;

    /**
    * <p>Specified domain list</p>
    */
    @SerializedName("Hosts")
    @Expose
    private String [] Hosts;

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
     * Get <p>Start time in ISO 8601 format with timezone</p> 
     * @return StartTime <p>Start time in ISO 8601 format with timezone</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Start time in ISO 8601 format with timezone</p>
     * @param StartTime <p>Start time in ISO 8601 format with timezone</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>End time in ISO 8601 format with timezone</p> 
     * @return EndTime <p>End time in ISO 8601 format with timezone</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>End time in ISO 8601 format with timezone</p>
     * @param EndTime <p>End time in ISO 8601 format with timezone</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Time granularity: min, 5min, hour, day</p> 
     * @return Interval <p>Time granularity: min, 5min, hour, day</p>
     */
    public String getInterval() {
        return this.Interval;
    }

    /**
     * Set <p>Time granularity: min, 5min, hour, day</p>
     * @param Interval <p>Time granularity: min, 5min, hour, day</p>
     */
    public void setInterval(String Interval) {
        this.Interval = Interval;
    }

    /**
     * Get <p>Statistical region: global, mainland, overseas</p> 
     * @return Area <p>Statistical region: global, mainland, overseas</p>
     */
    public String getArea() {
        return this.Area;
    }

    /**
     * Set <p>Statistical region: global, mainland, overseas</p>
     * @param Area <p>Statistical region: global, mainland, overseas</p>
     */
    public void setArea(String Area) {
        this.Area = Area;
    }

    /**
     * Get <p>Project ID</p> 
     * @return ProjectId <p>Project ID</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>Project ID</p>
     * @param ProjectId <p>Project ID</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Deployment environment slug</p> 
     * @return Env <p>Deployment environment slug</p>
     */
    public String getEnv() {
        return this.Env;
    }

    /**
     * Set <p>Deployment environment slug</p>
     * @param Env <p>Deployment environment slug</p>
     */
    public void setEnv(String Env) {
        this.Env = Env;
    }

    /**
     * Get <p>Specified domain list</p> 
     * @return Hosts <p>Specified domain list</p>
     */
    public String [] getHosts() {
        return this.Hosts;
    }

    /**
     * Set <p>Specified domain list</p>
     * @param Hosts <p>Specified domain list</p>
     */
    public void setHosts(String [] Hosts) {
        this.Hosts = Hosts;
    }

    public DescribeTimingFunctionRequestCountDataRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeTimingFunctionRequestCountDataRequest(DescribeTimingFunctionRequestCountDataRequest source) {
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
        if (source.Area != null) {
            this.Area = new String(source.Area);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Env != null) {
            this.Env = new String(source.Env);
        }
        if (source.Hosts != null) {
            this.Hosts = new String[source.Hosts.length];
            for (int i = 0; i < source.Hosts.length; i++) {
                this.Hosts[i] = new String(source.Hosts[i]);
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
        this.setParamSimple(map, prefix + "Area", this.Area);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Env", this.Env);
        this.setParamArraySimple(map, prefix + "Hosts.", this.Hosts);

    }
}

