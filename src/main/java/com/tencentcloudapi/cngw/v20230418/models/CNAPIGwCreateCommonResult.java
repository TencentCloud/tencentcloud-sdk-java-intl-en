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

public class CNAPIGwCreateCommonResult extends AbstractModel {

    /**
    * <p>Corresponding id value.</p>
    */
    @SerializedName("ID")
    @Expose
    private String ID;

    /**
    * <p>Whether it is successful.</p>
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * <p>Connectivity retest result when the database source is created/modified.</p>
    */
    @SerializedName("Probe")
    @Expose
    private AIGWAISourceProbeInfo Probe;

    /**
     * Get <p>Corresponding id value.</p> 
     * @return ID <p>Corresponding id value.</p>
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Set <p>Corresponding id value.</p>
     * @param ID <p>Corresponding id value.</p>
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get <p>Whether it is successful.</p> 
     * @return Success <p>Whether it is successful.</p>
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set <p>Whether it is successful.</p>
     * @param Success <p>Whether it is successful.</p>
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get <p>Connectivity retest result when the database source is created/modified.</p> 
     * @return Probe <p>Connectivity retest result when the database source is created/modified.</p>
     */
    public AIGWAISourceProbeInfo getProbe() {
        return this.Probe;
    }

    /**
     * Set <p>Connectivity retest result when the database source is created/modified.</p>
     * @param Probe <p>Connectivity retest result when the database source is created/modified.</p>
     */
    public void setProbe(AIGWAISourceProbeInfo Probe) {
        this.Probe = Probe;
    }

    public CNAPIGwCreateCommonResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwCreateCommonResult(CNAPIGwCreateCommonResult source) {
        if (source.ID != null) {
            this.ID = new String(source.ID);
        }
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.Probe != null) {
            this.Probe = new AIGWAISourceProbeInfo(source.Probe);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamObj(map, prefix + "Probe.", this.Probe);

    }
}

