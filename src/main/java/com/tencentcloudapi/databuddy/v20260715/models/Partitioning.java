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

public class Partitioning extends AbstractModel {

    /**
    * Conversion policy.
    */
    @SerializedName("Strategy")
    @Expose
    private String Strategy;

    /**
    * Bucket policy parameter.
    */
    @SerializedName("NumBuckets")
    @Expose
    private Long NumBuckets;

    /**
    * Field name.
    */
    @SerializedName("FieldNames")
    @Expose
    private String [] FieldNames;

    /**
    * Policy parameter.
    */
    @SerializedName("Width")
    @Expose
    private Long Width;

    /**
    * Field name.
    */
    @SerializedName("FieldName")
    @Expose
    private String [] FieldName;

    /**
    * Yearly partitioning policy.
    */
    @SerializedName("YearPartitioning")
    @Expose
    private SingleFieldPartitioning YearPartitioning;

    /**
    * Monthly partitioning policy.
    */
    @SerializedName("MonthPartitioning")
    @Expose
    private SingleFieldPartitioning MonthPartitioning;

    /**
    * Daily partitioning policy.
    */
    @SerializedName("DayPartitioning")
    @Expose
    private SingleFieldPartitioning DayPartitioning;

    /**
    * Hourly partitioning policy.
    */
    @SerializedName("HourPartitioning")
    @Expose
    private SingleFieldPartitioning HourPartitioning;

    /**
    * Field-based partitioning policy.
    */
    @SerializedName("IdentityPartitioning")
    @Expose
    private SingleFieldPartitioning IdentityPartitioning;

    /**
    * List partitioning policy.
    */
    @SerializedName("ListPartitioning")
    @Expose
    private ListPartitioning ListPartitioning;

    /**
    * Range partitioning policy.
    */
    @SerializedName("RangePartitioning")
    @Expose
    private RangePartitioning RangePartitioning;

    /**
    * Bucket partitioning policy.
    */
    @SerializedName("BucketPartitioning")
    @Expose
    private BucketPartitioning BucketPartitioning;

    /**
    * Truncated partitioning policy.
    */
    @SerializedName("TruncatePartitioning")
    @Expose
    private TruncatePartitioning TruncatePartitioning;

    /**
     * Get Conversion policy. 
     * @return Strategy Conversion policy.
     */
    public String getStrategy() {
        return this.Strategy;
    }

    /**
     * Set Conversion policy.
     * @param Strategy Conversion policy.
     */
    public void setStrategy(String Strategy) {
        this.Strategy = Strategy;
    }

    /**
     * Get Bucket policy parameter. 
     * @return NumBuckets Bucket policy parameter.
     */
    public Long getNumBuckets() {
        return this.NumBuckets;
    }

    /**
     * Set Bucket policy parameter.
     * @param NumBuckets Bucket policy parameter.
     */
    public void setNumBuckets(Long NumBuckets) {
        this.NumBuckets = NumBuckets;
    }

    /**
     * Get Field name. 
     * @return FieldNames Field name.
     */
    public String [] getFieldNames() {
        return this.FieldNames;
    }

    /**
     * Set Field name.
     * @param FieldNames Field name.
     */
    public void setFieldNames(String [] FieldNames) {
        this.FieldNames = FieldNames;
    }

    /**
     * Get Policy parameter. 
     * @return Width Policy parameter.
     */
    public Long getWidth() {
        return this.Width;
    }

    /**
     * Set Policy parameter.
     * @param Width Policy parameter.
     */
    public void setWidth(Long Width) {
        this.Width = Width;
    }

    /**
     * Get Field name. 
     * @return FieldName Field name.
     */
    public String [] getFieldName() {
        return this.FieldName;
    }

    /**
     * Set Field name.
     * @param FieldName Field name.
     */
    public void setFieldName(String [] FieldName) {
        this.FieldName = FieldName;
    }

    /**
     * Get Yearly partitioning policy. 
     * @return YearPartitioning Yearly partitioning policy.
     */
    public SingleFieldPartitioning getYearPartitioning() {
        return this.YearPartitioning;
    }

    /**
     * Set Yearly partitioning policy.
     * @param YearPartitioning Yearly partitioning policy.
     */
    public void setYearPartitioning(SingleFieldPartitioning YearPartitioning) {
        this.YearPartitioning = YearPartitioning;
    }

    /**
     * Get Monthly partitioning policy. 
     * @return MonthPartitioning Monthly partitioning policy.
     */
    public SingleFieldPartitioning getMonthPartitioning() {
        return this.MonthPartitioning;
    }

    /**
     * Set Monthly partitioning policy.
     * @param MonthPartitioning Monthly partitioning policy.
     */
    public void setMonthPartitioning(SingleFieldPartitioning MonthPartitioning) {
        this.MonthPartitioning = MonthPartitioning;
    }

    /**
     * Get Daily partitioning policy. 
     * @return DayPartitioning Daily partitioning policy.
     */
    public SingleFieldPartitioning getDayPartitioning() {
        return this.DayPartitioning;
    }

    /**
     * Set Daily partitioning policy.
     * @param DayPartitioning Daily partitioning policy.
     */
    public void setDayPartitioning(SingleFieldPartitioning DayPartitioning) {
        this.DayPartitioning = DayPartitioning;
    }

    /**
     * Get Hourly partitioning policy. 
     * @return HourPartitioning Hourly partitioning policy.
     */
    public SingleFieldPartitioning getHourPartitioning() {
        return this.HourPartitioning;
    }

    /**
     * Set Hourly partitioning policy.
     * @param HourPartitioning Hourly partitioning policy.
     */
    public void setHourPartitioning(SingleFieldPartitioning HourPartitioning) {
        this.HourPartitioning = HourPartitioning;
    }

