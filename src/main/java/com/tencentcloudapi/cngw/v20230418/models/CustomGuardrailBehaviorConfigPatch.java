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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomGuardrailBehaviorConfigPatch extends AbstractModel {

    /**
    * <p>Detection direction. Valid values: input, output, and both.</p>
    */
    @SerializedName("Direction")
    @Expose
    private String Direction;

    /**
    * <p>Partial update: if this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required. observe only observes records, while block performs blocking on hits or output replacement that meets the conditions. Default values are no longer automatically filled. Review exceptions are handled by FailureMode.</p>
    */
    @SerializedName("HandleAction")
    @Expose
    private String HandleAction;

    /**
    * <p>Partial update: If this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required integer, 50–5000 milliseconds. 0 is invalid and no longer represents the default value. The console initially displays 500, but API callers must still pass this parameter. This is the timeout for each review HTTP call, not the duration of the entire model generation or SSE connection.</p>
    */
    @SerializedName("TimeoutMs")
    @Expose
    private Long TimeoutMs;

    /**
    * <p>When errors occur in the review service or review relay, they are handled according to this policy. open allows the request, while closed blocks it.</p>
    */
    @SerializedName("FailureMode")
    @Expose
    private String FailureMode;

    /**
     * Get <p>Detection direction. Valid values: input, output, and both.</p> 
     * @return Direction <p>Detection direction. Valid values: input, output, and both.</p>
     */
    public String getDirection() {
        return this.Direction;
    }

    /**
     * Set <p>Detection direction. Valid values: input, output, and both.</p>
     * @param Direction <p>Detection direction. Valid values: input, output, and both.</p>
     */
    public void setDirection(String Direction) {
        this.Direction = Direction;
    }

    /**
     * Get <p>Partial update: if this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required. observe only observes records, while block performs blocking on hits or output replacement that meets the conditions. Default values are no longer automatically filled. Review exceptions are handled by FailureMode.</p> 
     * @return HandleAction <p>Partial update: if this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required. observe only observes records, while block performs blocking on hits or output replacement that meets the conditions. Default values are no longer automatically filled. Review exceptions are handled by FailureMode.</p>
     */
    public String getHandleAction() {
        return this.HandleAction;
    }

    /**
     * Set <p>Partial update: if this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required. observe only observes records, while block performs blocking on hits or output replacement that meets the conditions. Default values are no longer automatically filled. Review exceptions are handled by FailureMode.</p>
     * @param HandleAction <p>Partial update: if this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required. observe only observes records, while block performs blocking on hits or output replacement that meets the conditions. Default values are no longer automatically filled. Review exceptions are handled by FailureMode.</p>
     */
    public void setHandleAction(String HandleAction) {
        this.HandleAction = HandleAction;
    }

    /**
     * Get <p>Partial update: If this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required integer, 50–5000 milliseconds. 0 is invalid and no longer represents the default value. The console initially displays 500, but API callers must still pass this parameter. This is the timeout for each review HTTP call, not the duration of the entire model generation or SSE connection.</p> 
     * @return TimeoutMs <p>Partial update: If this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required integer, 50–5000 milliseconds. 0 is invalid and no longer represents the default value. The console initially displays 500, but API callers must still pass this parameter. This is the timeout for each review HTTP call, not the duration of the entire model generation or SSE connection.</p>
     */
    public Long getTimeoutMs() {
        return this.TimeoutMs;
    }

    /**
     * Set <p>Partial update: If this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required integer, 50–5000 milliseconds. 0 is invalid and no longer represents the default value. The console initially displays 500, but API callers must still pass this parameter. This is the timeout for each review HTTP call, not the duration of the entire model generation or SSE connection.</p>
     * @param TimeoutMs <p>Partial update: If this field is omitted, the original value is retained. If explicitly specified, it must meet the enum and conditional required constraints. Required integer, 50–5000 milliseconds. 0 is invalid and no longer represents the default value. The console initially displays 500, but API callers must still pass this parameter. This is the timeout for each review HTTP call, not the duration of the entire model generation or SSE connection.</p>
     */
    public void setTimeoutMs(Long TimeoutMs) {
        this.TimeoutMs = TimeoutMs;
    }

    /**
     * Get <p>When errors occur in the review service or review relay, they are handled according to this policy. open allows the request, while closed blocks it.</p> 
     * @return FailureMode <p>When errors occur in the review service or review relay, they are handled according to this policy. open allows the request, while closed blocks it.</p>
     */
    public String getFailureMode() {
        return this.FailureMode;
    }

    /**
     * Set <p>When errors occur in the review service or review relay, they are handled according to this policy. open allows the request, while closed blocks it.</p>
     * @param FailureMode <p>When errors occur in the review service or review relay, they are handled according to this policy. open allows the request, while closed blocks it.</p>
     */
    public void setFailureMode(String FailureMode) {
        this.FailureMode = FailureMode;
    }

    public CustomGuardrailBehaviorConfigPatch() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailBehaviorConfigPatch(CustomGuardrailBehaviorConfigPatch source) {
        if (source.Direction != null) {
            this.Direction = new String(source.Direction);
        }
        if (source.HandleAction != null) {
            this.HandleAction = new String(source.HandleAction);
        }
        if (source.TimeoutMs != null) {
            this.TimeoutMs = new Long(source.TimeoutMs);
        }
        if (source.FailureMode != null) {
            this.FailureMode = new String(source.FailureMode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Direction", this.Direction);
        this.setParamSimple(map, prefix + "HandleAction", this.HandleAction);
        this.setParamSimple(map, prefix + "TimeoutMs", this.TimeoutMs);
        this.setParamSimple(map, prefix + "FailureMode", this.FailureMode);

    }
}

