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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeVulFixRecommendListRequest extends AbstractModel {

    /**
    * <p>List of vulnerability IDs to be fixed. Recommendations are provided only when one vulnerability ID is passed in.</p>
    */
    @SerializedName("VulIds")
    @Expose
    private Long [] VulIds;

    /**
    * <p>List of host instance IDs selected by the user in the fix dialog box.<br>Recommendations are strictly limited to these assets.<br>Value range: [1, 500]. Exceeding this range returns a parameter error.</p>
    */
    @SerializedName("InstanceIds")
    @Expose
    private String [] InstanceIds;

    /**
    * <p>Member id of the organization account.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Pagination offset.<br>Value range: [0, +∞).<br>Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Number of returned items per page.<br>Value range: [1, 100].<br>Default value: 10.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>List of vulnerability IDs to be fixed. Recommendations are provided only when one vulnerability ID is passed in.</p> 
     * @return VulIds <p>List of vulnerability IDs to be fixed. Recommendations are provided only when one vulnerability ID is passed in.</p>
     */
    public Long [] getVulIds() {
        return this.VulIds;
    }

    /**
     * Set <p>List of vulnerability IDs to be fixed. Recommendations are provided only when one vulnerability ID is passed in.</p>
     * @param VulIds <p>List of vulnerability IDs to be fixed. Recommendations are provided only when one vulnerability ID is passed in.</p>
     */
    public void setVulIds(Long [] VulIds) {
        this.VulIds = VulIds;
    }

    /**
     * Get <p>List of host instance IDs selected by the user in the fix dialog box.<br>Recommendations are strictly limited to these assets.<br>Value range: [1, 500]. Exceeding this range returns a parameter error.</p> 
     * @return InstanceIds <p>List of host instance IDs selected by the user in the fix dialog box.<br>Recommendations are strictly limited to these assets.<br>Value range: [1, 500]. Exceeding this range returns a parameter error.</p>
     */
    public String [] getInstanceIds() {
        return this.InstanceIds;
    }

    /**
     * Set <p>List of host instance IDs selected by the user in the fix dialog box.<br>Recommendations are strictly limited to these assets.<br>Value range: [1, 500]. Exceeding this range returns a parameter error.</p>
     * @param InstanceIds <p>List of host instance IDs selected by the user in the fix dialog box.<br>Recommendations are strictly limited to these assets.<br>Value range: [1, 500]. Exceeding this range returns a parameter error.</p>
     */
    public void setInstanceIds(String [] InstanceIds) {
        this.InstanceIds = InstanceIds;
    }

    /**
     * Get <p>Member id of the organization account.</p> 
     * @return MemberId <p>Member id of the organization account.</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the organization account.</p>
     * @param MemberId <p>Member id of the organization account.</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Pagination offset.<br>Value range: [0, +∞).<br>Default value: 0.</p> 
     * @return Offset <p>Pagination offset.<br>Value range: [0, +∞).<br>Default value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Pagination offset.<br>Value range: [0, +∞).<br>Default value: 0.</p>
     * @param Offset <p>Pagination offset.<br>Value range: [0, +∞).<br>Default value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Number of returned items per page.<br>Value range: [1, 100].<br>Default value: 10.</p> 
     * @return Limit <p>Number of returned items per page.<br>Value range: [1, 100].<br>Default value: 10.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of returned items per page.<br>Value range: [1, 100].<br>Default value: 10.</p>
     * @param Limit <p>Number of returned items per page.<br>Value range: [1, 100].<br>Default value: 10.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeVulFixRecommendListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeVulFixRecommendListRequest(DescribeVulFixRecommendListRequest source) {
        if (source.VulIds != null) {
            this.VulIds = new Long[source.VulIds.length];
            for (int i = 0; i < source.VulIds.length; i++) {
                this.VulIds[i] = new Long(source.VulIds[i]);
            }
        }
        if (source.InstanceIds != null) {
            this.InstanceIds = new String[source.InstanceIds.length];
            for (int i = 0; i < source.InstanceIds.length; i++) {
                this.InstanceIds[i] = new String(source.InstanceIds[i]);
            }
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "VulIds.", this.VulIds);
        this.setParamArraySimple(map, prefix + "InstanceIds.", this.InstanceIds);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

