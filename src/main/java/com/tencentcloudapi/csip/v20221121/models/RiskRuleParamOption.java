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

public class RiskRuleParamOption extends AbstractModel {

    /**
    * <p>Value.</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * <p>Name.</p>
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
     * Get <p>Value.</p> 
     * @return Value <p>Value.</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>Value.</p>
     * @param Value <p>Value.</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get <p>Name.</p> 
     * @return Label <p>Name.</p>
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>Name.</p>
     * @param Label <p>Name.</p>
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    public RiskRuleParamOption() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskRuleParamOption(RiskRuleParamOption source) {
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Label", this.Label);

    }
}

