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

public class DescribeApplicationUsageAnalysisRes extends AbstractModel {

    /**
    * <p>Number of active users.</p>
    */
    @SerializedName("ActiveUsers")
    @Expose
    private Long ActiveUsers;

    /**
    * <p>Number of new devices.</p>
    */
    @SerializedName("NewUsers")
    @Expose
    private Long NewUsers;

    /**
    * <p>Number of mini program launches.</p>
    */
    @SerializedName("StartsNums")
    @Expose
    private Long StartsNums;

    /**
    * <p>Average usage duration per user.</p>
    */
    @SerializedName("AvgUsageDuration")
    @Expose
    private String AvgUsageDuration;

    /**
    * <p>Number of valid ad impressions.</p>
    */
    @SerializedName("AdvertImpressions")
    @Expose
    private Long AdvertImpressions;

    /**
    * <p>Estimated ad earnings.</p>
    */
    @SerializedName("AdvertEstimatedEarnings")
    @Expose
    private String AdvertEstimatedEarnings;

    /**
     * Get <p>Number of active users.</p> 
     * @return ActiveUsers <p>Number of active users.</p>
     */
    public Long getActiveUsers() {
        return this.ActiveUsers;
    }

    /**
     * Set <p>Number of active users.</p>
     * @param ActiveUsers <p>Number of active users.</p>
     */
    public void setActiveUsers(Long ActiveUsers) {
        this.ActiveUsers = ActiveUsers;
    }

    /**
     * Get <p>Number of new devices.</p> 
     * @return NewUsers <p>Number of new devices.</p>
     */
    public Long getNewUsers() {
        return this.NewUsers;
    }

    /**
     * Set <p>Number of new devices.</p>
     * @param NewUsers <p>Number of new devices.</p>
     */
    public void setNewUsers(Long NewUsers) {
        this.NewUsers = NewUsers;
    }

    /**
     * Get <p>Number of mini program launches.</p> 
     * @return StartsNums <p>Number of mini program launches.</p>
     */
    public Long getStartsNums() {
        return this.StartsNums;
    }

    /**
     * Set <p>Number of mini program launches.</p>
     * @param StartsNums <p>Number of mini program launches.</p>
     */
    public void setStartsNums(Long StartsNums) {
        this.StartsNums = StartsNums;
    }

    /**
     * Get <p>Average usage duration per user.</p> 
     * @return AvgUsageDuration <p>Average usage duration per user.</p>
     */
    public String getAvgUsageDuration() {
        return this.AvgUsageDuration;
    }

    /**
     * Set <p>Average usage duration per user.</p>
     * @param AvgUsageDuration <p>Average usage duration per user.</p>
     */
    public void setAvgUsageDuration(String AvgUsageDuration) {
        this.AvgUsageDuration = AvgUsageDuration;
    }

    /**
     * Get <p>Number of valid ad impressions.</p> 
     * @return AdvertImpressions <p>Number of valid ad impressions.</p>
     */
    public Long getAdvertImpressions() {
        return this.AdvertImpressions;
    }

    /**
     * Set <p>Number of valid ad impressions.</p>
     * @param AdvertImpressions <p>Number of valid ad impressions.</p>
     */
    public void setAdvertImpressions(Long AdvertImpressions) {
        this.AdvertImpressions = AdvertImpressions;
    }

    /**
     * Get <p>Estimated ad earnings.</p> 
     * @return AdvertEstimatedEarnings <p>Estimated ad earnings.</p>
     */
    public String getAdvertEstimatedEarnings() {
        return this.AdvertEstimatedEarnings;
    }

    /**
     * Set <p>Estimated ad earnings.</p>
     * @param AdvertEstimatedEarnings <p>Estimated ad earnings.</p>
     */
    public void setAdvertEstimatedEarnings(String AdvertEstimatedEarnings) {
        this.AdvertEstimatedEarnings = AdvertEstimatedEarnings;
    }

    public DescribeApplicationUsageAnalysisRes() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeApplicationUsageAnalysisRes(DescribeApplicationUsageAnalysisRes source) {
        if (source.ActiveUsers != null) {
            this.ActiveUsers = new Long(source.ActiveUsers);
        }
        if (source.NewUsers != null) {
            this.NewUsers = new Long(source.NewUsers);
        }
        if (source.StartsNums != null) {
            this.StartsNums = new Long(source.StartsNums);
        }
        if (source.AvgUsageDuration != null) {
            this.AvgUsageDuration = new String(source.AvgUsageDuration);
        }
        if (source.AdvertImpressions != null) {
            this.AdvertImpressions = new Long(source.AdvertImpressions);
        }
        if (source.AdvertEstimatedEarnings != null) {
            this.AdvertEstimatedEarnings = new String(source.AdvertEstimatedEarnings);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ActiveUsers", this.ActiveUsers);
        this.setParamSimple(map, prefix + "NewUsers", this.NewUsers);
        this.setParamSimple(map, prefix + "StartsNums", this.StartsNums);
        this.setParamSimple(map, prefix + "AvgUsageDuration", this.AvgUsageDuration);
        this.setParamSimple(map, prefix + "AdvertImpressions", this.AdvertImpressions);
        this.setParamSimple(map, prefix + "AdvertEstimatedEarnings", this.AdvertEstimatedEarnings);

    }
}

