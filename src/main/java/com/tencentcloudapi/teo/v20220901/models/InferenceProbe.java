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

public class InferenceProbe extends AbstractModel {

    /**
    * <p>Probe check type.</p><p>Valid values:</p><ul><li>HTTPGet: HTTP GET check</li><li>TCPSocket: TCP socket check</li><li>GRPC: GRPC check</li></ul><p>Default value: HTTPGet</p>
    */
    @SerializedName("ProbeType")
    @Expose
    private String ProbeType;

    /**
    * <p>HTTP GET request check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>HTTPGet</code>.</p><p> The probe is considered healthy when the HTTP response status code is greater than or equal to 200 and less than 400.</p>
    */
    @SerializedName("HTTPGet")
    @Expose
    private InferenceProbeHTTPGetConfig HTTPGet;

    /**
    * <p>TCP socket check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>TCPSocket</code>.</p><p>The probe is considered healthy when a TCP connection is successfully established.</p>
    */
    @SerializedName("TCPSocket")
    @Expose
    private InferenceProbeTCPSocketConfig TCPSocket;

    /**
    * <p>GRPC check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>GRPC</code>.</p><p>Calls the gRPC health check API. The probe is considered healthy when the response <code>status</code> is <code>SERVING</code>.</p>
    */
    @SerializedName("GRPC")
    @Expose
    private InferenceProbeGRPCConfig GRPC;

    /**
    * <p>Initial delay time.</p><p>Valid range: [0, 600]</p><p>Unit: Seconds</p><p>Default value: 0</p>
    */
    @SerializedName("InitialDelaySeconds")
    @Expose
    private Long InitialDelaySeconds;

    /**
    * <p>Probe interval.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 10</p>
    */
    @SerializedName("PeriodSeconds")
    @Expose
    private Long PeriodSeconds;

    /**
    * <p>Probe timeout.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 1</p>
    */
    @SerializedName("TimeoutSeconds")
    @Expose
    private Long TimeoutSeconds;

    /**
    * <p>Probe success threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 1</p><p>The value is fixed at 1 for startup probes and liveness probes.</p>
    */
    @SerializedName("SuccessThreshold")
    @Expose
    private Long SuccessThreshold;

    /**
    * <p>Probe failure threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 3</p>
    */
    @SerializedName("FailureThreshold")
    @Expose
    private Long FailureThreshold;

    /**
     * Get <p>Probe check type.</p><p>Valid values:</p><ul><li>HTTPGet: HTTP GET check</li><li>TCPSocket: TCP socket check</li><li>GRPC: GRPC check</li></ul><p>Default value: HTTPGet</p> 
     * @return ProbeType <p>Probe check type.</p><p>Valid values:</p><ul><li>HTTPGet: HTTP GET check</li><li>TCPSocket: TCP socket check</li><li>GRPC: GRPC check</li></ul><p>Default value: HTTPGet</p>
     */
    public String getProbeType() {
        return this.ProbeType;
    }

    /**
     * Set <p>Probe check type.</p><p>Valid values:</p><ul><li>HTTPGet: HTTP GET check</li><li>TCPSocket: TCP socket check</li><li>GRPC: GRPC check</li></ul><p>Default value: HTTPGet</p>
     * @param ProbeType <p>Probe check type.</p><p>Valid values:</p><ul><li>HTTPGet: HTTP GET check</li><li>TCPSocket: TCP socket check</li><li>GRPC: GRPC check</li></ul><p>Default value: HTTPGet</p>
     */
    public void setProbeType(String ProbeType) {
        this.ProbeType = ProbeType;
    }

    /**
     * Get <p>HTTP GET request check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>HTTPGet</code>.</p><p> The probe is considered healthy when the HTTP response status code is greater than or equal to 200 and less than 400.</p> 
     * @return HTTPGet <p>HTTP GET request check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>HTTPGet</code>.</p><p> The probe is considered healthy when the HTTP response status code is greater than or equal to 200 and less than 400.</p>
     */
    public InferenceProbeHTTPGetConfig getHTTPGet() {
        return this.HTTPGet;
    }

