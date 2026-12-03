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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAutoSnapshotPolicyRequest extends AbstractModel {

    /**
    * Snapshot repeat time point, 0-23, in hours.
    */
    @SerializedName("Hour")
    @Expose
    private String Hour;

    /**
    * Policy name. It supports up to 64 characters and can only include Chinese characters, letters, digits, underscores (_), or hyphens (-).
    */
    @SerializedName("PolicyName")
    @Expose
    private String PolicyName;

    /**
    * Snapshot repeat day, from Monday to Sunday. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays.
    */
    @SerializedName("DayOfWeek")
    @Expose
    private String DayOfWeek;

    /**
    * Snapshot retention period in days. Default value: 0, which indicates permanent retention.
    */
    @SerializedName("AliveDays")
    @Expose
    private Long AliveDays;

    /**
    * Snapshot repeats monthly. Select a day from 1 to 31, and a snapshot will be automatically created on that day each month. For example, 1 indicates the 1st day. Choose one among this parameter, DayOfWeek, and IntervalDays.
    */
    @SerializedName("DayOfMonth")
    @Expose
    private String DayOfMonth;

    /**
    * Interval in days. Choose one among this parameter, DayOfWeek, and DayOfMonth.
    */
    @SerializedName("IntervalDays")
    @Expose
    private Long IntervalDays;

    /**
    * Snapshot policy tag
    */
    @SerializedName("ResourceTags")
    @Expose
    private TagInfo [] ResourceTags;

    /**
     * Get Snapshot repeat time point, 0-23, in hours. 
     * @return Hour Snapshot repeat time point, 0-23, in hours.
     */
    public String getHour() {
        return this.Hour;
    }

    /**
     * Set Snapshot repeat time point, 0-23, in hours.
     * @param Hour Snapshot repeat time point, 0-23, in hours.
     */
    public void setHour(String Hour) {
        this.Hour = Hour;
    }

    /**
     * Get Policy name. It supports up to 64 characters and can only include Chinese characters, letters, digits, underscores (_), or hyphens (-). 
     * @return PolicyName Policy name. It supports up to 64 characters and can only include Chinese characters, letters, digits, underscores (_), or hyphens (-).
     */
    public String getPolicyName() {
        return this.PolicyName;
    }

    /**
     * Set Policy name. It supports up to 64 characters and can only include Chinese characters, letters, digits, underscores (_), or hyphens (-).
     * @param PolicyName Policy name. It supports up to 64 characters and can only include Chinese characters, letters, digits, underscores (_), or hyphens (-).
     */
    public void setPolicyName(String PolicyName) {
        this.PolicyName = PolicyName;
    }

    /**
     * Get Snapshot repeat day, from Monday to Sunday. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays. 
     * @return DayOfWeek Snapshot repeat day, from Monday to Sunday. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays.
     */
    public String getDayOfWeek() {
        return this.DayOfWeek;
    }

    /**
     * Set Snapshot repeat day, from Monday to Sunday. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays.
     * @param DayOfWeek Snapshot repeat day, from Monday to Sunday. 1 indicates Monday and 7 indicates Sunday. Choose one among this parameter, DayOfMonth, and IntervalDays.
     */
    public void setDayOfWeek(String DayOfWeek) {
        this.DayOfWeek = DayOfWeek;
    }

    /**
     * Get Snapshot retention period in days. Default value: 0, which indicates permanent retention. 
     * @return AliveDays Snapshot retention period in days. Default value: 0, which indicates permanent retention.
     */
    public Long getAliveDays() {
        return this.AliveDays;
    }

    /**
     * Set Snapshot retention period in days. Default value: 0, which indicates permanent retention.
     * @param AliveDays Snapshot retention period in days. Default value: 0, which indicates permanent retention.
     */
    public void setAliveDays(Long AliveDays) {
        this.AliveDays = AliveDays;
    }

    /**
     * Get Snapshot repeats monthly. Select a day from 1 to 31, and a snapshot will be automatically created on that day each month. For example, 1 indicates the 1st day. Choose one among this parameter, DayOfWeek, and IntervalDays. 
     * @return DayOfMonth Snapshot repeats monthly. Select a day from 1 to 31, and a snapshot will be automatically created on that day each month. For example, 1 indicates the 1st day. Choose one among this parameter, DayOfWeek, and IntervalDays.
     */
    public String getDayOfMonth() {
        return this.DayOfMonth;
    }

    /**
     * Set Snapshot repeats monthly. Select a day from 1 to 31, and a snapshot will be automatically created on that day each month. For example, 1 indicates the 1st day. Choose one among this parameter, DayOfWeek, and IntervalDays.
     * @param DayOfMonth Snapshot repeats monthly. Select a day from 1 to 31, and a snapshot will be automatically created on that day each month. For example, 1 indicates the 1st day. Choose one among this parameter, DayOfWeek, and IntervalDays.
     */
    public void setDayOfMonth(String DayOfMonth) {
        this.DayOfMonth = DayOfMonth;
    }

    /**
     * Get Interval in days. Choose one among this parameter, DayOfWeek, and DayOfMonth. 
     * @return IntervalDays Interval in days. Choose one among this parameter, DayOfWeek, and DayOfMonth.
     */
    public Long getIntervalDays() {
        return this.IntervalDays;
    }

    /**
     * Set Interval in days. Choose one among this parameter, DayOfWeek, and DayOfMonth.
     * @param IntervalDays Interval in days. Choose one among this parameter, DayOfWeek, and DayOfMonth.
     */
    public void setIntervalDays(Long IntervalDays) {
        this.IntervalDays = IntervalDays;
    }

    /**
     * Get Snapshot policy tag 
     * @return ResourceTags Snapshot policy tag
     */
    public TagInfo [] getResourceTags() {
        return this.ResourceTags;
    }

    /**
     * Set Snapshot policy tag
     * @param ResourceTags Snapshot policy tag
     */
    public void setResourceTags(TagInfo [] ResourceTags) {
        this.ResourceTags = ResourceTags;
    }

    public CreateAutoSnapshotPolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAutoSnapshotPolicyRequest(CreateAutoSnapshotPolicyRequest source) {
        if (source.Hour != null) {
            this.Hour = new String(source.Hour);
        }
        if (source.PolicyName != null) {
            this.PolicyName = new String(source.PolicyName);
        }
        if (source.DayOfWeek != null) {
            this.DayOfWeek = new String(source.DayOfWeek);
        }
        if (source.AliveDays != null) {
            this.AliveDays = new Long(source.AliveDays);
        }
        if (source.DayOfMonth != null) {
            this.DayOfMonth = new String(source.DayOfMonth);
        }
        if (source.IntervalDays != null) {
            this.IntervalDays = new Long(source.IntervalDays);
        }
        if (source.ResourceTags != null) {
            this.ResourceTags = new TagInfo[source.ResourceTags.length];
            for (int i = 0; i < source.ResourceTags.length; i++) {
                this.ResourceTags[i] = new TagInfo(source.ResourceTags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Hour", this.Hour);
        this.setParamSimple(map, prefix + "PolicyName", this.PolicyName);
        this.setParamSimple(map, prefix + "DayOfWeek", this.DayOfWeek);
        this.setParamSimple(map, prefix + "AliveDays", this.AliveDays);
        this.setParamSimple(map, prefix + "DayOfMonth", this.DayOfMonth);
        this.setParamSimple(map, prefix + "IntervalDays", this.IntervalDays);
        this.setParamArrayObj(map, prefix + "ResourceTags.", this.ResourceTags);

    }
}

