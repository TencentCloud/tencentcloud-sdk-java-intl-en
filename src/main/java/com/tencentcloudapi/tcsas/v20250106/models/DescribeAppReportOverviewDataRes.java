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

public class DescribeAppReportOverviewDataRes extends AbstractModel {

    /**
    * <p>Number of monthly active users (MAU).</p>
    */
    @SerializedName("MAU")
    @Expose
    private Long MAU;

    /**
    * <p>Number of created mini programs and mini games.</p>
    */
    @SerializedName("MNPNum")
    @Expose
    private Long MNPNum;

    /**
    * <p>Number of released mini programs and mini games.</p>
    */
    @SerializedName("OnlineMNPNum")
    @Expose
    private Long OnlineMNPNum;

    /**
     * Get <p>Number of monthly active users (MAU).</p> 
     * @return MAU <p>Number of monthly active users (MAU).</p>
     */
    public Long getMAU() {
        return this.MAU;
    }

    /**
     * Set <p>Number of monthly active users (MAU).</p>
     * @param MAU <p>Number of monthly active users (MAU).</p>
     */
    public void setMAU(Long MAU) {
        this.MAU = MAU;
    }

    /**
     * Get <p>Number of created mini programs and mini games.</p> 
     * @return MNPNum <p>Number of created mini programs and mini games.</p>
     */
    public Long getMNPNum() {
        return this.MNPNum;
    }

    /**
     * Set <p>Number of created mini programs and mini games.</p>
     * @param MNPNum <p>Number of created mini programs and mini games.</p>
     */
    public void setMNPNum(Long MNPNum) {
        this.MNPNum = MNPNum;
    }

    /**
     * Get <p>Number of released mini programs and mini games.</p> 
     * @return OnlineMNPNum <p>Number of released mini programs and mini games.</p>
     */
    public Long getOnlineMNPNum() {
        return this.OnlineMNPNum;
    }

    /**
     * Set <p>Number of released mini programs and mini games.</p>
     * @param OnlineMNPNum <p>Number of released mini programs and mini games.</p>
     */
    public void setOnlineMNPNum(Long OnlineMNPNum) {
        this.OnlineMNPNum = OnlineMNPNum;
    }

    public DescribeAppReportOverviewDataRes() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAppReportOverviewDataRes(DescribeAppReportOverviewDataRes source) {
        if (source.MAU != null) {
            this.MAU = new Long(source.MAU);
        }
        if (source.MNPNum != null) {
            this.MNPNum = new Long(source.MNPNum);
        }
        if (source.OnlineMNPNum != null) {
            this.OnlineMNPNum = new Long(source.OnlineMNPNum);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MAU", this.MAU);
        this.setParamSimple(map, prefix + "MNPNum", this.MNPNum);
        this.setParamSimple(map, prefix + "OnlineMNPNum", this.OnlineMNPNum);

    }
}

