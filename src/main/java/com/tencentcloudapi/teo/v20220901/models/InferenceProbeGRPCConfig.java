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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InferenceProbeGRPCConfig extends AbstractModel {

    /**
    * <p>Probe port</p><p>Default value: 0</p><p>If this parameter is left empty or set to <code>0</code>, the service <code>ListenPort</code> is used. If specified, the valid port range is <code>[1024, 9999]</code>.</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>Probe service name.</p><p>Input limit: Up to 256 characters.</p><p>If not specified, the default behavior defined by gRPC is used.</p>
    */
    @SerializedName("Service")
    @Expose
    private String Service;

    /**
     * Get <p>Probe port</p><p>Default value: 0</p><p>If this parameter is left empty or set to <code>0</code>, the service <code>ListenPort</code> is used. If specified, the valid port range is <code>[1024, 9999]</code>.</p> 
     * @return Port <p>Probe port</p><p>Default value: 0</p><p>If this parameter is left empty or set to <code>0</code>, the service <code>ListenPort</code> is used. If specified, the valid port range is <code>[1024, 9999]</code>.</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>Probe port</p><p>Default value: 0</p><p>If this parameter is left empty or set to <code>0</code>, the service <code>ListenPort</code> is used. If specified, the valid port range is <code>[1024, 9999]</code>.</p>
     * @param Port <p>Probe port</p><p>Default value: 0</p><p>If this parameter is left empty or set to <code>0</code>, the service <code>ListenPort</code> is used. If specified, the valid port range is <code>[1024, 9999]</code>.</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>Probe service name.</p><p>Input limit: Up to 256 characters.</p><p>If not specified, the default behavior defined by gRPC is used.</p> 
     * @return Service <p>Probe service name.</p><p>Input limit: Up to 256 characters.</p><p>If not specified, the default behavior defined by gRPC is used.</p>
     */
    public String getService() {
        return this.Service;
    }

    /**
     * Set <p>Probe service name.</p><p>Input limit: Up to 256 characters.</p><p>If not specified, the default behavior defined by gRPC is used.</p>
     * @param Service <p>Probe service name.</p><p>Input limit: Up to 256 characters.</p><p>If not specified, the default behavior defined by gRPC is used.</p>
     */
    public void setService(String Service) {
        this.Service = Service;
    }

    public InferenceProbeGRPCConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InferenceProbeGRPCConfig(InferenceProbeGRPCConfig source) {
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.Service != null) {
            this.Service = new String(source.Service);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Service", this.Service);

    }
}

