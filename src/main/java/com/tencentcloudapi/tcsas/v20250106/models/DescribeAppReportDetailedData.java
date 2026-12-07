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
package com.tencentcloudapi.tcsas.v20250106.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAppReportDetailedData extends AbstractModel {

    /**
    * <p>Number of active devices.</p>
    */
    @SerializedName("ActiveDeviceNum")
    @Expose
    private Long ActiveDeviceNum;

    /**
    * <p>Number of valid ad impressions.</p>
    */
    @SerializedName("AdEffectiveShowNum")
    @Expose
    private String AdEffectiveShowNum;

    /**
    * <p>Estimated ad earnings.</p>
    */
    @SerializedName("AdEstimatedIncome")
    @Expose
    private String AdEstimatedIncome;

    /**
    * <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
    */
    @SerializedName("DataTime")
    @Expose
    private String DataTime;

    /**
    * <p>Average usage duration per user of mini games.</p>
    */
    @SerializedName("MNGAvgDuration")
    @Expose
    private String MNGAvgDuration;

    /**
    * <p>Number of mini game launches.</p>
    */
    @SerializedName("MNGOpenNum")
    @Expose
    private Long MNGOpenNum;

    /**
    * <p>Average usage duration per user of mini programs.</p>
    */
    @SerializedName("MNPAvgDuration")
    @Expose
    private String MNPAvgDuration;

    /**
    * <p>Number of mini program launches.</p>
    */
    @SerializedName("MNPOpenNum")
    @Expose
    private Long MNPOpenNum;

    /**
    * <p>Number of new devices.</p>
    */
    @SerializedName("NewDeviceNum")
    @Expose
    private Long NewDeviceNum;

    /**
     * Get <p>Number of active devices.</p> 
     * @return ActiveDeviceNum <p>Number of active devices.</p>
     */
    public Long getActiveDeviceNum() {
        return this.ActiveDeviceNum;
    }

    /**
     * Set <p>Number of active devices.</p>
     * @param ActiveDeviceNum <p>Number of active devices.</p>
     */
    public void setActiveDeviceNum(Long ActiveDeviceNum) {
        this.ActiveDeviceNum = ActiveDeviceNum;
    }

    /**
     * Get <p>Number of valid ad impressions.</p> 
     * @return AdEffectiveShowNum <p>Number of valid ad impressions.</p>
     */
    public String getAdEffectiveShowNum() {
        return this.AdEffectiveShowNum;
    }

    /**
     * Set <p>Number of valid ad impressions.</p>
     * @param AdEffectiveShowNum <p>Number of valid ad impressions.</p>
     */
    public void setAdEffectiveShowNum(String AdEffectiveShowNum) {
        this.AdEffectiveShowNum = AdEffectiveShowNum;
    }

    /**
     * Get <p>Estimated ad earnings.</p> 
     * @return AdEstimatedIncome <p>Estimated ad earnings.</p>
     */
    public String getAdEstimatedIncome() {
        return this.AdEstimatedIncome;
    }

    /**
     * Set <p>Estimated ad earnings.</p>
     * @param AdEstimatedIncome <p>Estimated ad earnings.</p>
     */
    public void setAdEstimatedIncome(String AdEstimatedIncome) {
        this.AdEstimatedIncome = AdEstimatedIncome;
    }

    /**
     * Get <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p> 
     * @return DataTime <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public String getDataTime() {
        return this.DataTime;
    }

    /**
     * Set <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     * @param DataTime <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public void setDataTime(String DataTime) {
        this.DataTime = DataTime;
    }

    /**
     * Get <p>Average usage duration per user of mini games.</p> 
     * @return MNGAvgDuration <p>Average usage duration per user of mini games.</p>
     */
    public String getMNGAvgDuration() {
        return this.MNGAvgDuration;
    }

    /**
     * Set <p>Average usage duration per user of mini games.</p>
     * @param MNGAvgDuration <p>Average usage duration per user of mini games.</p>
     */
    public void setMNGAvgDuration(String MNGAvgDuration) {
        this.MNGAvgDuration = MNGAvgDuration;
    }

    /**
     * Get <p>Number of mini game launches.</p> 
     * @return MNGOpenNum <p>Number of mini game launches.</p>
     */
    public Long getMNGOpenNum() {
        return this.MNGOpenNum;
    }

    /**
     * Set <p>Number of mini game launches.</p>
     * @param MNGOpenNum <p>Number of mini game launches.</p>
     */
    public void setMNGOpenNum(Long MNGOpenNum) {
        this.MNGOpenNum = MNGOpenNum;
    }

    /**
     * Get <p>Average usage duration per user of mini programs.</p> 
     * @return MNPAvgDuration <p>Average usage duration per user of mini programs.</p>
     */
    public String getMNPAvgDuration() {
        return this.MNPAvgDuration;
    }

    /**
     * Set <p>Average usage duration per user of mini programs.</p>
     * @param MNPAvgDuration <p>Average usage duration per user of mini programs.</p>
     */
    public void setMNPAvgDuration(String MNPAvgDuration) {
        this.MNPAvgDuration = MNPAvgDuration;
    }

    /**
     * Get <p>Number of mini program launches.</p> 
     * @return MNPOpenNum <p>Number of mini program launches.</p>
     */
    public Long getMNPOpenNum() {
        return this.MNPOpenNum;
    }

    /**
     * Set <p>Number of mini program launches.</p>
     * @param MNPOpenNum <p>Number of mini program launches.</p>
     */
    public void setMNPOpenNum(Long MNPOpenNum) {
        this.MNPOpenNum = MNPOpenNum;
    }

    /**
     * Get <p>Number of new devices.</p> 
     * @return NewDeviceNum <p>Number of new devices.</p>
     */
    public Long getNewDeviceNum() {
        return this.NewDeviceNum;
    }

    /**
     * Set <p>Number of new devices.</p>
     * @param NewDeviceNum <p>Number of new devices.</p>
     */
    public void setNewDeviceNum(Long NewDeviceNum) {
        this.NewDeviceNum = NewDeviceNum;
    }

    public DescribeAppReportDetailedData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAppReportDetailedData(DescribeAppReportDetailedData source) {
        if (source.ActiveDeviceNum != null) {
            this.ActiveDeviceNum = new Long(source.ActiveDeviceNum);
        }
        if (source.AdEffectiveShowNum != null) {
            this.AdEffectiveShowNum = new String(source.AdEffectiveShowNum);
        }
        if (source.AdEstimatedIncome != null) {
            this.AdEstimatedIncome = new String(source.AdEstimatedIncome);
        }
        if (source.DataTime != null) {
            this.DataTime = new String(source.DataTime);
        }
        if (source.MNGAvgDuration != null) {
            this.MNGAvgDuration = new String(source.MNGAvgDuration);
        }
        if (source.MNGOpenNum != null) {
            this.MNGOpenNum = new Long(source.MNGOpenNum);
        }
        if (source.MNPAvgDuration != null) {
            this.MNPAvgDuration = new String(source.MNPAvgDuration);
        }
        if (source.MNPOpenNum != null) {
            this.MNPOpenNum = new Long(source.MNPOpenNum);
        }
        if (source.NewDeviceNum != null) {
            this.NewDeviceNum = new Long(source.NewDeviceNum);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ActiveDeviceNum", this.ActiveDeviceNum);
        this.setParamSimple(map, prefix + "AdEffectiveShowNum", this.AdEffectiveShowNum);
        this.setParamSimple(map, prefix + "AdEstimatedIncome", this.AdEstimatedIncome);
        this.setParamSimple(map, prefix + "DataTime", this.DataTime);
        this.setParamSimple(map, prefix + "MNGAvgDuration", this.MNGAvgDuration);
        this.setParamSimple(map, prefix + "MNGOpenNum", this.MNGOpenNum);
        this.setParamSimple(map, prefix + "MNPAvgDuration", this.MNPAvgDuration);
        this.setParamSimple(map, prefix + "MNPOpenNum", this.MNPOpenNum);
        this.setParamSimple(map, prefix + "NewDeviceNum", this.NewDeviceNum);

    }
}

