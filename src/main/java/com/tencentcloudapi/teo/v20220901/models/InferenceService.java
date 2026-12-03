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

public class InferenceService extends AbstractModel {

    /**
    * <p>Inference service ID.</p>
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * <p>Inference service name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Model service listening port.</p><p>Value range: [1024, 9999]</p>
    */
    @SerializedName("ListenPort")
    @Expose
    private Long ListenPort;

    /**
    * <p>List of request paths for the inference service. A maximum of 20 paths is supported.</p>
    */
    @SerializedName("RequestPaths")
    @Expose
    private String [] RequestPaths;

    /**
    * <p>Container configuration of the inference service.</p>
    */
    @SerializedName("Containers")
    @Expose
    private InferenceContainerConfig [] Containers;

    /**
    * <p>Resource configuration of the inference service.</p>
    */
    @SerializedName("ResourceConfig")
    @Expose
    private InferenceResourceConfig ResourceConfig;

    /**
    * <p>Affinity configuration of the inference service.</p>
    */
    @SerializedName("AffinityConfig")
    @Expose
    private InferenceAffinityConfig AffinityConfig;

    /**
    * <p>Inference service status, including the following: <li>Deploying: Deploying;</li><li>Running: Running;</li><li>Stopping: Stopping;</li><li>Stopped: Stopped;</li><li>Exception: Exception;</li><li>Banned: Banned.</li></p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Scaling status. Valid values: <li>Normal: Running stably, with no ongoing scaling operations;</li><li>ScalingOut: Scaling out;</li><li>ScalingIn: Scaling in.</li></p>
    */
    @SerializedName("ScalingStatus")
    @Expose
    private String ScalingStatus;

    /**
    * <p>Number of currently running instances.</p>
    */
    @SerializedName("CurrentInstanceCount")
    @Expose
    private Long CurrentInstanceCount;

    /**
    * <p>Inference access address. You can access the underlying model for inference through this link.</p>
    */
    @SerializedName("InferenceURL")
    @Expose
    private String InferenceURL;

    /**
    * <p>Creation time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Last modified time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>Inference service ID.</p> 
     * @return ServiceId <p>Inference service ID.</p>
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set <p>Inference service ID.</p>
     * @param ServiceId <p>Inference service ID.</p>
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get <p>Inference service name.</p> 
     * @return Name <p>Inference service name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Inference service name.</p>
     * @param Name <p>Inference service name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Model service listening port.</p><p>Value range: [1024, 9999]</p> 
     * @return ListenPort <p>Model service listening port.</p><p>Value range: [1024, 9999]</p>
     */
    public Long getListenPort() {
        return this.ListenPort;
    }

    /**
     * Set <p>Model service listening port.</p><p>Value range: [1024, 9999]</p>
     * @param ListenPort <p>Model service listening port.</p><p>Value range: [1024, 9999]</p>
     */
    public void setListenPort(Long ListenPort) {
        this.ListenPort = ListenPort;
    }

    /**
     * Get <p>List of request paths for the inference service. A maximum of 20 paths is supported.</p> 
     * @return RequestPaths <p>List of request paths for the inference service. A maximum of 20 paths is supported.</p>
     */
    public String [] getRequestPaths() {
        return this.RequestPaths;
    }

    /**
     * Set <p>List of request paths for the inference service. A maximum of 20 paths is supported.</p>
     * @param RequestPaths <p>List of request paths for the inference service. A maximum of 20 paths is supported.</p>
     */
    public void setRequestPaths(String [] RequestPaths) {
        this.RequestPaths = RequestPaths;
    }

    /**
     * Get <p>Container configuration of the inference service.</p> 
     * @return Containers <p>Container configuration of the inference service.</p>
     */
    public InferenceContainerConfig [] getContainers() {
        return this.Containers;
    }

    /**
     * Set <p>Container configuration of the inference service.</p>
     * @param Containers <p>Container configuration of the inference service.</p>
     */
    public void setContainers(InferenceContainerConfig [] Containers) {
        this.Containers = Containers;
    }

    /**
     * Get <p>Resource configuration of the inference service.</p> 
     * @return ResourceConfig <p>Resource configuration of the inference service.</p>
     */
    public InferenceResourceConfig getResourceConfig() {
        return this.ResourceConfig;
    }

    /**
     * Set <p>Resource configuration of the inference service.</p>
     * @param ResourceConfig <p>Resource configuration of the inference service.</p>
     */
    public void setResourceConfig(InferenceResourceConfig ResourceConfig) {
        this.ResourceConfig = ResourceConfig;
    }

    /**
     * Get <p>Affinity configuration of the inference service.</p> 
     * @return AffinityConfig <p>Affinity configuration of the inference service.</p>
     */
    public InferenceAffinityConfig getAffinityConfig() {
        return this.AffinityConfig;
    }

    /**
     * Set <p>Affinity configuration of the inference service.</p>
     * @param AffinityConfig <p>Affinity configuration of the inference service.</p>
     */
    public void setAffinityConfig(InferenceAffinityConfig AffinityConfig) {
        this.AffinityConfig = AffinityConfig;
    }

