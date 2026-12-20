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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeEndpointRequest extends AbstractModel {

    /**
    * <p>Inference service ID. You can obtain it through the DescribeEndpointList API.</p>
    */
    @SerializedName("EndpointId")
    @Expose
    private String EndpointId;

    /**
     * Get <p>Inference service ID. You can obtain it through the DescribeEndpointList API.</p> 
     * @return EndpointId <p>Inference service ID. You can obtain it through the DescribeEndpointList API.</p>
     */
    public String getEndpointId() {
        return this.EndpointId;
    }

    /**
     * Set <p>Inference service ID. You can obtain it through the DescribeEndpointList API.</p>
     * @param EndpointId <p>Inference service ID. You can obtain it through the DescribeEndpointList API.</p>
     */
    public void setEndpointId(String EndpointId) {
        this.EndpointId = EndpointId;
    }

    public DescribeEndpointRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEndpointRequest(DescribeEndpointRequest source) {
        if (source.EndpointId != null) {
            this.EndpointId = new String(source.EndpointId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EndpointId", this.EndpointId);

    }
}

