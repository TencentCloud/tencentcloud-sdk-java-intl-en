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

public class PortACLRules extends AbstractModel {

    /**
    * <p>List of port filtering rules.</p>
    */
    @SerializedName("Rules")
    @Expose
    private PortACLRule [] Rules;

    /**
     * Get <p>List of port filtering rules.</p> 
     * @return Rules <p>List of port filtering rules.</p>
     */
    public PortACLRule [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>List of port filtering rules.</p>
     * @param Rules <p>List of port filtering rules.</p>
     */
    public void setRules(PortACLRule [] Rules) {
        this.Rules = Rules;
    }

    public PortACLRules() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PortACLRules(PortACLRules source) {
        if (source.Rules != null) {
            this.Rules = new PortACLRule[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new PortACLRule(source.Rules[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);

    }
}

