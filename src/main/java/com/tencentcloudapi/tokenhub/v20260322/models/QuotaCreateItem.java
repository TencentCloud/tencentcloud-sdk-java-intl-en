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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QuotaCreateItem extends AbstractModel {

    /**
    * <p>Quota cycle. Value: d (by day), m (by month), lifetime (total quota, no reset).</p>
    */
    @SerializedName("CycleUnit")
    @Expose
    private String CycleUnit;

    /**
    * <p>Dimensional current quota total amount (number of tokens) cannot be greater than 10 trillion. Use a string to avoid precision loss for large numbers.</p>
    */
    @SerializedName("CycleCredits")
    @Expose
    private String CycleCredits;

    /**
    * <p>Monthly quota start date. Selectable when CycleUnit is m. Value range: 1-31. Default: 1. For shorter months (for example, February), the downstream automatically uses the last day of the month.</p>
    */
    @SerializedName("MonthStartDay")
    @Expose
    private Long MonthStartDay;

    /**
     * Get <p>Quota cycle. Value: d (by day), m (by month), lifetime (total quota, no reset).</p> 
     * @return CycleUnit <p>Quota cycle. Value: d (by day), m (by month), lifetime (total quota, no reset).</p>
     */
    public String getCycleUnit() {
        return this.CycleUnit;
    }

    /**
     * Set <p>Quota cycle. Value: d (by day), m (by month), lifetime (total quota, no reset).</p>
     * @param CycleUnit <p>Quota cycle. Value: d (by day), m (by month), lifetime (total quota, no reset).</p>
     */
    public void setCycleUnit(String CycleUnit) {
        this.CycleUnit = CycleUnit;
    }

    /**
     * Get <p>Dimensional current quota total amount (number of tokens) cannot be greater than 10 trillion. Use a string to avoid precision loss for large numbers.</p> 
     * @return CycleCredits <p>Dimensional current quota total amount (number of tokens) cannot be greater than 10 trillion. Use a string to avoid precision loss for large numbers.</p>
     */
    public String getCycleCredits() {
        return this.CycleCredits;
    }

    /**
     * Set <p>Dimensional current quota total amount (number of tokens) cannot be greater than 10 trillion. Use a string to avoid precision loss for large numbers.</p>
     * @param CycleCredits <p>Dimensional current quota total amount (number of tokens) cannot be greater than 10 trillion. Use a string to avoid precision loss for large numbers.</p>
     */
    public void setCycleCredits(String CycleCredits) {
        this.CycleCredits = CycleCredits;
    }

    /**
     * Get <p>Monthly quota start date. Selectable when CycleUnit is m. Value range: 1-31. Default: 1. For shorter months (for example, February), the downstream automatically uses the last day of the month.</p> 
     * @return MonthStartDay <p>Monthly quota start date. Selectable when CycleUnit is m. Value range: 1-31. Default: 1. For shorter months (for example, February), the downstream automatically uses the last day of the month.</p>
     */
    public Long getMonthStartDay() {
        return this.MonthStartDay;
    }

    /**
     * Set <p>Monthly quota start date. Selectable when CycleUnit is m. Value range: 1-31. Default: 1. For shorter months (for example, February), the downstream automatically uses the last day of the month.</p>
     * @param MonthStartDay <p>Monthly quota start date. Selectable when CycleUnit is m. Value range: 1-31. Default: 1. For shorter months (for example, February), the downstream automatically uses the last day of the month.</p>
     */
    public void setMonthStartDay(Long MonthStartDay) {
        this.MonthStartDay = MonthStartDay;
    }

    public QuotaCreateItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QuotaCreateItem(QuotaCreateItem source) {
        if (source.CycleUnit != null) {
            this.CycleUnit = new String(source.CycleUnit);
        }
        if (source.CycleCredits != null) {
            this.CycleCredits = new String(source.CycleCredits);
        }
        if (source.MonthStartDay != null) {
            this.MonthStartDay = new Long(source.MonthStartDay);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CycleUnit", this.CycleUnit);
        this.setParamSimple(map, prefix + "CycleCredits", this.CycleCredits);
        this.setParamSimple(map, prefix + "MonthStartDay", this.MonthStartDay);

    }
}

