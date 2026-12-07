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

public class DescribeApplicationUsageAnalysisRequest extends AbstractModel {

    /**
    * <p>Superapp ID.</p>
    */
    @SerializedName("ApplicationID")
    @Expose
    private String ApplicationID;

    /**
    * <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
    */
    @SerializedName("StartDate")
    @Expose
    private String StartDate;

    /**
    * <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
    */
    @SerializedName("EndDate")
    @Expose
    private String EndDate;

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
    * <p>Type of the ad units to query.</p><p>Valid values:</p><ul><li>1: Banner ad</li><li>2: Rewarded ad</li></ul><p>If you pass an empty string, data of all ad unit types is queried by default.</p>
    */
    @SerializedName("AdUnitType")
    @Expose
    private String AdUnitType;

    /**
    * <p>Platform ID.</p>
    */
    @SerializedName("PlatformId")
    @Expose
    private String PlatformId;

    /**
     * Get <p>Superapp ID.</p> 
     * @return ApplicationID <p>Superapp ID.</p>
     */
    public String getApplicationID() {
        return this.ApplicationID;
    }

    /**
     * Set <p>Superapp ID.</p>
     * @param ApplicationID <p>Superapp ID.</p>
     */
    public void setApplicationID(String ApplicationID) {
        this.ApplicationID = ApplicationID;
    }

    /**
     * Get <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p> 
     * @return StartDate <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public String getStartDate() {
        return this.StartDate;
    }

    /**
     * Set <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     * @param StartDate <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public void setStartDate(String StartDate) {
        this.StartDate = StartDate;
    }

    /**
     * Get <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p> 
     * @return EndDate <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public String getEndDate() {
        return this.EndDate;
    }

    /**
     * Set <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     * @param EndDate <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public void setEndDate(String EndDate) {
        this.EndDate = EndDate;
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

    public DescribeApplicationUsageAnalysisRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeApplicationUsageAnalysisRequest(DescribeApplicationUsageAnalysisRequest source) {
        if (source.ApplicationID != null) {
            this.ApplicationID = new String(source.ApplicationID);
        }
        if (source.StartDate != null) {
            this.StartDate = new String(source.StartDate);
        }
        if (source.EndDate != null) {
            this.EndDate = new String(source.EndDate);
        }
        if (source.MNPEngineType != null) {
            this.MNPEngineType = new Long(source.MNPEngineType);
        }
        if (source.DataType != null) {
            this.DataType = new Long(source.DataType);
        }
        if (source.AdUnitType != null) {
            this.AdUnitType = new String(source.AdUnitType);
        }
        if (source.PlatformId != null) {
            this.PlatformId = new String(source.PlatformId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ApplicationID", this.ApplicationID);
        this.setParamSimple(map, prefix + "StartDate", this.StartDate);
        this.setParamSimple(map, prefix + "EndDate", this.EndDate);
        this.setParamSimple(map, prefix + "MNPEngineType", this.MNPEngineType);
        this.setParamSimple(map, prefix + "DataType", this.DataType);
        this.setParamSimple(map, prefix + "AdUnitType", this.AdUnitType);
        this.setParamSimple(map, prefix + "PlatformId", this.PlatformId);

    }
}

