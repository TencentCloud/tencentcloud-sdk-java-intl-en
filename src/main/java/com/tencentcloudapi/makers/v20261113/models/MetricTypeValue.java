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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MetricTypeValue extends AbstractModel {

    /**
    * <p>Metric name.</p>
    */
    @SerializedName("MetricName")
    @Expose
    private String MetricName;

    /**
    * <p>Cumulative value over the interval</p>
    */
    @SerializedName("Sum")
    @Expose
    private Float Sum;

    /**
    * <p>Maximum value over the interval</p>
    */
    @SerializedName("Max")
    @Expose
    private Float Max;

    /**
    * <p>Average value over the interval</p>
    */
    @SerializedName("Avg")
    @Expose
    private Float Avg;

    /**
    * <p>Time series detail points</p>
    */
    @SerializedName("Detail")
    @Expose
    private TimingDetail [] Detail;

    /**
     * Get <p>Metric name.</p> 
     * @return MetricName <p>Metric name.</p>
     */
    public String getMetricName() {
        return this.MetricName;
    }

    /**
     * Set <p>Metric name.</p>
     * @param MetricName <p>Metric name.</p>
     */
    public void setMetricName(String MetricName) {
        this.MetricName = MetricName;
    }

    /**
     * Get <p>Cumulative value over the interval</p> 
     * @return Sum <p>Cumulative value over the interval</p>
     */
    public Float getSum() {
        return this.Sum;
    }

    /**
     * Set <p>Cumulative value over the interval</p>
     * @param Sum <p>Cumulative value over the interval</p>
     */
    public void setSum(Float Sum) {
        this.Sum = Sum;
    }

    /**
     * Get <p>Maximum value over the interval</p> 
     * @return Max <p>Maximum value over the interval</p>
     */
    public Float getMax() {
        return this.Max;
    }

    /**
     * Set <p>Maximum value over the interval</p>
     * @param Max <p>Maximum value over the interval</p>
     */
    public void setMax(Float Max) {
        this.Max = Max;
    }

    /**
     * Get <p>Average value over the interval</p> 
     * @return Avg <p>Average value over the interval</p>
     */
    public Float getAvg() {
        return this.Avg;
    }

    /**
     * Set <p>Average value over the interval</p>
     * @param Avg <p>Average value over the interval</p>
     */
    public void setAvg(Float Avg) {
        this.Avg = Avg;
    }

    /**
     * Get <p>Time series detail points</p> 
     * @return Detail <p>Time series detail points</p>
     */
    public TimingDetail [] getDetail() {
        return this.Detail;
    }

    /**
     * Set <p>Time series detail points</p>
     * @param Detail <p>Time series detail points</p>
     */
    public void setDetail(TimingDetail [] Detail) {
        this.Detail = Detail;
    }

    public MetricTypeValue() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MetricTypeValue(MetricTypeValue source) {
        if (source.MetricName != null) {
            this.MetricName = new String(source.MetricName);
        }
        if (source.Sum != null) {
            this.Sum = new Float(source.Sum);
        }
        if (source.Max != null) {
            this.Max = new Float(source.Max);
        }
        if (source.Avg != null) {
            this.Avg = new Float(source.Avg);
        }
        if (source.Detail != null) {
            this.Detail = new TimingDetail[source.Detail.length];
            for (int i = 0; i < source.Detail.length; i++) {
                this.Detail[i] = new TimingDetail(source.Detail[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MetricName", this.MetricName);
        this.setParamSimple(map, prefix + "Sum", this.Sum);
        this.setParamSimple(map, prefix + "Max", this.Max);
        this.setParamSimple(map, prefix + "Avg", this.Avg);
        this.setParamArrayObj(map, prefix + "Detail.", this.Detail);

    }
}

