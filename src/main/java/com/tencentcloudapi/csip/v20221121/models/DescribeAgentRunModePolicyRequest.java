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

public class DescribeAgentRunModePolicyRequest extends AbstractModel {

    /**
    * <p>Member id of the organization account.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Security-first offset. Default value: 0.</p>
    */
    @SerializedName("AdvanceOffset")
    @Expose
    private Long AdvanceOffset;

    /**
    * <p>Security-first page size. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("AdvanceLimit")
    @Expose
    private Long AdvanceLimit;

    /**
    * <p>Fuzzy search by instance ID, instance name, private IP, or public IP of security-first machines.</p>
    */
    @SerializedName("AdvanceKeyword")
    @Expose
    private String AdvanceKeyword;

    /**
    * <p>Custom offset. Default value: 0.</p>
    */
    @SerializedName("CustomOffset")
    @Expose
    private Long CustomOffset;

    /**
    * <p>Custom page size. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("CustomLimit")
    @Expose
    private Long CustomLimit;

    /**
    * <p>Fuzzy search by instance ID, instance name, private IP, or public IP of custom machines.</p>
    */
    @SerializedName("CustomKeyword")
    @Expose
    private String CustomKeyword;

    /**
    * <p>Business-first offset. Default value: 0.</p>
    */
    @SerializedName("BasicOffset")
    @Expose
    private Long BasicOffset;

    /**
    * <p>Business-first page size. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("BasicLimit")
    @Expose
    private Long BasicLimit;

    /**
    * <p>Array of Filter conditions (Multiple filters are combined with AND; multiple Values within a Filter are combined with OR).</p>
    */
    @SerializedName("BasicFilters")
    @Expose
    private Filters [] BasicFilters;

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
     * Get <p>Security-first offset. Default value: 0.</p> 
     * @return AdvanceOffset <p>Security-first offset. Default value: 0.</p>
     */
    public Long getAdvanceOffset() {
        return this.AdvanceOffset;
    }

    /**
     * Set <p>Security-first offset. Default value: 0.</p>
     * @param AdvanceOffset <p>Security-first offset. Default value: 0.</p>
     */
    public void setAdvanceOffset(Long AdvanceOffset) {
        this.AdvanceOffset = AdvanceOffset;
    }

    /**
     * Get <p>Security-first page size. Default value: 20. Maximum value: 100.</p> 
     * @return AdvanceLimit <p>Security-first page size. Default value: 20. Maximum value: 100.</p>
     */
    public Long getAdvanceLimit() {
        return this.AdvanceLimit;
    }

    /**
     * Set <p>Security-first page size. Default value: 20. Maximum value: 100.</p>
     * @param AdvanceLimit <p>Security-first page size. Default value: 20. Maximum value: 100.</p>
     */
    public void setAdvanceLimit(Long AdvanceLimit) {
        this.AdvanceLimit = AdvanceLimit;
    }

    /**
     * Get <p>Fuzzy search by instance ID, instance name, private IP, or public IP of security-first machines.</p> 
     * @return AdvanceKeyword <p>Fuzzy search by instance ID, instance name, private IP, or public IP of security-first machines.</p>
     */
    public String getAdvanceKeyword() {
        return this.AdvanceKeyword;
    }

    /**
     * Set <p>Fuzzy search by instance ID, instance name, private IP, or public IP of security-first machines.</p>
     * @param AdvanceKeyword <p>Fuzzy search by instance ID, instance name, private IP, or public IP of security-first machines.</p>
     */
    public void setAdvanceKeyword(String AdvanceKeyword) {
        this.AdvanceKeyword = AdvanceKeyword;
    }

    /**
     * Get <p>Custom offset. Default value: 0.</p> 
     * @return CustomOffset <p>Custom offset. Default value: 0.</p>
     */
    public Long getCustomOffset() {
        return this.CustomOffset;
    }

    /**
     * Set <p>Custom offset. Default value: 0.</p>
     * @param CustomOffset <p>Custom offset. Default value: 0.</p>
     */
    public void setCustomOffset(Long CustomOffset) {
        this.CustomOffset = CustomOffset;
    }

    /**
     * Get <p>Custom page size. Default value: 20. Maximum value: 100.</p> 
     * @return CustomLimit <p>Custom page size. Default value: 20. Maximum value: 100.</p>
     */
    public Long getCustomLimit() {
        return this.CustomLimit;
    }

    /**
     * Set <p>Custom page size. Default value: 20. Maximum value: 100.</p>
     * @param CustomLimit <p>Custom page size. Default value: 20. Maximum value: 100.</p>
     */
    public void setCustomLimit(Long CustomLimit) {
        this.CustomLimit = CustomLimit;
    }

