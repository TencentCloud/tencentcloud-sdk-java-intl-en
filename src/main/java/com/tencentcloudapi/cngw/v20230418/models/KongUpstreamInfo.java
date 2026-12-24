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

public class KongUpstreamInfo extends AbstractModel {

    /**
    * Load balancing algorithm. Default value: round-robin. Other supported values: least-connections and consisten_hashing.
    */
    @SerializedName("Algorithm")
    @Expose
    private String Algorithm;

    /**
    * Port of the CVM AS group.
    */
    @SerializedName("AutoScalingCvmPort")
    @Expose
    private Long AutoScalingCvmPort;

    /**
    * ID of the CVM AS group.
    */
    @SerializedName("AutoScalingGroupID")
    @Expose
    private String AutoScalingGroupID;

    /**
    * Lifecycle hook status of the CVM AS group.
    */
    @SerializedName("AutoScalingHookStatus")
    @Expose
    private String AutoScalingHookStatus;

    /**
    * Status of the CVM TAT command used by the CVM AS group.
    */
    @SerializedName("AutoScalingTatCmdStatus")
    @Expose
    private String AutoScalingTatCmdStatus;

    /**
    * upstream health status. Valid values: HEALTHY, UNHEALTHY, HEALTHCHECKS_OFF, and NONE.
    */
    @SerializedName("HealthStatus")
    @Expose
    private String HealthStatus;

    /**
    * IP or domain name.
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * Namespace.
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * Port.
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * Exact type of the service source. Pass in the type when creating a service source.
    */
    @SerializedName("RealSourceType")
    @Expose
    private String RealSourceType;

    /**
    * Indicates whether CAM authentication is enabled for SCF. If this parameter is not specified, CAM authentication is enabled by default (true).
    */
    @SerializedName("ScfCamAuthEnable")
    @Expose
    private Boolean ScfCamAuthEnable;

    /**
    * Indicates whether Base64 encoding is enabled for SCF. The default value is false.
    */
    @SerializedName("ScfIsBase64Encoded")
    @Expose
    private Boolean ScfIsBase64Encoded;

    /**
    * Indicates whether response integration is enabled for SCF. The default value is false.
    */
    @SerializedName("ScfIsIntegratedResponse")
    @Expose
    private Boolean ScfIsIntegratedResponse;

    /**
    * SCF function name.
    */
    @SerializedName("ScfLambdaName")
    @Expose
    private String ScfLambdaName;

    /**
    * SCF function version.
    */
    @SerializedName("ScfLambdaQualifier")
    @Expose
    private String ScfLambdaQualifier;

    /**
    * SCF function namespace.
    */
    @SerializedName("ScfNamespace")
    @Expose
    private String ScfNamespace;

    /**
    * SCF function type.
    */
    @SerializedName("ScfType")
    @Expose
    private String ScfType;

    /**
    * Name of the service in the registry or Kubernetes.
    */
    @SerializedName("ServiceName")
    @Expose
    private String ServiceName;

    /**
    * Cold start time, in seconds.
    */
    @SerializedName("SlowStart")
    @Expose
    private Long SlowStart;

    /**
    * Service source ID.
    */
    @SerializedName("SourceID")
    @Expose
    private String SourceID;

    /**
    * Name of the service source.
    */
    @SerializedName("SourceName")
    @Expose
    private String SourceName;

    /**
    * Service source type.
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
    * Provided when the service backend type is IPList.
    */
    @SerializedName("Targets")
    @Expose
    private KongTarget [] Targets;

    /**
     * Get Load balancing algorithm. Default value: round-robin. Other supported values: least-connections and consisten_hashing. 
     * @return Algorithm Load balancing algorithm. Default value: round-robin. Other supported values: least-connections and consisten_hashing.
     */
    public String getAlgorithm() {
        return this.Algorithm;
    }

    /**
     * Set Load balancing algorithm. Default value: round-robin. Other supported values: least-connections and consisten_hashing.
     * @param Algorithm Load balancing algorithm. Default value: round-robin. Other supported values: least-connections and consisten_hashing.
     */
    public void setAlgorithm(String Algorithm) {
        this.Algorithm = Algorithm;
    }

    /**
     * Get Port of the CVM AS group. 
     * @return AutoScalingCvmPort Port of the CVM AS group.
     */
    public Long getAutoScalingCvmPort() {
        return this.AutoScalingCvmPort;
    }

