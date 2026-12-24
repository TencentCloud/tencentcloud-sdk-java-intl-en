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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWTimeWindowRule extends AbstractModel {

    /**
    * <p>Time window rule name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Time window rule priority. If not specified, the default value 100 is used.</p>
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
    * <p>List of days when the rule takes effect. 1 indicates Monday and 7 indicates Sunday.</p>
    */
    @SerializedName("Weekdays")
    @Expose
    private Long [] Weekdays;

    /**
    * <p>Rule start time, in the format of HH:mm.</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>Rule end time, in the format of HH:mm.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Read-only. Indicates whether the current time in the gateway time zone matches the rule. This field is ignored when passed in a request.</p>
    */
    @SerializedName("CurrentHit")
    @Expose
    private Boolean CurrentHit;

    /**
     * Get <p>Time window rule name.</p> 
     * @return Name <p>Time window rule name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Time window rule name.</p>
     * @param Name <p>Time window rule name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Time window rule priority. If not specified, the default value 100 is used.</p> 
     * @return Priority <p>Time window rule priority. If not specified, the default value 100 is used.</p>
     */
    public Long getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>Time window rule priority. If not specified, the default value 100 is used.</p>
     * @param Priority <p>Time window rule priority. If not specified, the default value 100 is used.</p>
     */
    public void setPriority(Long Priority) {
        this.Priority = Priority;
    }

    /**
     * Get <p>List of days when the rule takes effect. 1 indicates Monday and 7 indicates Sunday.</p> 
     * @return Weekdays <p>List of days when the rule takes effect. 1 indicates Monday and 7 indicates Sunday.</p>
     */
    public Long [] getWeekdays() {
        return this.Weekdays;
    }

    /**
     * Set <p>List of days when the rule takes effect. 1 indicates Monday and 7 indicates Sunday.</p>
     * @param Weekdays <p>List of days when the rule takes effect. 1 indicates Monday and 7 indicates Sunday.</p>
     */
    public void setWeekdays(Long [] Weekdays) {
        this.Weekdays = Weekdays;
    }

    /**
     * Get <p>Rule start time, in the format of HH:mm.</p> 
     * @return StartTime <p>Rule start time, in the format of HH:mm.</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Rule start time, in the format of HH:mm.</p>
     * @param StartTime <p>Rule start time, in the format of HH:mm.</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Rule end time, in the format of HH:mm.</p> 
     * @return EndTime <p>Rule end time, in the format of HH:mm.</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Rule end time, in the format of HH:mm.</p>
     * @param EndTime <p>Rule end time, in the format of HH:mm.</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Read-only. Indicates whether the current time in the gateway time zone matches the rule. This field is ignored when passed in a request.</p> 
     * @return CurrentHit <p>Read-only. Indicates whether the current time in the gateway time zone matches the rule. This field is ignored when passed in a request.</p>
     */
    public Boolean getCurrentHit() {
        return this.CurrentHit;
    }

    /**
     * Set <p>Read-only. Indicates whether the current time in the gateway time zone matches the rule. This field is ignored when passed in a request.</p>
     * @param CurrentHit <p>Read-only. Indicates whether the current time in the gateway time zone matches the rule. This field is ignored when passed in a request.</p>
     */
    public void setCurrentHit(Boolean CurrentHit) {
        this.CurrentHit = CurrentHit;
    }

    public AIGWTimeWindowRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWTimeWindowRule(AIGWTimeWindowRule source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
        if (source.Weekdays != null) {
            this.Weekdays = new Long[source.Weekdays.length];
            for (int i = 0; i < source.Weekdays.length; i++) {
                this.Weekdays[i] = new Long(source.Weekdays[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.CurrentHit != null) {
            this.CurrentHit = new Boolean(source.CurrentHit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamArraySimple(map, prefix + "Weekdays.", this.Weekdays);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "CurrentHit", this.CurrentHit);

    }
}

