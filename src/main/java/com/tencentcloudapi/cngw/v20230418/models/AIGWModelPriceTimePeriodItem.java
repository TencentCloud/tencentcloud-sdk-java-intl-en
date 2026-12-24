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

public class AIGWModelPriceTimePeriodItem extends AbstractModel {

    /**
    * <p>Time period sequence number. Valid values: 1 to 10. Within the same <code>TimePeriods</code> array, the sequence numbers must be consecutive starting from 1.</p><p>Valid values: [1, 10]</p>
    */
    @SerializedName("PeriodIndex")
    @Expose
    private Long PeriodIndex;

    /**
    * <p>Display name of the billing period. Different periods can use the same name.</p>
    */
    @SerializedName("PeriodName")
    @Expose
    private String PeriodName;

    /**
    * <p>Applicable days: <code>Everyday</code> (every day), <code>Weekday</code> (Monday to Friday), or <code>Weekend</code> (Saturday and Sunday). Determined by the request timestamp and the instance time zone.</p><p>Enumeration values:</p><ul><li>Everyday: every day</li><li>Weekday: workdays</li><li>Weekend: weekends</li></ul>
    */
    @SerializedName("ApplicableDay")
    @Expose
    private String ApplicableDay;

    /**
    * <p>Start time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, inclusive.</p><p>Parameter format: HH:MM</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>End time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, exclusive. <code>00:00</code> to <code>00:00</code> indicates the whole day. Other identical start and end times are invalid. An end time earlier than the start time indicates crossing midnight.</p><p>Parameter format: HH:MM</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Model input unit price.</p>
    */
    @SerializedName("InputPrice")
    @Expose
    private String InputPrice;

    /**
    * <p>Model output unit price.</p>
    */
    @SerializedName("OutputPrice")
    @Expose
    private String OutputPrice;

    /**
    * <p>Cache hit model input unit price.</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
     * Get <p>Time period sequence number. Valid values: 1 to 10. Within the same <code>TimePeriods</code> array, the sequence numbers must be consecutive starting from 1.</p><p>Valid values: [1, 10]</p> 
     * @return PeriodIndex <p>Time period sequence number. Valid values: 1 to 10. Within the same <code>TimePeriods</code> array, the sequence numbers must be consecutive starting from 1.</p><p>Valid values: [1, 10]</p>
     */
    public Long getPeriodIndex() {
        return this.PeriodIndex;
    }

    /**
     * Set <p>Time period sequence number. Valid values: 1 to 10. Within the same <code>TimePeriods</code> array, the sequence numbers must be consecutive starting from 1.</p><p>Valid values: [1, 10]</p>
     * @param PeriodIndex <p>Time period sequence number. Valid values: 1 to 10. Within the same <code>TimePeriods</code> array, the sequence numbers must be consecutive starting from 1.</p><p>Valid values: [1, 10]</p>
     */
    public void setPeriodIndex(Long PeriodIndex) {
        this.PeriodIndex = PeriodIndex;
    }

    /**
     * Get <p>Display name of the billing period. Different periods can use the same name.</p> 
     * @return PeriodName <p>Display name of the billing period. Different periods can use the same name.</p>
     */
    public String getPeriodName() {
        return this.PeriodName;
    }

    /**
     * Set <p>Display name of the billing period. Different periods can use the same name.</p>
     * @param PeriodName <p>Display name of the billing period. Different periods can use the same name.</p>
     */
    public void setPeriodName(String PeriodName) {
        this.PeriodName = PeriodName;
    }

    /**
     * Get <p>Applicable days: <code>Everyday</code> (every day), <code>Weekday</code> (Monday to Friday), or <code>Weekend</code> (Saturday and Sunday). Determined by the request timestamp and the instance time zone.</p><p>Enumeration values:</p><ul><li>Everyday: every day</li><li>Weekday: workdays</li><li>Weekend: weekends</li></ul> 
     * @return ApplicableDay <p>Applicable days: <code>Everyday</code> (every day), <code>Weekday</code> (Monday to Friday), or <code>Weekend</code> (Saturday and Sunday). Determined by the request timestamp and the instance time zone.</p><p>Enumeration values:</p><ul><li>Everyday: every day</li><li>Weekday: workdays</li><li>Weekend: weekends</li></ul>
     */
    public String getApplicableDay() {
        return this.ApplicableDay;
    }