    /**
     * Get <p>Fuzzy search by instance ID, instance name, private IP, or public IP of custom machines.</p> 
     * @return CustomKeyword <p>Fuzzy search by instance ID, instance name, private IP, or public IP of custom machines.</p>
     */
    public String getCustomKeyword() {
        return this.CustomKeyword;
    }

    /**
     * Set <p>Fuzzy search by instance ID, instance name, private IP, or public IP of custom machines.</p>
     * @param CustomKeyword <p>Fuzzy search by instance ID, instance name, private IP, or public IP of custom machines.</p>
     */
    public void setCustomKeyword(String CustomKeyword) {
        this.CustomKeyword = CustomKeyword;
    }

    /**
     * Get <p>Business-first offset. Default value: 0.</p> 
     * @return BasicOffset <p>Business-first offset. Default value: 0.</p>
     */
    public Long getBasicOffset() {
        return this.BasicOffset;
    }

    /**
     * Set <p>Business-first offset. Default value: 0.</p>
     * @param BasicOffset <p>Business-first offset. Default value: 0.</p>
     */
    public void setBasicOffset(Long BasicOffset) {
        this.BasicOffset = BasicOffset;
    }

    /**
     * Get <p>Business-first page size. Default value: 20. Maximum value: 100.</p> 
     * @return BasicLimit <p>Business-first page size. Default value: 20. Maximum value: 100.</p>
     */
    public Long getBasicLimit() {
        return this.BasicLimit;
    }

    /**
     * Set <p>Business-first page size. Default value: 20. Maximum value: 100.</p>
     * @param BasicLimit <p>Business-first page size. Default value: 20. Maximum value: 100.</p>
     */
    public void setBasicLimit(Long BasicLimit) {
        this.BasicLimit = BasicLimit;
    }

    /**
     * Get <p>Array of Filter conditions (Multiple filters are combined with AND; multiple Values within a Filter are combined with OR).</p> 
     * @return BasicFilters <p>Array of Filter conditions (Multiple filters are combined with AND; multiple Values within a Filter are combined with OR).</p>
     */
    public Filters [] getBasicFilters() {
        return this.BasicFilters;
    }

    /**
     * Set <p>Array of Filter conditions (Multiple filters are combined with AND; multiple Values within a Filter are combined with OR).</p>
     * @param BasicFilters <p>Array of Filter conditions (Multiple filters are combined with AND; multiple Values within a Filter are combined with OR).</p>
     */
    public void setBasicFilters(Filters [] BasicFilters) {
        this.BasicFilters = BasicFilters;
    }

    public DescribeAgentRunModePolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentRunModePolicyRequest(DescribeAgentRunModePolicyRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.AdvanceOffset != null) {
            this.AdvanceOffset = new Long(source.AdvanceOffset);
        }
        if (source.AdvanceLimit != null) {
            this.AdvanceLimit = new Long(source.AdvanceLimit);
        }
        if (source.AdvanceKeyword != null) {
            this.AdvanceKeyword = new String(source.AdvanceKeyword);
        }
        if (source.CustomOffset != null) {
            this.CustomOffset = new Long(source.CustomOffset);
        }
        if (source.CustomLimit != null) {
            this.CustomLimit = new Long(source.CustomLimit);
        }
        if (source.CustomKeyword != null) {
            this.CustomKeyword = new String(source.CustomKeyword);
        }
        if (source.BasicOffset != null) {
            this.BasicOffset = new Long(source.BasicOffset);
        }
        if (source.BasicLimit != null) {
            this.BasicLimit = new Long(source.BasicLimit);
        }
        if (source.BasicFilters != null) {
            this.BasicFilters = new Filters[source.BasicFilters.length];
            for (int i = 0; i < source.BasicFilters.length; i++) {
                this.BasicFilters[i] = new Filters(source.BasicFilters[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "AdvanceOffset", this.AdvanceOffset);
        this.setParamSimple(map, prefix + "AdvanceLimit", this.AdvanceLimit);
        this.setParamSimple(map, prefix + "AdvanceKeyword", this.AdvanceKeyword);
        this.setParamSimple(map, prefix + "CustomOffset", this.CustomOffset);
        this.setParamSimple(map, prefix + "CustomLimit", this.CustomLimit);
        this.setParamSimple(map, prefix + "CustomKeyword", this.CustomKeyword);
        this.setParamSimple(map, prefix + "BasicOffset", this.BasicOffset);
        this.setParamSimple(map, prefix + "BasicLimit", this.BasicLimit);
        this.setParamArrayObj(map, prefix + "BasicFilters.", this.BasicFilters);

    }
}