    /**
     * Get Field-based partitioning policy. 
     * @return IdentityPartitioning Field-based partitioning policy.
     */
    public SingleFieldPartitioning getIdentityPartitioning() {
        return this.IdentityPartitioning;
    }

    /**
     * Set Field-based partitioning policy.
     * @param IdentityPartitioning Field-based partitioning policy.
     */
    public void setIdentityPartitioning(SingleFieldPartitioning IdentityPartitioning) {
        this.IdentityPartitioning = IdentityPartitioning;
    }

    /**
     * Get List partitioning policy. 
     * @return ListPartitioning List partitioning policy.
     */
    public ListPartitioning getListPartitioning() {
        return this.ListPartitioning;
    }

    /**
     * Set List partitioning policy.
     * @param ListPartitioning List partitioning policy.
     */
    public void setListPartitioning(ListPartitioning ListPartitioning) {
        this.ListPartitioning = ListPartitioning;
    }

    /**
     * Get Range partitioning policy. 
     * @return RangePartitioning Range partitioning policy.
     */
    public RangePartitioning getRangePartitioning() {
        return this.RangePartitioning;
    }

    /**
     * Set Range partitioning policy.
     * @param RangePartitioning Range partitioning policy.
     */
    public void setRangePartitioning(RangePartitioning RangePartitioning) {
        this.RangePartitioning = RangePartitioning;
    }

    /**
     * Get Bucket partitioning policy. 
     * @return BucketPartitioning Bucket partitioning policy.
     */
    public BucketPartitioning getBucketPartitioning() {
        return this.BucketPartitioning;
    }

    /**
     * Set Bucket partitioning policy.
     * @param BucketPartitioning Bucket partitioning policy.
     */
    public void setBucketPartitioning(BucketPartitioning BucketPartitioning) {
        this.BucketPartitioning = BucketPartitioning;
    }

    /**
     * Get Truncated partitioning policy. 
     * @return TruncatePartitioning Truncated partitioning policy.
     */
    public TruncatePartitioning getTruncatePartitioning() {
        return this.TruncatePartitioning;
    }

    /**
     * Set Truncated partitioning policy.
     * @param TruncatePartitioning Truncated partitioning policy.
     */
    public void setTruncatePartitioning(TruncatePartitioning TruncatePartitioning) {
        this.TruncatePartitioning = TruncatePartitioning;
    }

    public Partitioning() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Partitioning(Partitioning source) {
        if (source.Strategy != null) {
            this.Strategy = new String(source.Strategy);
        }
        if (source.NumBuckets != null) {
            this.NumBuckets = new Long(source.NumBuckets);
        }
        if (source.FieldNames != null) {
            this.FieldNames = new String[source.FieldNames.length];
            for (int i = 0; i < source.FieldNames.length; i++) {
                this.FieldNames[i] = new String(source.FieldNames[i]);
            }
        }
        if (source.Width != null) {
            this.Width = new Long(source.Width);
        }
        if (source.FieldName != null) {
            this.FieldName = new String[source.FieldName.length];
            for (int i = 0; i < source.FieldName.length; i++) {
                this.FieldName[i] = new String(source.FieldName[i]);
            }
        }
        if (source.YearPartitioning != null) {
            this.YearPartitioning = new SingleFieldPartitioning(source.YearPartitioning);
        }
        if (source.MonthPartitioning != null) {
            this.MonthPartitioning = new SingleFieldPartitioning(source.MonthPartitioning);
        }
        if (source.DayPartitioning != null) {
            this.DayPartitioning = new SingleFieldPartitioning(source.DayPartitioning);
        }
        if (source.HourPartitioning != null) {
            this.HourPartitioning = new SingleFieldPartitioning(source.HourPartitioning);
        }
        if (source.IdentityPartitioning != null) {
            this.IdentityPartitioning = new SingleFieldPartitioning(source.IdentityPartitioning);
        }
        if (source.ListPartitioning != null) {
            this.ListPartitioning = new ListPartitioning(source.ListPartitioning);
        }
        if (source.RangePartitioning != null) {
            this.RangePartitioning = new RangePartitioning(source.RangePartitioning);
        }
        if (source.BucketPartitioning != null) {
            this.BucketPartitioning = new BucketPartitioning(source.BucketPartitioning);
        }
        if (source.TruncatePartitioning != null) {
            this.TruncatePartitioning = new TruncatePartitioning(source.TruncatePartitioning);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Strategy", this.Strategy);
        this.setParamSimple(map, prefix + "NumBuckets", this.NumBuckets);
        this.setParamArraySimple(map, prefix + "FieldNames.", this.FieldNames);
        this.setParamSimple(map, prefix + "Width", this.Width);
        this.setParamArraySimple(map, prefix + "FieldName.", this.FieldName);
        this.setParamObj(map, prefix + "YearPartitioning.", this.YearPartitioning);
        this.setParamObj(map, prefix + "MonthPartitioning.", this.MonthPartitioning);
        this.setParamObj(map, prefix + "DayPartitioning.", this.DayPartitioning);
        this.setParamObj(map, prefix + "HourPartitioning.", this.HourPartitioning);
        this.setParamObj(map, prefix + "IdentityPartitioning.", this.IdentityPartitioning);
        this.setParamObj(map, prefix + "ListPartitioning.", this.ListPartitioning);
        this.setParamObj(map, prefix + "RangePartitioning.", this.RangePartitioning);
        this.setParamObj(map, prefix + "BucketPartitioning.", this.BucketPartitioning);
        this.setParamObj(map, prefix + "TruncatePartitioning.", this.TruncatePartitioning);

    }
}

