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

public class DescribeAppReportDetailedDataRequest extends AbstractModel {

    /**
    * <p>Superapp ID.</p>
    */
    @SerializedName("ApplicationId")
    @Expose
    private String ApplicationId;

    /**
    * <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
    */
    @SerializedName("TimeBegin")
    @Expose
    private Long TimeBegin;

    /**
    * <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
    */
    @SerializedName("TimeEnd")
    @Expose
    private Long TimeEnd;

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
    * <p>Pagination offset.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Maximum number of entries to return per page.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Platform ID.</p>
    */
    @SerializedName("PlatformId")
    @Expose
    private String PlatformId;

    /**
     * Get <p>Superapp ID.</p> 
     * @return ApplicationId <p>Superapp ID.</p>
     */
    public String getApplicationId() {
        return this.ApplicationId;
    }

    /**
     * Set <p>Superapp ID.</p>
     * @param ApplicationId <p>Superapp ID.</p>
     */
    public void setApplicationId(String ApplicationId) {
        this.ApplicationId = ApplicationId;
    }

    /**
     * Get <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p> 
     * @return TimeBegin <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public Long getTimeBegin() {
        return this.TimeBegin;
    }

    /**
     * Set <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     * @param TimeBegin <p>Start date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public void setTimeBegin(Long TimeBegin) {
        this.TimeBegin = TimeBegin;
    }

    /**
     * Get <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p> 
     * @return TimeEnd <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public Long getTimeEnd() {
        return this.TimeEnd;
    }

    /**
     * Set <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     * @param TimeEnd <p>End date of the data to query.</p><p>Format: YYYYMMDD.</p>
     */
    public void setTimeEnd(Long TimeEnd) {
        this.TimeEnd = TimeEnd;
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
     * Get <p>Pagination offset.</p> 
     * @return Offset <p>Pagination offset.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Pagination offset.</p>
     * @param Offset <p>Pagination offset.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Maximum number of entries to return per page.</p> 
     * @return Limit <p>Maximum number of entries to return per page.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of entries to return per page.</p>
     * @param Limit <p>Maximum number of entries to return per page.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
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

    public DescribeAppReportDetailedDataRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAppReportDetailedDataRequest(DescribeAppReportDetailedDataRequest source) {
        if (source.ApplicationId != null) {
            this.ApplicationId = new String(source.ApplicationId);
        }
        if (source.TimeBegin != null) {
            this.TimeBegin = new Long(source.TimeBegin);
        }
        if (source.TimeEnd != null) {
            this.TimeEnd = new Long(source.TimeEnd);
        }
        if (source.MNPEngineType != null) {
            this.MNPEngineType = new Long(source.MNPEngineType);
        }
        if (source.DataType != null) {
            this.DataType = new Long(source.DataType);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.PlatformId != null) {
            this.PlatformId = new String(source.PlatformId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ApplicationId", this.ApplicationId);
        this.setParamSimple(map, prefix + "TimeBegin", this.TimeBegin);
        this.setParamSimple(map, prefix + "TimeEnd", this.TimeEnd);
        this.setParamSimple(map, prefix + "MNPEngineType", this.MNPEngineType);
        this.setParamSimple(map, prefix + "DataType", this.DataType);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "PlatformId", this.PlatformId);

    }
}

