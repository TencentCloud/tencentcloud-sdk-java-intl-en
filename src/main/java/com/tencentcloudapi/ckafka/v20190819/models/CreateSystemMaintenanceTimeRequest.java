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
package com.tencentcloudapi.ckafka.v20190819.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateSystemMaintenanceTimeRequest extends AbstractModel {

    /**
    * <p>Id of the ckafka cluster instance</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Continuous maintenance duration, 1-24 hours</p>
    */
    @SerializedName("Duration")
    @Expose
    private Long Duration;

    /**
    * <p>Maintenance duration. The first digit represents Monday. 0 indicates no maintenance, and 1 indicates maintenance.</p>
    */
    @SerializedName("Week")
    @Expose
    private Long [] Week;

    /**
    * <p>Daily maintenance window start time</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
     * Get <p>Id of the ckafka cluster instance</p> 
     * @return InstanceId <p>Id of the ckafka cluster instance</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>Id of the ckafka cluster instance</p>
     * @param InstanceId <p>Id of the ckafka cluster instance</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>Continuous maintenance duration, 1-24 hours</p> 
     * @return Duration <p>Continuous maintenance duration, 1-24 hours</p>
     */
    public Long getDuration() {
        return this.Duration;
    }

    /**
     * Set <p>Continuous maintenance duration, 1-24 hours</p>
     * @param Duration <p>Continuous maintenance duration, 1-24 hours</p>
     */
    public void setDuration(Long Duration) {
        this.Duration = Duration;
    }

    /**
     * Get <p>Maintenance duration. The first digit represents Monday. 0 indicates no maintenance, and 1 indicates maintenance.</p> 
     * @return Week <p>Maintenance duration. The first digit represents Monday. 0 indicates no maintenance, and 1 indicates maintenance.</p>
     */
    public Long [] getWeek() {
        return this.Week;
    }

    /**
     * Set <p>Maintenance duration. The first digit represents Monday. 0 indicates no maintenance, and 1 indicates maintenance.</p>
     * @param Week <p>Maintenance duration. The first digit represents Monday. 0 indicates no maintenance, and 1 indicates maintenance.</p>
     */
    public void setWeek(Long [] Week) {
        this.Week = Week;
    }

    /**
     * Get <p>Daily maintenance window start time</p> 
     * @return StartTime <p>Daily maintenance window start time</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Daily maintenance window start time</p>
     * @param StartTime <p>Daily maintenance window start time</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    public CreateSystemMaintenanceTimeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateSystemMaintenanceTimeRequest(CreateSystemMaintenanceTimeRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Duration != null) {
            this.Duration = new Long(source.Duration);
        }
        if (source.Week != null) {
            this.Week = new Long[source.Week.length];
            for (int i = 0; i < source.Week.length; i++) {
                this.Week[i] = new Long(source.Week[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Duration", this.Duration);
        this.setParamArraySimple(map, prefix + "Week.", this.Week);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);

    }
}

