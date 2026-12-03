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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateRotationStatusRequest extends AbstractModel {

    /**
    * Name of the cloud product credential.
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * Indicates whether rotation is enabled.
true -- rotation is enabled;
false -- rotation is disabled.
    */
    @SerializedName("EnableRotation")
    @Expose
    private Boolean EnableRotation;

    /**
    * Rotation period in days. Valid range: 30 to 365.
    */
    @SerializedName("Frequency")
    @Expose
    private Long Frequency;

    /**
    * User-defined expected rotation start time in the format of 2006-01-02 15:04:05.
If EnableRotation is true and RotationBeginTime is not specified, the current time is used by default.
    */
    @SerializedName("RotationBeginTime")
    @Expose
    private String RotationBeginTime;

    /**
     * Get Name of the cloud product credential. 
     * @return SecretName Name of the cloud product credential.
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set Name of the cloud product credential.
     * @param SecretName Name of the cloud product credential.
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get Indicates whether rotation is enabled.
true -- rotation is enabled;
false -- rotation is disabled. 
     * @return EnableRotation Indicates whether rotation is enabled.
true -- rotation is enabled;
false -- rotation is disabled.
     */
    public Boolean getEnableRotation() {
        return this.EnableRotation;
    }

    /**
     * Set Indicates whether rotation is enabled.
true -- rotation is enabled;
false -- rotation is disabled.
     * @param EnableRotation Indicates whether rotation is enabled.
true -- rotation is enabled;
false -- rotation is disabled.
     */
    public void setEnableRotation(Boolean EnableRotation) {
        this.EnableRotation = EnableRotation;
    }

    /**
     * Get Rotation period in days. Valid range: 30 to 365. 
     * @return Frequency Rotation period in days. Valid range: 30 to 365.
     */
    public Long getFrequency() {
        return this.Frequency;
    }

    /**
     * Set Rotation period in days. Valid range: 30 to 365.
     * @param Frequency Rotation period in days. Valid range: 30 to 365.
     */
    public void setFrequency(Long Frequency) {
        this.Frequency = Frequency;
    }

    /**
     * Get User-defined expected rotation start time in the format of 2006-01-02 15:04:05.
If EnableRotation is true and RotationBeginTime is not specified, the current time is used by default. 
     * @return RotationBeginTime User-defined expected rotation start time in the format of 2006-01-02 15:04:05.
If EnableRotation is true and RotationBeginTime is not specified, the current time is used by default.
     */
    public String getRotationBeginTime() {
        return this.RotationBeginTime;
    }

    /**
     * Set User-defined expected rotation start time in the format of 2006-01-02 15:04:05.
If EnableRotation is true and RotationBeginTime is not specified, the current time is used by default.
     * @param RotationBeginTime User-defined expected rotation start time in the format of 2006-01-02 15:04:05.
If EnableRotation is true and RotationBeginTime is not specified, the current time is used by default.
     */
    public void setRotationBeginTime(String RotationBeginTime) {
        this.RotationBeginTime = RotationBeginTime;
    }

    public UpdateRotationStatusRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateRotationStatusRequest(UpdateRotationStatusRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.EnableRotation != null) {
            this.EnableRotation = new Boolean(source.EnableRotation);
        }
        if (source.Frequency != null) {
            this.Frequency = new Long(source.Frequency);
        }
        if (source.RotationBeginTime != null) {
            this.RotationBeginTime = new String(source.RotationBeginTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecretName", this.SecretName);
        this.setParamSimple(map, prefix + "EnableRotation", this.EnableRotation);
        this.setParamSimple(map, prefix + "Frequency", this.Frequency);
        this.setParamSimple(map, prefix + "RotationBeginTime", this.RotationBeginTime);

    }
}

