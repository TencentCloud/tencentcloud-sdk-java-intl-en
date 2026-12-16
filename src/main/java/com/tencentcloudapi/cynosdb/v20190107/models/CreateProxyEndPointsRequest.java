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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateProxyEndPointsRequest extends AbstractModel {

    /**
    * <p>Cluster ID.</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>Parameter configuration of proxyEndPoint</p>
    */
    @SerializedName("ProxyEndPointItems")
    @Expose
    private ProxyEndPointItem [] ProxyEndPointItems;

    /**
     * Get <p>Cluster ID.</p> 
     * @return ClusterId <p>Cluster ID.</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>Cluster ID.</p>
     * @param ClusterId <p>Cluster ID.</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>Parameter configuration of proxyEndPoint</p> 
     * @return ProxyEndPointItems <p>Parameter configuration of proxyEndPoint</p>
     */
    public ProxyEndPointItem [] getProxyEndPointItems() {
        return this.ProxyEndPointItems;
    }

    /**
     * Set <p>Parameter configuration of proxyEndPoint</p>
     * @param ProxyEndPointItems <p>Parameter configuration of proxyEndPoint</p>
     */
    public void setProxyEndPointItems(ProxyEndPointItem [] ProxyEndPointItems) {
        this.ProxyEndPointItems = ProxyEndPointItems;
    }

    public CreateProxyEndPointsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateProxyEndPointsRequest(CreateProxyEndPointsRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.ProxyEndPointItems != null) {
            this.ProxyEndPointItems = new ProxyEndPointItem[source.ProxyEndPointItems.length];
            for (int i = 0; i < source.ProxyEndPointItems.length; i++) {
                this.ProxyEndPointItems[i] = new ProxyEndPointItem(source.ProxyEndPointItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamArrayObj(map, prefix + "ProxyEndPointItems.", this.ProxyEndPointItems);

    }
}