    /**
     * Set Port of the CVM AS group.
     * @param AutoScalingCvmPort Port of the CVM AS group.
     */
    public void setAutoScalingCvmPort(Long AutoScalingCvmPort) {
        this.AutoScalingCvmPort = AutoScalingCvmPort;
    }

    /**
     * Get ID of the CVM AS group. 
     * @return AutoScalingGroupID ID of the CVM AS group.
     */
    public String getAutoScalingGroupID() {
        return this.AutoScalingGroupID;
    }

    /**
     * Set ID of the CVM AS group.
     * @param AutoScalingGroupID ID of the CVM AS group.
     */
    public void setAutoScalingGroupID(String AutoScalingGroupID) {
        this.AutoScalingGroupID = AutoScalingGroupID;
    }

    /**
     * Get Lifecycle hook status of the CVM AS group. 
     * @return AutoScalingHookStatus Lifecycle hook status of the CVM AS group.
     */
    public String getAutoScalingHookStatus() {
        return this.AutoScalingHookStatus;
    }

    /**
     * Set Lifecycle hook status of the CVM AS group.
     * @param AutoScalingHookStatus Lifecycle hook status of the CVM AS group.
     */
    public void setAutoScalingHookStatus(String AutoScalingHookStatus) {
        this.AutoScalingHookStatus = AutoScalingHookStatus;
    }

    /**
     * Get Status of the CVM TAT command used by the CVM AS group. 
     * @return AutoScalingTatCmdStatus Status of the CVM TAT command used by the CVM AS group.
     */
    public String getAutoScalingTatCmdStatus() {
        return this.AutoScalingTatCmdStatus;
    }

    /**
     * Set Status of the CVM TAT command used by the CVM AS group.
     * @param AutoScalingTatCmdStatus Status of the CVM TAT command used by the CVM AS group.
     */
    public void setAutoScalingTatCmdStatus(String AutoScalingTatCmdStatus) {
        this.AutoScalingTatCmdStatus = AutoScalingTatCmdStatus;
    }

    /**
     * Get upstream health status. Valid values: HEALTHY, UNHEALTHY, HEALTHCHECKS_OFF, and NONE. 
     * @return HealthStatus upstream health status. Valid values: HEALTHY, UNHEALTHY, HEALTHCHECKS_OFF, and NONE.
     */
    public String getHealthStatus() {
        return this.HealthStatus;
    }

    /**
     * Set upstream health status. Valid values: HEALTHY, UNHEALTHY, HEALTHCHECKS_OFF, and NONE.
     * @param HealthStatus upstream health status. Valid values: HEALTHY, UNHEALTHY, HEALTHCHECKS_OFF, and NONE.
     */
    public void setHealthStatus(String HealthStatus) {
        this.HealthStatus = HealthStatus;
    }

    /**
     * Get IP or domain name. 
     * @return Host IP or domain name.
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set IP or domain name.
     * @param Host IP or domain name.
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get Namespace. 
     * @return Namespace Namespace.
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set Namespace.
     * @param Namespace Namespace.
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get Port. 
     * @return Port Port.
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set Port.
     * @param Port Port.
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get Exact type of the service source. Pass in the type when creating a service source. 
     * @return RealSourceType Exact type of the service source. Pass in the type when creating a service source.
     */
    public String getRealSourceType() {
        return this.RealSourceType;
    }

    /**
     * Set Exact type of the service source. Pass in the type when creating a service source.
     * @param RealSourceType Exact type of the service source. Pass in the type when creating a service source.
     */
    public void setRealSourceType(String RealSourceType) {
        this.RealSourceType = RealSourceType;
    }

    /**
     * Get Indicates whether CAM authentication is enabled for SCF. If this parameter is not specified, CAM authentication is enabled by default (true). 
     * @return ScfCamAuthEnable Indicates whether CAM authentication is enabled for SCF. If this parameter is not specified, CAM authentication is enabled by default (true).
     */
    public Boolean getScfCamAuthEnable() {
        return this.ScfCamAuthEnable;
    }

    /**
     * Set Indicates whether CAM authentication is enabled for SCF. If this parameter is not specified, CAM authentication is enabled by default (true).
     * @param ScfCamAuthEnable Indicates whether CAM authentication is enabled for SCF. If this parameter is not specified, CAM authentication is enabled by default (true).
     */
    public void setScfCamAuthEnable(Boolean ScfCamAuthEnable) {
        this.ScfCamAuthEnable = ScfCamAuthEnable;
    }

