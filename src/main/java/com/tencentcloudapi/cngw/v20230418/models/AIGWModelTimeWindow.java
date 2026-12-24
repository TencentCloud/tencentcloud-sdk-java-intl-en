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

public class AIGWModelTimeWindow extends AbstractModel {

    /**
    * <p>Model name.</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>Model provider identifier. Fill in as required by the corresponding API. It may be omitted in historical responses.</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>Whether to enable the time window. false indicates that the time is not limited.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>Time window rules within the same mount point. The time window is valid if any rule is met. A maximum of 3 rules is supported.</p>
    */
    @SerializedName("Rules")
    @Expose
    private AIGWTimeWindowRule [] Rules;

    /**
     * Get <p>Model name.</p> 
     * @return Model <p>Model name.</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>Model name.</p>
     * @param Model <p>Model name.</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>Model provider identifier. Fill in as required by the corresponding API. It may be omitted in historical responses.</p> 
     * @return Provider <p>Model provider identifier. Fill in as required by the corresponding API. It may be omitted in historical responses.</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>Model provider identifier. Fill in as required by the corresponding API. It may be omitted in historical responses.</p>
     * @param Provider <p>Model provider identifier. Fill in as required by the corresponding API. It may be omitted in historical responses.</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>Whether to enable the time window. false indicates that the time is not limited.</p> 
     * @return Enabled <p>Whether to enable the time window. false indicates that the time is not limited.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Whether to enable the time window. false indicates that the time is not limited.</p>
     * @param Enabled <p>Whether to enable the time window. false indicates that the time is not limited.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>Time window rules within the same mount point. The time window is valid if any rule is met. A maximum of 3 rules is supported.</p> 
     * @return Rules <p>Time window rules within the same mount point. The time window is valid if any rule is met. A maximum of 3 rules is supported.</p>
     */
    public AIGWTimeWindowRule [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>Time window rules within the same mount point. The time window is valid if any rule is met. A maximum of 3 rules is supported.</p>
     * @param Rules <p>Time window rules within the same mount point. The time window is valid if any rule is met. A maximum of 3 rules is supported.</p>
     */
    public void setRules(AIGWTimeWindowRule [] Rules) {
        this.Rules = Rules;
    }

    public AIGWModelTimeWindow() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWModelTimeWindow(AIGWModelTimeWindow source) {
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.Rules != null) {
            this.Rules = new AIGWTimeWindowRule[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new AIGWTimeWindowRule(source.Rules[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);

    }
}

