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

public class DescribeResourceProtectionsRequest extends AbstractModel {

    /**
    * <p>Protected resource, which must be in the six-segment resource format. The specific formats are as follows:<ul><li>CVM: <code>qcs::cvm:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>Lighthouse: <code>qcs::lighthouse:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>CLB: <code>qcs::clb:${region}:uin/${uin}:clb/${LoadBalancerId}</code></li><li>EIP: <code>qcs::cvm:${region}:uin/${uin}:eip/${AddressId}</code></li><li>WAF: <code>qcs::waf:${region}:uin/${uin}:waf/${InstanceId}</code></li><li>EdgeOne domain: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/Domain/${Domain}</code></li><li>EdgeOne L4 proxy: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/L4Proxy/${InstanceId}</code></li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/product/598/67350?from_cn_redirect=1">CAM-enabled APIs</a></p>
    */
    @SerializedName("Resources")
    @Expose
    private String [] Resources;

    /**
     * Get <p>Protected resource, which must be in the six-segment resource format. The specific formats are as follows:<ul><li>CVM: <code>qcs::cvm:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>Lighthouse: <code>qcs::lighthouse:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>CLB: <code>qcs::clb:${region}:uin/${uin}:clb/${LoadBalancerId}</code></li><li>EIP: <code>qcs::cvm:${region}:uin/${uin}:eip/${AddressId}</code></li><li>WAF: <code>qcs::waf:${region}:uin/${uin}:waf/${InstanceId}</code></li><li>EdgeOne domain: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/Domain/${Domain}</code></li><li>EdgeOne L4 proxy: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/L4Proxy/${InstanceId}</code></li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/product/598/67350?from_cn_redirect=1">CAM-enabled APIs</a></p> 
     * @return Resources <p>Protected resource, which must be in the six-segment resource format. The specific formats are as follows:<ul><li>CVM: <code>qcs::cvm:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>Lighthouse: <code>qcs::lighthouse:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>CLB: <code>qcs::clb:${region}:uin/${uin}:clb/${LoadBalancerId}</code></li><li>EIP: <code>qcs::cvm:${region}:uin/${uin}:eip/${AddressId}</code></li><li>WAF: <code>qcs::waf:${region}:uin/${uin}:waf/${InstanceId}</code></li><li>EdgeOne domain: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/Domain/${Domain}</code></li><li>EdgeOne L4 proxy: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/L4Proxy/${InstanceId}</code></li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/product/598/67350?from_cn_redirect=1">CAM-enabled APIs</a></p>
     */
    public String [] getResources() {
        return this.Resources;
    }

    /**
     * Set <p>Protected resource, which must be in the six-segment resource format. The specific formats are as follows:<ul><li>CVM: <code>qcs::cvm:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>Lighthouse: <code>qcs::lighthouse:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>CLB: <code>qcs::clb:${region}:uin/${uin}:clb/${LoadBalancerId}</code></li><li>EIP: <code>qcs::cvm:${region}:uin/${uin}:eip/${AddressId}</code></li><li>WAF: <code>qcs::waf:${region}:uin/${uin}:waf/${InstanceId}</code></li><li>EdgeOne domain: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/Domain/${Domain}</code></li><li>EdgeOne L4 proxy: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/L4Proxy/${InstanceId}</code></li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/product/598/67350?from_cn_redirect=1">CAM-enabled APIs</a></p>
     * @param Resources <p>Protected resource, which must be in the six-segment resource format. The specific formats are as follows:<ul><li>CVM: <code>qcs::cvm:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>Lighthouse: <code>qcs::lighthouse:${region}:uin/${uin}:instance/${InstanceId}</code></li><li>CLB: <code>qcs::clb:${region}:uin/${uin}:clb/${LoadBalancerId}</code></li><li>EIP: <code>qcs::cvm:${region}:uin/${uin}:eip/${AddressId}</code></li><li>WAF: <code>qcs::waf:${region}:uin/${uin}:waf/${InstanceId}</code></li><li>EdgeOne domain: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/Domain/${Domain}</code></li><li>EdgeOne L4 proxy: <code>qcs::teo::uin/${uin}:zone/${ZoneId}/L4Proxy/${InstanceId}</code></li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/product/598/67350?from_cn_redirect=1">CAM-enabled APIs</a></p>
     */
    public void setResources(String [] Resources) {
        this.Resources = Resources;
    }

    public DescribeResourceProtectionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeResourceProtectionsRequest(DescribeResourceProtectionsRequest source) {
        if (source.Resources != null) {
            this.Resources = new String[source.Resources.length];
            for (int i = 0; i < source.Resources.length; i++) {
                this.Resources[i] = new String(source.Resources[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "Resources.", this.Resources);

    }
}

