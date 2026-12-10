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

public class DimensionTypeParamVO extends AbstractModel {

    /**
    * Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
    */
    @SerializedName("WindowUnit")
    @Expose
    private Long WindowUnit;

    /**
    * Time format
    */
    @SerializedName("TimeFormat")
    @Expose
    private String TimeFormat;

    /**
    * Time precision: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
    */
    @SerializedName("TimePrecision")
    @Expose
    private Long TimePrecision;

    /**
    * Dictionary ID
    */
    @SerializedName("DictCodeId")
    @Expose
    private String DictCodeId;

    /**
    * Whether it is the start time
    */
    @SerializedName("IsStart")
    @Expose
    private Boolean IsStart;

    /**
    * Whether it is the end time
    */
    @SerializedName("IsEnd")
    @Expose
    private Boolean IsEnd;

    /**
    * List of dictionary entries
    */
    @SerializedName("DictItems")
    @Expose
    private DictItemVO [] DictItems;

    /**
     * Get Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW 
     * @return WindowUnit Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
     */
    public Long getWindowUnit() {
        return this.WindowUnit;
    }

    /**
     * Set Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
     * @param WindowUnit Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW
     */
    public void setWindowUnit(Long WindowUnit) {
        this.WindowUnit = WindowUnit;
    }

    /**
     * Get Time format 
     * @return TimeFormat Time format
     */
    public String getTimeFormat() {
        return this.TimeFormat;
    }

    /**
     * Set Time format
     * @param TimeFormat Time format
     */
    public void setTimeFormat(String TimeFormat) {
        this.TimeFormat = TimeFormat;
    }

    /**
     * Get Time precision: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW 
     * @return TimePrecision Time precision: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
     */
    public Long getTimePrecision() {
        return this.TimePrecision;
    }

    /**
     * Set Time precision: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
     * @param TimePrecision Time precision: 1-YEAR 2-MONTH 3-DAY 4-HOUR 5-MINUTE 6-SECOND 7-MILLISECOND 8-WEEK 9-QUARTER -999-UNKNOW
     */
    public void setTimePrecision(Long TimePrecision) {
        this.TimePrecision = TimePrecision;
    }

    /**
     * Get Dictionary ID 
     * @return DictCodeId Dictionary ID
     */
    public String getDictCodeId() {
        return this.DictCodeId;
    }

    /**
     * Set Dictionary ID
     * @param DictCodeId Dictionary ID
     */
    public void setDictCodeId(String DictCodeId) {
        this.DictCodeId = DictCodeId;
    }

    /**
     * Get Whether it is the start time 
     * @return IsStart Whether it is the start time
     */
    public Boolean getIsStart() {
        return this.IsStart;
    }

    /**
     * Set Whether it is the start time
     * @param IsStart Whether it is the start time
     */
    public void setIsStart(Boolean IsStart) {
        this.IsStart = IsStart;
    }

    /**
     * Get Whether it is the end time 
     * @return IsEnd Whether it is the end time
     */
    public Boolean getIsEnd() {
        return this.IsEnd;
    }

    /**
     * Set Whether it is the end time
     * @param IsEnd Whether it is the end time
     */
    public void setIsEnd(Boolean IsEnd) {
        this.IsEnd = IsEnd;
    }

    /**
     * Get List of dictionary entries 
     * @return DictItems List of dictionary entries
     */
    public DictItemVO [] getDictItems() {
        return this.DictItems;
    }

    /**
     * Set List of dictionary entries
     * @param DictItems List of dictionary entries
     */
    public void setDictItems(DictItemVO [] DictItems) {
        this.DictItems = DictItems;
    }

    public DimensionTypeParamVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DimensionTypeParamVO(DimensionTypeParamVO source) {
        if (source.WindowUnit != null) {
            this.WindowUnit = new Long(source.WindowUnit);
        }
        if (source.TimeFormat != null) {
            this.TimeFormat = new String(source.TimeFormat);
        }
        if (source.TimePrecision != null) {
            this.TimePrecision = new Long(source.TimePrecision);
        }
        if (source.DictCodeId != null) {
            this.DictCodeId = new String(source.DictCodeId);
        }
        if (source.IsStart != null) {
            this.IsStart = new Boolean(source.IsStart);
        }
        if (source.IsEnd != null) {
            this.IsEnd = new Boolean(source.IsEnd);
        }
        if (source.DictItems != null) {
            this.DictItems = new DictItemVO[source.DictItems.length];
            for (int i = 0; i < source.DictItems.length; i++) {
                this.DictItems[i] = new DictItemVO(source.DictItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WindowUnit", this.WindowUnit);
        this.setParamSimple(map, prefix + "TimeFormat", this.TimeFormat);
        this.setParamSimple(map, prefix + "TimePrecision", this.TimePrecision);
        this.setParamSimple(map, prefix + "DictCodeId", this.DictCodeId);
        this.setParamSimple(map, prefix + "IsStart", this.IsStart);
        this.setParamSimple(map, prefix + "IsEnd", this.IsEnd);
        this.setParamArrayObj(map, prefix + "DictItems.", this.DictItems);

    }
}