    /**
     * Set <p>HTTP GET request check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>HTTPGet</code>.</p><p> The probe is considered healthy when the HTTP response status code is greater than or equal to 200 and less than 400.</p>
     * @param HTTPGet <p>HTTP GET request check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>HTTPGet</code>.</p><p> The probe is considered healthy when the HTTP response status code is greater than or equal to 200 and less than 400.</p>
     */
    public void setHTTPGet(InferenceProbeHTTPGetConfig HTTPGet) {
        this.HTTPGet = HTTPGet;
    }

    /**
     * Get <p>TCP socket check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>TCPSocket</code>.</p><p>The probe is considered healthy when a TCP connection is successfully established.</p> 
     * @return TCPSocket <p>TCP socket check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>TCPSocket</code>.</p><p>The probe is considered healthy when a TCP connection is successfully established.</p>
     */
    public InferenceProbeTCPSocketConfig getTCPSocket() {
        return this.TCPSocket;
    }

    /**
     * Set <p>TCP socket check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>TCPSocket</code>.</p><p>The probe is considered healthy when a TCP connection is successfully established.</p>
     * @param TCPSocket <p>TCP socket check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>TCPSocket</code>.</p><p>The probe is considered healthy when a TCP connection is successfully established.</p>
     */
    public void setTCPSocket(InferenceProbeTCPSocketConfig TCPSocket) {
        this.TCPSocket = TCPSocket;
    }

    /**
     * Get <p>GRPC check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>GRPC</code>.</p><p>Calls the gRPC health check API. The probe is considered healthy when the response <code>status</code> is <code>SERVING</code>.</p> 
     * @return GRPC <p>GRPC check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>GRPC</code>.</p><p>Calls the gRPC health check API. The probe is considered healthy when the response <code>status</code> is <code>SERVING</code>.</p>
     */
    public InferenceProbeGRPCConfig getGRPC() {
        return this.GRPC;
    }

    /**
     * Set <p>GRPC check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>GRPC</code>.</p><p>Calls the gRPC health check API. The probe is considered healthy when the response <code>status</code> is <code>SERVING</code>.</p>
     * @param GRPC <p>GRPC check configuration.</p><p>Input parameter restriction: required when <code>ProbeType</code> is set to <code>GRPC</code>.</p><p>Calls the gRPC health check API. The probe is considered healthy when the response <code>status</code> is <code>SERVING</code>.</p>
     */
    public void setGRPC(InferenceProbeGRPCConfig GRPC) {
        this.GRPC = GRPC;
    }

    /**
     * Get <p>Initial delay time.</p><p>Valid range: [0, 600]</p><p>Unit: Seconds</p><p>Default value: 0</p> 
     * @return InitialDelaySeconds <p>Initial delay time.</p><p>Valid range: [0, 600]</p><p>Unit: Seconds</p><p>Default value: 0</p>
     */
    public Long getInitialDelaySeconds() {
        return this.InitialDelaySeconds;
    }

    /**
     * Set <p>Initial delay time.</p><p>Valid range: [0, 600]</p><p>Unit: Seconds</p><p>Default value: 0</p>
     * @param InitialDelaySeconds <p>Initial delay time.</p><p>Valid range: [0, 600]</p><p>Unit: Seconds</p><p>Default value: 0</p>
     */
    public void setInitialDelaySeconds(Long InitialDelaySeconds) {
        this.InitialDelaySeconds = InitialDelaySeconds;
    }

    /**
     * Get <p>Probe interval.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 10</p> 
     * @return PeriodSeconds <p>Probe interval.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 10</p>
     */
    public Long getPeriodSeconds() {
        return this.PeriodSeconds;
    }

    /**
     * Set <p>Probe interval.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 10</p>
     * @param PeriodSeconds <p>Probe interval.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 10</p>
     */
    public void setPeriodSeconds(Long PeriodSeconds) {
        this.PeriodSeconds = PeriodSeconds;
    }

