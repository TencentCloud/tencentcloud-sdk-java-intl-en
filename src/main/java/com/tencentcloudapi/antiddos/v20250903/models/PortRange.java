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
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PortRange extends AbstractModel {

    /**
    * <p>Start port.</p><p>Value range: [1, 65535]</p><p>When it is the same as <code>ToPort</code>, it indicates a single port.</p>
    */
    @SerializedName("FromPort")
    @Expose
    private Long FromPort;

    /**
    * <p>End port.</p><p>Value range: [1, 65535]</p>
    */
    @SerializedName("ToPort")
    @Expose
    private Long ToPort;

    /**
     * Get <p>Start port.</p><p>Value range: [1, 65535]</p><p>When it is the same as <code>ToPort</code>, it indicates a single port.</p> 
     * @return FromPort <p>Start port.</p><p>Value range: [1, 65535]</p><p>When it is the same as <code>ToPort</code>, it indicates a single port.</p>
     */
    public Long getFromPort() {
        return this.FromPort;
    }

    /**
     * Set <p>Start port.</p><p>Value range: [1, 65535]</p><p>When it is the same as <code>ToPort</code>, it indicates a single port.</p>
     * @param FromPort <p>Start port.</p><p>Value range: [1, 65535]</p><p>When it is the same as <code>ToPort</code>, it indicates a single port.</p>
     */
    public void setFromPort(Long FromPort) {
        this.FromPort = FromPort;
    }

    /**
     * Get <p>End port.</p><p>Value range: [1, 65535]</p> 
     * @return ToPort <p>End port.</p><p>Value range: [1, 65535]</p>
     */
    public Long getToPort() {
        return this.ToPort;
    }

    /**
     * Set <p>End port.</p><p>Value range: [1, 65535]</p>
     * @param ToPort <p>End port.</p><p>Value range: [1, 65535]</p>
     */
    public void setToPort(Long ToPort) {
        this.ToPort = ToPort;
    }

    public PortRange() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PortRange(PortRange source) {
        if (source.FromPort != null) {
            this.FromPort = new Long(source.FromPort);
        }
        if (source.ToPort != null) {
            this.ToPort = new Long(source.ToPort);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FromPort", this.FromPort);
        this.setParamSimple(map, prefix + "ToPort", this.ToPort);

    }
}

