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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MetaCollectTriggerConfig extends AbstractModel {

    /**
    * <p>Cycle type. Required. Valid values:</p><ul><li>ONE_TIME_CYCLE: one-time (not triggered periodically; it runs once immediately upon creation, and CrontabExpression is not specified)</li><li>HOUR_CYCLE: hourly, with CrontabExpression in the format of 0 30 * * * ?</li><li>DAY_CYCLE: daily, with CrontabExpression in the format of 0 0 2 * * ?</li><li>WEEK_CYCLE: weekly, with CrontabExpression in the format of 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE: monthly, with CrontabExpression in the format of 0 0 2 1,15,L * ?</li></ul><p>Minute-level and year-level cycles are not supported. The minimum trigger interval is 1 hour.</p>
    */
    @SerializedName("CycleType")
    @Expose
    private String CycleType;

    /**
    * <p>Configuration method. Optional. Only COMMON (regular, with the cycle configured by CycleType) is supported. If not specified, COMMON is used by default.</p>
    */
    @SerializedName("ConfigMode")
    @Expose
    private String ConfigMode;

    /**
    * <p>Cron expression (Quartz 6 fields: second minute hour day month week). Required when CycleType is not ONE_TIME_CYCLE. It must be consistent with CycleType and the details of Minute / Hour / WeekDays / MonthDays.</p>
    */
    @SerializedName("CrontabExpression")
    @Expose
    private String CrontabExpression;

    /**
    * <p>Scheduling time zone (IANA time zone name). Optional, for example, Asia/Shanghai or UTC. If not specified, Asia/Shanghai is used by default.</p>
    */
    @SerializedName("SchedulerTimeZone")
    @Expose
    private String SchedulerTimeZone;

    /**
    * <p>Start time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit.</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>End time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit. If not 0, it must be greater than StartTime.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Cycle details - minute (0-59). Optional. Used for frontend display when CycleType is HOUR_CYCLE. It must be consistent with the minute field of CrontabExpression.</p>
    */
    @SerializedName("Minute")
    @Expose
    private Long Minute;

    /**
    * <p>Cycle details - hour (0-23). Optional. Used for frontend display when CycleType is DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE. It must be consistent with the hour field of CrontabExpression.</p>
    */
    @SerializedName("Hour")
    @Expose
    private Long Hour;

    /**
    * <p>Cycle details - day of week. Optional. Used for frontend display when CycleType is WEEK_CYCLE. Valid values: 1-7 (1=Monday ... 7=Sunday). It must be consistent with the week field of CrontabExpression.</p>
    */
    @SerializedName("WeekDays")
    @Expose
    private Long [] WeekDays;

    /**
    * <p>Cycle details - day of month. Optional. Used for frontend display when CycleType is MONTH_CYCLE. Valid values: 1-31. -1 indicates the end of the month (L in Cron). It must be consistent with the day field of CrontabExpression.</p>
    */
    @SerializedName("MonthDays")
    @Expose
    private Long [] MonthDays;

    /**
     * Get <p>Cycle type. Required. Valid values:</p><ul><li>ONE_TIME_CYCLE: one-time (not triggered periodically; it runs once immediately upon creation, and CrontabExpression is not specified)</li><li>HOUR_CYCLE: hourly, with CrontabExpression in the format of 0 30 * * * ?</li><li>DAY_CYCLE: daily, with CrontabExpression in the format of 0 0 2 * * ?</li><li>WEEK_CYCLE: weekly, with CrontabExpression in the format of 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE: monthly, with CrontabExpression in the format of 0 0 2 1,15,L * ?</li></ul><p>Minute-level and year-level cycles are not supported. The minimum trigger interval is 1 hour.</p> 
     * @return CycleType <p>Cycle type. Required. Valid values:</p><ul><li>ONE_TIME_CYCLE: one-time (not triggered periodically; it runs once immediately upon creation, and CrontabExpression is not specified)</li><li>HOUR_CYCLE: hourly, with CrontabExpression in the format of 0 30 * * * ?</li><li>DAY_CYCLE: daily, with CrontabExpression in the format of 0 0 2 * * ?</li><li>WEEK_CYCLE: weekly, with CrontabExpression in the format of 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE: monthly, with CrontabExpression in the format of 0 0 2 1,15,L * ?</li></ul><p>Minute-level and year-level cycles are not supported. The minimum trigger interval is 1 hour.</p>
     */
    public String getCycleType() {
        return this.CycleType;
    }

    /**
     * Set <p>Cycle type. Required. Valid values:</p><ul><li>ONE_TIME_CYCLE: one-time (not triggered periodically; it runs once immediately upon creation, and CrontabExpression is not specified)</li><li>HOUR_CYCLE: hourly, with CrontabExpression in the format of 0 30 * * * ?</li><li>DAY_CYCLE: daily, with CrontabExpression in the format of 0 0 2 * * ?</li><li>WEEK_CYCLE: weekly, with CrontabExpression in the format of 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE: monthly, with CrontabExpression in the format of 0 0 2 1,15,L * ?</li></ul><p>Minute-level and year-level cycles are not supported. The minimum trigger interval is 1 hour.</p>
     * @param CycleType <p>Cycle type. Required. Valid values:</p><ul><li>ONE_TIME_CYCLE: one-time (not triggered periodically; it runs once immediately upon creation, and CrontabExpression is not specified)</li><li>HOUR_CYCLE: hourly, with CrontabExpression in the format of 0 30 * * * ?</li><li>DAY_CYCLE: daily, with CrontabExpression in the format of 0 0 2 * * ?</li><li>WEEK_CYCLE: weekly, with CrontabExpression in the format of 0 0 2 ? * MON,THU</li><li>MONTH_CYCLE: monthly, with CrontabExpression in the format of 0 0 2 1,15,L * ?</li></ul><p>Minute-level and year-level cycles are not supported. The minimum trigger interval is 1 hour.</p>
     */
    public void setCycleType(String CycleType) {
        this.CycleType = CycleType;
    }

    /**
     * Get <p>Configuration method. Optional. Only COMMON (regular, with the cycle configured by CycleType) is supported. If not specified, COMMON is used by default.</p> 
     * @return ConfigMode <p>Configuration method. Optional. Only COMMON (regular, with the cycle configured by CycleType) is supported. If not specified, COMMON is used by default.</p>
     */
    public String getConfigMode() {
        return this.ConfigMode;
    }

    /**
     * Set <p>Configuration method. Optional. Only COMMON (regular, with the cycle configured by CycleType) is supported. If not specified, COMMON is used by default.</p>
     * @param ConfigMode <p>Configuration method. Optional. Only COMMON (regular, with the cycle configured by CycleType) is supported. If not specified, COMMON is used by default.</p>
     */
    public void setConfigMode(String ConfigMode) {
        this.ConfigMode = ConfigMode;
    }

    /**
     * Get <p>Cron expression (Quartz 6 fields: second minute hour day month week). Required when CycleType is not ONE_TIME_CYCLE. It must be consistent with CycleType and the details of Minute / Hour / WeekDays / MonthDays.</p> 
     * @return CrontabExpression <p>Cron expression (Quartz 6 fields: second minute hour day month week). Required when CycleType is not ONE_TIME_CYCLE. It must be consistent with CycleType and the details of Minute / Hour / WeekDays / MonthDays.</p>
     */
    public String getCrontabExpression() {
        return this.CrontabExpression;
    }

    /**
     * Set <p>Cron expression (Quartz 6 fields: second minute hour day month week). Required when CycleType is not ONE_TIME_CYCLE. It must be consistent with CycleType and the details of Minute / Hour / WeekDays / MonthDays.</p>
     * @param CrontabExpression <p>Cron expression (Quartz 6 fields: second minute hour day month week). Required when CycleType is not ONE_TIME_CYCLE. It must be consistent with CycleType and the details of Minute / Hour / WeekDays / MonthDays.</p>
     */
    public void setCrontabExpression(String CrontabExpression) {
        this.CrontabExpression = CrontabExpression;
    }

    /**
     * Get <p>Scheduling time zone (IANA time zone name). Optional, for example, Asia/Shanghai or UTC. If not specified, Asia/Shanghai is used by default.</p> 
     * @return SchedulerTimeZone <p>Scheduling time zone (IANA time zone name). Optional, for example, Asia/Shanghai or UTC. If not specified, Asia/Shanghai is used by default.</p>
     */
    public String getSchedulerTimeZone() {
        return this.SchedulerTimeZone;
    }

    /**
     * Set <p>Scheduling time zone (IANA time zone name). Optional, for example, Asia/Shanghai or UTC. If not specified, Asia/Shanghai is used by default.</p>
     * @param SchedulerTimeZone <p>Scheduling time zone (IANA time zone name). Optional, for example, Asia/Shanghai or UTC. If not specified, Asia/Shanghai is used by default.</p>
     */
    public void setSchedulerTimeZone(String SchedulerTimeZone) {
        this.SchedulerTimeZone = SchedulerTimeZone;
    }

    /**
     * Get <p>Start time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit.</p> 
     * @return StartTime <p>Start time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit.</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Start time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit.</p>
     * @param StartTime <p>Start time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit.</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>End time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit. If not 0, it must be greater than StartTime.</p> 
     * @return EndTime <p>End time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit. If not 0, it must be greater than StartTime.</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>End time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit. If not 0, it must be greater than StartTime.</p>
     * @param EndTime <p>End time when the schedule takes effect (timestamp in milliseconds). Optional. 0 indicates no limit. If not 0, it must be greater than StartTime.</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Cycle details - minute (0-59). Optional. Used for frontend display when CycleType is HOUR_CYCLE. It must be consistent with the minute field of CrontabExpression.</p> 
     * @return Minute <p>Cycle details - minute (0-59). Optional. Used for frontend display when CycleType is HOUR_CYCLE. It must be consistent with the minute field of CrontabExpression.</p>
     */
    public Long getMinute() {
        return this.Minute;
    }

    /**
     * Set <p>Cycle details - minute (0-59). Optional. Used for frontend display when CycleType is HOUR_CYCLE. It must be consistent with the minute field of CrontabExpression.</p>
     * @param Minute <p>Cycle details - minute (0-59). Optional. Used for frontend display when CycleType is HOUR_CYCLE. It must be consistent with the minute field of CrontabExpression.</p>
     */
    public void setMinute(Long Minute) {
        this.Minute = Minute;
    }

    /**
     * Get <p>Cycle details - hour (0-23). Optional. Used for frontend display when CycleType is DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE. It must be consistent with the hour field of CrontabExpression.</p> 
     * @return Hour <p>Cycle details - hour (0-23). Optional. Used for frontend display when CycleType is DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE. It must be consistent with the hour field of CrontabExpression.</p>
     */
    public Long getHour() {
        return this.Hour;
    }

    /**
     * Set <p>Cycle details - hour (0-23). Optional. Used for frontend display when CycleType is DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE. It must be consistent with the hour field of CrontabExpression.</p>
     * @param Hour <p>Cycle details - hour (0-23). Optional. Used for frontend display when CycleType is DAY_CYCLE / WEEK_CYCLE / MONTH_CYCLE. It must be consistent with the hour field of CrontabExpression.</p>
     */
    public void setHour(Long Hour) {
        this.Hour = Hour;
    }

    /**
     * Get <p>Cycle details - day of week. Optional. Used for frontend display when CycleType is WEEK_CYCLE. Valid values: 1-7 (1=Monday ... 7=Sunday). It must be consistent with the week field of CrontabExpression.</p> 
     * @return WeekDays <p>Cycle details - day of week. Optional. Used for frontend display when CycleType is WEEK_CYCLE. Valid values: 1-7 (1=Monday ... 7=Sunday). It must be consistent with the week field of CrontabExpression.</p>
     */
    public Long [] getWeekDays() {
        return this.WeekDays;
    }

    /**
     * Set <p>Cycle details - day of week. Optional. Used for frontend display when CycleType is WEEK_CYCLE. Valid values: 1-7 (1=Monday ... 7=Sunday). It must be consistent with the week field of CrontabExpression.</p>
     * @param WeekDays <p>Cycle details - day of week. Optional. Used for frontend display when CycleType is WEEK_CYCLE. Valid values: 1-7 (1=Monday ... 7=Sunday). It must be consistent with the week field of CrontabExpression.</p>
     */
    public void setWeekDays(Long [] WeekDays) {
        this.WeekDays = WeekDays;
    }

    /**
     * Get <p>Cycle details - day of month. Optional. Used for frontend display when CycleType is MONTH_CYCLE. Valid values: 1-31. -1 indicates the end of the month (L in Cron). It must be consistent with the day field of CrontabExpression.</p> 
     * @return MonthDays <p>Cycle details - day of month. Optional. Used for frontend display when CycleType is MONTH_CYCLE. Valid values: 1-31. -1 indicates the end of the month (L in Cron). It must be consistent with the day field of CrontabExpression.</p>
     */
    public Long [] getMonthDays() {
        return this.MonthDays;
    }

    /**
     * Set <p>Cycle details - day of month. Optional. Used for frontend display when CycleType is MONTH_CYCLE. Valid values: 1-31. -1 indicates the end of the month (L in Cron). It must be consistent with the day field of CrontabExpression.</p>
     * @param MonthDays <p>Cycle details - day of month. Optional. Used for frontend display when CycleType is MONTH_CYCLE. Valid values: 1-31. -1 indicates the end of the month (L in Cron). It must be consistent with the day field of CrontabExpression.</p>
     */
    public void setMonthDays(Long [] MonthDays) {
        this.MonthDays = MonthDays;
    }

    public MetaCollectTriggerConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MetaCollectTriggerConfig(MetaCollectTriggerConfig source) {
        if (source.CycleType != null) {
            this.CycleType = new String(source.CycleType);
        }
        if (source.ConfigMode != null) {
            this.ConfigMode = new String(source.ConfigMode);
        }
        if (source.CrontabExpression != null) {
            this.CrontabExpression = new String(source.CrontabExpression);
        }
        if (source.SchedulerTimeZone != null) {
            this.SchedulerTimeZone = new String(source.SchedulerTimeZone);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Minute != null) {
            this.Minute = new Long(source.Minute);
        }
        if (source.Hour != null) {
            this.Hour = new Long(source.Hour);
        }
        if (source.WeekDays != null) {
            this.WeekDays = new Long[source.WeekDays.length];
            for (int i = 0; i < source.WeekDays.length; i++) {
                this.WeekDays[i] = new Long(source.WeekDays[i]);
            }
        }
        if (source.MonthDays != null) {
            this.MonthDays = new Long[source.MonthDays.length];
            for (int i = 0; i < source.MonthDays.length; i++) {
                this.MonthDays[i] = new Long(source.MonthDays[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CycleType", this.CycleType);
        this.setParamSimple(map, prefix + "ConfigMode", this.ConfigMode);
        this.setParamSimple(map, prefix + "CrontabExpression", this.CrontabExpression);
        this.setParamSimple(map, prefix + "SchedulerTimeZone", this.SchedulerTimeZone);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Minute", this.Minute);
        this.setParamSimple(map, prefix + "Hour", this.Hour);
        this.setParamArraySimple(map, prefix + "WeekDays.", this.WeekDays);
        this.setParamArraySimple(map, prefix + "MonthDays.", this.MonthDays);

    }
}

