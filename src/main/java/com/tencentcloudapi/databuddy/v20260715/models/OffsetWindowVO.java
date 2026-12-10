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

public class OffsetWindowVO extends AbstractModel {

    /**
    * Offset window value.
    */
    @SerializedName("OffsetWindowValue")
    @Expose
    private String OffsetWindowValue;

    /**
    * Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW.
    */
    @SerializedName("OffsetWindowUnit")
    @Expose
    private Long OffsetWindowUnit;

    /**
     * Get Offset window value. 
     * @return OffsetWindowValue Offset window value.
     */
    public String getOffsetWindowValue() {
        return this.OffsetWindowValue;
    }

    /**
     * Set Offset window value.
     * @param OffsetWindowValue Offset window value.
     */
    public void setOffsetWindowValue(String OffsetWindowValue) {
        this.OffsetWindowValue = OffsetWindowValue;
    }

    /**
     * Get Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW. 
     * @return OffsetWindowUnit Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW.
     */
    public Long getOffsetWindowUnit() {
        return this.OffsetWindowUnit;
    }

    /**
     * Set Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW.
     * @param OffsetWindowUnit Time unit: 1-NANOSECOND 2-MICROSECOND 3-MILLISECOND 4-SECOND 5-MINUTE 6-HOUR 7-DAY 8-WEEK 9-MONTH 10-QUARTER 11-YEAR -999-UNKNOW.
     */
    public void setOffsetWindowUnit(Long OffsetWindowUnit) {
        this.OffsetWindowUnit = OffsetWindowUnit;
    }

    public OffsetWindowVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OffsetWindowVO(OffsetWindowVO source) {
        if (source.OffsetWindowValue != null) {
            this.OffsetWindowValue = new String(source.OffsetWindowValue);
        }
        if (source.OffsetWindowUnit != null) {
            this.OffsetWindowUnit = new Long(source.OffsetWindowUnit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "OffsetWindowValue", this.OffsetWindowValue);
        this.setParamSimple(map, prefix + "OffsetWindowUnit", this.OffsetWindowUnit);

    }
}

