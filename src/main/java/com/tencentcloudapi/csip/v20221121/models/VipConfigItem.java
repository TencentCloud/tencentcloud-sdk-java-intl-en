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

public class VipConfigItem extends AbstractModel {

    /**
    * CKafka access address, format: domain name or IP plus port, for example, kafka.example.com:9092
    */
    @SerializedName("Vip")
    @Expose
    private String Vip;

    /**
    * Whether password authentication is required
Enumeration value:
0: No password required
1: Password required
    */
    @SerializedName("HasPwd")
    @Expose
    private Long HasPwd;

    /**
    * Whether to enable SSL
Enumeration value:
0: Disabled
1: On
    */
    @SerializedName("EnableSSL")
    @Expose
    private Long EnableSSL;

    /**
     * Get CKafka access address, format: domain name or IP plus port, for example, kafka.example.com:9092 
     * @return Vip CKafka access address, format: domain name or IP plus port, for example, kafka.example.com:9092
     */
    public String getVip() {
        return this.Vip;
    }

    /**
     * Set CKafka access address, format: domain name or IP plus port, for example, kafka.example.com:9092
     * @param Vip CKafka access address, format: domain name or IP plus port, for example, kafka.example.com:9092
     */
    public void setVip(String Vip) {
        this.Vip = Vip;
    }

    /**
     * Get Whether password authentication is required
Enumeration value:
0: No password required
1: Password required 
     * @return HasPwd Whether password authentication is required
Enumeration value:
0: No password required
1: Password required
     */
    public Long getHasPwd() {
        return this.HasPwd;
    }

    /**
     * Set Whether password authentication is required
Enumeration value:
0: No password required
1: Password required
     * @param HasPwd Whether password authentication is required
Enumeration value:
0: No password required
1: Password required
     */
    public void setHasPwd(Long HasPwd) {
        this.HasPwd = HasPwd;
    }

    /**
     * Get Whether to enable SSL
Enumeration value:
0: Disabled
1: On 
     * @return EnableSSL Whether to enable SSL
Enumeration value:
0: Disabled
1: On
     */
    public Long getEnableSSL() {
        return this.EnableSSL;
    }

    /**
     * Set Whether to enable SSL
Enumeration value:
0: Disabled
1: On
     * @param EnableSSL Whether to enable SSL
Enumeration value:
0: Disabled
1: On
     */
    public void setEnableSSL(Long EnableSSL) {
        this.EnableSSL = EnableSSL;
    }

    public VipConfigItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VipConfigItem(VipConfigItem source) {
        if (source.Vip != null) {
            this.Vip = new String(source.Vip);
        }
        if (source.HasPwd != null) {
            this.HasPwd = new Long(source.HasPwd);
        }
        if (source.EnableSSL != null) {
            this.EnableSSL = new Long(source.EnableSSL);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Vip", this.Vip);
        this.setParamSimple(map, prefix + "HasPwd", this.HasPwd);
        this.setParamSimple(map, prefix + "EnableSSL", this.EnableSSL);

    }
}

