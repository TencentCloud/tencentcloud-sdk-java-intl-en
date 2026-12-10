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

public class AutoMlConf extends AbstractModel {

    /**
    * Evaluation metrics: acc/auc/f1/mse/mae/rmse.
    */
    @SerializedName("EvaluationMetric")
    @Expose
    private String EvaluationMetric;

    /**
    * List of search spaces.
    */
    @SerializedName("SearchSpace")
    @Expose
    private String [] SearchSpace;

    /**
    * Maximum runtime in minutes. Default value: 60.
    */
    @SerializedName("MaxRuntimeMinutes")
    @Expose
    private Long MaxRuntimeMinutes;

    /**
    * Maximum number of runs. Default value: 100.
    */
    @SerializedName("MaxRunCount")
    @Expose
    private Long MaxRunCount;

    /**
    * Maximum concurrent runs. Default value: 1. Maximum value: 100.
    */
    @SerializedName("MaxConcurrency")
    @Expose
    private Long MaxConcurrency;

    /**
     * Get Evaluation metrics: acc/auc/f1/mse/mae/rmse. 
     * @return EvaluationMetric Evaluation metrics: acc/auc/f1/mse/mae/rmse.
     */
    public String getEvaluationMetric() {
        return this.EvaluationMetric;
    }

    /**
     * Set Evaluation metrics: acc/auc/f1/mse/mae/rmse.
     * @param EvaluationMetric Evaluation metrics: acc/auc/f1/mse/mae/rmse.
     */
    public void setEvaluationMetric(String EvaluationMetric) {
        this.EvaluationMetric = EvaluationMetric;
    }

    /**
     * Get List of search spaces. 
     * @return SearchSpace List of search spaces.
     */
    public String [] getSearchSpace() {
        return this.SearchSpace;
    }

    /**
     * Set List of search spaces.
     * @param SearchSpace List of search spaces.
     */
    public void setSearchSpace(String [] SearchSpace) {
        this.SearchSpace = SearchSpace;
    }

    /**
     * Get Maximum runtime in minutes. Default value: 60. 
     * @return MaxRuntimeMinutes Maximum runtime in minutes. Default value: 60.
     */
    public Long getMaxRuntimeMinutes() {
        return this.MaxRuntimeMinutes;
    }

    /**
     * Set Maximum runtime in minutes. Default value: 60.
     * @param MaxRuntimeMinutes Maximum runtime in minutes. Default value: 60.
     */
    public void setMaxRuntimeMinutes(Long MaxRuntimeMinutes) {
        this.MaxRuntimeMinutes = MaxRuntimeMinutes;
    }

    /**
     * Get Maximum number of runs. Default value: 100. 
     * @return MaxRunCount Maximum number of runs. Default value: 100.
     */
    public Long getMaxRunCount() {
        return this.MaxRunCount;
    }

    /**
     * Set Maximum number of runs. Default value: 100.
     * @param MaxRunCount Maximum number of runs. Default value: 100.
     */
    public void setMaxRunCount(Long MaxRunCount) {
        this.MaxRunCount = MaxRunCount;
    }

    /**
     * Get Maximum concurrent runs. Default value: 1. Maximum value: 100. 
     * @return MaxConcurrency Maximum concurrent runs. Default value: 1. Maximum value: 100.
     */
    public Long getMaxConcurrency() {
        return this.MaxConcurrency;
    }

    /**
     * Set Maximum concurrent runs. Default value: 1. Maximum value: 100.
     * @param MaxConcurrency Maximum concurrent runs. Default value: 1. Maximum value: 100.
     */
    public void setMaxConcurrency(Long MaxConcurrency) {
        this.MaxConcurrency = MaxConcurrency;
    }

    public AutoMlConf() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AutoMlConf(AutoMlConf source) {
        if (source.EvaluationMetric != null) {
            this.EvaluationMetric = new String(source.EvaluationMetric);
        }
        if (source.SearchSpace != null) {
            this.SearchSpace = new String[source.SearchSpace.length];
            for (int i = 0; i < source.SearchSpace.length; i++) {
                this.SearchSpace[i] = new String(source.SearchSpace[i]);
            }
        }
        if (source.MaxRuntimeMinutes != null) {
            this.MaxRuntimeMinutes = new Long(source.MaxRuntimeMinutes);
        }
        if (source.MaxRunCount != null) {
            this.MaxRunCount = new Long(source.MaxRunCount);
        }
        if (source.MaxConcurrency != null) {
            this.MaxConcurrency = new Long(source.MaxConcurrency);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EvaluationMetric", this.EvaluationMetric);
        this.setParamArraySimple(map, prefix + "SearchSpace.", this.SearchSpace);
        this.setParamSimple(map, prefix + "MaxRuntimeMinutes", this.MaxRuntimeMinutes);
        this.setParamSimple(map, prefix + "MaxRunCount", this.MaxRunCount);
        this.setParamSimple(map, prefix + "MaxConcurrency", this.MaxConcurrency);

    }
}

