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

public class AdvertTrendChart extends AbstractModel {

    /**
    * <p>Number of ad clicks.</p>
    */
    @SerializedName("ClicksNumber")
    @Expose
    private AnalysisDataData [] ClicksNumber;

    /**
    * <p>Effective cost per mille (eCPM), which is the estimated earnings per 1,000 ad impressions.</p>
    */
    @SerializedName("ECPM")
    @Expose
    private AnalysisDataData [] ECPM;

    /**
    * <p>Estimated earnings.</p>
    */
    @SerializedName("EstimatedEarnings")
    @Expose
    private AnalysisDataData [] EstimatedEarnings;

    /**
    * <p>Number of ad impressions.</p>
    */
    @SerializedName("Impressions")
    @Expose
    private AnalysisDataData [] Impressions;

    /**
    * <p>Number of ad requests.</p>
    */
    @SerializedName("RequestsNumber")
    @Expose
    private AnalysisDataData [] RequestsNumber;

    /**
     * Get <p>Number of ad clicks.</p> 
     * @return ClicksNumber <p>Number of ad clicks.</p>
     */
    public AnalysisDataData [] getClicksNumber() {
        return this.ClicksNumber;
    }

    /**
     * Set <p>Number of ad clicks.</p>
     * @param ClicksNumber <p>Number of ad clicks.</p>
     */
    public void setClicksNumber(AnalysisDataData [] ClicksNumber) {
        this.ClicksNumber = ClicksNumber;
    }

    /**
     * Get <p>Effective cost per mille (eCPM), which is the estimated earnings per 1,000 ad impressions.</p> 
     * @return ECPM <p>Effective cost per mille (eCPM), which is the estimated earnings per 1,000 ad impressions.</p>
     */
    public AnalysisDataData [] getECPM() {
        return this.ECPM;
    }

    /**
     * Set <p>Effective cost per mille (eCPM), which is the estimated earnings per 1,000 ad impressions.</p>
     * @param ECPM <p>Effective cost per mille (eCPM), which is the estimated earnings per 1,000 ad impressions.</p>
     */
    public void setECPM(AnalysisDataData [] ECPM) {
        this.ECPM = ECPM;
    }

    /**
     * Get <p>Estimated earnings.</p> 
     * @return EstimatedEarnings <p>Estimated earnings.</p>
     */
    public AnalysisDataData [] getEstimatedEarnings() {
        return this.EstimatedEarnings;
    }

    /**
     * Set <p>Estimated earnings.</p>
     * @param EstimatedEarnings <p>Estimated earnings.</p>
     */
    public void setEstimatedEarnings(AnalysisDataData [] EstimatedEarnings) {
        this.EstimatedEarnings = EstimatedEarnings;
    }

    /**
     * Get <p>Number of ad impressions.</p> 
     * @return Impressions <p>Number of ad impressions.</p>
     */
    public AnalysisDataData [] getImpressions() {
        return this.Impressions;
    }

    /**
     * Set <p>Number of ad impressions.</p>
     * @param Impressions <p>Number of ad impressions.</p>
     */
    public void setImpressions(AnalysisDataData [] Impressions) {
        this.Impressions = Impressions;
    }

    /**
     * Get <p>Number of ad requests.</p> 
     * @return RequestsNumber <p>Number of ad requests.</p>
     */
    public AnalysisDataData [] getRequestsNumber() {
        return this.RequestsNumber;
    }

    /**
     * Set <p>Number of ad requests.</p>
     * @param RequestsNumber <p>Number of ad requests.</p>
     */
    public void setRequestsNumber(AnalysisDataData [] RequestsNumber) {
        this.RequestsNumber = RequestsNumber;
    }

    public AdvertTrendChart() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AdvertTrendChart(AdvertTrendChart source) {
        if (source.ClicksNumber != null) {
            this.ClicksNumber = new AnalysisDataData[source.ClicksNumber.length];
            for (int i = 0; i < source.ClicksNumber.length; i++) {
                this.ClicksNumber[i] = new AnalysisDataData(source.ClicksNumber[i]);
            }
        }
        if (source.ECPM != null) {
            this.ECPM = new AnalysisDataData[source.ECPM.length];
            for (int i = 0; i < source.ECPM.length; i++) {
                this.ECPM[i] = new AnalysisDataData(source.ECPM[i]);
            }
        }
        if (source.EstimatedEarnings != null) {
            this.EstimatedEarnings = new AnalysisDataData[source.EstimatedEarnings.length];
            for (int i = 0; i < source.EstimatedEarnings.length; i++) {
                this.EstimatedEarnings[i] = new AnalysisDataData(source.EstimatedEarnings[i]);
            }
        }
        if (source.Impressions != null) {
            this.Impressions = new AnalysisDataData[source.Impressions.length];
            for (int i = 0; i < source.Impressions.length; i++) {
                this.Impressions[i] = new AnalysisDataData(source.Impressions[i]);
            }
        }
        if (source.RequestsNumber != null) {
            this.RequestsNumber = new AnalysisDataData[source.RequestsNumber.length];
            for (int i = 0; i < source.RequestsNumber.length; i++) {
                this.RequestsNumber[i] = new AnalysisDataData(source.RequestsNumber[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ClicksNumber.", this.ClicksNumber);
        this.setParamArrayObj(map, prefix + "ECPM.", this.ECPM);
        this.setParamArrayObj(map, prefix + "EstimatedEarnings.", this.EstimatedEarnings);
        this.setParamArrayObj(map, prefix + "Impressions.", this.Impressions);
        this.setParamArrayObj(map, prefix + "RequestsNumber.", this.RequestsNumber);

    }
}

