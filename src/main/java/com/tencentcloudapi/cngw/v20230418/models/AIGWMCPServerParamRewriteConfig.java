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

public class AIGWMCPServerParamRewriteConfig extends AbstractModel {

    /**
    * <p>Whether to enable service-level parameter rewriting.</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>Service-level request parameter rewriting configuration.</p>
    */
    @SerializedName("Request")
    @Expose
    private AIGWMCPServerRequestRewriteConfig Request;

    /**
     * Get <p>Whether to enable service-level parameter rewriting.</p> 
     * @return Enable <p>Whether to enable service-level parameter rewriting.</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>Whether to enable service-level parameter rewriting.</p>
     * @param Enable <p>Whether to enable service-level parameter rewriting.</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>Service-level request parameter rewriting configuration.</p> 
     * @return Request <p>Service-level request parameter rewriting configuration.</p>
     */
    public AIGWMCPServerRequestRewriteConfig getRequest() {
        return this.Request;
    }

    /**
     * Set <p>Service-level request parameter rewriting configuration.</p>
     * @param Request <p>Service-level request parameter rewriting configuration.</p>
     */
    public void setRequest(AIGWMCPServerRequestRewriteConfig Request) {
        this.Request = Request;
    }

    public AIGWMCPServerParamRewriteConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPServerParamRewriteConfig(AIGWMCPServerParamRewriteConfig source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.Request != null) {
            this.Request = new AIGWMCPServerRequestRewriteConfig(source.Request);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamObj(map, prefix + "Request.", this.Request);

    }
}

