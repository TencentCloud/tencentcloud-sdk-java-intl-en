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

public class DescribeAppAdvertChartRequest extends AbstractModel {

    /**
    * <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
    */
    @SerializedName("TimeBegin")
    @Expose
    private String TimeBegin;

    /**
    * <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
    */
    @SerializedName("TimeEnd")
    @Expose
    private String TimeEnd;

    /**
    * <p>Type of the ad units to query.</p><p>Valid values:</p><ul><li>1: Banner ad</li><li>2: Rewarded ad</li></ul><p>If you pass an empty string, data of all ad unit types is queried by default.</p>
    */
    @SerializedName("AdUnitType")
    @Expose
    private String AdUnitType;

    /**
    * <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p>
    */
    @SerializedName("ApplicationIds")
    @Expose
    private String [] ApplicationIds;

    /**
    * <p>Mini program or mini game type.</p><p>Valid values:</p><ul><li>0: Mini program</li><li>1: Mini game</li><li>100: All.</li></ul>
    */
    @SerializedName("MNPEngineType")
    @Expose
    private Long MNPEngineType;

    /**
    * <p>Data type.</p><p>Valid values:</p><ul><li>1: Production data</li><li>0: Non-production data.</li></ul>
    */
    @SerializedName("DataType")
    @Expose
    private Long DataType;

    /**
    * <p>Platform ID.</p>
    */
    @SerializedName("PlatformId")
    @Expose
    private String PlatformId;

    /**
     * Get <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p> 
     * @return TimeBegin <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public String getTimeBegin() {
        return this.TimeBegin;
    }

    /**
     * Set <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     * @param TimeBegin <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public void setTimeBegin(String TimeBegin) {
        this.TimeBegin = TimeBegin;
    }

    /**
     * Get <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p> 
     * @return TimeEnd <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public String getTimeEnd() {
        return this.TimeEnd;
    }

    /**
     * Set <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     * @param TimeEnd <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public void setTimeEnd(String TimeEnd) {
        this.TimeEnd = TimeEnd;
    }

    /**
     * Get <p>Type of the ad units to query.</p><p>Valid values:</p><ul><li>1: Banner ad</li><li>2: Rewarded ad</li></ul><p>If you pass an empty string, data of all ad unit types is queried by default.</p> 
     * @return AdUnitType <p>Type of the ad units to query.</p><p>Valid values:</p><ul><li>1: Banner ad</li><li>2: Rewarded ad</li></ul><p>If you pass an empty string, data of all ad unit types is queried by default.</p>
     */
    public String getAdUnitType() {
        return this.AdUnitType;
    }

    /**
     * Set <p>Type of the ad units to query.</p><p>Valid values:</p><ul><li>1: Banner ad</li><li>2: Rewarded ad</li></ul><p>If you pass an empty string, data of all ad unit types is queried by default.</p>
     * @param AdUnitType <p>Type of the ad units to query.</p><p>Valid values:</p><ul><li>1: Banner ad</li><li>2: Rewarded ad</li></ul><p>If you pass an empty string, data of all ad unit types is queried by default.</p>
     */
    public void setAdUnitType(String AdUnitType) {
        this.AdUnitType = AdUnitType;
    }

    /**
     * Get <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p> 
     * @return ApplicationIds <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p>
     */
    public String [] getApplicationIds() {
        return this.ApplicationIds;
    }

    /**
     * Set <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p>
     * @param ApplicationIds <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p>
     */
    public void setApplicationIds(String [] ApplicationIds) {
        this.ApplicationIds = ApplicationIds;
    }

    /**
     * Get <p>Mini program or mini game type.</p><p>Valid values:</p><ul><li>0: Mini program</li><li>1: Mini game</li><li>100: All.</li></ul> 
     * @return MNPEngineType <p>Mini program or mini game type.</p><p>Valid values:</p><ul><li>0: Mini program</li><li>1: Mini game</li><li>100: All.</li></ul>
     */
    public Long getMNPEngineType() {
        return this.MNPEngineType;
    }

    /**
     * Set <p>Mini program or mini game type.</p><p>Valid values:</p><ul><li>0: Mini program</li><li>1: Mini game</li><li>100: All.</li></ul>
     * @param MNPEngineType <p>Mini program or mini game type.</p><p>Valid values:</p><ul><li>0: Mini program</li><li>1: Mini game</li><li>100: All.</li></ul>
     */
    public void setMNPEngineType(Long MNPEngineType) {
        this.MNPEngineType = MNPEngineType;
    }

    /**
     * Get <p>Data type.</p><p>Valid values:</p><ul><li>1: Production data</li><li>0: Non-production data.</li></ul> 
     * @return DataType <p>Data type.</p><p>Valid values:</p><ul><li>1: Production data</li><li>0: Non-production data.</li></ul>
     */
    public Long getDataType() {
        return this.DataType;
    }

    /**
     * Set <p>Data type.</p><p>Valid values:</p><ul><li>1: Production data</li><li>0: Non-production data.</li></ul>
     * @param DataType <p>Data type.</p><p>Valid values:</p><ul><li>1: Production data</li><li>0: Non-production data.</li></ul>
     */
    public void setDataType(Long DataType) {
        this.DataType = DataType;
    }

    /**
     * Get <p>Platform ID.</p> 
     * @return PlatformId <p>Platform ID.</p>
     */
    public String getPlatformId() {
        return this.PlatformId;
    }

    /**
     * Set <p>Platform ID.</p>
     * @param PlatformId <p>Platform ID.</p>
     */
    public void setPlatformId(String PlatformId) {
        this.PlatformId = PlatformId;
    }

    public DescribeAppAdvertChartRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAppAdvertChartRequest(DescribeAppAdvertChartRequest source) {
        if (source.TimeBegin != null) {
            this.TimeBegin = new String(source.TimeBegin);
        }
        if (source.TimeEnd != null) {
            this.TimeEnd = new String(source.TimeEnd);
        }
        if (source.AdUnitType != null) {
            this.AdUnitType = new String(source.AdUnitType);
        }
        if (source.ApplicationIds != null) {
            this.ApplicationIds = new String[source.ApplicationIds.length];
            for (int i = 0; i < source.ApplicationIds.length; i++) {
                this.ApplicationIds[i] = new String(source.ApplicationIds[i]);
            }
        }
        if (source.MNPEngineType != null) {
            this.MNPEngineType = new Long(source.MNPEngineType);
        }
        if (source.DataType != null) {
            this.DataType = new Long(source.DataType);
        }
        if (source.PlatformId != null) {
            this.PlatformId = new String(source.PlatformId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TimeBegin", this.TimeBegin);
        this.setParamSimple(map, prefix + "TimeEnd", this.TimeEnd);
        this.setParamSimple(map, prefix + "AdUnitType", this.AdUnitType);
        this.setParamArraySimple(map, prefix + "ApplicationIds.", this.ApplicationIds);
        this.setParamSimple(map, prefix + "MNPEngineType", this.MNPEngineType);
        this.setParamSimple(map, prefix + "DataType", this.DataType);
        this.setParamSimple(map, prefix + "PlatformId", this.PlatformId);

    }
}

