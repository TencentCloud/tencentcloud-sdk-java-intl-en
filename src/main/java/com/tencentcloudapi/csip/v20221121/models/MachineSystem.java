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

public class MachineSystem extends AbstractModel {

    /**
    * <p>CPU information</p>
    */
    @SerializedName("Cpu")
    @Expose
    private String Cpu;

    /**
    * <p>CPU usage rate</p>
    */
    @SerializedName("CpuLoad")
    @Expose
    private String CpuLoad;

    /**
    * <p>CPU load metric</p>
    */
    @SerializedName("CpuLoadNum")
    @Expose
    private String CpuLoadNum;

    /**
    * <p>CPU cores.</p>
    */
    @SerializedName("CpuSize")
    @Expose
    private Long CpuSize;

    /**
    * <p>Disk utilization rate</p>
    */
    @SerializedName("DiskLoad")
    @Expose
    private String DiskLoad;

    /**
    * <p>Disk size (MB)</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>First collection time (Unix timestamp).</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>Whether to add</p>
    */
    @SerializedName("IsNew")
    @Expose
    private Long IsNew;

    /**
    * <p>Host basic information</p>
    */
    @SerializedName("MachineInfo")
    @Expose
    private MachineBaseInfo MachineInfo;

    /**
    * <p>Memory usage rate</p>
    */
    @SerializedName("MemLoad")
    @Expose
    private String MemLoad;

    /**
    * <p>Memory size (MB)</p>
    */
    @SerializedName("MemSize")
    @Expose
    private Long MemSize;

    /**
    * <p>Number of partitions</p>
    */
    @SerializedName("PartitionCount")
    @Expose
    private Long PartitionCount;