    /**
     * Get <p>Probe timeout.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 1</p> 
     * @return TimeoutSeconds <p>Probe timeout.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 1</p>
     */
    public Long getTimeoutSeconds() {
        return this.TimeoutSeconds;
    }

    /**
     * Set <p>Probe timeout.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 1</p>
     * @param TimeoutSeconds <p>Probe timeout.</p><p>Valid range: [1, 120]</p><p>Unit: Seconds</p><p>Default value: 1</p>
     */
    public void setTimeoutSeconds(Long TimeoutSeconds) {
        this.TimeoutSeconds = TimeoutSeconds;
    }

    /**
     * Get <p>Probe success threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 1</p><p>The value is fixed at 1 for startup probes and liveness probes.</p> 
     * @return SuccessThreshold <p>Probe success threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 1</p><p>The value is fixed at 1 for startup probes and liveness probes.</p>
     */
    public Long getSuccessThreshold() {
        return this.SuccessThreshold;
    }

    /**
     * Set <p>Probe success threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 1</p><p>The value is fixed at 1 for startup probes and liveness probes.</p>
     * @param SuccessThreshold <p>Probe success threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 1</p><p>The value is fixed at 1 for startup probes and liveness probes.</p>
     */
    public void setSuccessThreshold(Long SuccessThreshold) {
        this.SuccessThreshold = SuccessThreshold;
    }

    /**
     * Get <p>Probe failure threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 3</p> 
     * @return FailureThreshold <p>Probe failure threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 3</p>
     */
    public Long getFailureThreshold() {
        return this.FailureThreshold;
    }

    /**
     * Set <p>Probe failure threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 3</p>
     * @param FailureThreshold <p>Probe failure threshold.</p><p>Valid range: [1, 120]</p><p>Unit: Times</p><p>Default value: 3</p>
     */
    public void setFailureThreshold(Long FailureThreshold) {
        this.FailureThreshold = FailureThreshold;
    }

    public InferenceProbe() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InferenceProbe(InferenceProbe source) {
        if (source.ProbeType != null) {
            this.ProbeType = new String(source.ProbeType);
        }
        if (source.HTTPGet != null) {
            this.HTTPGet = new InferenceProbeHTTPGetConfig(source.HTTPGet);
        }
        if (source.TCPSocket != null) {
            this.TCPSocket = new InferenceProbeTCPSocketConfig(source.TCPSocket);
        }
        if (source.GRPC != null) {
            this.GRPC = new InferenceProbeGRPCConfig(source.GRPC);
        }
        if (source.InitialDelaySeconds != null) {
            this.InitialDelaySeconds = new Long(source.InitialDelaySeconds);
        }
        if (source.PeriodSeconds != null) {
            this.PeriodSeconds = new Long(source.PeriodSeconds);
        }
        if (source.TimeoutSeconds != null) {
            this.TimeoutSeconds = new Long(source.TimeoutSeconds);
        }
        if (source.SuccessThreshold != null) {
            this.SuccessThreshold = new Long(source.SuccessThreshold);
        }
        if (source.FailureThreshold != null) {
            this.FailureThreshold = new Long(source.FailureThreshold);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProbeType", this.ProbeType);
        this.setParamObj(map, prefix + "HTTPGet.", this.HTTPGet);
        this.setParamObj(map, prefix + "TCPSocket.", this.TCPSocket);
        this.setParamObj(map, prefix + "GRPC.", this.GRPC);
        this.setParamSimple(map, prefix + "InitialDelaySeconds", this.InitialDelaySeconds);
        this.setParamSimple(map, prefix + "PeriodSeconds", this.PeriodSeconds);
        this.setParamSimple(map, prefix + "TimeoutSeconds", this.TimeoutSeconds);
        this.setParamSimple(map, prefix + "SuccessThreshold", this.SuccessThreshold);
        this.setParamSimple(map, prefix + "FailureThreshold", this.FailureThreshold);

    }
}