    /**
     * Set <p>Applicable days: <code>Everyday</code> (every day), <code>Weekday</code> (Monday to Friday), or <code>Weekend</code> (Saturday and Sunday). Determined by the request timestamp and the instance time zone.</p><p>Enumeration values:</p><ul><li>Everyday: every day</li><li>Weekday: workdays</li><li>Weekend: weekends</li></ul>
     * @param ApplicableDay <p>Applicable days: <code>Everyday</code> (every day), <code>Weekday</code> (Monday to Friday), or <code>Weekend</code> (Saturday and Sunday). Determined by the request timestamp and the instance time zone.</p><p>Enumeration values:</p><ul><li>Everyday: every day</li><li>Weekday: workdays</li><li>Weekend: weekends</li></ul>
     */
    public void setApplicableDay(String ApplicableDay) {
        this.ApplicableDay = ApplicableDay;
    }

    /**
     * Get <p>Start time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, inclusive.</p><p>Parameter format: HH:MM</p> 
     * @return StartTime <p>Start time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, inclusive.</p><p>Parameter format: HH:MM</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Start time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, inclusive.</p><p>Parameter format: HH:MM</p>
     * @param StartTime <p>Start time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, inclusive.</p><p>Parameter format: HH:MM</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>End time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, exclusive. <code>00:00</code> to <code>00:00</code> indicates the whole day. Other identical start and end times are invalid. An end time earlier than the start time indicates crossing midnight.</p><p>Parameter format: HH:MM</p> 
     * @return EndTime <p>End time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, exclusive. <code>00:00</code> to <code>00:00</code> indicates the whole day. Other identical start and end times are invalid. An end time earlier than the start time indicates crossing midnight.</p><p>Parameter format: HH:MM</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>End time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, exclusive. <code>00:00</code> to <code>00:00</code> indicates the whole day. Other identical start and end times are invalid. An end time earlier than the start time indicates crossing midnight.</p><p>Parameter format: HH:MM</p>
     * @param EndTime <p>End time in the time zone of the gateway instance. Strictly use the <code>HH:MM</code> format. Valid values: <code>00:00</code> to <code>23:59</code>, exclusive. <code>00:00</code> to <code>00:00</code> indicates the whole day. Other identical start and end times are invalid. An end time earlier than the start time indicates crossing midnight.</p><p>Parameter format: HH:MM</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Model input unit price.</p> 
     * @return InputPrice <p>Model input unit price.</p>
     */
    public String getInputPrice() {
        return this.InputPrice;
    }

    /**
     * Set <p>Model input unit price.</p>
     * @param InputPrice <p>Model input unit price.</p>
     */
    public void setInputPrice(String InputPrice) {
        this.InputPrice = InputPrice;
    }

    /**
     * Get <p>Model output unit price.</p> 
     * @return OutputPrice <p>Model output unit price.</p>
     */
    public String getOutputPrice() {
        return this.OutputPrice;
    }

    /**
     * Set <p>Model output unit price.</p>
     * @param OutputPrice <p>Model output unit price.</p>
     */
    public void setOutputPrice(String OutputPrice) {
        this.OutputPrice = OutputPrice;
    }

    /**
     * Get <p>Cache hit model input unit price.</p> 
     * @return CachedInputPrice <p>Cache hit model input unit price.</p>
     */
    public String getCachedInputPrice() {
        return this.CachedInputPrice;
    }

    /**
     * Set <p>Cache hit model input unit price.</p>
     * @param CachedInputPrice <p>Cache hit model input unit price.</p>
     */
    public void setCachedInputPrice(String CachedInputPrice) {
        this.CachedInputPrice = CachedInputPrice;
    }

    public AIGWModelPriceTimePeriodItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWModelPriceTimePeriodItem(AIGWModelPriceTimePeriodItem source) {
        if (source.PeriodIndex != null) {
            this.PeriodIndex = new Long(source.PeriodIndex);
        }
        if (source.PeriodName != null) {
            this.PeriodName = new String(source.PeriodName);
        }
        if (source.ApplicableDay != null) {
            this.ApplicableDay = new String(source.ApplicableDay);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PeriodIndex", this.PeriodIndex);
        this.setParamSimple(map, prefix + "PeriodName", this.PeriodName);
        this.setParamSimple(map, prefix + "ApplicableDay", this.ApplicableDay);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);

    }
}