    /**
    * <p>Data update time (Unix timestamp)</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
     * Get <p>CPU information</p> 
     * @return Cpu <p>CPU information</p>
     */
    public String getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>CPU information</p>
     * @param Cpu <p>CPU information</p>
     */
    public void setCpu(String Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>CPU usage rate</p> 
     * @return CpuLoad <p>CPU usage rate</p>
     */
    public String getCpuLoad() {
        return this.CpuLoad;
    }

    /**
     * Set <p>CPU usage rate</p>
     * @param CpuLoad <p>CPU usage rate</p>
     */
    public void setCpuLoad(String CpuLoad) {
        this.CpuLoad = CpuLoad;
    }

    /**
     * Get <p>CPU load metric</p> 
     * @return CpuLoadNum <p>CPU load metric</p>
     */
    public String getCpuLoadNum() {
        return this.CpuLoadNum;
    }

    /**
     * Set <p>CPU load metric</p>
     * @param CpuLoadNum <p>CPU load metric</p>
     */
    public void setCpuLoadNum(String CpuLoadNum) {
        this.CpuLoadNum = CpuLoadNum;
    }

    /**
     * Get <p>CPU cores.</p> 
     * @return CpuSize <p>CPU cores.</p>
     */
    public Long getCpuSize() {
        return this.CpuSize;
    }

    /**
     * Set <p>CPU cores.</p>
     * @param CpuSize <p>CPU cores.</p>
     */
    public void setCpuSize(Long CpuSize) {
        this.CpuSize = CpuSize;
    }

    /**
     * Get <p>Disk utilization rate</p> 
     * @return DiskLoad <p>Disk utilization rate</p>
     */
    public String getDiskLoad() {
        return this.DiskLoad;
    }

    /**
     * Set <p>Disk utilization rate</p>
     * @param DiskLoad <p>Disk utilization rate</p>
     */
    public void setDiskLoad(String DiskLoad) {
        this.DiskLoad = DiskLoad;
    }

    /**
     * Get <p>Disk size (MB)</p> 
     * @return DiskSize <p>Disk size (MB)</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>Disk size (MB)</p>
     * @param DiskSize <p>Disk size (MB)</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>First collection time (Unix timestamp).</p> 
     * @return FirstTime <p>First collection time (Unix timestamp).</p>
     */
    public Long getFirstTime() {
        return this.FirstTime;
    }

    /**
     * Set <p>First collection time (Unix timestamp).</p>
     * @param FirstTime <p>First collection time (Unix timestamp).</p>
     */
    public void setFirstTime(Long FirstTime) {
        this.FirstTime = FirstTime;
    }

    /**
     * Get <p>Whether to add</p> 
     * @return IsNew <p>Whether to add</p>
     */
    public Long getIsNew() {
        return this.IsNew;
    }

    /**
     * Set <p>Whether to add</p>
     * @param IsNew <p>Whether to add</p>
     */
    public void setIsNew(Long IsNew) {
        this.IsNew = IsNew;
    }

    /**
     * Get <p>Host basic information</p> 
     * @return MachineInfo <p>Host basic information</p>
     */
    public MachineBaseInfo getMachineInfo() {
        return this.MachineInfo;
    }

    /**
     * Set <p>Host basic information</p>
     * @param MachineInfo <p>Host basic information</p>
     */
    public void setMachineInfo(MachineBaseInfo MachineInfo) {
        this.MachineInfo = MachineInfo;
    }

    /**
     * Get <p>Memory usage rate</p> 
     * @return MemLoad <p>Memory usage rate</p>
     */
    public String getMemLoad() {
        return this.MemLoad;
    }

    /**
     * Set <p>Memory usage rate</p>
     * @param MemLoad <p>Memory usage rate</p>
     */
    public void setMemLoad(String MemLoad) {
        this.MemLoad = MemLoad;
    }

    /**
     * Get <p>Memory size (MB)</p> 
     * @return MemSize <p>Memory size (MB)</p>
     */
    public Long getMemSize() {
        return this.MemSize;
    }

    /**
     * Set <p>Memory size (MB)</p>
     * @param MemSize <p>Memory size (MB)</p>
     */
    public void setMemSize(Long MemSize) {
        this.MemSize = MemSize;
    }

    /**
     * Get <p>Number of partitions</p> 
     * @return PartitionCount <p>Number of partitions</p>
     */
    public Long getPartitionCount() {
        return this.PartitionCount;
    }

    /**
     * Set <p>Number of partitions</p>
     * @param PartitionCount <p>Number of partitions</p>
     */
    public void setPartitionCount(Long PartitionCount) {
        this.PartitionCount = PartitionCount;
    }

    /**
     * Get <p>Data update time (Unix timestamp)</p> 
     * @return UpdateTime <p>Data update time (Unix timestamp)</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Data update time (Unix timestamp)</p>
     * @param UpdateTime <p>Data update time (Unix timestamp)</p>
     */
    public void setUpdateTime(Long UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public MachineSystem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineSystem(MachineSystem source) {
        if (source.Cpu != null) {
            this.Cpu = new String(source.Cpu);
        }
        if (source.CpuLoad != null) {
            this.CpuLoad = new String(source.CpuLoad);
        }
        if (source.CpuLoadNum != null) {
            this.CpuLoadNum = new String(source.CpuLoadNum);
        }
        if (source.CpuSize != null) {
            this.CpuSize = new Long(source.CpuSize);
        }
        if (source.DiskLoad != null) {
            this.DiskLoad = new String(source.DiskLoad);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.MemLoad != null) {
            this.MemLoad = new String(source.MemLoad);
        }
        if (source.MemSize != null) {
            this.MemSize = new Long(source.MemSize);
        }
        if (source.PartitionCount != null) {
            this.PartitionCount = new Long(source.PartitionCount);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "CpuLoad", this.CpuLoad);
        this.setParamSimple(map, prefix + "CpuLoadNum", this.CpuLoadNum);
        this.setParamSimple(map, prefix + "CpuSize", this.CpuSize);
        this.setParamSimple(map, prefix + "DiskLoad", this.DiskLoad);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "MemLoad", this.MemLoad);
        this.setParamSimple(map, prefix + "MemSize", this.MemSize);
        this.setParamSimple(map, prefix + "PartitionCount", this.PartitionCount);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

