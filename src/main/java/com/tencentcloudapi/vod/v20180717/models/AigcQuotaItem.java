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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AigcQuotaItem extends AbstractModel {

    /**
    * <p>Quota type</p><p>Valid values:</p><ul><li>Image: AIGC image generation task</li><li>Video: AIGC video generation task</li><li>Text: AIGC text generation task</li></ul>
    */
    @SerializedName("QuotaType")
    @Expose
    private String QuotaType;

    /**
    * <p>This parameter is valid only when QuotaLimit=Text. It is used to select the ApiToken for quota limiting.</p>
    */
    @SerializedName("ApiToken")
    @Expose
    private String ApiToken;

    /**
    * <p>Task quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul>
    */
    @SerializedName("QuotaLimit")
    @Expose
    private Long QuotaLimit;

    /**
    * <p>Used quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul>
    */
    @SerializedName("Usage")
    @Expose
    private Long Usage;

    /**
    * <p>Quota reset cycle.</p><p>Valid values:</p><ul><li>Day: Reset daily.</li><li>Month: Reset on a specified day each month.</li><li>Total: Never reset. The QuotaLimit parameter is the total quota.</li></ul>
    */
    @SerializedName("QuotaPeriod")
    @Expose
    private String QuotaPeriod;

    /**
    * <p>Reset date of the monthly quota. This parameter is valid only when QuotaPeriod=Month.</p><p>If the selected date does not exist in the current month, the quota is reset at 00:00 on the 1st day of the next month.</p>
    */
    @SerializedName("ResetDay")
    @Expose
    private Long ResetDay;

    /**
    * <p>Whether to enable quota setting by model</p><p>Valid values:</p><ul><li>ON: Enable</li><li>OFF: Disable</li></ul><p>Default value: OFF</p>
    */
    @SerializedName("ModelQuotaSwitch")
    @Expose
    private String ModelQuotaSwitch;

    /**
    * <p>Quota set by model. This parameter is valid only when ModelQuotaSwitch=ON.</p>
    */
    @SerializedName("ModelQuotas")
    @Expose
    private AigcModelQuotaWithUsage [] ModelQuotas;

    /**
     * Get <p>Quota type</p><p>Valid values:</p><ul><li>Image: AIGC image generation task</li><li>Video: AIGC video generation task</li><li>Text: AIGC text generation task</li></ul> 
     * @return QuotaType <p>Quota type</p><p>Valid values:</p><ul><li>Image: AIGC image generation task</li><li>Video: AIGC video generation task</li><li>Text: AIGC text generation task</li></ul>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>Quota type</p><p>Valid values:</p><ul><li>Image: AIGC image generation task</li><li>Video: AIGC video generation task</li><li>Text: AIGC text generation task</li></ul>
     * @param QuotaType <p>Quota type</p><p>Valid values:</p><ul><li>Image: AIGC image generation task</li><li>Video: AIGC video generation task</li><li>Text: AIGC text generation task</li></ul>
     */
    public void setQuotaType(String QuotaType) {
        this.QuotaType = QuotaType;
    }

    /**
     * Get <p>This parameter is valid only when QuotaLimit=Text. It is used to select the ApiToken for quota limiting.</p> 
     * @return ApiToken <p>This parameter is valid only when QuotaLimit=Text. It is used to select the ApiToken for quota limiting.</p>
     */
    public String getApiToken() {
        return this.ApiToken;
    }

    /**
     * Set <p>This parameter is valid only when QuotaLimit=Text. It is used to select the ApiToken for quota limiting.</p>
     * @param ApiToken <p>This parameter is valid only when QuotaLimit=Text. It is used to select the ApiToken for quota limiting.</p>
     */
    public void setApiToken(String ApiToken) {
        this.ApiToken = ApiToken;
    }

    /**
     * Get <p>Task quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul> 
     * @return QuotaLimit <p>Task quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul>
     */
    public Long getQuotaLimit() {
        return this.QuotaLimit;
    }

    /**
     * Set <p>Task quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul>
     * @param QuotaLimit <p>Task quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul>
     */
    public void setQuotaLimit(Long QuotaLimit) {
        this.QuotaLimit = QuotaLimit;
    }

    /**
     * Get <p>Used quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul> 
     * @return Usage <p>Used quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul>
     */
    public Long getUsage() {
        return this.Usage;
    }

    /**
     * Set <p>Used quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul>
     * @param Usage <p>Used quota</p><p>Unit:</p><ul><li>When QuotaLimit=Image, the unit is images</li><li>When QuotaLimit=Video, the unit is seconds</li><li>When QuotaLimit=Text, the unit is tokens</li></ul>
     */
    public void setUsage(Long Usage) {
        this.Usage = Usage;
    }

    /**
     * Get <p>Quota reset cycle.</p><p>Valid values:</p><ul><li>Day: Reset daily.</li><li>Month: Reset on a specified day each month.</li><li>Total: Never reset. The QuotaLimit parameter is the total quota.</li></ul> 
     * @return QuotaPeriod <p>Quota reset cycle.</p><p>Valid values:</p><ul><li>Day: Reset daily.</li><li>Month: Reset on a specified day each month.</li><li>Total: Never reset. The QuotaLimit parameter is the total quota.</li></ul>
     */
    public String getQuotaPeriod() {
        return this.QuotaPeriod;
    }

    /**
     * Set <p>Quota reset cycle.</p><p>Valid values:</p><ul><li>Day: Reset daily.</li><li>Month: Reset on a specified day each month.</li><li>Total: Never reset. The QuotaLimit parameter is the total quota.</li></ul>
     * @param QuotaPeriod <p>Quota reset cycle.</p><p>Valid values:</p><ul><li>Day: Reset daily.</li><li>Month: Reset on a specified day each month.</li><li>Total: Never reset. The QuotaLimit parameter is the total quota.</li></ul>
     */
    public void setQuotaPeriod(String QuotaPeriod) {
        this.QuotaPeriod = QuotaPeriod;
    }

    /**
     * Get <p>Reset date of the monthly quota. This parameter is valid only when QuotaPeriod=Month.</p><p>If the selected date does not exist in the current month, the quota is reset at 00:00 on the 1st day of the next month.</p> 
     * @return ResetDay <p>Reset date of the monthly quota. This parameter is valid only when QuotaPeriod=Month.</p><p>If the selected date does not exist in the current month, the quota is reset at 00:00 on the 1st day of the next month.</p>
     */
    public Long getResetDay() {
        return this.ResetDay;
    }

    /**
     * Set <p>Reset date of the monthly quota. This parameter is valid only when QuotaPeriod=Month.</p><p>If the selected date does not exist in the current month, the quota is reset at 00:00 on the 1st day of the next month.</p>
     * @param ResetDay <p>Reset date of the monthly quota. This parameter is valid only when QuotaPeriod=Month.</p><p>If the selected date does not exist in the current month, the quota is reset at 00:00 on the 1st day of the next month.</p>
     */
    public void setResetDay(Long ResetDay) {
        this.ResetDay = ResetDay;
    }

    /**
     * Get <p>Whether to enable quota setting by model</p><p>Valid values:</p><ul><li>ON: Enable</li><li>OFF: Disable</li></ul><p>Default value: OFF</p> 
     * @return ModelQuotaSwitch <p>Whether to enable quota setting by model</p><p>Valid values:</p><ul><li>ON: Enable</li><li>OFF: Disable</li></ul><p>Default value: OFF</p>
     */
    public String getModelQuotaSwitch() {
        return this.ModelQuotaSwitch;
    }

    /**
     * Set <p>Whether to enable quota setting by model</p><p>Valid values:</p><ul><li>ON: Enable</li><li>OFF: Disable</li></ul><p>Default value: OFF</p>
     * @param ModelQuotaSwitch <p>Whether to enable quota setting by model</p><p>Valid values:</p><ul><li>ON: Enable</li><li>OFF: Disable</li></ul><p>Default value: OFF</p>
     */
    public void setModelQuotaSwitch(String ModelQuotaSwitch) {
        this.ModelQuotaSwitch = ModelQuotaSwitch;
    }

    /**
     * Get <p>Quota set by model. This parameter is valid only when ModelQuotaSwitch=ON.</p> 
     * @return ModelQuotas <p>Quota set by model. This parameter is valid only when ModelQuotaSwitch=ON.</p>
     */
    public AigcModelQuotaWithUsage [] getModelQuotas() {
        return this.ModelQuotas;
    }

    /**
     * Set <p>Quota set by model. This parameter is valid only when ModelQuotaSwitch=ON.</p>
     * @param ModelQuotas <p>Quota set by model. This parameter is valid only when ModelQuotaSwitch=ON.</p>
     */
    public void setModelQuotas(AigcModelQuotaWithUsage [] ModelQuotas) {
        this.ModelQuotas = ModelQuotas;
    }

    public AigcQuotaItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcQuotaItem(AigcQuotaItem source) {
        if (source.QuotaType != null) {
            this.QuotaType = new String(source.QuotaType);
        }
        if (source.ApiToken != null) {
            this.ApiToken = new String(source.ApiToken);
        }
        if (source.QuotaLimit != null) {
            this.QuotaLimit = new Long(source.QuotaLimit);
        }
        if (source.Usage != null) {
            this.Usage = new Long(source.Usage);
        }
        if (source.QuotaPeriod != null) {
            this.QuotaPeriod = new String(source.QuotaPeriod);
        }
        if (source.ResetDay != null) {
            this.ResetDay = new Long(source.ResetDay);
        }
        if (source.ModelQuotaSwitch != null) {
            this.ModelQuotaSwitch = new String(source.ModelQuotaSwitch);
        }
        if (source.ModelQuotas != null) {
            this.ModelQuotas = new AigcModelQuotaWithUsage[source.ModelQuotas.length];
            for (int i = 0; i < source.ModelQuotas.length; i++) {
                this.ModelQuotas[i] = new AigcModelQuotaWithUsage(source.ModelQuotas[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "ApiToken", this.ApiToken);
        this.setParamSimple(map, prefix + "QuotaLimit", this.QuotaLimit);
        this.setParamSimple(map, prefix + "Usage", this.Usage);
        this.setParamSimple(map, prefix + "QuotaPeriod", this.QuotaPeriod);
        this.setParamSimple(map, prefix + "ResetDay", this.ResetDay);
        this.setParamSimple(map, prefix + "ModelQuotaSwitch", this.ModelQuotaSwitch);
        this.setParamArrayObj(map, prefix + "ModelQuotas.", this.ModelQuotas);

    }
}

