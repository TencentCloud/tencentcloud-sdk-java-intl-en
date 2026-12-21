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
package com.tencentcloudapi.tdmysql.v20211122.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyPasswordComplexityRequest extends AbstractModel {

    /**
    * <p>Instance name.</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Indicates whether to enable password complexity.</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>Minimum number of uppercase and lowercase characters.</p><p>Valid range: [1, 16].</p>
    */
    @SerializedName("MixedCaseCount")
    @Expose
    private Long MixedCaseCount;

    /**
    * <p>Minimum number of numeric characters.</p><p>Valid range: [1, 16].</p>
    */
    @SerializedName("NumberCount")
    @Expose
    private Long NumberCount;

    /**
    * <p>Minimum number of special characters.</p><p>Valid range: [1, 16].</p>
    */
    @SerializedName("SpecialCharCount")
    @Expose
    private Long SpecialCharCount;

    /**
    * <p>Minimum password length.</p><p>Valid range: [8, 64].</p>
    */
    @SerializedName("Length")
    @Expose
    private Long Length;

    /**
     * Get <p>Instance name.</p> 
     * @return InstanceId <p>Instance name.</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>Instance name.</p>
     * @param InstanceId <p>Instance name.</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>Indicates whether to enable password complexity.</p> 
     * @return Enable <p>Indicates whether to enable password complexity.</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>Indicates whether to enable password complexity.</p>
     * @param Enable <p>Indicates whether to enable password complexity.</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>Minimum number of uppercase and lowercase characters.</p><p>Valid range: [1, 16].</p> 
     * @return MixedCaseCount <p>Minimum number of uppercase and lowercase characters.</p><p>Valid range: [1, 16].</p>
     */
    public Long getMixedCaseCount() {
        return this.MixedCaseCount;
    }

    /**
     * Set <p>Minimum number of uppercase and lowercase characters.</p><p>Valid range: [1, 16].</p>
     * @param MixedCaseCount <p>Minimum number of uppercase and lowercase characters.</p><p>Valid range: [1, 16].</p>
     */
    public void setMixedCaseCount(Long MixedCaseCount) {
        this.MixedCaseCount = MixedCaseCount;
    }

    /**
     * Get <p>Minimum number of numeric characters.</p><p>Valid range: [1, 16].</p> 
     * @return NumberCount <p>Minimum number of numeric characters.</p><p>Valid range: [1, 16].</p>
     */
    public Long getNumberCount() {
        return this.NumberCount;
    }

    /**
     * Set <p>Minimum number of numeric characters.</p><p>Valid range: [1, 16].</p>
     * @param NumberCount <p>Minimum number of numeric characters.</p><p>Valid range: [1, 16].</p>
     */
    public void setNumberCount(Long NumberCount) {
        this.NumberCount = NumberCount;
    }

    /**
     * Get <p>Minimum number of special characters.</p><p>Valid range: [1, 16].</p> 
     * @return SpecialCharCount <p>Minimum number of special characters.</p><p>Valid range: [1, 16].</p>
     */
    public Long getSpecialCharCount() {
        return this.SpecialCharCount;
    }

    /**
     * Set <p>Minimum number of special characters.</p><p>Valid range: [1, 16].</p>
     * @param SpecialCharCount <p>Minimum number of special characters.</p><p>Valid range: [1, 16].</p>
     */
    public void setSpecialCharCount(Long SpecialCharCount) {
        this.SpecialCharCount = SpecialCharCount;
    }

    /**
     * Get <p>Minimum password length.</p><p>Valid range: [8, 64].</p> 
     * @return Length <p>Minimum password length.</p><p>Valid range: [8, 64].</p>
     */
    public Long getLength() {
        return this.Length;
    }

    /**
     * Set <p>Minimum password length.</p><p>Valid range: [8, 64].</p>
     * @param Length <p>Minimum password length.</p><p>Valid range: [8, 64].</p>
     */
    public void setLength(Long Length) {
        this.Length = Length;
    }

    public ModifyPasswordComplexityRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyPasswordComplexityRequest(ModifyPasswordComplexityRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.MixedCaseCount != null) {
            this.MixedCaseCount = new Long(source.MixedCaseCount);
        }
        if (source.NumberCount != null) {
            this.NumberCount = new Long(source.NumberCount);
        }
        if (source.SpecialCharCount != null) {
            this.SpecialCharCount = new Long(source.SpecialCharCount);
        }
        if (source.Length != null) {
            this.Length = new Long(source.Length);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "MixedCaseCount", this.MixedCaseCount);
        this.setParamSimple(map, prefix + "NumberCount", this.NumberCount);
        this.setParamSimple(map, prefix + "SpecialCharCount", this.SpecialCharCount);
        this.setParamSimple(map, prefix + "Length", this.Length);

    }
}

