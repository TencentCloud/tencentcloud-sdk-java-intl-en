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

public class AgentMetricChart extends AbstractModel {

    /**
    * <p>Chart ID</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>Chart title</p>
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * <p>Unit</p>
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * <p>Whether multiple curves are displayed</p>
    */
    @SerializedName("IsMultiLine")
    @Expose
    private Boolean IsMultiLine;

    /**
    * <p>List of time series data points</p>
    */
    @SerializedName("Series")
    @Expose
    private AgentMetricPoint [] Series;

    /**
     * Get <p>Chart ID</p> 
     * @return Key <p>Chart ID</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>Chart ID</p>
     * @param Key <p>Chart ID</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>Chart title</p> 
     * @return Title <p>Chart title</p>
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set <p>Chart title</p>
     * @param Title <p>Chart title</p>
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get <p>Unit</p> 
     * @return Unit <p>Unit</p>
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>Unit</p>
     * @param Unit <p>Unit</p>
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get <p>Whether multiple curves are displayed</p> 
     * @return IsMultiLine <p>Whether multiple curves are displayed</p>
     */
    public Boolean getIsMultiLine() {
        return this.IsMultiLine;
    }

    /**
     * Set <p>Whether multiple curves are displayed</p>
     * @param IsMultiLine <p>Whether multiple curves are displayed</p>
     */
    public void setIsMultiLine(Boolean IsMultiLine) {
        this.IsMultiLine = IsMultiLine;
    }

    /**
     * Get <p>List of time series data points</p> 
     * @return Series <p>List of time series data points</p>
     */
    public AgentMetricPoint [] getSeries() {
        return this.Series;
    }

    /**
     * Set <p>List of time series data points</p>
     * @param Series <p>List of time series data points</p>
     */
    public void setSeries(AgentMetricPoint [] Series) {
        this.Series = Series;
    }

    public AgentMetricChart() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AgentMetricChart(AgentMetricChart source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
        if (source.IsMultiLine != null) {
            this.IsMultiLine = new Boolean(source.IsMultiLine);
        }
        if (source.Series != null) {
            this.Series = new AgentMetricPoint[source.Series.length];
            for (int i = 0; i < source.Series.length; i++) {
                this.Series[i] = new AgentMetricPoint(source.Series[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "IsMultiLine", this.IsMultiLine);
        this.setParamArrayObj(map, prefix + "Series.", this.Series);

    }
}