    /**
     * Get Indicates whether Base64 encoding is enabled for SCF. The default value is false. 
     * @return ScfIsBase64Encoded Indicates whether Base64 encoding is enabled for SCF. The default value is false.
     */
    public Boolean getScfIsBase64Encoded() {
        return this.ScfIsBase64Encoded;
    }

    /**
     * Set Indicates whether Base64 encoding is enabled for SCF. The default value is false.
     * @param ScfIsBase64Encoded Indicates whether Base64 encoding is enabled for SCF. The default value is false.
     */
    public void setScfIsBase64Encoded(Boolean ScfIsBase64Encoded) {
        this.ScfIsBase64Encoded = ScfIsBase64Encoded;
    }

    /**
     * Get Indicates whether response integration is enabled for SCF. The default value is false. 
     * @return ScfIsIntegratedResponse Indicates whether response integration is enabled for SCF. The default value is false.
     */
    public Boolean getScfIsIntegratedResponse() {
        return this.ScfIsIntegratedResponse;
    }

    /**
     * Set Indicates whether response integration is enabled for SCF. The default value is false.
     * @param ScfIsIntegratedResponse Indicates whether response integration is enabled for SCF. The default value is false.
     */
    public void setScfIsIntegratedResponse(Boolean ScfIsIntegratedResponse) {
        this.ScfIsIntegratedResponse = ScfIsIntegratedResponse;
    }

    /**
     * Get SCF function name. 
     * @return ScfLambdaName SCF function name.
     */
    public String getScfLambdaName() {
        return this.ScfLambdaName;
    }

    /**
     * Set SCF function name.
     * @param ScfLambdaName SCF function name.
     */
    public void setScfLambdaName(String ScfLambdaName) {
        this.ScfLambdaName = ScfLambdaName;
    }

    /**
     * Get SCF function version. 
     * @return ScfLambdaQualifier SCF function version.
     */
    public String getScfLambdaQualifier() {
        return this.ScfLambdaQualifier;
    }

    /**
     * Set SCF function version.
     * @param ScfLambdaQualifier SCF function version.
     */
    public void setScfLambdaQualifier(String ScfLambdaQualifier) {
        this.ScfLambdaQualifier = ScfLambdaQualifier;
    }

    /**
     * Get SCF function namespace. 
     * @return ScfNamespace SCF function namespace.
     */
    public String getScfNamespace() {
        return this.ScfNamespace;
    }

    /**
     * Set SCF function namespace.
     * @param ScfNamespace SCF function namespace.
     */
    public void setScfNamespace(String ScfNamespace) {
        this.ScfNamespace = ScfNamespace;
    }

    /**
     * Get SCF function type. 
     * @return ScfType SCF function type.
     */
    public String getScfType() {
        return this.ScfType;
    }

    /**
     * Set SCF function type.
     * @param ScfType SCF function type.
     */
    public void setScfType(String ScfType) {
        this.ScfType = ScfType;
    }

    /**
     * Get Name of the service in the registry or Kubernetes. 
     * @return ServiceName Name of the service in the registry or Kubernetes.
     */
    public String getServiceName() {
        return this.ServiceName;
    }

    /**
     * Set Name of the service in the registry or Kubernetes.
     * @param ServiceName Name of the service in the registry or Kubernetes.
     */
    public void setServiceName(String ServiceName) {
        this.ServiceName = ServiceName;
    }

    /**
     * Get Cold start time, in seconds. 
     * @return SlowStart Cold start time, in seconds.
     */
    public Long getSlowStart() {
        return this.SlowStart;
    }

    /**
     * Set Cold start time, in seconds.
     * @param SlowStart Cold start time, in seconds.
     */
    public void setSlowStart(Long SlowStart) {
        this.SlowStart = SlowStart;
    }

    /**
     * Get Service source ID. 
     * @return SourceID Service source ID.
     */
    public String getSourceID() {
        return this.SourceID;
    }

    /**
     * Set Service source ID.
     * @param SourceID Service source ID.
     */
    public void setSourceID(String SourceID) {
        this.SourceID = SourceID;
    }

    /**
     * Get Name of the service source. 
     * @return SourceName Name of the service source.
     */
    public String getSourceName() {
        return this.SourceName;
    }

    /**
     * Set Name of the service source.
     * @param SourceName Name of the service source.
     */
    public void setSourceName(String SourceName) {
        this.SourceName = SourceName;
    }

    /**
     * Get Service source type. 
     * @return SourceType Service source type.
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set Service source type.
     * @param SourceType Service source type.
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get Provided when the service backend type is IPList. 
     * @return Targets Provided when the service backend type is IPList.
     */
    public KongTarget [] getTargets() {
        return this.Targets;
    }