    /**
     * Get <p>Inference service status, including the following: <li>Deploying: Deploying;</li><li>Running: Running;</li><li>Stopping: Stopping;</li><li>Stopped: Stopped;</li><li>Exception: Exception;</li><li>Banned: Banned.</li></p> 
     * @return Status <p>Inference service status, including the following: <li>Deploying: Deploying;</li><li>Running: Running;</li><li>Stopping: Stopping;</li><li>Stopped: Stopped;</li><li>Exception: Exception;</li><li>Banned: Banned.</li></p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Inference service status, including the following: <li>Deploying: Deploying;</li><li>Running: Running;</li><li>Stopping: Stopping;</li><li>Stopped: Stopped;</li><li>Exception: Exception;</li><li>Banned: Banned.</li></p>
     * @param Status <p>Inference service status, including the following: <li>Deploying: Deploying;</li><li>Running: Running;</li><li>Stopping: Stopping;</li><li>Stopped: Stopped;</li><li>Exception: Exception;</li><li>Banned: Banned.</li></p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Scaling status. Valid values: <li>Normal: Running stably, with no ongoing scaling operations;</li><li>ScalingOut: Scaling out;</li><li>ScalingIn: Scaling in.</li></p> 
     * @return ScalingStatus <p>Scaling status. Valid values: <li>Normal: Running stably, with no ongoing scaling operations;</li><li>ScalingOut: Scaling out;</li><li>ScalingIn: Scaling in.</li></p>
     */
    public String getScalingStatus() {
        return this.ScalingStatus;
    }

    /**
     * Set <p>Scaling status. Valid values: <li>Normal: Running stably, with no ongoing scaling operations;</li><li>ScalingOut: Scaling out;</li><li>ScalingIn: Scaling in.</li></p>
     * @param ScalingStatus <p>Scaling status. Valid values: <li>Normal: Running stably, with no ongoing scaling operations;</li><li>ScalingOut: Scaling out;</li><li>ScalingIn: Scaling in.</li></p>
     */
    public void setScalingStatus(String ScalingStatus) {
        this.ScalingStatus = ScalingStatus;
    }

    /**
     * Get <p>Number of currently running instances.</p> 
     * @return CurrentInstanceCount <p>Number of currently running instances.</p>
     */
    public Long getCurrentInstanceCount() {
        return this.CurrentInstanceCount;
    }

    /**
     * Set <p>Number of currently running instances.</p>
     * @param CurrentInstanceCount <p>Number of currently running instances.</p>
     */
    public void setCurrentInstanceCount(Long CurrentInstanceCount) {
        this.CurrentInstanceCount = CurrentInstanceCount;
    }

    /**
     * Get <p>Inference access address. You can access the underlying model for inference through this link.</p> 
     * @return InferenceURL <p>Inference access address. You can access the underlying model for inference through this link.</p>
     */
    public String getInferenceURL() {
        return this.InferenceURL;
    }

    /**
     * Set <p>Inference access address. You can access the underlying model for inference through this link.</p>
     * @param InferenceURL <p>Inference access address. You can access the underlying model for inference through this link.</p>
     */
    public void setInferenceURL(String InferenceURL) {
        this.InferenceURL = InferenceURL;
    }

    /**
     * Get <p>Creation time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p> 
     * @return CreateTime <p>Creation time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p>
     * @param CreateTime <p>Creation time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Last modified time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p> 
     * @return UpdateTime <p>Last modified time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Last modified time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p>
     * @param UpdateTime <p>Last modified time, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>.</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public InferenceService() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InferenceService(InferenceService source) {
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ListenPort != null) {
            this.ListenPort = new Long(source.ListenPort);
        }
        if (source.RequestPaths != null) {
            this.RequestPaths = new String[source.RequestPaths.length];
            for (int i = 0; i < source.RequestPaths.length; i++) {
                this.RequestPaths[i] = new String(source.RequestPaths[i]);
            }
        }
        if (source.Containers != null) {
            this.Containers = new InferenceContainerConfig[source.Containers.length];
            for (int i = 0; i < source.Containers.length; i++) {
                this.Containers[i] = new InferenceContainerConfig(source.Containers[i]);
            }
        }
        if (source.ResourceConfig != null) {
            this.ResourceConfig = new InferenceResourceConfig(source.ResourceConfig);
        }
        if (source.AffinityConfig != null) {
            this.AffinityConfig = new InferenceAffinityConfig(source.AffinityConfig);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ScalingStatus != null) {
            this.ScalingStatus = new String(source.ScalingStatus);
        }
        if (source.CurrentInstanceCount != null) {
            this.CurrentInstanceCount = new Long(source.CurrentInstanceCount);
        }
        if (source.InferenceURL != null) {
            this.InferenceURL = new String(source.InferenceURL);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ListenPort", this.ListenPort);
        this.setParamArraySimple(map, prefix + "RequestPaths.", this.RequestPaths);
        this.setParamArrayObj(map, prefix + "Containers.", this.Containers);
        this.setParamObj(map, prefix + "ResourceConfig.", this.ResourceConfig);
        this.setParamObj(map, prefix + "AffinityConfig.", this.AffinityConfig);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ScalingStatus", this.ScalingStatus);
        this.setParamSimple(map, prefix + "CurrentInstanceCount", this.CurrentInstanceCount);
        this.setParamSimple(map, prefix + "InferenceURL", this.InferenceURL);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

