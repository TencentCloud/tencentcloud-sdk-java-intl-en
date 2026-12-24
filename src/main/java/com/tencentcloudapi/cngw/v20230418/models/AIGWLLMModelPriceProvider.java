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

public class AIGWLLMModelPriceProvider extends AbstractModel {

    /**
    * <p>Supplier type identifier, such as openai.</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>Provider name.</p>
    */
    @SerializedName("ProviderName")
    @Expose
    private String ProviderName;

    /**
     * Get <p>Supplier type identifier, such as openai.</p> 
     * @return Provider <p>Supplier type identifier, such as openai.</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>Supplier type identifier, such as openai.</p>
     * @param Provider <p>Supplier type identifier, such as openai.</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>Provider name.</p> 
     * @return ProviderName <p>Provider name.</p>
     */
    public String getProviderName() {
        return this.ProviderName;
    }

    /**
     * Set <p>Provider name.</p>
     * @param ProviderName <p>Provider name.</p>
     */
    public void setProviderName(String ProviderName) {
        this.ProviderName = ProviderName;
    }

    public AIGWLLMModelPriceProvider() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelPriceProvider(AIGWLLMModelPriceProvider source) {
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.ProviderName != null) {
            this.ProviderName = new String(source.ProviderName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "ProviderName", this.ProviderName);

    }
}