    /**
     * Set Provided when the service backend type is IPList.
     * @param Targets Provided when the service backend type is IPList.
     */
    public void setTargets(KongTarget [] Targets) {
        this.Targets = Targets;
    }

    public KongUpstreamInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KongUpstreamInfo(KongUpstreamInfo source) {
        if (source.Algorithm != null) {
            this.Algorithm = new String(source.Algorithm);
        }
        if (source.AutoScalingCvmPort != null) {
            this.AutoScalingCvmPort = new Long(source.AutoScalingCvmPort);
        }
        if (source.AutoScalingGroupID != null) {
            this.AutoScalingGroupID = new String(source.AutoScalingGroupID);
        }
        if (source.AutoScalingHookStatus != null) {
            this.AutoScalingHookStatus = new String(source.AutoScalingHookStatus);
        }
        if (source.AutoScalingTatCmdStatus != null) {
            this.AutoScalingTatCmdStatus = new String(source.AutoScalingTatCmdStatus);
        }
        if (source.HealthStatus != null) {
            this.HealthStatus = new String(source.HealthStatus);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.RealSourceType != null) {
            this.RealSourceType = new String(source.RealSourceType);
        }
        if (source.ScfCamAuthEnable != null) {
            this.ScfCamAuthEnable = new Boolean(source.ScfCamAuthEnable);
        }
        if (source.ScfIsBase64Encoded != null) {
            this.ScfIsBase64Encoded = new Boolean(source.ScfIsBase64Encoded);
        }
        if (source.ScfIsIntegratedResponse != null) {
            this.ScfIsIntegratedResponse = new Boolean(source.ScfIsIntegratedResponse);
        }
        if (source.ScfLambdaName != null) {
            this.ScfLambdaName = new String(source.ScfLambdaName);
        }
        if (source.ScfLambdaQualifier != null) {
            this.ScfLambdaQualifier = new String(source.ScfLambdaQualifier);
        }
        if (source.ScfNamespace != null) {
            this.ScfNamespace = new String(source.ScfNamespace);
        }
        if (source.ScfType != null) {
            this.ScfType = new String(source.ScfType);
        }
        if (source.ServiceName != null) {
            this.ServiceName = new String(source.ServiceName);
        }
        if (source.SlowStart != null) {
            this.SlowStart = new Long(source.SlowStart);
        }
        if (source.SourceID != null) {
            this.SourceID = new String(source.SourceID);
        }
        if (source.SourceName != null) {
            this.SourceName = new String(source.SourceName);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
        if (source.Targets != null) {
            this.Targets = new KongTarget[source.Targets.length];
            for (int i = 0; i < source.Targets.length; i++) {
                this.Targets[i] = new KongTarget(source.Targets[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Algorithm", this.Algorithm);
        this.setParamSimple(map, prefix + "AutoScalingCvmPort", this.AutoScalingCvmPort);
        this.setParamSimple(map, prefix + "AutoScalingGroupID", this.AutoScalingGroupID);
        this.setParamSimple(map, prefix + "AutoScalingHookStatus", this.AutoScalingHookStatus);
        this.setParamSimple(map, prefix + "AutoScalingTatCmdStatus", this.AutoScalingTatCmdStatus);
        this.setParamSimple(map, prefix + "HealthStatus", this.HealthStatus);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "RealSourceType", this.RealSourceType);
        this.setParamSimple(map, prefix + "ScfCamAuthEnable", this.ScfCamAuthEnable);
        this.setParamSimple(map, prefix + "ScfIsBase64Encoded", this.ScfIsBase64Encoded);
        this.setParamSimple(map, prefix + "ScfIsIntegratedResponse", this.ScfIsIntegratedResponse);
        this.setParamSimple(map, prefix + "ScfLambdaName", this.ScfLambdaName);
        this.setParamSimple(map, prefix + "ScfLambdaQualifier", this.ScfLambdaQualifier);
        this.setParamSimple(map, prefix + "ScfNamespace", this.ScfNamespace);
        this.setParamSimple(map, prefix + "ScfType", this.ScfType);
        this.setParamSimple(map, prefix + "ServiceName", this.ServiceName);
        this.setParamSimple(map, prefix + "SlowStart", this.SlowStart);
        this.setParamSimple(map, prefix + "SourceID", this.SourceID);
        this.setParamSimple(map, prefix + "SourceName", this.SourceName);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamArrayObj(map, prefix + "Targets.", this.Targets);

    }
}

